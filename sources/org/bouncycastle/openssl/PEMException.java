package org.bouncycastle.openssl;

import java.io.IOException;
/* loaded from: classes5.dex */
public class PEMException extends IOException {

    /* renamed from: a  reason: collision with root package name */
    Exception f49906a;

    public PEMException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49906a;
    }

    public PEMException(String str, Exception exc) {
        super(str);
        this.f49906a = exc;
    }
}
