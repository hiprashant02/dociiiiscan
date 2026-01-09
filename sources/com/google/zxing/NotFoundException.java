package com.google.zxing;
/* loaded from: classes2.dex */
public final class NotFoundException extends ReaderException {

    /* renamed from: c  reason: collision with root package name */
    private static final NotFoundException f20333c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f20333c = notFoundException;
        notFoundException.setStackTrace(ReaderException.f20335b);
    }

    private NotFoundException() {
    }

    public static NotFoundException a() {
        return f20333c;
    }
}
