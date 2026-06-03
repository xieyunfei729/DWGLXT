package com.xyf.dwglxt.utils;

import java.security.SecureRandom;
import java.util.Base64;

/**
 * @author FIMMLP@(￣︶￣ʃ❤ƪ)
 * Create by 2024/9/4 20:40
 * @version 1.0
 */

public class GenerateSecretKeyUtils {
    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();
        byte[] keyBytes = new byte[32]; // 256-bit key
        random.nextBytes(keyBytes);
        String secretKey = Base64.getEncoder().encodeToString(keyBytes);
        System.out.println(secretKey);
    }
}
