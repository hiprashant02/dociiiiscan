package t3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: ContentLengthInputStream.java */
/* loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private final long f52806a;

    /* renamed from: b  reason: collision with root package name */
    private int f52807b;

    private c(InputStream inputStream, long j10) {
        super(inputStream);
        this.f52806a = j10;
    }

    private int b(int i10) {
        if (i10 >= 0) {
            this.f52807b += i10;
        } else if (this.f52806a - this.f52807b > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f52806a + ", but read: " + this.f52807b);
        }
        return i10;
    }

    public static InputStream c(InputStream inputStream, long j10) {
        return new c(inputStream, j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f52806a - this.f52807b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        b(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        return b(super.read(bArr, i10, i11));
    }
}
