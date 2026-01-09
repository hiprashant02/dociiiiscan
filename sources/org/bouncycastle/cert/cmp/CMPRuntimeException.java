package org.bouncycastle.cert.cmp;
/* loaded from: classes5.dex */
public class CMPRuntimeException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49857a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49857a;
    }
}
