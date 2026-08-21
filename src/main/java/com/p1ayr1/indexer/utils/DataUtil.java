package com.p1ayr1.indexer.utils;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
public class DataUtil {
    public static final ObjectMapper objectMapper = new ObjectMapper();
    public static boolean isNullOrEmpty(Object ob) {
        return ob == null;
    }
    public static String safeToString(Object obj, String defaultValue) {
        if (obj == null) {
            return defaultValue;
        }
        return obj.toString();
    }
    public static String safeToString(Object obj) {
        return safeToString(obj, "");
    }

    public static String parseObjectToString(Object obj) {
        if (obj == null) {
            return "";
        }
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception ex) {
            return "";
        }
    }

    public static JsonNode parseStringToJson(String str) {
        if (str == null || str.isEmpty() || str.isBlank()) {
            return null;
        }
        try {
            return objectMapper.readTree(str);
        } catch (Exception e) {
            return null;
        }
    }
}
