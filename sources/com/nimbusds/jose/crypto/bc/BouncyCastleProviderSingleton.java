package com.nimbusds.jose.crypto.bc;

import en.a;
/* loaded from: classes2.dex */
public final class BouncyCastleProviderSingleton {
    private static a bouncyCastleProvider;

    private BouncyCastleProviderSingleton() {
    }

    public static a getInstance() {
        if (bouncyCastleProvider == null) {
            bouncyCastleProvider = new a();
        }
        return bouncyCastleProvider;
    }
}
