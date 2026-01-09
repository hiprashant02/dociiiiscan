package org.bouncycastle.cert.crmf;
/* loaded from: classes5.dex */
public class CRMFException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49858a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49858a;
    }
}
