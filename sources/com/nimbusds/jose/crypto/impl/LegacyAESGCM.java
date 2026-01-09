package com.nimbusds.jose.crypto.impl;

import com.nimbusds.jose.JOSEException;
import javax.crypto.SecretKey;
import org.bouncycastle.crypto.InvalidCipherTextException;
import sm.a;
import tm.b;
import wm.g;
/* loaded from: classes2.dex */
public class LegacyAESGCM {
    public static final int AUTH_TAG_BIT_LENGTH = 128;

    private LegacyAESGCM() {
    }

    public static a createAESCipher(SecretKey secretKey, boolean z10) {
        a aVar = new a();
        aVar.b(z10, new g(secretKey.getEncoded()));
        return aVar;
    }

    private static b createAESGCMCipher(SecretKey secretKey, boolean z10, byte[] bArr, byte[] bArr2) {
        b bVar = new b(createAESCipher(secretKey, z10));
        bVar.i(z10, new wm.a(new g(secretKey.getEncoded()), 128, bArr, bArr2));
        return bVar;
    }

    public static byte[] decrypt(SecretKey secretKey, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        b createAESGCMCipher = createAESGCMCipher(secretKey, false, bArr, bArr3);
        int length = bArr2.length + bArr4.length;
        byte[] bArr5 = new byte[length];
        System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
        System.arraycopy(bArr4, 0, bArr5, bArr2.length, bArr4.length);
        byte[] bArr6 = new byte[createAESGCMCipher.h(length)];
        try {
            createAESGCMCipher.b(bArr6, createAESGCMCipher.m(bArr5, 0, length, bArr6, 0));
            return bArr6;
        } catch (InvalidCipherTextException e10) {
            throw new JOSEException("Couldn't validate GCM authentication tag: " + e10.getMessage(), e10);
        }
    }

    public static AuthenticatedCipherText encrypt(SecretKey secretKey, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        b createAESGCMCipher = createAESGCMCipher(secretKey, true, bArr, bArr3);
        byte[] bArr4 = new byte[createAESGCMCipher.h(bArr2.length)];
        int m10 = createAESGCMCipher.m(bArr2, 0, bArr2.length, bArr4, 0);
        try {
            int b10 = (m10 + createAESGCMCipher.b(bArr4, m10)) - 16;
            byte[] bArr5 = new byte[b10];
            byte[] bArr6 = new byte[16];
            System.arraycopy(bArr4, 0, bArr5, 0, b10);
            System.arraycopy(bArr4, b10, bArr6, 0, 16);
            return new AuthenticatedCipherText(bArr5, bArr6);
        } catch (InvalidCipherTextException e10) {
            throw new JOSEException("Couldn't generate GCM authentication tag: " + e10.getMessage(), e10);
        }
    }
}
