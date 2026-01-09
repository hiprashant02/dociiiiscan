package t3;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;
/* compiled from: ExceptionPassthroughInputStream.java */
/* loaded from: classes.dex */
public final class d extends InputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final Queue<d> f52808c = l.g(0);

    /* renamed from: a  reason: collision with root package name */
    private InputStream f52809a;

    /* renamed from: b  reason: collision with root package name */
    private IOException f52810b;

    d() {
    }

    public static d c(InputStream inputStream) {
        d poll;
        Queue<d> queue = f52808c;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new d();
        }
        poll.d(inputStream);
        return poll;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f52809a.available();
    }

    public IOException b() {
        return this.f52810b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f52809a.close();
    }

    void d(InputStream inputStream) {
        this.f52809a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f52809a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f52809a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f52809a.read();
        } catch (IOException e10) {
            this.f52810b = e10;
            throw e10;
        }
    }

    public void release() {
        this.f52810b = null;
        this.f52809a = null;
        Queue<d> queue = f52808c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f52809a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        try {
            return this.f52809a.skip(j10);
        } catch (IOException e10) {
            this.f52810b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f52809a.read(bArr);
        } catch (IOException e10) {
            this.f52810b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        try {
            return this.f52809a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f52810b = e10;
            throw e10;
        }
    }
}
