package com.adtec.starring_abf.busi.mlpp.util;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class RSA2Demo {
    public static void main(String[] args) throws Exception {
        // 密钥数据（已去除PEM头尾）
        String privateKeyPem = "MIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQDdxl+OU1/u1PEW\n" +
                "BMnFt2GBZissJ5isOkqcXdigVHMzqvllsAonjJJcLQFGn0n37ahTrZLgKHZfSoJp\n" +
                "hkPjtHyKz4yKxKSLVP++IAW2yLjTTA3U/3Qxxtz2rS5MCBEtI+GavorkeJi8X1l5\n" +
                "hG2eyc8GNJ/TNGLlDXiOBL5S21MyGbjEqudt3MGfmJzvfCLGvkcAqQUFffYrFU9D\n" +
                "zrkc/D95QBq8KNw6P0+p9cWorX+R7Z1NgSnTeBmV6kXiFIJpTeYv9vqdzvWP7kec\n" +
                "S2HD1vOh65qXfcI7jPWcVLEZ7QYTAZcqNQmUs20agehLA7ixK7RscypGFT7lBwDB\n" +
                "Cnk06AfNAgMBAAECggEAHobYzmGBmgFrsgk0sOd+H26t0KUeqc5YSM/OKruVI+6L\n" +
                "58hkjW8XEmMLguoYJ21qNyJ0TjCjophB/T6DB8vnPMA26z8IGzm2/jewManNbyBP\n" +
                "4xrKprNl5PqPnd2aZ6lBu6gwvCQxefRx/30QDcRfn84MlejnF/pTttDGVedku0d3\n" +
                "gkSQdBpaqNoLabXawINNjrOmmD8DQduxrfP66ylRGza9ytZLQyXinOTeuaJoagGz\n" +
                "0MZ3Zpsw8hTKXPdRX6fc8MFnagq20066+lluIxYfiaAmmE9dVejzvPqMyTPpY/TO\n" +
                "0uZxgAu8lFW6jhWxVe7gwrFu6bbzd4km42nF+VMnoQKBgQDrJUIbrSyrxb7zmYnL\n" +
                "2dSTm4bOmHPPaw0cHxwI9NTsnKRPfy4qqlmoZ825rhM03aT8HXGcypZtq9b7ct3C\n" +
                "dkr/yU7HGpYXEE/lU073ts2hk3FB29II22roIhn2cTRUUB+wiZtGbEMf4WsXmBpa\n" +
                "dM47Inzdi070Al5J7+i0+LK9SQKBgQDxcYxOEzBVU8WBYtnkjP4wFr8/0nI6egY5\n" +
                "9tHvqc6bEbyn3M2RxBSZBNE/pC/tyDr01UyWZb8l4FIbiDlhHCctyHeOXfU4Hch9\n" +
                "NroqaYrDqWdMbqdHX1SMKOroaWsQJqeXAZ5DW17x3xfPxIcGjsT6Vj6P1wPIcfrb\n" +
                "aKciG4qKZQKBgEdPpkvEae6x6qXvo0VqCzi0it5uh3iYy4ICwTrKHSSgoIfnVvXj\n" +
                "cYtL56zu6K44pYc72q+lFJev7GOXQz9tJnOJ9lUVb/0Qmlo+uI0RKC1fDJLfekPr\n" +
                "XvGFHgCJ9ke3gNTF9owV2wl5EEQ4gY17LOvsGpgJXmlLqpKbqiPv5CzZAoGANFUV\n" +
                "QTL9jfEbZSEE83nv+oJjr7Swl6YtRVEPTfAzXP8qMgQ09nxWrpgRtsaisNpulPTK\n" +
                "peql1NLbWSZcsYTFpTHHYC9TYHdsJl+/WEQKFMDaKAHv9hNeowaXbAq1bwnB14Q9\n" +
                "RoI+gRSG97y0O6KkZVJeOxUyt7ak1fvIBieMDtUCgYA7vhMW0yR1ru5OhHSb8g15\n" +
                "OURyQ0GXQuOnCdF5nRw6iDdfKiV3u/8Ka7qsmmjcFkgxshoSkEKlRJ62YYLiny93\n" +
                "516AEaniDCwl8jHgyKPpTOhZEQ1+W6OdR28RJ+5c58OnyuFN9Owofw6PzmU0jPb4\n" +
                "MTJrn+SaJjDtttTJcdrVkg==";

        String publicKeyPem = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA+R9xVucO2Mw2BVBUYBGd\n" +
                "S7S6spBdXVPTwcPbQHprAYQ5d9Mf4p/R1tMY9NwLmv1aBCgsb7iB2t0tBWiHcr82\n" +
                "m7KL1pn2Cw+E/7gsNx0c35ANKYK9OzKim26AHZZJANnnN33qUBnmVWJzyN7xzgtb\n" +
                "VGXW/bkbc8YEU6sbJrz2ab1qAxGoU7XeCGMgYhgmk/P6+ALMgoM4BmCXc3h+7B64\n" +
                "3ZFfkbF7NO+i69kIVkZ2YBmn04zz1MNc3TDHUuecsiPNvKC81lP34+DdmArmgwyH\n" +
                "aUUy0qJQYxK0c4OstoB9eM1RAkyHH4l3gFSSrGV0Lwls0mWmri2npnqw/aUPVHKr\n" +
                "jQIDAQAB";

        // 加载密钥
        PrivateKey privateKey = loadPrivateKey(privateKeyPem);
        PublicKey publicKey = loadPublicKey(publicKeyPem);

        // 待签名的明文
        String data = "{\"schoolNo\":\"03159001\",\"studentNo\":\"130602200006061232\"}";

        // 执行加签
        String signature = sign(data, privateKey);
        System.out.println("加签结果：" + signature);

        // 执行验签
        boolean isValid = verify(data, signature, publicKey);
        System.out.println("验签结果：" + isValid);

    }

    // 修正后的密钥加载方法
    private static PrivateKey loadPrivateKey(String pem) throws Exception {
        // 彻底去除所有头尾标记和空白字符
        String keyContent = pem.replaceAll("-----BEGIN [^-]+-----", "")
                .replaceAll("-----END [^-]+-----", "")
                .replaceAll("[\\r\\n\\s]", "");
        byte[] keyBytes = Base64.getDecoder().decode(keyContent);

        // 验证密钥长度（RSA2要求≥2048位）
        if (keyBytes.length * 8 < 2048) {
            throw new InvalidKeyException("RSA密钥长度不足2048位");
        }

        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory factory = KeyFactory.getInstance("RSA");
        return factory.generatePrivate(spec);
    }

    // 同理修正公钥加载方法
    private static PublicKey loadPublicKey(String pem) throws Exception {
        String keyContent = pem.replaceAll("-----BEGIN [^-]+-----", "")
                .replaceAll("-----END [^-]+-----", "")
                .replaceAll("[\\r\\n\\s]", "");
        byte[] keyBytes = Base64.getDecoder().decode(keyContent);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
        KeyFactory factory = KeyFactory.getInstance("RSA");
        return factory.generatePublic(spec);
    }

    // 加签方法
    private static String sign(String data, PrivateKey privateKey) throws Exception {
        Signature sig = Signature.getInstance("SHA256withRSA");
        sig.initSign(privateKey);
        sig.update(data.getBytes(StandardCharsets.UTF_8));
        byte[] signature = sig.sign();
        return Base64.getEncoder().encodeToString(signature);
    }

    // 验签方法
    private static boolean verify(String data, String signature, PublicKey publicKey) throws Exception {
        Signature sig = Signature.getInstance("SHA256withRSA");
        sig.initVerify(publicKey);
        sig.update(data.getBytes(StandardCharsets.UTF_8));
        byte[] sigBytes = Base64.getDecoder().decode(signature);
        return sig.verify(sigBytes);
    }
}
