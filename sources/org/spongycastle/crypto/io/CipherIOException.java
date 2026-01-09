package org.spongycastle.crypto.io;

import java.io.IOException;
/* loaded from: classes5.dex */
public class CipherIOException extends IOException {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f49935a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49935a;
    }
}
