package org.bouncycastle.cert.cmp;
/* loaded from: classes5.dex */
public class CMPException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49856a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49856a;
    }
}
