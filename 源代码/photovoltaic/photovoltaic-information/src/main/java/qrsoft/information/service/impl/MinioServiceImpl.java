package qrsoft.information.service.impl;

import io.minio.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import qrsoft.information.service.IMinioService;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MinioServiceImpl implements IMinioService {

	//限制图片类型
	private static final List<String> imagesType;
	//限制文件类型
	private static final List<String> fileType;

	static {
		imagesType = new ArrayList<>();
		imagesType.add(".jpg");
		imagesType.add(".jpeg");
		imagesType.add(".png");

		fileType = new ArrayList<>();
		fileType.add(".txt");
		fileType.add(".xlsx");
		fileType.add(".xls");
		fileType.add(".doc");
		fileType.add(".docx");
		fileType.add(".pdf");
	}

	//图片桶名
	@Value("${minio.bucketImg}")
	private String bucketImg;

	//桶名
	@Value("${minio.bucketFile}")
	private String bucketFile;

	@Autowired
	private MinioClient client;

	/**
	 * 上传单个文件
	 *
	 * @param file 上传文件
	 * @return 文件上传后文件名
	 */
	@Override
	public String uploadFile(MultipartFile file) {
		//判断文件是否为空
		if (file == null || file.isEmpty()) throw new RuntimeException("文件为空");
		//文件名
		String fileName = file.getOriginalFilename();
		if (StringUtils.isBlank(fileName)) throw new RuntimeException("文件名称获取失败");
		// 获取文件的后缀名
		String suffixName = fileName.substring(fileName.lastIndexOf("."));
		//根据UUID编辑文件名防止重复无法插入
		fileName = UUID.randomUUID() + suffixName;
		//根据文件的后缀判断文件类型，并根据文件类型获取桶名
		String bucketName = chickType(suffixName) ? bucketImg : bucketFile;
		//判断存储桶是否存在  不存在则创建
		createBucket(bucketName);
		InputStream stream = null;
		try {
			stream = file.getInputStream();
			//开始上传
			PutObjectArgs args = PutObjectArgs.builder()
					.bucket(bucketName)        //设置桶名
					.object(fileName)        //设置文件名
					.stream(stream, file.getSize(), -1)        //文件内容
					.contentType(file.getContentType())        //文件类型
					.build();
			client.putObject(args);
		} catch (Exception e) {
			throw new RuntimeException("文件保存失败");
		} finally {
			if (stream != null) {
				try {
					stream.close();
				} catch (IOException e) {
					System.err.println(e.getMessage());
				}
			}
		}
		return fileName;
	}

	/**
	 * 上传文件的下载
	 *
	 * @param fileName 文件上传后文件名
	 * @return 文件流
	 */
	@Override
	public InputStream getFile(String fileName) {
		// 获取文件的后缀名
		String suffixName = fileName.substring(fileName.lastIndexOf("."));
		//根据文件的后缀判断文件类型，并根据文件类型获取桶名
		String bucketName = chickType(suffixName) ? bucketImg : bucketFile;
		try {
			return client.getObject(GetObjectArgs.builder().bucket(bucketName).object(fileName).build());
		} catch (Exception e) {
			throw new RuntimeException("文件获取失败");
		}
	}

	/**
	 * 浏览器预览图片
	 *
	 * @param fileName 图片上传后文件名
	 * @return 图片文件流
	 */
	@Override
	public InputStream preViewPicture(String fileName) {
		if (StringUtils.isBlank(fileName)) throw new RuntimeException("图片名称不能为空");
		if (!fileName.contains(".")) throw new RuntimeException("图片格式缺失");
		// 获取文件的后缀名
		String suffixName = fileName.substring(fileName.lastIndexOf("."));
		//根据文件的后缀判断文件类型，并根据文件类型获取桶名
		String bucketName = chickType(suffixName) ? bucketImg : bucketFile;
		//如果文件类型不是图片，不予返回
		if (!bucketName.equals(bucketImg)) throw new RuntimeException("非图片文件不能预览");
		try {
			return client.getObject(GetObjectArgs.builder().bucket(bucketName).object(fileName).build());
		} catch (Exception e) {
			throw new RuntimeException("图片获取失败");
		}
	}

	/**
	 * 检查文件是否合法，检查文件类型是图片还是文件
	 *
	 * @param suffixName 文件后缀
	 * @return 文件类型[true:图片    false:文件]
	 */
	private boolean chickType(String suffixName) {
		if (imagesType.contains(suffixName.toLowerCase())) return true;
		if (fileType.contains(suffixName.toLowerCase())) return false;
		throw new RuntimeException("文件格式错误，请重新上传");
	}

	/**
	 * minio创建桶
	 *
	 * @param bucketName 桶名
	 */
	private void createBucket(String bucketName) {
		try {
			if (!client.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build()))
				client.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
		} catch (Exception e) {
			throw new RuntimeException("创建bucket失败");
		}
	}
}
