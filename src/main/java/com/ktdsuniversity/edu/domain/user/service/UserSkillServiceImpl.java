package com.ktdsuniversity.edu.domain.user.service;

import com.ktdsuniversity.edu.domain.skill.service.SkillService;
import com.ktdsuniversity.edu.domain.skill.vo.SkillVO;
import com.ktdsuniversity.edu.domain.user.vo.UserSkillVO;
import com.ktdsuniversity.edu.domain.skill.vo.request.SkillItemDTO;
import com.ktdsuniversity.edu.domain.skill.vo.request.SkillListDTO;
import com.ktdsuniversity.edu.domain.user.vo.response.UserSkillResponseDTO;
import com.ktdsuniversity.edu.domain.user.dao.UserSkillDao;
import com.ktdsuniversity.edu.exception.ApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserSkillServiceImpl implements UserSkillService {

    @Autowired
    private SkillService skillService;

    @Autowired
    private UserSkillDao userSkillDao;

    @Override
    public List<UserSkillResponseDTO> selectMySkillByUsrId(String usrId) {
        return this.userSkillDao.selectMySkillByUsrId(usrId);
    }

    @Transactional
    @Override
    public boolean insertMySkillByUsrId(String usrId, SkillListDTO skillListDTO) {

        this.userSkillDao.deleteAllUserSkillByUsrId(usrId);


        List<SkillItemDTO> skillList = skillListDTO.getUserSkillList();

        if (skillList == null || skillList.isEmpty()) {
            return true;
        }

        for (SkillItemDTO item : skillList) {
            SkillVO skillVO = new SkillVO();
            skillVO.setSkillId(item.getSkillId());
            skillVO.setSkillName(item.getSkillName());
            skillVO.setEnvSkillCategory(item.getEnvSkillCategory());

            String resolvedSkillId = skillService.getSkillId(skillVO);

            UserSkillVO userSkillVO = new UserSkillVO();
            userSkillVO.setUsrId(usrId);
            userSkillVO.setSkillId(resolvedSkillId);
            userSkillVO.setEnvSkillLevel(item.getEnvSkillLevel());
            userSkillVO.setUserSkillUseYear(item.getUserSkillUseYear());

            int result = this.userSkillDao.insertNewUserSkill(userSkillVO);
            if (result <= 0) {
                throw new ApiException(HttpStatus.BAD_REQUEST.value(), "스킬 추가에 실패했습니다.");
            }
        }

        return true;
    }

}