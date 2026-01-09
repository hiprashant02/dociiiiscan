package org.bouncycastle.operator;
/* loaded from: classes5.dex */
public class OperatorException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49907a;

    public OperatorException(String str, Throwable th2) {
        super(str);
        this.f49907a = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49907a;
    }
}
