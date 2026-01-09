package com.google.zxing;
/* loaded from: classes2.dex */
public abstract class ReaderException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    protected static final boolean f20334a;

    /* renamed from: b  reason: collision with root package name */
    protected static final StackTraceElement[] f20335b;

    static {
        boolean z10;
        if (System.getProperty("surefire.test.class.path") != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        f20334a = z10;
        f20335b = new StackTraceElement[0];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReaderException() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReaderException(Throwable th2) {
        super(th2);
    }
}
