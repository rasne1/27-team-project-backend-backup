package com.ktdsuniversity.edu.domain.environment.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ktdsuniversity.edu.domain.environment.dao.EnvironmentDao;
import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.environment.vo.response.QuestionEnvVO;

@Service
public class EnvironmentServiceImpl implements EnvironmentService {

	@Autowired
	private EnvironmentDao environmentDao;

	@Override
	public List<EnvironmentVO> getParentList() {

		return environmentDao.selectParentList();
	}

	@Override
	public List<EnvironmentVO> getChildList(String envParentId) {

		return environmentDao.selectChildList(envParentId);
	}

	@Transactional
	@Override
	public boolean createEnvironment(EnvironmentVO environmentVO) {

		int insertCount = environmentDao.insertEnvironment(environmentVO);
		return insertCount == 1;
	}

	@Override
	public EnvironmentVO getEnvironmentById(String envId) {

		return environmentDao.selectEnvironmentById(envId);
	}

	@Transactional
	@Override
	public boolean updateEnvironment(EnvironmentVO environmentVO) {

		int updateCount = environmentDao.updateEnvironment(environmentVO);
		return updateCount == 1;
	}

	// 현종
	@Override
	public List<QuestionEnvVO> selectEnvList() {
		return this.environmentDao.selectEnvList();
	}

	// 재현
	@Override
	public List<EnvironmentVO> selectEnvironmentTreeByRootId(String rootEnvId) {
		return this.environmentDao.selectEnvironmentTreeByRootId(rootEnvId);
	}

}

