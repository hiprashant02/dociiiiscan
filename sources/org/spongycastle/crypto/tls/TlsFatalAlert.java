package org.spongycastle.crypto.tls;

import java.io.IOException;
/* loaded from: classes5.dex */
public class TlsFatalAlert extends IOException {

    /* renamed from: a  reason: collision with root package name */
    protected Throwable f49936a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49936a;
    }
}
