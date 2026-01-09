package com.nimbusds.jose.crypto.impl;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.crypto.utils.ConstantTimeUtils;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.ByteUtils;
import com.nimbusds.jose.util.StandardCharset;
import java.nio.ByteBuffer;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes2.dex */
public class AESCBC {
    public static final int IV_BIT_LENGTH = 128;

    private AESCBC() {
    }

    private static Cipher createAESCBCCipher(SecretKey secretKey, boolean z10, byte[] bArr, Provider provider) {
        try {
            Cipher cipherHelper = CipherHelper.getInstance("AES/CBC/PKCS5Padding", provider);
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getEncoded(), AES256KeyLoader.AES_ALGORITHM);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            if (z10) {
                cipherHelper.init(1, secretKeySpec, ivParameterSpec);
            } else {
                cipherHelper.init(2, secretKeySpec, ivParameterSpec);
            }
            return cipherHelper;
        } catch (Exception e10) {
            throw new JOSEException(e10.getMessage(), e10);
        }
    }

    public static byte[] decrypt(SecretKey secretKey, byte[] bArr, byte[] bArr2, Provider provider) {
        try {
            return createAESCBCCipher(secretKey, false, bArr, provider).doFinal(bArr2);
        } catch (Exception e10) {
            throw new JOSEException(e10.getMessage(), e10);
        }
    }

    public static byte[] decryptAuthenticated(SecretKey secretKey, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, Provider provider, Provider provider2) {
        CompositeKey compositeKey = new CompositeKey(secretKey);
        byte[] computeLength = AAD.computeLength(bArr3);
        if (ConstantTimeUtils.areEqual(Arrays.copyOf(HMAC.compute(compositeKey.getMACKey(), ByteBuffer.allocate(bArr3.length + bArr.length + bArr2.length + computeLength.length).put(bArr3).put(bArr).put(bArr2).put(computeLength).array(), provider2), compositeKey.getTruncatedMACByteLength()), bArr4)) {
            return decrypt(compositeKey.getAESKey(), bArr, bArr2, provider);
        }
        throw new JOSEException("MAC check failed");
    }

    public static byte[] decryptWithConcatKDF(JWEHeader jWEHeader, SecretKey secretKey, Base64URL base64URL, Base64URL base64URL2, Base64URL base64URL3, Base64URL base64URL4, Provider provider, Provider provider2) {
        byte[] bArr;
        byte[] bArr2 = null;
        if (jWEHeader.getCustomParam("epu") instanceof String) {
            bArr = new Base64URL((String) jWEHeader.getCustomParam("epu")).decode();
        } else {
            bArr = null;
        }
        if (jWEHeader.getCustomParam("epv") instanceof String) {
            bArr2 = new Base64URL((String) jWEHeader.getCustomParam("epv")).decode();
        }
        if (ConstantTimeUtils.areEqual(base64URL4.decode(), HMAC.compute(LegacyConcatKDF.generateCIK(secretKey, jWEHeader.getEncryptionMethod(), bArr, bArr2), (jWEHeader.toBase64URL().toString() + "." + base64URL.toString() + "." + base64URL2.toString() + "." + base64URL3.toString()).getBytes(StandardCharset.UTF_8), provider2))) {
            return decrypt(LegacyConcatKDF.generateCEK(secretKey, jWEHeader.getEncryptionMethod(), bArr, bArr2), base64URL2.decode(), base64URL3.decode(), provider);
        }
        throw new JOSEException("MAC check failed");
    }

    public static byte[] encrypt(SecretKey secretKey, byte[] bArr, byte[] bArr2, Provider provider) {
        try {
            return createAESCBCCipher(secretKey, true, bArr, provider).doFinal(bArr2);
        } catch (Exception e10) {
            throw new JOSEException(e10.getMessage(), e10);
        }
    }

    public static AuthenticatedCipherText encryptAuthenticated(SecretKey secretKey, byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider, Provider provider2) {
        CompositeKey compositeKey = new CompositeKey(secretKey);
        byte[] encrypt = encrypt(compositeKey.getAESKey(), bArr, bArr2, provider);
        byte[] computeLength = AAD.computeLength(bArr3);
        return new AuthenticatedCipherText(encrypt, Arrays.copyOf(HMAC.compute(compositeKey.getMACKey(), ByteBuffer.allocate(bArr3.length + bArr.length + encrypt.length + computeLength.length).put(bArr3).put(bArr).put(encrypt).put(computeLength).array(), provider2), compositeKey.getTruncatedMACByteLength()));
    }

    public static AuthenticatedCipherText encryptWithConcatKDF(JWEHeader jWEHeader, SecretKey secretKey, Base64URL base64URL, byte[] bArr, byte[] bArr2, Provider provider, Provider provider2) {
        byte[] bArr3;
        byte[] encrypt;
        byte[] bArr4 = null;
        if (jWEHeader.getCustomParam("epu") instanceof String) {
            bArr3 = new Base64URL((String) jWEHeader.getCustomParam("epu")).decode();
        } else {
            bArr3 = null;
        }
        if (jWEHeader.getCustomParam("epv") instanceof String) {
            bArr4 = new Base64URL((String) jWEHeader.getCustomParam("epv")).decode();
        }
        return new AuthenticatedCipherText(encrypt(LegacyConcatKDF.generateCEK(secretKey, jWEHeader.getEncryptionMethod(), bArr3, bArr4), bArr, bArr2, provider), HMAC.compute(LegacyConcatKDF.generateCIK(secretKey, jWEHeader.getEncryptionMethod(), bArr3, bArr4), (jWEHeader.toBase64URL().toString() + "." + base64URL.toString() + "." + Base64URL.encode(bArr).toString() + "." + Base64URL.encode(encrypt)).getBytes(StandardCharset.UTF_8), provider2));
    }

    public static byte[] generateIV(SecureRandom secureRandom) {
        byte[] bArr = new byte[ByteUtils.byteLength(128)];
        secureRandom.nextBytes(bArr);
        return bArr;
    }
}
