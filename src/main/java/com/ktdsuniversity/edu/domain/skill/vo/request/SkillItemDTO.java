package com.ktdsuniversity.edu.domain.skill.vo.request;

public class SkillItemDTO {
    private String skillId;
    private String skillName;
    private String envSkillCategory;
    private String envSkillLevel;
    private int userSkillUseYear;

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

    public String getEnvSkillCategory() {
        return envSkillCategory;
    }

    public void setEnvSkillCategory(String envSkillCategory) {
        this.envSkillCategory = envSkillCategory;
    }

    public String getEnvSkillLevel() {
        return envSkillLevel;
    }

    public void setEnvSkillLevel(String envSkillLevel) {
        this.envSkillLevel = envSkillLevel;
    }

    public int getUserSkillUseYear() {
        return userSkillUseYear;
    }

    public void setUserSkillUseYear(int userSkillUseYear) {
        this.userSkillUseYear = userSkillUseYear;
    }
}
