package org.bouncycastle.est;

import java.io.IOException;
/* loaded from: classes5.dex */
public class ESTException extends IOException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49892a;

    /* renamed from: b  reason: collision with root package name */
    private int f49893b;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49892a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + " HTTP Status Code: " + this.f49893b;
    }
}
