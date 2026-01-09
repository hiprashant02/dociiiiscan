package org.bouncycastle.operator;
/* loaded from: classes5.dex */
public class RuntimeOperatorException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49909a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49909a;
    }
}
