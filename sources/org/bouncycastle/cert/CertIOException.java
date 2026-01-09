package org.bouncycastle.cert;

import java.io.IOException;
/* loaded from: classes5.dex */
public class CertIOException extends IOException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49854a;

    public CertIOException(String str, Throwable th2) {
        super(str);
        this.f49854a = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49854a;
    }
}
