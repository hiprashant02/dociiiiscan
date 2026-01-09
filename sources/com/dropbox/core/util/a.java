package com.dropbox.core.util;

import com.dropbox.core.util.IOUtil;
import java.io.OutputStream;
/* compiled from: ProgressOutputStream.java */
/* loaded from: classes2.dex */
public class a extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private long f15556a = 0;

    /* renamed from: b  reason: collision with root package name */
    private OutputStream f15557b;

    public a(OutputStream outputStream) {
        this.f15557b = outputStream;
    }

    private void c(int i10) {
        this.f15556a += i10;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15557b.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.f15557b.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.f15557b.write(bArr, i10, i11);
        c(i11);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f15557b.write(bArr);
        c(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f15557b.write(i10);
        c(1);
    }

    public void b(IOUtil.c cVar) {
    }
}
