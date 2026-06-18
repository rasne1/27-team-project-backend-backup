package com.ktdsuniversity.edu.domain.downloadhistory.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;

@Mapper
public interface DownloadHistoryDao {
	
	int selectHistoryCount(DownloadHistoryVO downloadHistoryVO);

    List<DownloadHistoryVO> selectAllHistoryByFilter(DownloadHistoryVO downloadHistoryVO);

	int insertDownloadHistory(DownloadHistoryVO history);


}
