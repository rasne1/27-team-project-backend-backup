package com.ktdsuniversity.edu.common.excel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.common.excel.dao.ExcelDownloadDao;
import com.ktdsuniversity.edu.domain.admin.dao.AdminDao;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.downloadhistory.dao.DownloadHistoryDao;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;
import com.ktdsuniversity.edu.exception.ApiException;

@Service
public class ExcelDownloadServiceImpl implements ExcelDownloadService {
	
	@Autowired
	private ExcelDownloadDao excelDownloadDao;
	
	@Autowired
	private DownloadHistoryDao downloadHistoryDao;
	
	@Autowired
	private AdminDao adminDao;

	@Override
	public AdminVO getAdmPkIdByAdmId(String admId) {
		AdminVO result = this.adminDao.selectAdmPkIdByAdmId(admId);
		return result;
	}

	@Override
	public void createDownloadHistory(DownloadHistoryVO history) {
		
		if(history.getDhReason()==null|| history.getDhReason().trim().isEmpty()) {
			throw new ApiException(HttpStatus.BAD_REQUEST.value(),"다운로드 사유는 필수입니다.");
		}
		int count = this.downloadHistoryDao.insertDownloadHistory(history);
		if(count != 1) {
			throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "다운로드 이력저장에 실패했습니다.");
		}
		
		
		
	}

}
