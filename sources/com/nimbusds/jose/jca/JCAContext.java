package com.nimbusds.jose.jca;

import java.security.Provider;
import java.security.SecureRandom;
/* loaded from: classes2.dex */
public class JCAContext {
    private Provider provider;
    private SecureRandom randomGen;

    public JCAContext() {
        this(null, null);
    }

    public Provider getProvider() {
        return this.provider;
    }

    public SecureRandom getSecureRandom() {
        SecureRandom secureRandom = this.randomGen;
        if (secureRandom == null) {
            return new SecureRandom();
        }
        return secureRandom;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public void setSecureRandom(SecureRandom secureRandom) {
        this.randomGen = secureRandom;
    }

    public JCAContext(Provider provider, SecureRandom secureRandom) {
        this.provider = provider;
        this.randomGen = secureRandom;
    }
}
