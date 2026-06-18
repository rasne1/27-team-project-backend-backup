package com.ktdsuniversity.edu.domain.downloadhistory.service;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.domain.downloadhistory.dao.DownloadHistoryDao;
import com.ktdsuniversity.edu.domain.downloadhistory.vo.DownloadHistoryVO;
import com.ktdsuniversity.edu.domain.user.dao.UserDao;


@Service
public class DownloadHistoryServiceImpl implements DownloadHistoryService {

	@Autowired
	private DownloadHistoryDao downloadHistoryDao;


	@Override
	public int selectHistoryCount(DownloadHistoryVO downloadHistoryVO) {
		return this.downloadHistoryDao.selectHistoryCount(downloadHistoryVO);
	}

	@Override
	public List<DownloadHistoryVO> selectAllHistoryByFilter(DownloadHistoryVO downloadHistoryVO) {
		return this.downloadHistoryDao.selectAllHistoryByFilter(downloadHistoryVO);
	}

}
