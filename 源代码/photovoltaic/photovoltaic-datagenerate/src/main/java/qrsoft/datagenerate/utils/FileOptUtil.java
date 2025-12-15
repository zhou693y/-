package qrsoft.datagenerate.utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * 文件操作工具类
 */
public class FileOptUtil {

	/**
	 * 向指定文件写入一行数据
	 *
	 * @param path     文件路径 = 目录 + 文件名称，目录必须事先创建。
	 * @param content  内容
	 * @param isAppend 是否追加写入，true追加写入，false覆盖写入。
	 */
	public static void fileWrite(String path, String content, boolean isAppend) {
		PrintWriter pw = null;
		try {
			// 文件实例
			File file = new File(path);
			FileWriter fw = new FileWriter(file, isAppend);
			pw = new PrintWriter(fw);
			// 如果文件不存在则进行创建
			if (!file.exists()) file.createNewFile();
			//写入一行数据
			pw.println(content);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (pw != null) pw.close();
		}
	}
}
