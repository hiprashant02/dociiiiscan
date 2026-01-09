package org.tensorflow.contrib.android;
/* loaded from: classes5.dex */
public class RunStats implements AutoCloseable {

    /* renamed from: b  reason: collision with root package name */
    private static byte[] f49973b = {8, 3};

    /* renamed from: a  reason: collision with root package name */
    private long f49974a = allocate();

    private static native void add(long j10, byte[] bArr);

    private static native long allocate();

    public static byte[] c() {
        return f49973b;
    }

    private static native void delete(long j10);

    private static native String summary(long j10);

    public synchronized void b(byte[] bArr) {
        add(this.f49974a, bArr);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        long j10 = this.f49974a;
        if (j10 != 0) {
            delete(j10);
        }
        this.f49974a = 0L;
    }
}
