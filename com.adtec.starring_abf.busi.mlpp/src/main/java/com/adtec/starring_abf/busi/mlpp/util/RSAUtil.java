package com.adtec.starring_abf.busi.mlpp.util;


import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import static sun.security.x509.X509CertImpl.getFingerprint;

public class RSAUtil {
    private static final String SIGN_ALGORITHM = "SHA256withRSA";

    /*//私钥(私钥对应三方公钥 跟下方公钥不是一对)   三方提供
    private static final String RSA_PRIVATE_KEY = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC+Rw///mM6dB+t\n" +
            "jrzrkWn+MDMwXEYpheHa449hlQkgz0+VOlaSO4MMiJdNGCQ0yO3BHo9P+p+X10DV\n" +
            "i+6DLuUowcoevLKpyXBXvQsZCX6USLdIkf/jY2pjGKu764JiAC+Pc65EA8zoMIeB\n" +
            "ZdngD1VmrCwLkjIR4Az67nKQL9xR2wkAWAR4U1Ueo+w3b266pWXnpIO3tQd+atVI\n" +
            "006N/8Zu7f4fYugUeFnuddIkZRyWr0cOmDjh7IGG/Rk5tMsOl/uDrR62oites8HH\n" +
            "1lFnM6UXUOMjon1InCVGZ0PybosYK3hwN7lbc4+dPXRpNdj3ze4y20wN+UUZ5Cr+\n" +
            "pMU2nfqTAgMBAAECggEAZ1AuX9DAD/z9Nj9KVJ2f72Q8ZwWzEtieyTrFnzZMvoPR\n" +
            "sjT6zGuDvEpt3G4/Omnerfzp04NBJDC8Azb3SkMsKfUOyaGrYIT/eqQqYm3FTL4u\n" +
            "xjh/t/dCzIuYs3AsWwm+ySUGeeeWWnv/F0M2CXJJ7HWPdLjsdsgwRA80JRXXiplz\n" +
            "jz3OVJjEvwWya04yJeyu3UQyRetNAp9vCJSsLO4qXrblb/+3q8Ss6qUpew/V7Ter\n" +
            "Ir5PGrQALPoqaaE3rn/TEllIZ1mOOMoNA8PIGI46XaYileyTOZpGcGIA0wrKRjvy\n" +
            "EnWBOfq2BWuAui84LK/Kh1JRKmsklqHPqUZ461rQAQKBgQDhhKLv20d6AbZ6cs3v\n" +
            "Eqc9lAAQTf8ltQ07wsGPC48I0a+T4y7q5C9P1I0W4BJbjTD8h7eIUMij7G3gJCIH\n" +
            "SGbV/jeOyk+AIXOrCHtfhyTuquct6ZldT5V99S4ulW3yi3IXt4DSnYsfGduLZqf7\n" +
            "YPdg6jdaQtC/6/LNtzM8Fd+wywKBgQDX/wkgc8lfFfInSTsSKLEdqkvvqB3NqFrw\n" +
            "t8Tv1+QkMqUPtfM+Qc7Y9Hvswv1ztK0Ud2KiHRbHuejWwTsLByyH7Ebdu0XaEkFt\n" +
            "q2+UNCfmdAGmD5Ed2zskel7x/SYj8CHzfuAy1PVyWp+QVgH+FD+X8AeumBOxXj37\n" +
            "IJumPLAMWQKBgQDDuopwArEWg0YNIHb7eAUOvNURUaCQ6YKCy5WSwUVzMgphIFwo\n" +
            "IcOuVZverrtAGlrZ0jDIbtS08Q6r6rBeAci/EdTGaXB2lJH/b20ki/bR7iKXBpfF\n" +
            "FL16hMGATNEQIVb0np+ALJwCcj7Jzl8dHhuWUbGY9USYTgB96vLcw19R4QKBgDpy\n" +
            "kr+rVURbpeknkcp6JGNIn7+8GER8WA9nSu0z2FJLOgskSyv/lr9yeM46fWb/7w3o\n" +
            "uFHx2SY2kmD6bMWxLUWilBKQCHjYE8hfaZQLAPkFTyTmdXhEyJ44VtTYkaeL5UQE\n" +
            "gxp+MeS9zQu7mlJsnEC6/PkrwbhvLgp0amnzZhgRAoGAbiSur1ZQAOI7+PC543Ke\n" +
            "MjisCBvMwl3bLsi/Xx69DA+aTndt1RWIUYeQ66EjPFUgUdKSFeR3YDqKg4KJPB+/\n" +
            "ei1pKuEQn9mQEmt097igtSE3iJmQ4yY9KkPkhC/kFg4GUentZzGv5nMABSX8bLYm\n" +
            "SO3y3+QLYKKY0oZAKqGxDb0=";
*/
    //私钥(私钥对应三方公钥 跟下方公钥不是一对)   三方提供 一卡通测试环境秘钥
    private static final String RSA_PRIVATE_KEY = "MIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQDdxl+OU1/u1PEW\n" +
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



  /*  //公钥(公钥对应三方私钥） 三方提供
    private static final String RSA_PUBLIC_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAvkcP//5jOnQfrY6865Fp\n" +
            "/jAzMFxGKYXh2uOPYZUJIM9PlTpWkjuDDIiXTRgkNMjtwR6PT/qfl9dA1Yvugy7l\n" +
            "KMHKHryyqclwV70LGQl+lEi3SJH/42NqYxiru+uCYgAvj3OuRAPM6DCHgWXZ4A9V\n" +
            "ZqwsC5IyEeAM+u5ykC/cUdsJAFgEeFNVHqPsN29uuqVl56SDt7UHfmrVSNNOjf/G\n" +
            "bu3+H2LoFHhZ7nXSJGUclq9HDpg44eyBhv0ZObTLDpf7g60etqIrXrPBx9ZRZzOl\n" +
            "F1DjI6J9SJwlRmdD8m6LGCt4cDe5W3OPnT10aTXY983uMttMDflFGeQq/qTFNp36\n" +
            "kwIDAQAB";*/
    //公钥(公钥对应三方私钥） 三方提供 -一卡通测试环境秘钥
    private static final String RSA_PUBLIC_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA+R9xVucO2Mw2BVBUYBGd\n" +
            "S7S6spBdXVPTwcPbQHprAYQ5d9Mf4p/R1tMY9NwLmv1aBCgsb7iB2t0tBWiHcr82\n" +
            "m7KL1pn2Cw+E/7gsNx0c35ANKYK9OzKim26AHZZJANnnN33qUBnmVWJzyN7xzgtb\n" +
            "VGXW/bkbc8YEU6sbJrz2ab1qAxGoU7XeCGMgYhgmk/P6+ALMgoM4BmCXc3h+7B64\n" +
            "3ZFfkbF7NO+i69kIVkZ2YBmn04zz1MNc3TDHUuecsiPNvKC81lP34+DdmArmgwyH\n" +
            "aUUy0qJQYxK0c4OstoB9eM1RAkyHH4l3gFSSrGV0Lwls0mWmri2npnqw/aUPVHKr\n" +
            "jQIDAQAB";



    //使用私钥签名
    public static String sign(String data) throws Exception {
        return sign(data, RSA_PRIVATE_KEY);
    }
    // 使用私钥签名
    public static String sign(String data, String privateKeyStr) throws Exception {
        // 移除PEM格式的头部和尾部（如果存在）
        privateKeyStr = privateKeyStr
                .replaceAll("-----BEGIN [^-]+-----", "")
                .replaceAll("-----END [^-]+-----", "")
                .replaceAll("\\s", "");

        // 解码Base64格式的私钥
        byte[] keyBytes = Base64.getDecoder().decode(privateKeyStr);

        // 创建PKCS#8密钥规范
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);

        // 获取RSA密钥工厂
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");

        // 生成私钥
        PrivateKey privateKey = keyFactory.generatePrivate(keySpec);

        // 创建签名实例 (SHA256withRSA)
        Signature signature = Signature.getInstance(SIGN_ALGORITHM);

        // 初始化签名
        signature.initSign(privateKey);

        // 更新数据
        signature.update(data.getBytes(StandardCharsets.UTF_8));

        // 计算签名
        byte[] signBytes = signature.sign();

        // 返回Base64编码的签名结果
        return Base64.getEncoder().encodeToString(signBytes);
    }

    // 公钥验签
    public static boolean verify(String data, String signatureStr) throws Exception {
        return verify(data, signatureStr, RSA_PUBLIC_KEY);
    }
    // 公钥验签
    public static boolean verify(String data, String signatureStr, String publicKeyStr) throws Exception {
        publicKeyStr = publicKeyStr
                .replaceAll("-----BEGIN [^-]+-----", "")
                .replaceAll("-----END [^-]+-----", "")
                .replaceAll("\\s", "");
        byte[] keyBytes = Base64.getDecoder().decode(publicKeyStr);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PublicKey publicKey = keyFactory.generatePublic(keySpec);

        Signature signature = Signature.getInstance(SIGN_ALGORITHM);
        signature.initVerify(publicKey);
        signature.update(data.getBytes(StandardCharsets.UTF_8));
        return signature.verify(Base64.getDecoder().decode(signatureStr));

    }

}
