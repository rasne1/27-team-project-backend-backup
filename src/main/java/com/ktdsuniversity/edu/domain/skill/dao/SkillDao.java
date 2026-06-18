package com.ktdsuniversity.edu.domain.skill.dao;

import com.ktdsuniversity.edu.domain.skill.vo.SkillVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SkillDao {
    List<SkillVO> selectSkillByKeyword(String keyword);

    int insertNewSkill(SkillVO skillVO);

    SkillVO selectSkillBySkillId(String skillId);

    String selectSkillBySkillName(String skillName);
}
