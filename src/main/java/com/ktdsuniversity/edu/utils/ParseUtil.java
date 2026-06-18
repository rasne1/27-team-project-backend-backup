package com.ktdsuniversity.edu.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public abstract class ParseUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private ParseUtil() {
    }

    public static <T> T parseJson(String json, TypeReference<T> type) {
        if (json == null || json.isBlank()) return null;
        try {
            return objectMapper.readValue(json, type);
        } catch (Exception e) {
            return null;
        }
    }

    public static int toInt(Object val) {
        if (val == null) return 0;
        if (val instanceof Number n) return n.intValue();
        return 0;
    }

    public static double toDouble(Object val) {
        if (val == null) return 0.0;
        if (val instanceof Number n) return n.doubleValue();
        return 0.0;
    }

    public static String toStr(Object val) {
        if (val == null) return null;
        return String.valueOf(val);
    }

}
