package org.spongycastle.util.io.pem;

import java.io.IOException;
/* loaded from: classes5.dex */
public class PemGenerationException extends IOException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49942a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49942a;
    }
}
