package io.grpc.okhttp;

import io.grpc.internal.i2;
/* compiled from: OkHttpWritableBuffer.java */
/* loaded from: classes5.dex */
class k implements i2 {

    /* renamed from: a  reason: collision with root package name */
    private final okio.e f46481a;

    /* renamed from: b  reason: collision with root package name */
    private int f46482b;

    /* renamed from: c  reason: collision with root package name */
    private int f46483c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(okio.e eVar, int i10) {
        this.f46481a = eVar;
        this.f46482b = i10;
    }

    @Override // io.grpc.internal.i2
    public int A() {
        return this.f46483c;
    }

    @Override // io.grpc.internal.i2
    public int a() {
        return this.f46482b;
    }

    @Override // io.grpc.internal.i2
    public void b(byte b10) {
        this.f46481a.writeByte(b10);
        this.f46482b--;
        this.f46483c++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public okio.e c() {
        return this.f46481a;
    }

    @Override // io.grpc.internal.i2
    public void write(byte[] bArr, int i10, int i11) {
        this.f46481a.write(bArr, i10, i11);
        this.f46482b -= i11;
        this.f46483c += i11;
    }

    @Override // io.grpc.internal.i2
    public void release() {
    }
}
