package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.InputStream;
/* compiled from: BufferInputStream.java */
/* loaded from: classes.dex */
public final class a extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.buffer.a f10447a;

    /* renamed from: b  reason: collision with root package name */
    private long f10448b;

    public a(com.bykv.vk.openvk.preload.geckox.buffer.a aVar) {
        this.f10447a = aVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        long b10 = this.f10447a.b() - this.f10447a.c();
        if (b10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) b10;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i10) {
        this.f10448b = i10;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return this.f10447a.b(bArr);
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f10447a.b(this.f10448b);
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        return this.f10447a.a(j10);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        return this.f10447a.b(bArr, i10, i11);
    }

    @Override // java.io.InputStream
    public final int read() {
        return this.f10447a.d();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
