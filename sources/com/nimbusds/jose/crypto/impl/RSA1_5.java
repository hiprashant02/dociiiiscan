package com.nimbusds.jose.crypto.impl;

import com.ironsource.hk;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.util.ByteUtils;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.interfaces.RSAPublicKey;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes2.dex */
public class RSA1_5 {
    private RSA1_5() {
    }

    public static SecretKey decryptCEK(PrivateKey privateKey, byte[] bArr, int i10, Provider provider) {
        try {
            Cipher cipherHelper = CipherHelper.getInstance(hk.f24672b, provider);
            cipherHelper.init(2, privateKey);
            byte[] doFinal = cipherHelper.doFinal(bArr);
            if (ByteUtils.safeBitLength(doFinal) != i10) {
                return null;
            }
            return new SecretKeySpec(doFinal, AES256KeyLoader.AES_ALGORITHM);
        } catch (Exception e10) {
            throw new JOSEException("Couldn't decrypt Content Encryption Key (CEK): " + e10.getMessage(), e10);
        }
    }

    public static byte[] encryptCEK(RSAPublicKey rSAPublicKey, SecretKey secretKey, Provider provider) {
        try {
            Cipher cipherHelper = CipherHelper.getInstance(hk.f24672b, provider);
            cipherHelper.init(1, rSAPublicKey);
            return cipherHelper.doFinal(secretKey.getEncoded());
        } catch (IllegalBlockSizeException e10) {
            throw new JOSEException("RSA block size exception: The RSA key is too short, try a longer one", e10);
        } catch (Exception e11) {
            throw new JOSEException("Couldn't encrypt Content Encryption Key (CEK): " + e11.getMessage(), e11);
        }
    }
}
