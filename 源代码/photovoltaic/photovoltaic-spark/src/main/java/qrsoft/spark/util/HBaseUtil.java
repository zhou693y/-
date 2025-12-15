package qrsoft.spark.util;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * HBase工具类
 */
public class HBaseUtil {

	//获取connection对象
	private static Connection connection;

	/**
	 * 静态代码块会在SpringBoot启动完成前运行，@Value注解获取配置文件的值会失效
	 */
	static {
		try {
			//获取配置信息
			Configuration configuration = HBaseConfiguration.create();
			configuration.set("hbase.zookeeper.quorum", "master,slave1,slave2");
			configuration.set("zookeeper.znode.parent", "/hbase");
			connection = ConnectionFactory.createConnection(configuration);
		} catch (IOException e) {
			System.err.println(e.getMessage());
		}
	}

	/**
	 * 插入数据
	 *
	 * @param tableName    表名
	 * @param rowKey       rowKey
	 * @param columnFamily 列簇名
	 * @param kv           存储数据
	 * @throws Exception 存储异常
	 */
	public static void insertRowData(String tableName, String rowKey, String columnFamily, Map<String, String> kv) throws Exception {
		//转换表名
		TableName tName = TableName.valueOf(tableName);
		//创建表连接对象
		Table table = connection.getTable(tName);
		List<Put> list = new ArrayList<>();
		for (Map.Entry<String, String> entry : kv.entrySet()) {
			//创建put对象,传递rowKey
			Put put = new Put(rowKey.getBytes(StandardCharsets.UTF_8));
			//添加属性
			put.addColumn(columnFamily.getBytes(StandardCharsets.UTF_8), entry.getKey().getBytes(StandardCharsets.UTF_8), entry.getValue().getBytes(StandardCharsets.UTF_8));
			list.add(put);
		}
		//添加数据到表
		if (!list.isEmpty()) table.put(list);
		//关闭连接
		table.close();
	}


	/**
	 * 通过rowKey获取某一行数据
	 *
	 * @param tableName 表名
	 * @param rowKey    rowKey
	 * @return 结果数据
	 * @throws Exception 可能出现的异常
	 */
	public Result getRow(String tableName, String rowKey) throws Exception {
		//转换表名
		TableName tName = TableName.valueOf(tableName);
		Table table = connection.getTable(tName);
		//获取get对象传递rowKey
		Get get = new Get(rowKey.getBytes(StandardCharsets.UTF_8));
		//获取返回值
		Result result = table.get(get);
		table.close();
		return result;
	}
}
