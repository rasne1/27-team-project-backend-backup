package com.ktdsuniversity.edu.domain.environment.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.environment.vo.response.QuestionEnvVO;

@Mapper
public interface EnvironmentDao {
	// 상위 그룹 조회
	public List<EnvironmentVO> selectParentList();

	// 하위 그룹 조회
	public List<EnvironmentVO> selectChildList(String envParentId);

	// 특정 하위 분류 조회
	public EnvironmentVO selectEnvironmentById(String envId);

	// 환경 변수 등록
	public int insertEnvironment(EnvironmentVO environmentVO);

	// 환경 변수 수정
	public int updateEnvironment(EnvironmentVO environmentVO);

	// 1:1
	public List<QuestionEnvVO> selectEnvList();

	// 재현
	List<EnvironmentVO> selectEnvironmentTreeByRootId(String rootEnvId);
}
