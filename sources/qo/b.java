package qo;

import java.io.InputStream;
import java.io.OutputStream;
/* loaded from: classes5.dex */
public class b extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f51245a;

    /* renamed from: b  reason: collision with root package name */
    private final OutputStream f51246b;

    public b(InputStream inputStream, OutputStream outputStream) {
        this.f51245a = inputStream;
        this.f51246b = outputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f51245a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f51245a.close();
        this.f51246b.close();
    }

    @Override // java.io.InputStream
    public int read() {
        int read = this.f51245a.read();
        if (read >= 0) {
            this.f51246b.write(read);
        }
        return read;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        int read = this.f51245a.read(bArr, i10, i11);
        if (read > 0) {
            this.f51246b.write(bArr, i10, read);
        }
        return read;
    }
}
