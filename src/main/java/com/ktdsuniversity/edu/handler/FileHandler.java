package com.ktdsuniversity.edu.handler;

import com.ktdsuniversity.edu.domain.file.dao.FileDao;
import com.ktdsuniversity.edu.domain.file.vo.FileGroupVO;
import com.ktdsuniversity.edu.domain.file.vo.request.FileInsertVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Component
public class FileHandler {
    @Autowired
    private FileDao fileDao;

    public String uploadFile(List<MultipartFile> fileList) {
        if (fileList != null && !fileList.isEmpty()) {
            FileGroupVO fileGroupVO = new FileGroupVO();
            this.fileDao.insertFileGroupId(fileGroupVO);

            this.uploadFile(fileList, fileGroupVO.getFileGroupId());
            return fileGroupVO.getFileGroupId();
        }
        return null;
    }

    public String uploadFile(List<MultipartFile> fileList, String fileGroupId) {
        if (fileList != null && !fileList.isEmpty()) {

            String homePath = System.getProperty("user.home");
            File uploadDir = new File(homePath + "/uploadfile");
            if (!uploadDir.exists()) {
            	uploadDir.mkdirs();
            }

            for (MultipartFile file : fileList) {
                try {
                	String obfuscateName = UUID.randomUUID().toString();
                	
                	File storeFile = new File(uploadDir, obfuscateName);
                	
                    file.transferTo(storeFile);

                    String fileName = file.getOriginalFilename();
                    String extendName = fileName.substring(fileName.lastIndexOf(".") + 1);

                    FileInsertVO fileInsertVO = new FileInsertVO();
                    fileInsertVO.setFileGroupId(fileGroupId);
                    fileInsertVO.setFileObfuscateName(obfuscateName);
                    fileInsertVO.setFileName(fileName);
                    fileInsertVO.setFileExtension(extendName);
                    fileInsertVO.setFileSize(storeFile.length());
                    fileInsertVO.setFilePath(storeFile.getAbsolutePath());

                    this.fileDao.insertFile(fileInsertVO);
                } catch (IllegalStateException | IOException e) {
                    e.printStackTrace();
                }
            }
            return fileGroupId;
        }
        return null;
    }
}
