package com.ktdsuniversity.edu.domain.user.vo;

public enum UserRole {

    SUPER_ADMIN("020100"), ADMIN("020200"), USER("020300");

    private final String roleCode;

    UserRole(String roleCode) {
        this.roleCode = roleCode;
    }

    public String getRoleCode() {
        return this.roleCode;
    }

    public static UserRole formString(String role) {
        if (role == null) {
            return USER;
        }
        try {
            return valueOf(role.toUpperCase());
        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException("유효하지 않은 권한입니다." + role);
        }
    }

}
