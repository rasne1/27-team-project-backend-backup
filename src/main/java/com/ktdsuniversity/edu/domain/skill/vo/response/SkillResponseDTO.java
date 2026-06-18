package com.ktdsuniversity.edu.domain.skill.vo.response;

import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;

public class SkillResponseDTO {
    private String skillId;
    private String skillName;
    private EnvironmentVO envSkillCategory;

    public String getSkillId() {
        return skillId;
    }

    public void setSkillId(String skillId) {
        this.skillId = skillId;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public EnvironmentVO getEnvSkillCategory() {
        return envSkillCategory;
    }

    public void setEnvSkillCategory(EnvironmentVO envSkillCategory) {
        this.envSkillCategory = envSkillCategory;
    }
}
