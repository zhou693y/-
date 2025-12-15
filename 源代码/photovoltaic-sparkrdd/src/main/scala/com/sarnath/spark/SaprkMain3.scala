package com.sarnath.spark

import org.apache.hadoop.conf.Configuration
import org.apache.hadoop.hbase.client.Result
import org.apache.hadoop.hbase.io.ImmutableBytesWritable
import org.apache.hadoop.hbase.mapreduce.TableInputFormat
import org.apache.hadoop.hbase.util.Bytes
import org.apache.spark.SparkConf
import org.apache.spark.rdd.RDD
import org.apache.spark.sql.SparkSession
import org.apache.spark.util.DoubleAccumulator

import java.sql.{Connection, ResultSet}
import java.text.SimpleDateFormat
import java.util.{Calendar, Date}

/**
 * Author Colonel
 * Date 2021/4/25
 * ClassName spark任务
 */
object SaprkMain3 extends App {

  //1.连接数据库
  val mysqlUtil = MysqlUtil
  val conn: Connection = mysqlUtil.init()

  //2.连接spark和hbase
  val sc: SparkConf = new SparkConf().setAppName("hbase").setMaster("local[*]")
  val spark = SparkSession.builder().config(sc).getOrCreate()

  //3.获取mysql中上次查询的时间
  val lastReadTime = mysqlUtil.getLastTime()
  println(lastReadTime)
  //创建当前时间年月日 和 时分秒
  val now: Date = new Date()
  //日期格式
  val nowDate = new SimpleDateFormat("yyyy-MM-dd")
  val nowDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
  //日期格式字符串
  val nowDateStr = nowDate.format(now)
  val nowTimeStr = nowDateTime.format(now)

  //4.获取最后修改时间放入hbase作为条件
  var hc: Configuration = null
  if (lastReadTime != null) {
    hc = HbaseUtil.init(lastReadTime)
  } else {
    hc = HbaseUtil.init(null)
  }

  //5.spark查询出hbase数据
  val RDD: RDD[(ImmutableBytesWritable, Result)] = spark.sparkContext.newAPIHadoopRDD(hc, classOf[TableInputFormat], classOf[ImmutableBytesWritable], classOf[Result])
  RDD.cache()
  println(RDD.count())

  val mapRDD: RDD[Ammeter] = RDD.map({
    case (_, result) =>
      val station = Bytes.toString(result.getValue("f".getBytes, "station".getBytes))
      val createTime = Bytes.toString(result.getValue("f".getBytes, "createTime".getBytes))
      val name = Bytes.toString(result.getValue("f".getBytes, "name".getBytes))
      val inverter = Bytes.toString(result.getValue("f".getBytes, "inverter".getBytes))
      val ammeter = Bytes.toString(result.getValue("f".getBytes, "ammeter".getBytes))
      val date = nowDate.format(new Date(createTime.toLong))
      val updateTime = nowDateTime.parse(nowDateTime.format(new Date(createTime.toLong)))
      Ammeter(station.toInt, date, updateTime, name, inverter, ammeter)
  })

  //根据月份进行分组
  val groupRDD: RDD[(String, Iterable[Ammeter])] = mapRDD.sortBy(_.updateTime, false).groupBy(_.name)
  groupRDD.cache()

  val tackRDD: RDD[(String, Iterable[Ammeter])] = groupRDD.map(item => {
    (item._1, item._2.take(1))
  })

  //获取昨天的日期,从数据库查出昨天数据输出的总和
  val date = getBeforeOrAfterDate(now, -1)
  val dateStr = nowDate.format(date)
  val sql0 = "select sum(end_kwh) from k_wh_ammeter where power_date = ?"
  val kwh = MysqlUtil.executeQuery(sql0, List(dateStr))
  var kwhCount: Double = 0
  if (kwh.next()) {
    kwhCount = kwh.getDouble(1)
  }
  println("昨天输出的总和：\t" + kwhCount)

  //累加器
  val inAc: DoubleAccumulator = spark.sparkContext.doubleAccumulator("inAc")
  val outAc: DoubleAccumulator = spark.sparkContext.doubleAccumulator("outAc")
  //操作输入累加器
  mapRDD.foreach(item => {
    inAc.add(item.inverter.toDouble)
  })
  //操作输出累加器
  tackRDD.foreach(item => {
    println(item._2)
    item._2.foreach(X => outAc.add(X.ammeter.toDouble))
  })

  val outPower = (outAc.value - kwhCount).formatted("%.2f").toDouble
  val inPower = inAc.value.formatted("%.2f").toDouble
  println("输出累加器:\t" + outAc.value)
  println("输入累加器:\t" + inAc.value)
  println("输出累加器计算后结果:\t" + outPower)
  println("输入累计器格式化结果:\t" + inPower)

  //查询数据库是否存在当前月份
  val sql1 = "select power_date from station_daily_power where power_date = ?"
  val rest1: ResultSet = mysqlUtil.executeQuery(sql1, List(nowDateStr))

  //如果存在进行数据叠加
  if (rest1.next()) {
    val sql2 = "update station_daily_power set in_power = in_power+ ?,out_power = ?,power_ratio = Round((100*out_power)/in_power,2) where power_date = ?"
    val list2 = List(inPower, outPower, nowDateStr)
    mysqlUtil.executeUpdate(sql2, list2)
  } else {
    //如果不存在直接插入
    val sql3 = " INSERT INTO station_daily_power(power_date,in_power,out_power,power_ratio) VALUE(?,?,?,Round((100*out_power)/in_power,2))";
    val list3 = List(nowDateStr, inPower, outPower)
    mysqlUtil.executeUpdate(sql3, list3)
  }

  //查询数据库是否存在数据
  val sql4 = "select * from station_total_power limit 1"
  val rest4 = mysqlUtil.executeQuery(sql4, List())
  if (rest4.next()) {
    val in = rest4.getDouble(2).formatted("%.2f").toDouble
    val out = rest4.getDouble(3).formatted("%.2f").toDouble
    val day = rest4.getInt(4)
    val moth = rest4.getInt(5)
    val year = rest4.getInt(6)
    val updateTime = rest4.getString(8)
    //格式化日期:将年月日时分秒转换为年月日
    val date = nowDateTime.parse(updateTime)
    val nowTime = nowDate.format(date)
    println("数据库修改时间:\t" + nowTime)
    println("现在时间:\t" + nowDateStr)


    if (nowTime == nowDateStr) {
      if (out == 0) {
        val sql4 = " update station_total_power set total_out_power=?,total_in_power=?,update_time=? where id = 1"
        val list4 = List(formatTwo(outPower), formatTwo(inPower + in), nowTimeStr)
        mysqlUtil.executeUpdate(sql4, list4)
      } else {
        val sql4 = " update station_total_power set total_out_power=?,total_in_power=?,update_time=? where id = 1"
        val list4 = List(formatTwo(out + (out - outPower)), formatTwo(inPower + in), nowTimeStr)
        mysqlUtil.executeUpdate(sql4, list4)
      }
    } else {
      if (day % 30 == 0) {
        val sql5 = " update station_total_power set total_out_power=?,total_in_power=?,total_month=?,update_time=? where id = 1"
        val list5 = List(formatTwo(out + (out - outPower)), formatTwo(inPower + in), moth + 1, nowTimeStr)
        mysqlUtil.executeUpdate(sql5, list5)
      } else if (day % 365 == 0) {
        val sql6 = " update station_total_power set total_out_power=?,total_in_power=?,total_year=?,update_time=? where id = 1"
        val list6 = List(formatTwo(out + (out - outPower)), formatTwo(inPower + in), year + 1, nowTimeStr)
        mysqlUtil.executeUpdate(sql6, list6)
      } else {
        val sql7 = " update  station_total_power set total_day =?,total_out_power=?,total_in_power=?,update_time=? where id =1"
        val list8 = List(day + 1, formatTwo(out + (out - outPower)), formatTwo(inPower + in), nowTimeStr)
        mysqlUtil.executeUpdate(sql7, list8)
      }
    }

    //向station表插入数据
    if (out == 0) {
      val sql9 = "update station set total_in_power=?,total_out_power=?,average_efficiency = Round((100 * total_out_power) / total_in_power,2) where id =1"
      val list9 = List(formatTwo(inPower + in), formatTwo(outPower))
      mysqlUtil.executeUpdate(sql9, list9)
    } else {
      val sql9 = "update station set total_in_power=?,total_out_power=?,average_efficiency = Round((100 * total_out_power) / total_in_power,2) where id =1"
      val list9 = List(formatTwo(inPower + in), formatTwo(out + (out - outPower)))
      mysqlUtil.executeUpdate(sql9, list9)
    }

  }

  //向fault插入数据
  val sql10 = "select device_type,count(*) from fault where fault_time between ? and ? group by device_type"
  val list10 = List(nowDateTime.parse(lastReadTime), nowTimeStr)
  val rest10 = mysqlUtil.executeQuery(sql10, list10)
  while (rest10.next()) {
    val faultType = rest10.getString(1)
    val count = rest10.getString(2)
    var currCount: Int = 0

    val sql11 = "select count from fault_count where type= ?"
    val rest11 = mysqlUtil.executeQuery(sql11, List(faultType))
    if (rest11.next()) {
      currCount = rest11.getInt(1)
      val sql12 = "update  fault_count set count = ? where type = ? "
      mysqlUtil.executeUpdate(sql12, List(count.toInt + currCount, faultType))
    } else {
      val sql12 = "insert into fault_count(type,count) values(?,?)  "
      mysqlUtil.executeUpdate(sql12, List(faultType, count.toInt + currCount))
    }

  }

  def getBeforeOrAfterDate(date: Date, num: Int): Date = {
    var calendar = Calendar.getInstance() //获取日历
    calendar.setTime(date) //当date的值是当前时间，则可以不用写这段代码。
    calendar.add(Calendar.DATE, num)
    var d: Date = calendar.getTime() //把日历转换为Date
    d
  }

  def formatTwo(value: Double): Double = {
    val double = value.formatted("%.6f").toDouble
    double
  }

  def folrmatSix(value: Double): Double = {
    val double = value.formatted("%.6f").toDouble
    double
  }


  case class Ammeter(val station: Int, val createTime: String, val updateTime: Date, val name: String, val inverter: String, val ammeter: String)

}
