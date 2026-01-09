package com.google.zxing;
/* loaded from: classes2.dex */
public final class ChecksumException extends ReaderException {

    /* renamed from: c  reason: collision with root package name */
    private static final ChecksumException f20331c;

    static {
        ChecksumException checksumException = new ChecksumException();
        f20331c = checksumException;
        checksumException.setStackTrace(ReaderException.f20335b);
    }

    private ChecksumException() {
    }

    public static ChecksumException a() {
        if (ReaderException.f20334a) {
            return new ChecksumException();
        }
        return f20331c;
    }
}
