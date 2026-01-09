package w2;

import java.io.OutputStream;
/* compiled from: ProgressOutputStream.java */
/* loaded from: classes.dex */
public class f extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f54082a;

    /* renamed from: b  reason: collision with root package name */
    private long f54083b;

    /* renamed from: c  reason: collision with root package name */
    private long f54084c;

    public f(OutputStream outputStream, v2.a aVar, long j10) {
        this.f54082a = outputStream;
        this.f54083b = j10;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f54082a.close();
        super.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.f54082a.flush();
        super.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f54082a.write(bArr);
        this.f54084c += bArr.length;
        throw null;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.f54082a.write(bArr, i10, i11);
        if (i11 < bArr.length) {
            this.f54084c += i11;
        } else {
            this.f54084c += bArr.length;
        }
        throw null;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f54082a.write(i10);
        this.f54084c++;
        throw null;
    }
}
