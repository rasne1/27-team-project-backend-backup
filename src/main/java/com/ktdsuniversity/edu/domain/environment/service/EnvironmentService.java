package com.ktdsuniversity.edu.domain.environment.service;

import java.util.List;

import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.environment.vo.response.QuestionEnvVO;

public interface EnvironmentService {

	// 상위 그룹 조회
	public List<EnvironmentVO> getParentList();

	// 하위 그룹 조회
	public List<EnvironmentVO> getChildList(String envParentId);

	// 특정 하위 분류 조회
	public EnvironmentVO getEnvironmentById(String envId);

	// 환경 변수 등록
	public boolean createEnvironment(EnvironmentVO environmentVO);
	
	// 1:1 문의 등록 시 필요한 환경변수 리스트
	public List<QuestionEnvVO> selectEnvList();
	
	// 환경 변수 수정
	public boolean updateEnvironment(EnvironmentVO environmentVO);

	// 재현
    List<EnvironmentVO> selectEnvironmentTreeByRootId(String rootEnvId);
}
