package t3;

import java.io.FilterInputStream;
import java.io.InputStream;
/* compiled from: MarkEnforcingInputStream.java */
/* loaded from: classes.dex */
public class i extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private int f52822a;

    public i(InputStream inputStream) {
        super(inputStream);
        this.f52822a = Integer.MIN_VALUE;
    }

    private long b(long j10) {
        int i10 = this.f52822a;
        if (i10 == 0) {
            return -1L;
        }
        if (i10 != Integer.MIN_VALUE && j10 > i10) {
            return i10;
        }
        return j10;
    }

    private void c(long j10) {
        int i10 = this.f52822a;
        if (i10 != Integer.MIN_VALUE && j10 != -1) {
            this.f52822a = (int) (i10 - j10);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i10 = this.f52822a;
        if (i10 == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i10, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        super.mark(i10);
        this.f52822a = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (b(1L) == -1) {
            return -1;
        }
        int read = super.read();
        c(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f52822a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) {
        long b10 = b(j10);
        if (b10 == -1) {
            return 0L;
        }
        long skip = super.skip(b10);
        c(skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        int b10 = (int) b(i11);
        if (b10 == -1) {
            return -1;
        }
        int read = super.read(bArr, i10, b10);
        c(read);
        return read;
    }
}
