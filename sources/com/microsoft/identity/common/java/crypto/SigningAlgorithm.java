package com.microsoft.identity.common.java.crypto;

import lombok.NonNull;
/* loaded from: classes4.dex */
public enum SigningAlgorithm {
    NONE_WITH_RSA("NONEwithRSA"),
    SHA_1_WITH_RSA("SHA1withRSA"),
    SHA_256_WITH_RSA("SHA256withRSA");
    
    private final String mValue;

    SigningAlgorithm(@NonNull String str) {
        if (str != null) {
            this.mValue = str;
            return;
        }
        throw new NullPointerException("value is marked non-null but is null");
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.mValue;
    }
}
