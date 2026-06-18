package com.ktdsuniversity.edu.common.email.vo;

public class AuthCodeVO {
    private String authEmail;
    private String authCode;
    private String authVerifiedYn;
    private String authCreateDate;
    private String authExpiredDate;

    public String getAuthEmail() {
        return authEmail;
    }

    public void setAuthEmail(String authEmail) {
        this.authEmail = authEmail;
    }

    public String getAuthCode() {
        return authCode;
    }

    public void setAuthCode(String authCode) {
        this.authCode = authCode;
    }

    public String getAuthVerifiedYn() {
        return authVerifiedYn;
    }

    public void setAuthVerifiedYn(String authVerifiedYn) {
        this.authVerifiedYn = authVerifiedYn;
    }

    public String getAuthCreateDate() {
        return authCreateDate;
    }

    public void setAuthCreateDate(String authCreateDate) {
        this.authCreateDate = authCreateDate;
    }

    public String getAuthExpiredDate() {
        return authExpiredDate;
    }

    public void setAuthExpiredDate(String authExpiredDate) {
        this.authExpiredDate = authExpiredDate;
    }
}
