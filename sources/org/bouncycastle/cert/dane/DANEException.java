package org.bouncycastle.cert.dane;
/* loaded from: classes5.dex */
public class DANEException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49860a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49860a;
    }
}
