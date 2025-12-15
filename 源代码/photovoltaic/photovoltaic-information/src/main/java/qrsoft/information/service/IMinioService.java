package qrsoft.information.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface IMinioService {

	/**
	 * 上传单个文件
	 *
	 * @param file 上传文件
	 * @return 文件上传后文件名
	 */
	String uploadFile(MultipartFile file);

	/**
	 * 上传文件的下载
	 *
	 * @param fileName 文件上传后文件名
	 * @return 文件流
	 */
	InputStream getFile(String fileName);

	/**
	 * 浏览器预览图片
	 *
	 * @param fileName 图片上传后文件名
	 * @return 图片文件流
	 */
	InputStream preViewPicture(String fileName);
}
