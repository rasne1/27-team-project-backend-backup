package com.ktdsuniversity.edu.domain.admin.vo.response;

import com.ktdsuniversity.edu.utils.excel.annotation.ExcelColumn;

public class AdminSearchResultVO {

    private String admPkId;
    private int rnum;
    @ExcelColumn(headerName = "아이디", order = 1)
    private String admId;
    @ExcelColumn(headerName = "이메일", order = 2)
    private String admEmail;
    @ExcelColumn(headerName = "이름", order = 3)
    private String admName;
    @ExcelColumn(headerName = "회사명", order = 4)
    private String admCompanyName;
    @ExcelColumn(headerName = "가입일", order = 5)
    private String admRegistDate;
    @ExcelColumn(headerName = "등록자", order = 6)
    private String admCreateName;
    @ExcelColumn(headerName = "수정일", order = 7)
    private String admModifyDate;
    @ExcelColumn(headerName = "수정자 아이디", order = 8)
    private String admModifyId;

    public String getAdmPkId() {
        return admPkId;
    }

    public void setAdmPkId(String admPkId) {
        this.admPkId = admPkId;
    }

    public int getRnum() {
        return rnum;
    }

    public void setRnum(int rnum) {
        this.rnum = rnum;
    }

    public String getAdmId() {
        return admId;
    }

    public void setAdmId(String admId) {
        this.admId = admId;
    }

    public String getAdmEmail() {
        return admEmail;
    }

    public void setAdmEmail(String admEmail) {
        this.admEmail = admEmail;
    }

    public String getAdmName() {
        return admName;
    }

    public void setAdmName(String admName) {
        this.admName = admName;
    }

    public String getAdmCompanyName() {
        return admCompanyName;
    }

    public void setAdmCompanyName(String admCompanyName) {
        this.admCompanyName = admCompanyName;
    }

    public String getAdmRegistDate() {
        return admRegistDate;
    }

    public void setAdmRegistDate(String admRegistDate) {
        this.admRegistDate = admRegistDate;
    }

    public String getAdmCreateName() {
        return admCreateName;
    }

    public void setAdmCreateName(String admCreateName) {
        this.admCreateName = admCreateName;
    }

    public String getAdmModifyDate() {
        return admModifyDate;
    }

    public void setAdmModifyDate(String admModifyDate) {
        this.admModifyDate = admModifyDate;
    }

    public String getAdmModifyId() {
        return admModifyId;
    }

    public void setAdmModifyId(String admModifyId) {
        this.admModifyId = admModifyId;
    }
}
