package com.ktdsuniversity.edu.domain.file.vo;

public class FileVO {
    private String fileId;
    private String fileObfuscateName;
    private String fileName;
    private String fileExtension;
    private long fileSize;
    private String filePath;
    private String fileGroupId;

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getFileObfuscateName() {
        return fileObfuscateName;
    }

    public void setFileObfuscateName(String fileObfuscateName) {
        this.fileObfuscateName = fileObfuscateName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileExtension() {
        return fileExtension;
    }

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileGroupId() {
        return fileGroupId;
    }

    public void setFileGroupId(String fileGroupId) {
        this.fileGroupId = fileGroupId;
    }
}
