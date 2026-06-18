package com.ktdsuniversity.edu.domain.file.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.file.vo.FileGroupVO;
import com.ktdsuniversity.edu.domain.file.vo.FileVO;
import com.ktdsuniversity.edu.domain.file.vo.request.FileInsertVO;

@Mapper
public interface FileDao {
    int insertFileGroupId(FileGroupVO fileGroupVO);

    int insertFile(FileInsertVO fileInsertVO);
    
    // 현종 파일 다운로드 및 삭제 
    List<FileVO> selectFilesByGroupId(String fileGroupId);
    int deleteFilesByGroupId(String fileGroupId);
    int deleteFileGroup(String fileGroupId);
}
