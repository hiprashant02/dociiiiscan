package com.nimbusds.jose.crypto.impl;

import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import java.security.Provider;
/* loaded from: classes2.dex */
public final class PRFParams {
    private final int dkLen;
    private final String jcaMacAlg;
    private final Provider macProvider;

    public PRFParams(String str, Provider provider, int i10) {
        this.jcaMacAlg = str;
        this.macProvider = provider;
        this.dkLen = i10;
    }

    public static PRFParams resolve(JWEAlgorithm jWEAlgorithm, Provider provider) {
        String str;
        int i10;
        if (JWEAlgorithm.PBES2_HS256_A128KW.equals(jWEAlgorithm)) {
            str = KeyUtil.HMAC_ALGORITHM;
            i10 = 16;
        } else if (JWEAlgorithm.PBES2_HS384_A192KW.equals(jWEAlgorithm)) {
            str = "HmacSHA384";
            i10 = 24;
        } else if (JWEAlgorithm.PBES2_HS512_A256KW.equals(jWEAlgorithm)) {
            str = "HmacSHA512";
            i10 = 32;
        } else {
            throw new JOSEException(AlgorithmSupportMessage.unsupportedJWEAlgorithm(jWEAlgorithm, PasswordBasedCryptoProvider.SUPPORTED_ALGORITHMS));
        }
        return new PRFParams(str, provider, i10);
    }

    public int getDerivedKeyByteLength() {
        return this.dkLen;
    }

    public String getMACAlgorithm() {
        return this.jcaMacAlg;
    }

    public Provider getMacProvider() {
        return this.macProvider;
    }
}
