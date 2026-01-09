package io.grpc.internal;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
/* compiled from: ReadableBuffers.java */
/* loaded from: classes5.dex */
public final class p1 {

    /* renamed from: a  reason: collision with root package name */
    private static final o1 f45905a = new c(new byte[0]);

    /* compiled from: ReadableBuffers.java */
    /* loaded from: classes5.dex */
    private static class c extends io.grpc.internal.c {

        /* renamed from: a  reason: collision with root package name */
        int f45907a;

        /* renamed from: b  reason: collision with root package name */
        final int f45908b;

        /* renamed from: c  reason: collision with root package name */
        final byte[] f45909c;

        /* renamed from: d  reason: collision with root package name */
        int f45910d;

        c(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        @Override // io.grpc.internal.o1
        public int A() {
            return this.f45908b - this.f45907a;
        }

        @Override // io.grpc.internal.o1
        public void L0(byte[] bArr, int i10, int i11) {
            System.arraycopy(this.f45909c, this.f45907a, bArr, i10, i11);
            this.f45907a += i11;
        }

        @Override // io.grpc.internal.c, io.grpc.internal.o1
        public void P0() {
            this.f45910d = this.f45907a;
        }

        @Override // io.grpc.internal.o1
        /* renamed from: c */
        public c J(int i10) {
            b(i10);
            int i11 = this.f45907a;
            this.f45907a = i11 + i10;
            return new c(this.f45909c, i11, i10);
        }

        @Override // io.grpc.internal.o1
        public void f0(ByteBuffer byteBuffer) {
            com.google.common.base.o.o(byteBuffer, "dest");
            int remaining = byteBuffer.remaining();
            b(remaining);
            byteBuffer.put(this.f45909c, this.f45907a, remaining);
            this.f45907a += remaining;
        }

        @Override // io.grpc.internal.o1
        public void g1(OutputStream outputStream, int i10) {
            b(i10);
            outputStream.write(this.f45909c, this.f45907a, i10);
            this.f45907a += i10;
        }

        @Override // io.grpc.internal.c, io.grpc.internal.o1
        public boolean markSupported() {
            return true;
        }

        @Override // io.grpc.internal.o1
        public int readUnsignedByte() {
            b(1);
            byte[] bArr = this.f45909c;
            int i10 = this.f45907a;
            this.f45907a = i10 + 1;
            return bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        @Override // io.grpc.internal.c, io.grpc.internal.o1
        public void reset() {
            int i10 = this.f45910d;
            if (i10 != -1) {
                this.f45907a = i10;
                return;
            }
            throw new InvalidMarkException();
        }

        @Override // io.grpc.internal.o1
        public void skipBytes(int i10) {
            b(i10);
            this.f45907a += i10;
        }

        c(byte[] bArr, int i10, int i11) {
            this.f45910d = -1;
            com.google.common.base.o.e(i10 >= 0, "offset must be >= 0");
            com.google.common.base.o.e(i11 >= 0, "length must be >= 0");
            int i12 = i11 + i10;
            com.google.common.base.o.e(i12 <= bArr.length, "offset + length exceeds array boundary");
            this.f45909c = (byte[]) com.google.common.base.o.o(bArr, "bytes");
            this.f45907a = i10;
            this.f45908b = i12;
        }
    }

    public static o1 a() {
        return f45905a;
    }

    public static o1 b(o1 o1Var) {
        return new a(o1Var);
    }

    public static InputStream c(o1 o1Var, boolean z10) {
        if (!z10) {
            o1Var = b(o1Var);
        }
        return new b(o1Var);
    }

    public static byte[] d(o1 o1Var) {
        com.google.common.base.o.o(o1Var, "buffer");
        int A = o1Var.A();
        byte[] bArr = new byte[A];
        o1Var.L0(bArr, 0, A);
        return bArr;
    }

    public static String e(o1 o1Var, Charset charset) {
        com.google.common.base.o.o(charset, cc.M);
        return new String(d(o1Var), charset);
    }

    public static o1 f(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    /* compiled from: ReadableBuffers.java */
    /* loaded from: classes5.dex */
    private static final class b extends InputStream implements io.grpc.j0 {

        /* renamed from: a  reason: collision with root package name */
        private o1 f45906a;

        public b(o1 o1Var) {
            this.f45906a = (o1) com.google.common.base.o.o(o1Var, "buffer");
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f45906a.A();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f45906a.close();
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.f45906a.P0();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return this.f45906a.markSupported();
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f45906a.A() == 0) {
                return -1;
            }
            return this.f45906a.readUnsignedByte();
        }

        @Override // java.io.InputStream
        public void reset() {
            this.f45906a.reset();
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            int min = (int) Math.min(this.f45906a.A(), j10);
            this.f45906a.skipBytes(min);
            return min;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            if (this.f45906a.A() == 0) {
                return -1;
            }
            int min = Math.min(this.f45906a.A(), i11);
            this.f45906a.L0(bArr, i10, min);
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReadableBuffers.java */
    /* loaded from: classes5.dex */
    public class a extends m0 {
        a(o1 o1Var) {
            super(o1Var);
        }

        @Override // io.grpc.internal.o1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
