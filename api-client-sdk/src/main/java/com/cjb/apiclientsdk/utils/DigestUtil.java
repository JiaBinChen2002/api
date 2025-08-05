package com.cjb.apiclientsdk.utils;

import cn.hutool.crypto.digest.DigestAlgorithm;
import cn.hutool.crypto.digest.Digester;

public class DigestUtil {

    public static String generateSign(String secretKey, String body) {
        Digester md5 = new Digester(DigestAlgorithm.MD5);

        // 5393554e94bf0eb6436f240a4fd71282
        return md5.digestHex(secretKey);
    }

}
