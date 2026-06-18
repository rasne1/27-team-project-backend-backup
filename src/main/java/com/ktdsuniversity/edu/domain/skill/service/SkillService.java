package com.ktdsuniversity.edu.domain.skill.service;

import com.ktdsuniversity.edu.domain.skill.vo.SkillVO;

import java.util.List;

public interface SkillService {

    List<SkillVO> selectSkillByKeyword(String keyword);

    String getSkillId(SkillVO skillVO);

}
