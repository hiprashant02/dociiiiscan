package com.yubico.yubikit.piv;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
/* loaded from: classes5.dex */
public enum ManagementKeyType {
    TDES((byte) 3, "DESede", 24, 8),
    AES128((byte) 8, AES256KeyLoader.AES_ALGORITHM, 16, 16),
    AES192((byte) 10, AES256KeyLoader.AES_ALGORITHM, 24, 16),
    AES256((byte) 12, AES256KeyLoader.AES_ALGORITHM, 32, 16);
    
    public final int challengeLength;
    public final String cipherName;
    public final int keyLength;
    public final byte value;

    ManagementKeyType(byte b10, String str, int i10, int i11) {
        this.value = b10;
        this.cipherName = str;
        this.keyLength = i10;
        this.challengeLength = i11;
    }

    public static ManagementKeyType fromValue(byte b10) {
        ManagementKeyType[] values;
        for (ManagementKeyType managementKeyType : values()) {
            if (managementKeyType.value == b10) {
                return managementKeyType;
            }
        }
        throw new IllegalArgumentException("Not a valid ManagementKeyType:" + ((int) b10));
    }
}
