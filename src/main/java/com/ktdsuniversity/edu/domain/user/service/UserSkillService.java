package com.ktdsuniversity.edu.domain.user.service;

import com.ktdsuniversity.edu.domain.skill.vo.request.SkillListDTO;
import com.ktdsuniversity.edu.domain.user.vo.response.UserSkillResponseDTO;

import java.util.List;

public interface UserSkillService {

    List<UserSkillResponseDTO> selectMySkillByUsrId(String usrId);

    boolean insertMySkillByUsrId(String usrId, SkillListDTO skillIdList);

}
