package com.sarnath.spark


import org.apache.hadoop.hbase.HBaseConfiguration
import org.apache.hadoop.hbase.client.Scan
import org.apache.hadoop.hbase.mapreduce.TableInputFormat
import org.apache.hadoop.hbase.protobuf.ProtobufUtil
import org.apache.hadoop.hbase.util.{Base64, Bytes}

import java.text.SimpleDateFormat
import java.util.Date

/**
 * Author Colonel
 * Date 2021/4/2
 * ClassName 
 */
object HbaseUtil {

  def init(lastTimeStr:String) = {
    val hc = HBaseConfiguration.create()
    hc.set("hbase.zookeeper.quorum", "master,slave1,slave2")
    hc.set("hbase.zookeeper.property.clientPort", "2181")
    hc.set(TableInputFormat.INPUT_TABLE, "AmmeterInfo")
    var scan = new Scan()
    if(lastTimeStr!=null){
      val nowDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
      val time = nowDateTime.parse(lastTimeStr).getTime
       println("最后修改时间:\t"+time)
       scan = new Scan((time+"01号电表".hashCode.toString).getBytes())
    }
    scan.addFamily(Bytes.toBytes("f"))
    scan.addColumn(Bytes.toBytes("f"), Bytes.toBytes("station"))
    scan.addColumn(Bytes.toBytes("f"), Bytes.toBytes("name"))
    scan.addColumn(Bytes.toBytes("f"), Bytes.toBytes("createTime"))
    scan.addColumn(Bytes.toBytes("f"), Bytes.toBytes("inverter"))
    scan.addColumn(Bytes.toBytes("f"), Bytes.toBytes("ammeter"))
    val proto = ProtobufUtil.toScan(scan)
    val ScanToString = Base64.encodeBytes(proto.toByteArray)
    hc.set(TableInputFormat.SCAN, ScanToString)
    hc
  }

}
