package com.lowagie.text.pdf;

import java.io.OutputStream;
/* compiled from: OutputStreamCounter.java */
/* loaded from: classes4.dex */
public class e0 extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    protected OutputStream f29445a;

    /* renamed from: b  reason: collision with root package name */
    protected long f29446b = 0;

    public e0(OutputStream outputStream) {
        this.f29445a = outputStream;
    }

    public long b() {
        return this.f29446b;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29445a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.f29445a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f29446b += bArr.length;
        this.f29445a.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f29446b++;
        this.f29445a.write(i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.f29446b += i11;
        this.f29445a.write(bArr, i10, i11);
    }
}
