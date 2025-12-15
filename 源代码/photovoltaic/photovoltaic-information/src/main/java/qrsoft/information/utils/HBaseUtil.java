package qrsoft.information.utils;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * HBase工具类
 */
public class HBaseUtil {

	//获取connection对象
	private static Connection connection;

	// 静态代码块会在SpringBoot启动完成前运行，@Value注解获取配置文件的值会失效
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
	 * 通过rowKey获取某一行数据
	 *
	 * @param tableName HBase表名
	 * @param rowKey    rowKey
	 * @return 结果数据
	 * @throws Exception 可能出现的异常
	 */
	public static Result getRow(String tableName, String rowKey) throws Exception {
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
