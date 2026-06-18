package com.ktdsuniversity.edu.domain.course.vo.response;

import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.skill.vo.response.SkillResponseDTO;

import java.util.List;

public class CourseResponseDTO {
    private int rnum;
    private String courseId;
    private String courseTitle;
    private String courseDescription;
    private EnvironmentVO envCourseLevel;
    private int courseTime;
    private String courseStartDate;
    private String courseEndDate;
    private AdminVO createId;
    private String createDate;
    private AdminVO modifyId;
    private String modifyDate;
    private List<SkillResponseDTO> skillList;

    public int getRnum() {
        return rnum;
    }

    public void setRnum(int rnum) {
        this.rnum = rnum;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public String getCourseDescription() {
        return courseDescription;
    }

    public void setCourseDescription(String courseDescription) {
        this.courseDescription = courseDescription;
    }

    public EnvironmentVO getEnvCourseLevel() {
        return envCourseLevel;
    }

    public void setEnvCourseLevel(EnvironmentVO envCourseLevel) {
        this.envCourseLevel = envCourseLevel;
    }

    public int getCourseTime() {
        return courseTime;
    }

    public void setCourseTime(int courseTime) {
        this.courseTime = courseTime;
    }

    public String getCourseStartDate() {
        return courseStartDate;
    }

    public void setCourseStartDate(String courseStartDate) {
        this.courseStartDate = courseStartDate;
    }

    public String getCourseEndDate() {
        return courseEndDate;
    }

    public void setCourseEndDate(String courseEndDate) {
        this.courseEndDate = courseEndDate;
    }

    public AdminVO getCreateId() {
        return createId;
    }

    public void setCreateId(AdminVO createId) {
        this.createId = createId;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public AdminVO getModifyId() {
        return modifyId;
    }

    public void setModifyId(AdminVO modifyId) {
        this.modifyId = modifyId;
    }

    public String getModifyDate() {
        return modifyDate;
    }

    public void setModifyDate(String modifyDate) {
        this.modifyDate = modifyDate;
    }

    public List<SkillResponseDTO> getSkillList() {
        return skillList;
    }

    public void setSkillList(List<SkillResponseDTO> skillList) {
        this.skillList = skillList;
    }
}
