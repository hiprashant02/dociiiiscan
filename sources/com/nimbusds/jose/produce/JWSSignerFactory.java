package com.nimbusds.jose.produce;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSProvider;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.jwk.JWK;
/* loaded from: classes2.dex */
public interface JWSSignerFactory extends JWSProvider {
    JWSSigner createJWSSigner(JWK jwk);

    JWSSigner createJWSSigner(JWK jwk, JWSAlgorithm jWSAlgorithm);
}
