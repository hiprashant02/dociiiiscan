package com.microsoft.identity.common.java.crypto.key;

import javax.crypto.SecretKey;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class PredefinedKeyLoader extends AES256KeyLoader {
    public static final String USER_PROVIDED_KEY_IDENTIFIER = "U001";
    private final String mAlias;
    private final SecretKey mKey;

    public PredefinedKeyLoader(@NonNull String str, @NonNull byte[] bArr) {
        if (str != null) {
            if (bArr != null) {
                this.mAlias = str;
                this.mKey = generateKeyFromRawBytes(bArr);
                return;
            }
            throw new NullPointerException("rawBytes is marked non-null but is null");
        }
        throw new NullPointerException("alias is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader
    @NonNull
    public String getAlias() {
        return this.mAlias;
    }

    @Override // com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader
    @NonNull
    public SecretKey getKey() {
        return this.mKey;
    }

    @Override // com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader
    @NonNull
    public String getKeyTypeIdentifier() {
        return "U001";
    }
}
