package com.ktdsuniversity.edu.domain.file.service;

import java.io.File;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.domain.file.vo.FileVO;

@Service
public class FileServiceImpl implements FileService {

	@Override
	public void deletePhysicalFiles(List<FileVO> fileList) {
		if (fileList == null || fileList.isEmpty())
			return;
		for (FileVO file : fileList) {
			File physicalFile = new File(file.getFilePath());
			if (physicalFile.exists()) {
				physicalFile.delete();
			}
		}
	}
}
