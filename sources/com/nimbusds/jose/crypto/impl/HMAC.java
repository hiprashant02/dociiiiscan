package com.nimbusds.jose.crypto.impl;

import com.nimbusds.jose.JOSEException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes2.dex */
public class HMAC {
    public static byte[] compute(String str, byte[] bArr, byte[] bArr2, Provider provider) {
        return compute(new SecretKeySpec(bArr, str), bArr2, provider);
    }

    public static Mac getInitMac(SecretKey secretKey, Provider provider) {
        Mac mac;
        try {
            if (provider != null) {
                mac = Mac.getInstance(secretKey.getAlgorithm(), provider);
            } else {
                mac = Mac.getInstance(secretKey.getAlgorithm());
            }
            mac.init(secretKey);
            return mac;
        } catch (InvalidKeyException e10) {
            throw new JOSEException("Invalid HMAC key: " + e10.getMessage(), e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new JOSEException("Unsupported HMAC algorithm: " + e11.getMessage(), e11);
        }
    }

    public static byte[] compute(SecretKey secretKey, byte[] bArr, Provider provider) {
        Mac initMac = getInitMac(secretKey, provider);
        initMac.update(bArr);
        return initMac.doFinal();
    }
}
