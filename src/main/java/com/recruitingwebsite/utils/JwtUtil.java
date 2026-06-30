package com.recruitingwebsite.utils;

import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTUtil;

import java.util.HashMap;
import java.util.Map;


public class JwtUtil {
    private static final String SECRET_KEY = "recruiting_website_2024_secret_key";

    public static String createToken(Long userId) {
        Map<String, Object> map = new HashMap<>();
        map.put("userId", String.valueOf(userId));
        byte[] key = SECRET_KEY.getBytes();
        return JWTUtil.createToken(map, key);
    }

    public static Long parseToken(String token) {
        try {
            boolean verify = JWTUtil.verify(token, SECRET_KEY.getBytes());
            if (!verify) {
                return null;
            }
            JWT jwt = JWTUtil.parseToken(token);
            return Long.valueOf(jwt.getPayload("userId").toString());
        } catch (Exception e) {
            return null;
        }
    }
}
