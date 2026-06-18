package com.ktdsuniversity.edu.domain.skill.vo.request;

import java.util.List;

public class SkillListDTO {
    private List<SkillItemDTO> userSkillList;

    public List<SkillItemDTO> getUserSkillList() {
        return userSkillList;
    }

    public void setUserSkillList(List<SkillItemDTO> userSkillList) {
        this.userSkillList = userSkillList;
    }
}
