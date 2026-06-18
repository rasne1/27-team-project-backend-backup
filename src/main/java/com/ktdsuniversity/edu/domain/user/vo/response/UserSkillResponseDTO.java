package com.ktdsuniversity.edu.domain.user.vo.response;

public class UserSkillResponseDTO {
    private String userSkillId;
    private String usrName;
    private String skillId;
    private String skillName;
    private String envSkillLevel;
    private int userSkillUseYear;
    private String envSkillCategory;

    public String getUserSkillId() {
        return userSkillId;
    }

    public void setUserSkillId(String userSkillId) {
        this.userSkillId = userSkillId;
    }

    public String getUsrName() {
        return usrName;
    }

    public void setUsrName(String usrName) {
        this.usrName = usrName;
    }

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

    public String getEnvSkillCategory() {
        return envSkillCategory;
    }

    public void setEnvSkillCategory(String envSkillCategory) {
        this.envSkillCategory = envSkillCategory;
    }
}
