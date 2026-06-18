package com.ktdsuniversity.edu.domain.course.vo.request;

import com.ktdsuniversity.edu.domain.course.vo.CourseVO;
import com.ktdsuniversity.edu.domain.skill.vo.SkillVO;

import java.util.List;

public class CourseRequestDTO extends CourseVO {
    private List<SkillVO> skillVOList;

    public List<SkillVO> getSkillVOList() {
        return skillVOList;
    }

    public void setSkillVOList(List<SkillVO> skillVOList) {
        this.skillVOList = skillVOList;
    }
}
