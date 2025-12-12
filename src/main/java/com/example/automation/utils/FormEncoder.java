package com.example.automation.utils;

import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public class FormEncoder {

    public static Map<String,String> toFormParams(Object obj) {
        Map<String,String> params = new LinkedHashMap<>();
        if (obj == null) return params;
        flatten(obj, "", params);
        return params;
    }

    private static void flatten(Object obj, String prefix, Map<String,String> out) {
        if (obj == null) return;
        Class<?> cls = obj.getClass();
        for (Field f : cls.getDeclaredFields()) {
            f.setAccessible(true);
            try {
                Object value = f.get(obj);
                if (value == null) continue;
                String key = prefix.isEmpty() ? f.getName() : prefix + "." + f.getName();
                if (isPrimitiveOrString(value)) {
                    out.put(key, value.toString());
                } else {
                    flatten(value, key, out);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static boolean isPrimitiveOrString(Object v) {
        Class<?> c = v.getClass();
        return c.isPrimitive() || v instanceof String || Number.class.isAssignableFrom(c)
                || v instanceof Boolean || v instanceof Character;
    }

    public static String toFormUrlEncodedString(Map<String,String> params) {
        StringBuilder sb = new StringBuilder();
        params.forEach((k,v) -> {
            if (sb.length() > 0) sb.append('&');
            sb.append(URLEncoder.encode(k, StandardCharsets.UTF_8));
            sb.append('=');
            sb.append(URLEncoder.encode(v, StandardCharsets.UTF_8));
        });
        return sb.toString();
    }
}
