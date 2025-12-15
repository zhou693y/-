package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IMinioService;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

@RestController
@RequestMapping("/minio")
@Api(tags = "文件上传下载")
public class MinioController {

	@Autowired
	private IMinioService minioService;

	@PostMapping("/upload")
	@SysLog(action = "上传单个文件")
	@ApiOperation(value = "上传单个文件")
	public WrappedResult<String> upload(@ApiParam(value = "formData的key必须为file", required = true) MultipartFile file) {
		String fileName = minioService.uploadFile(file);
		return WrappedResult.successWrappedResult(fileName);
	}

	/**
	 * 下载文件到本地
	 */
	@GetMapping("/download/{fileName}")
	@SysLog(action = "上传文件的下载")
	@ApiOperation(value = "上传文件的下载")
	public void download(@PathVariable("fileName") String fileName, HttpServletResponse response) throws Exception {
		try (InputStream stream = minioService.getFile(fileName)) {
			if (stream == null) throw new RuntimeException("文件不存在或已删除");
			try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {
				byte[] buffer = new byte[4096];
				int n;
				while (-1 != (n = stream.read(buffer))) output.write(buffer, 0, n);
				byte[] bytes = output.toByteArray();
				response.addHeader("Content-disposition", "attachment; filename=" + fileName);
				response.setContentType("text/plain;charset=utf-8");
				response.addHeader("Content-Length", bytes.length + "");
				response.addHeader("Accept-Ranges", "bytes");
				ServletOutputStream out = response.getOutputStream();
				out.write(bytes);
				out.flush();
			}
		}
	}

	/**
	 * 在浏览器预览图片
	 */
	@GetMapping("/preViewPicture/{fileName}")
	@SysLog(action = "浏览器预览图片")
	@ApiOperation(value = "浏览器预览图片")
	public void preViewPicture(@ApiParam(value = "文件名称", required = true) @PathVariable("fileName") String objectName, HttpServletResponse response) throws Exception {
		response.setContentType("image/jpeg");
		ServletOutputStream out = response.getOutputStream();
		try (InputStream stream = minioService.preViewPicture(objectName)) {
			byte[] buffer = new byte[4096];
			int n;
			try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {
				while (-1 != (n = stream.read(buffer))) output.write(buffer, 0, n);
				byte[] bytes = output.toByteArray();
				out.write(bytes);
			}
			out.flush();
		}
	}
}
