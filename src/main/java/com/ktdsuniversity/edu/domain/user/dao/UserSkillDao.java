package com.ktdsuniversity.edu.domain.user.dao;

import com.ktdsuniversity.edu.domain.analysis.admin.vo.SkillStatsVO;
import com.ktdsuniversity.edu.domain.user.vo.UserSkillVO;
import com.ktdsuniversity.edu.domain.user.vo.response.UserSkillResponseDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserSkillDao {
    List<UserSkillResponseDTO> selectMySkillByUsrId(String usrId);

    int insertNewUserSkill(UserSkillVO userSkillVO);

    int deleteAllUserSkillByUsrId(String usrId);

    List<SkillStatsVO> selectSkillStatsForAi();

}
