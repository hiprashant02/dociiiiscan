package io.grpc.okhttp;

import com.inmobi.commons.core.configs.AdConfig;
import io.grpc.internal.o1;
import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
/* compiled from: OkHttpReadableBuffer.java */
/* loaded from: classes5.dex */
class h extends io.grpc.internal.c {

    /* renamed from: a  reason: collision with root package name */
    private final okio.e f46427a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(okio.e eVar) {
        this.f46427a = eVar;
    }

    @Override // io.grpc.internal.o1
    public int A() {
        return (int) this.f46427a.C0();
    }

    @Override // io.grpc.internal.o1
    public o1 J(int i10) {
        okio.e eVar = new okio.e();
        eVar.write(this.f46427a, i10);
        return new h(eVar);
    }

    @Override // io.grpc.internal.o1
    public void L0(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            int read = this.f46427a.read(bArr, i10, i11);
            if (read != -1) {
                i11 -= read;
                i10 += read;
            } else {
                throw new IndexOutOfBoundsException("EOF trying to read " + i11 + " bytes");
            }
        }
    }

    @Override // io.grpc.internal.c, io.grpc.internal.o1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f46427a.c();
    }

    @Override // io.grpc.internal.o1
    public void f0(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // io.grpc.internal.o1
    public void g1(OutputStream outputStream, int i10) {
        this.f46427a.w1(outputStream, i10);
    }

    @Override // io.grpc.internal.o1
    public int readUnsignedByte() {
        try {
            c();
            return this.f46427a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        } catch (EOFException e10) {
            throw new IndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // io.grpc.internal.o1
    public void skipBytes(int i10) {
        try {
            this.f46427a.skip(i10);
        } catch (EOFException e10) {
            throw new IndexOutOfBoundsException(e10.getMessage());
        }
    }

    private void c() {
    }
}
