package com.ktdsuniversity.edu.common.excel.service;

import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;

public interface ExcelDownloadService {
	
	AdminVO getAdmPkIdByAdmId(String admId);

	void createDownloadHistory(DownloadHistoryVO history);

}
