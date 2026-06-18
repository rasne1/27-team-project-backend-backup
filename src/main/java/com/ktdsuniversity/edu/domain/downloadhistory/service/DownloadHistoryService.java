package com.ktdsuniversity.edu.domain.downloadhistory.service;

import java.util.List;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;


public interface DownloadHistoryService {

	int selectHistoryCount(DownloadHistoryVO downloadHistoryVO);

	List<DownloadHistoryVO> selectAllHistoryByFilter(DownloadHistoryVO downloadHistoryVO);

}
