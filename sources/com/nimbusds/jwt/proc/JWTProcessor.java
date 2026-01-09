package com.nimbusds.jwt.proc;

import com.nimbusds.jose.proc.SecurityContext;
import com.nimbusds.jwt.EncryptedJWT;
import com.nimbusds.jwt.JWT;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.PlainJWT;
import com.nimbusds.jwt.SignedJWT;
/* loaded from: classes2.dex */
public interface JWTProcessor<C extends SecurityContext> {
    JWTClaimsSet process(EncryptedJWT encryptedJWT, C c10);

    JWTClaimsSet process(JWT jwt, C c10);

    JWTClaimsSet process(PlainJWT plainJWT, C c10);

    JWTClaimsSet process(SignedJWT signedJWT, C c10);

    JWTClaimsSet process(String str, C c10);
}
