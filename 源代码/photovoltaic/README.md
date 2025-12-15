# 项目说明

项目由4个模块组成:

* photovoltaic-common：公共模块
* photovoltaic-datagenerate：模拟日志文件生成模块
* photovoltaic-information：后台服务模块
* photovoltaic-spark：spark任务模块


项目环境准备:

* master节点HBase创建电表数据表：
  create 'AmmeterInfo','f'
* master节点Hive创建光伏库：
  CREATE DATABASE IF NOT EXISTS photovoltaic;
* master节点删除表：
  DROP TABLE photovoltaic.t_ammeter;
* master节点创建表：
  CREATE EXTERNAL TABLE photovoltaic.t_ammeter(
  record_id string,
  station_id string,
  ammeter_name string,
  power_time string,
  in_power double,
  out_power double
  )STORED BY 'org.apache.hadoop.hive.hbase.HBaseStorageHandler'
  WITH SERDEPROPERTIES ("hbase.columns.mapping" = ":key,
  f:stationId,f:ammeterName,f:powerTime,f:inPower,f:outPower")
  TBLPROPERTIES("hbase.table.name" = "AmmeterInfo");