package com.nimbusds.jose.crypto.impl;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.util.ByteUtils;
import com.nimbusds.jose.util.IntegerUtils;
import com.nimbusds.jose.util.StandardCharset;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes2.dex */
public class PBKDF2 {
    public static final byte[] ZERO_BYTE = {0};

    private PBKDF2() {
    }

    public static SecretKey deriveKey(byte[] bArr, byte[] bArr2, int i10, PRFParams pRFParams) {
        Mac initMac = HMAC.getInitMac(new SecretKeySpec(bArr, pRFParams.getMACAlgorithm()), pRFParams.getMacProvider());
        int macLength = initMac.getMacLength();
        if (pRFParams.getDerivedKeyByteLength() <= 4294967295L) {
            int ceil = (int) Math.ceil(pRFParams.getDerivedKeyByteLength() / macLength);
            int i11 = ceil - 1;
            int derivedKeyByteLength = pRFParams.getDerivedKeyByteLength() - (macLength * i11);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i12 = 0;
            while (i12 < ceil) {
                int i13 = i12 + 1;
                byte[] extractBlock = extractBlock(bArr2, i10, i13, initMac);
                if (i12 == i11) {
                    extractBlock = ByteUtils.subArray(extractBlock, 0, derivedKeyByteLength);
                }
                byteArrayOutputStream.write(extractBlock, 0, extractBlock.length);
                i12 = i13;
            }
            return new SecretKeySpec(byteArrayOutputStream.toByteArray(), AES256KeyLoader.AES_ALGORITHM);
        }
        throw new JOSEException("derived key too long " + pRFParams.getDerivedKeyByteLength());
    }

    private static byte[] extractBlock(byte[] bArr, int i10, int i11, Mac mac) {
        byte[] bArr2 = null;
        byte[] bArr3 = null;
        for (int i12 = 1; i12 <= i10; i12++) {
            if (i12 == 1) {
                bArr2 = mac.doFinal(ByteUtils.concat(bArr, IntegerUtils.toBytes(i11)));
                bArr3 = bArr2;
            } else {
                bArr3 = mac.doFinal(bArr3);
                for (int i13 = 0; i13 < bArr3.length; i13++) {
                    bArr2[i13] = (byte) (bArr3[i13] ^ bArr2[i13]);
                }
            }
        }
        return bArr2;
    }

    public static byte[] formatSalt(JWEAlgorithm jWEAlgorithm, byte[] bArr) {
        byte[] bytes = jWEAlgorithm.toString().getBytes(StandardCharset.UTF_8);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(bytes);
            byteArrayOutputStream.write(ZERO_BYTE);
            byteArrayOutputStream.write(bArr);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new JOSEException(e10.getMessage(), e10);
        }
    }
}
