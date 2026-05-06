package com.adtec.starring_abf.busi.mlpp.util;

import com.alibaba.fastjson.JSONObject;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class AESUtil {
//    AES对称密钥
    private static final String AESKEY = "sFu9GDLboo6mVPz8bdalAA";//测试环境
//    private static final String AESKEY = "O5fsmnpfBJDR1K8uCBr8Xw==";//生产环境

    private static final String HEX_IV = "00000000000000000000000000000000";


    /**
     * AES加密
     * @param data
     * @return
     * @throws Exception
     */
    public static String encrypt(String data) throws Exception {
        return encrypt(data,AESKEY,HEX_IV);
    }

    /**
     * AES加密
     * @param plainText
     * @param base64Key
     * @param hexIv
     * @return
     * @throws Exception
     */
    public static String encrypt(String plainText, String base64Key, String hexIv) throws Exception {
        // 解码Base64密钥
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);

        // 验证密钥长度
        if (keyBytes.length != 16 && keyBytes.length != 24 && keyBytes.length != 32) {
            throw new IllegalArgumentException("无效的AES密钥长度: " + keyBytes.length + " 字节");
        }

        // 转换HEX IV为字节数组
        byte[] ivBytes = parseHex(hexIv);
        System.out.println(ivBytes.length);
        if (ivBytes.length != 16) {
            throw new IllegalArgumentException("IV必须是16字节");
        }

        // 创建AES密钥和IV
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

        // 初始化加密器
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);

        // 执行加密
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    /**
     * AES解密
     * @param encryptedText
     * @return
     * @throws Exception
     */
    public static String decrypt(String encryptedText)throws Exception {
        return decrypt(encryptedText, AESKEY, HEX_IV);
    }
    /**
     * AES解密
     * @param encryptedText
     * @param base64Key
     * @param hexIv
     * @return
     * @throws Exception
     */
    public static String decrypt(String encryptedText, String base64Key, String hexIv) throws Exception {
        // 1. 解码Base64密钥
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);

        // 2. 转换HEX IV为字节数组
        // 转换HEX IV为字节数组
        byte[] ivBytes = parseHex(hexIv);
        System.out.println(ivBytes.length);
        if (ivBytes.length != 16) {
            throw new IllegalArgumentException("IV必须是16字节");
        }

        // 3. 创建AES密钥和IV
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

        // 4. 初始化解密器
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);

        // 5. 执行解密
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));

        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }

    // 手动解析HEX字符串 (Java 8兼容)
    private static byte[] parseHex(String hex) {
        if (hex == null || hex.length() % 2 != 0) {
            throw new IllegalArgumentException("无效的HEX字符串");
        }

        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                    + Character.digit(hex.charAt(i + 1), 16));
        }
        return data;
    }



}
