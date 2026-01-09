package io.grpc.internal;
/* compiled from: AbstractReadableBuffer.java */
/* loaded from: classes5.dex */
public abstract class c implements o1 {
    /* JADX INFO: Access modifiers changed from: protected */
    public final void b(int i10) {
        if (A() >= i10) {
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // io.grpc.internal.o1
    public boolean markSupported() {
        return false;
    }

    public final int readInt() {
        b(4);
        return (readUnsignedByte() << 24) | (readUnsignedByte() << 16) | (readUnsignedByte() << 8) | readUnsignedByte();
    }

    @Override // io.grpc.internal.o1
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // io.grpc.internal.o1
    public void P0() {
    }

    @Override // io.grpc.internal.o1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
