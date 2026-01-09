package com.nimbusds.jose.proc;

import com.nimbusds.jose.JOSEObject;
import com.nimbusds.jose.JWEObject;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.PlainObject;
import com.nimbusds.jose.proc.SecurityContext;
/* loaded from: classes2.dex */
public interface JOSEProcessor<C extends SecurityContext> {
    Payload process(JOSEObject jOSEObject, C c10);

    Payload process(JWEObject jWEObject, C c10);

    Payload process(JWSObject jWSObject, C c10);

    Payload process(PlainObject plainObject, C c10);

    Payload process(String str, C c10);
}
