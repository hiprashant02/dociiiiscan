package io.grpc.internal;

import java.io.Closeable;
import java.io.OutputStream;
import java.nio.ByteBuffer;
/* compiled from: ReadableBuffer.java */
/* loaded from: classes5.dex */
public interface o1 extends Closeable {
    int A();

    o1 J(int i10);

    void L0(byte[] bArr, int i10, int i11);

    void P0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void f0(ByteBuffer byteBuffer);

    void g1(OutputStream outputStream, int i10);

    boolean markSupported();

    int readUnsignedByte();

    void reset();

    void skipBytes(int i10);
}
