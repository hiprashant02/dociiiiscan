package org.bouncycastle.pkcs;

import java.io.IOException;
/* loaded from: classes5.dex */
public class PKCSIOException extends IOException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49911a;

    public PKCSIOException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49911a;
    }

    public PKCSIOException(String str, Throwable th2) {
        super(str);
        this.f49911a = th2;
    }
}
