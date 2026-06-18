package com.ktdsuniversity.edu.domain.loginhistory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.domain.loginhistory.dao.LoginHistoryDao;
import com.ktdsuniversity.edu.domain.loginhistory.vo.request.LoginHistorySearchVO;
import com.ktdsuniversity.edu.domain.loginhistory.vo.response.LoginHistoryListVO;
import com.ktdsuniversity.edu.domain.loginhistory.vo.response.SearchResultVO;

@Service
public class LoginHistoryServiceImpl implements LoginHistoryService {

	@Autowired
	private LoginHistoryDao loginHistoryDao;

	@Override
	public SearchResultVO searchLoginHistory(LoginHistorySearchVO loginHistorySearchVO) {
		int totalCount = this.loginHistoryDao.selectLoginHistoryCount(loginHistorySearchVO);

		loginHistorySearchVO.computePagination(totalCount);

		List<LoginHistoryListVO> list = this.loginHistoryDao.selectLoginHistoryList(loginHistorySearchVO);

		return new SearchResultVO(list, loginHistorySearchVO);
	}

	@Override
	public int selectLoginHistoryCount(LoginHistorySearchVO searchVO) {
		return this.loginHistoryDao.selectLoginHistoryCount(searchVO);
	}

	@Override
	public List<LoginHistoryListVO> selectAllLoginHistoryByFilter(LoginHistorySearchVO searchVO) {
		return this.loginHistoryDao.selectAllLoginHistoryByFilter(searchVO);
	}
}
