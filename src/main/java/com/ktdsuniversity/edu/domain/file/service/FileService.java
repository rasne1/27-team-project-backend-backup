package com.ktdsuniversity.edu.domain.file.service;

import java.util.List;

import com.ktdsuniversity.edu.domain.file.vo.FileVO;

public interface FileService {
	
	void deletePhysicalFiles(List<FileVO> fileList);
}
