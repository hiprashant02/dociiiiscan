package org.bouncycastle.cert.crmf;
/* loaded from: classes5.dex */
public class CRMFRuntimeException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49859a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49859a;
    }
}
