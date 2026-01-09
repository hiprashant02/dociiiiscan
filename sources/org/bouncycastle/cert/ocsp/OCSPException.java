package org.bouncycastle.cert.ocsp;
/* loaded from: classes5.dex */
public class OCSPException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49861a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49861a;
    }
}
