package io.grpc.internal;

import java.io.OutputStream;
import java.nio.ByteBuffer;
/* compiled from: ForwardingReadableBuffer.java */
/* loaded from: classes5.dex */
public abstract class m0 implements o1 {

    /* renamed from: a  reason: collision with root package name */
    private final o1 f45834a;

    /* JADX INFO: Access modifiers changed from: protected */
    public m0(o1 o1Var) {
        this.f45834a = (o1) com.google.common.base.o.o(o1Var, "buf");
    }

    @Override // io.grpc.internal.o1
    public int A() {
        return this.f45834a.A();
    }

    @Override // io.grpc.internal.o1
    public o1 J(int i10) {
        return this.f45834a.J(i10);
    }

    @Override // io.grpc.internal.o1
    public void L0(byte[] bArr, int i10, int i11) {
        this.f45834a.L0(bArr, i10, i11);
    }

    @Override // io.grpc.internal.o1
    public void P0() {
        this.f45834a.P0();
    }

    @Override // io.grpc.internal.o1
    public void f0(ByteBuffer byteBuffer) {
        this.f45834a.f0(byteBuffer);
    }

    @Override // io.grpc.internal.o1
    public void g1(OutputStream outputStream, int i10) {
        this.f45834a.g1(outputStream, i10);
    }

    @Override // io.grpc.internal.o1
    public boolean markSupported() {
        return this.f45834a.markSupported();
    }

    @Override // io.grpc.internal.o1
    public int readUnsignedByte() {
        return this.f45834a.readUnsignedByte();
    }

    @Override // io.grpc.internal.o1
    public void reset() {
        this.f45834a.reset();
    }

    @Override // io.grpc.internal.o1
    public void skipBytes(int i10) {
        this.f45834a.skipBytes(i10);
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("delegate", this.f45834a).toString();
    }
}
