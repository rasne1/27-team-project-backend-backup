package com.ktdsuniversity.edu.utils;

public abstract class RandomCodeUtil {
    private RandomCodeUtil() {
    }

    private static final String CHARACTER = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int CODE_LENGTH = 6;

    public static String generateRandomCode() {
        return generateRandomCode(CODE_LENGTH);
    }

    public static String generateRandomCode(int length) {
        StringBuilder code = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            code.append(CHARACTER.charAt((int) (Math.random() * CHARACTER.length())));
        }
        return code.toString();
    }
}
