package com.ktdsuniversity.edu.utils;

import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public abstract class AuthUtil {
    private AuthUtil() {
    }

    public static boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null;
    }

    public static UserVO getPrincipal() {
        if (isAuthenticated()) {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            Object principal = authentication.getPrincipal();
            if (principal instanceof UserVO user) {
                return user;
            } else if (principal instanceof SecurityUser securityUser) {
                return securityUser.getUserVO();
            }
        }
        return null;
    }

    public static String getPkId() {
        if (isAuthenticated()) {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            Object principal = authentication.getPrincipal();
            if (principal instanceof SecurityUser securityUser) {
                return securityUser.getPkId();
            }
        }
        return null;
    }

}
