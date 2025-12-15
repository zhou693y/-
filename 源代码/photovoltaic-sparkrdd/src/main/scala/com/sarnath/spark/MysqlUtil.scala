package com.sarnath.spark

import java.sql.{Connection, DriverManager, ResultSet}

/**
 * Author Colonel
 * Date 2021/4/26
 * ClassName 
 */
object MysqlUtil {

  var conn: Connection = _

  //初始化数据库
  def init(): Connection = {
    Class.forName("com.mysql.cj.jdbc.Driver")
    conn = DriverManager.getConnection("jdbc:mysql://slave2:3306/photovoltaic?serverTimezone=Asia/Shanghai&characterEncoding=UTF-8", "root", "123456")
    conn
  }

  def executeQuery(sql: String, variate: List[Object]) = {
    val statement = conn.prepareStatement(sql)
    for (i <- 1 to variate.length) {
      statement.setObject(i, variate(i - 1))
    }
    statement.executeQuery()
  }

  def executeUpdate(sql: String, variate: List[Any]): Unit = {
    val statement = conn.prepareStatement(sql)
    for (i <- 1 to variate.length) {
      statement.setObject(i, variate(i - 1))
    }
    statement.executeUpdate()
  }

  def getLastTime(): String = {
    val sql: String = "select update_time from station_total_power limit 1"
    val set: ResultSet = conn.createStatement().executeQuery(sql)
    while (set.next()) {
      return set.getString(1)
    }
    null
  }
}