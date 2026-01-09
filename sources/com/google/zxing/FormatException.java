package com.google.zxing;
/* loaded from: classes2.dex */
public final class FormatException extends ReaderException {

    /* renamed from: c  reason: collision with root package name */
    private static final FormatException f20332c;

    static {
        FormatException formatException = new FormatException();
        f20332c = formatException;
        formatException.setStackTrace(ReaderException.f20335b);
    }

    private FormatException() {
    }

    public static FormatException a() {
        if (ReaderException.f20334a) {
            return new FormatException();
        }
        return f20332c;
    }

    public static FormatException b(Throwable th2) {
        if (ReaderException.f20334a) {
            return new FormatException(th2);
        }
        return f20332c;
    }

    private FormatException(Throwable th2) {
        super(th2);
    }
}
