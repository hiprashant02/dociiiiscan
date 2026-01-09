package com.nimbusds.jose.jwk;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
/* loaded from: classes2.dex */
public interface AsymmetricJWK {
    boolean matches(X509Certificate x509Certificate);

    KeyPair toKeyPair();

    PrivateKey toPrivateKey();

    PublicKey toPublicKey();
}
