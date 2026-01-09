package org.bouncycastle.jce.exception;

import java.security.cert.CertPathValidatorException;
/* loaded from: classes5.dex */
public class ExtCertPathValidatorException extends CertPathValidatorException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49899a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49899a;
    }
}
