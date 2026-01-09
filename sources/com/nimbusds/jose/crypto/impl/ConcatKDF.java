package com.nimbusds.jose.crypto.impl;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jca.JCAAware;
import com.nimbusds.jose.jca.JCAContext;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.ByteUtils;
import com.nimbusds.jose.util.IntegerUtils;
import com.nimbusds.jose.util.StandardCharset;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes2.dex */
public class ConcatKDF implements JCAAware<JCAContext> {
    private final JCAContext jcaContext = new JCAContext();
    private final String jcaHashAlg;

    public ConcatKDF(String str) {
        if (str != null) {
            this.jcaHashAlg = str;
            return;
        }
        throw new IllegalArgumentException("The JCA hash algorithm must not be null");
    }

    public static byte[] composeOtherInfo(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        return ByteUtils.concat(bArr, bArr2, bArr3, bArr4, bArr5);
    }

    public static int computeDigestCycles(int i10, int i11) {
        return ((i11 + i10) - 1) / i10;
    }

    public static byte[] encodeDataWithLength(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        return ByteUtils.concat(IntegerUtils.toBytes(bArr.length), bArr);
    }

    public static byte[] encodeIntData(int i10) {
        return IntegerUtils.toBytes(i10);
    }

    public static byte[] encodeNoData() {
        return new byte[0];
    }

    public static byte[] encodeStringData(String str) {
        byte[] bArr;
        if (str != null) {
            bArr = str.getBytes(StandardCharset.UTF_8);
        } else {
            bArr = null;
        }
        return encodeDataWithLength(bArr);
    }

    private MessageDigest getMessageDigest() {
        Provider provider = getJCAContext().getProvider();
        try {
            if (provider == null) {
                return MessageDigest.getInstance(this.jcaHashAlg);
            }
            return MessageDigest.getInstance(this.jcaHashAlg, provider);
        } catch (NoSuchAlgorithmException e10) {
            throw new JOSEException("Couldn't get message digest for KDF: " + e10.getMessage(), e10);
        }
    }

    public SecretKey deriveKey(SecretKey secretKey, int i10, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        MessageDigest messageDigest = getMessageDigest();
        for (int i11 = 1; i11 <= computeDigestCycles(ByteUtils.safeBitLength(messageDigest.getDigestLength()), i10); i11++) {
            messageDigest.update(IntegerUtils.toBytes(i11));
            messageDigest.update(secretKey.getEncoded());
            if (bArr != null) {
                messageDigest.update(bArr);
            }
            try {
                byteArrayOutputStream.write(messageDigest.digest());
            } catch (IOException e10) {
                throw new JOSEException("Couldn't write derived key: " + e10.getMessage(), e10);
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int byteLength = ByteUtils.byteLength(i10);
        if (byteArray.length == byteLength) {
            return new SecretKeySpec(byteArray, AES256KeyLoader.AES_ALGORITHM);
        }
        return new SecretKeySpec(ByteUtils.subArray(byteArray, 0, byteLength), AES256KeyLoader.AES_ALGORITHM);
    }

    public String getHashAlgorithm() {
        return this.jcaHashAlg;
    }

    @Override // com.nimbusds.jose.jca.JCAAware
    public JCAContext getJCAContext() {
        return this.jcaContext;
    }

    public static byte[] encodeDataWithLength(Base64URL base64URL) {
        return encodeDataWithLength(base64URL != null ? base64URL.decode() : null);
    }

    public SecretKey deriveKey(SecretKey secretKey, int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        return deriveKey(secretKey, i10, composeOtherInfo(bArr, bArr2, bArr3, bArr4, bArr5));
    }
}
