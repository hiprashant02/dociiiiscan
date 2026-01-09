package org.bouncycastle.cert;
/* loaded from: classes5.dex */
public class CertException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49853a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49853a;
    }
}
