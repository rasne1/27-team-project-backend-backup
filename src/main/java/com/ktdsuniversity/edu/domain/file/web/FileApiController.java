package com.ktdsuniversity.edu.domain.file.web;

import java.io.File;
import java.nio.charset.StandardCharsets;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriUtils;

@RestController
@RequestMapping("/api/file")
public class FileApiController {
	@GetMapping("/display")
	public ResponseEntity<Resource> displayFile(@RequestParam("filePath") String filePath,
			@RequestParam("fileExt") String fileExt) {

		File file = new File(filePath);

		if (!file.exists()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		Resource resource = new FileSystemResource(file);
		HttpHeaders headers = new HttpHeaders();

		if (fileExt != null) {
			String lowerExt = fileExt.toLowerCase().trim();

			switch (lowerExt) {
			case "jpg":
			case "jpeg":
				headers.add("Content-Type", "image/jpeg");
				break;
			case "png":
				headers.add("Content-Type", "image/png");
				break;
			case "gif":
				headers.add("Content-Type", "image/gif");
				break;
			case "webp":
				headers.add("Content-Type", "image/webp");
				break;
			default:
				headers.add("Content-Type", "application/octet-stream");
				break;
			}
		} else {
			headers.add("Content-Type", "image/jpeg");
		}

		return new ResponseEntity<>(resource, headers, HttpStatus.OK);
	}
	
	@PreAuthorize("isAuthenticated()")
	@GetMapping("/download")
	public ResponseEntity<Resource> downloadFile(
			@RequestParam("filePath") String filePath,
			@RequestParam("fileName") String fileName) {
		File file = new File(filePath);
		if (!file.exists()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		Resource resource = new FileSystemResource(file);
		String encodedFileName = UriUtils.encode(fileName, StandardCharsets.UTF_8);
		String contentDisposition = "attachment; filename=\"" + encodedFileName + "\"";
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition)
				.body(resource);
	}
}
