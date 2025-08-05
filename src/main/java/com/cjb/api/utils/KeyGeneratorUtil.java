package com.cjb.api.utils;

import java.util.Base64;
import java.util.UUID;

/**
 * 生成accessKey和secretKey
 */
public class KeyGeneratorUtil {
    public static String generateAccessKey() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static String generateSecretKey() {
        return Base64.getEncoder().encodeToString(UUID.randomUUID().toString().getBytes());
    }
}
