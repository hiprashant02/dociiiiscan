package com.nimbusds.jose.crypto.impl;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.util.KeyUtils;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
/* loaded from: classes2.dex */
public class AESKW {
    private AESKW() {
    }

    public static SecretKey unwrapCEK(SecretKey secretKey, byte[] bArr, Provider provider) {
        Cipher cipher;
        try {
            if (provider != null) {
                cipher = Cipher.getInstance("AESWrap", provider);
            } else {
                cipher = Cipher.getInstance("AESWrap");
            }
            cipher.init(4, KeyUtils.toAESKey(secretKey));
            return (SecretKey) cipher.unwrap(bArr, AES256KeyLoader.AES_ALGORITHM, 3);
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
            throw new JOSEException("Couldn't unwrap AES key: " + e10.getMessage(), e10);
        }
    }

    public static byte[] wrapCEK(SecretKey secretKey, SecretKey secretKey2, Provider provider) {
        Cipher cipher;
        try {
            if (provider != null) {
                cipher = Cipher.getInstance("AESWrap", provider);
            } else {
                cipher = Cipher.getInstance("AESWrap");
            }
            cipher.init(3, secretKey2);
            return cipher.wrap(secretKey);
        } catch (InvalidKeyException | NoSuchAlgorithmException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            throw new JOSEException("Couldn't wrap AES key: " + e10.getMessage(), e10);
        }
    }
}
