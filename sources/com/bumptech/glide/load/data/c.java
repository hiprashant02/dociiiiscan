package com.bumptech.glide.load.data;

import com.facebook.spectrum.image.ImageSize;
import java.io.OutputStream;
/* compiled from: BufferedOutputStream.java */
/* loaded from: classes.dex */
public final class c extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f9560a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f9561b;

    /* renamed from: c  reason: collision with root package name */
    private d3.b f9562c;

    /* renamed from: d  reason: collision with root package name */
    private int f9563d;

    public c(OutputStream outputStream, d3.b bVar) {
        this(outputStream, bVar, ImageSize.MAX_IMAGE_SIDE_DIMENSION);
    }

    private void b() {
        int i10 = this.f9563d;
        if (i10 > 0) {
            this.f9560a.write(this.f9561b, 0, i10);
            this.f9563d = 0;
        }
    }

    private void c() {
        if (this.f9563d == this.f9561b.length) {
            b();
        }
    }

    private void release() {
        byte[] bArr = this.f9561b;
        if (bArr != null) {
            this.f9562c.e(bArr);
            this.f9561b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f9560a.close();
            release();
        } catch (Throwable th2) {
            this.f9560a.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        b();
        this.f9560a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        byte[] bArr = this.f9561b;
        int i11 = this.f9563d;
        this.f9563d = i11 + 1;
        bArr[i11] = (byte) i10;
        c();
    }

    c(OutputStream outputStream, d3.b bVar, int i10) {
        this.f9560a = outputStream;
        this.f9562c = bVar;
        this.f9561b = (byte[]) bVar.c(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f9563d;
            if (i15 == 0 && i13 >= this.f9561b.length) {
                this.f9560a.write(bArr, i14, i13);
                return;
            }
            int min = Math.min(i13, this.f9561b.length - i15);
            System.arraycopy(bArr, i14, this.f9561b, this.f9563d, min);
            this.f9563d += min;
            i12 += min;
            c();
        } while (i12 < i11);
    }
}
