package com.bytedance.sdk.openadsdk.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.SecureRandom;
import java.util.UUID;
/* loaded from: classes.dex */
public class pIU {
    private static final ThreadLocal<SecureRandom> Ry = new ThreadLocal<>();

    public static String Ry() {
        byte[] bArr = new byte[16];
        ThreadLocal<SecureRandom> threadLocal = Ry;
        SecureRandom secureRandom = threadLocal.get();
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
            threadLocal.set(secureRandom);
        }
        secureRandom.nextBytes(bArr);
        byte b10 = (byte) (bArr[6] & 15);
        bArr[6] = b10;
        bArr[6] = (byte) (b10 | 64);
        byte b11 = (byte) (bArr[8] & 63);
        bArr[8] = b11;
        bArr[8] = (byte) (b11 | 128);
        long j10 = 0;
        long j11 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            j11 = (j11 << 8) | (bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        for (int i11 = 8; i11 < 16; i11++) {
            j10 = (j10 << 8) | (bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        return new UUID(j11, j10).toString();
    }
}
