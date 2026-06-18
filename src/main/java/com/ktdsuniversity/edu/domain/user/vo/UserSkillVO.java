package com.ktdsuniversity.edu.domain.user.vo;

public class UserSkillVO {
    private String userSkillId;
    private String usrId;
    private String skillId;
    private String envSkillLevel;
    private int userSkillUseYear;
    private String modifyDate;

    public String getUserSkillId() {
        return userSkillId;
    }

    public void setUserSkillId(String userSkillId) {
        this.userSkillId = userSkillId;
    }

    public String getUsrId() {
        return usrId;
    }

    public void setUsrId(String usrId) {
        this.usrId = usrId;
    }

    public String getSkillId() {
        return skillId;
    }

    public void setSkillId(String skillId) {
        this.skillId = skillId;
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

    public String getModifyDate() {
        return modifyDate;
    }

    public void setModifyDate(String modifyDate) {
        this.modifyDate = modifyDate;
    }

}
