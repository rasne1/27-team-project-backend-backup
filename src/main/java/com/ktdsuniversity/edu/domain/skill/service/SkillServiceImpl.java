package com.ktdsuniversity.edu.domain.skill.service;

import com.ktdsuniversity.edu.domain.environment.dao.EnvironmentDao;
import com.ktdsuniversity.edu.domain.skill.dao.SkillDao;
import com.ktdsuniversity.edu.domain.user.dao.UserSkillDao;
import com.ktdsuniversity.edu.domain.skill.vo.SkillVO;
import com.ktdsuniversity.edu.exception.ApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillServiceImpl implements SkillService {

    @Autowired
    private SkillDao skillDao;

    @Override
    public List<SkillVO> selectSkillByKeyword(String keyword) {
        return this.skillDao.selectSkillByKeyword(keyword);
    }

    @Override
    public String getSkillId(SkillVO skillVO) {
        if (skillVO.getSkillId() != null) {
            SkillVO skillSearch = this.skillDao.selectSkillBySkillId(skillVO.getSkillId());
            if (skillSearch != null) {
                return skillSearch.getSkillId();
            }
        } else {
            String skillId = this.skillDao.selectSkillBySkillName(skillVO.getSkillName());
            if (skillId != null) {
                return skillId;
            }
        }

        this.skillDao.insertNewSkill(skillVO);
        if (skillVO.getSkillId() == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST.value(), "스킬 등록을 실패했습니다.");
        }
        return skillVO.getSkillId();
    }

}
