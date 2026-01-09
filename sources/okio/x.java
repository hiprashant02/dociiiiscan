package okio;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* compiled from: RealBufferedSource.kt */
/* loaded from: classes5.dex */
public final class x implements g {

    /* renamed from: a  reason: collision with root package name */
    public final d0 f49651a;

    /* renamed from: b  reason: collision with root package name */
    public final e f49652b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f49653c;

    public x(d0 source) {
        kotlin.jvm.internal.r.g(source, "source");
        this.f49651a = source;
        this.f49652b = new e();
    }

    @Override // okio.g
    public String K0(Charset charset) {
        kotlin.jvm.internal.r.g(charset, "charset");
        this.f49652b.S(this.f49651a);
        return this.f49652b.K0(charset);
    }

    @Override // okio.g
    public h O0() {
        this.f49652b.S(this.f49651a);
        return this.f49652b.O0();
    }

    @Override // okio.g
    public boolean U(long j10) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!this.f49653c) {
                while (this.f49652b.C0() < j10) {
                    if (this.f49651a.read(this.f49652b, 8192L) == -1) {
                        return false;
                    }
                }
                return true;
            }
            throw new IllegalStateException("closed".toString());
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }

    @Override // okio.g
    public String W() {
        return l(Long.MAX_VALUE);
    }

    @Override // okio.g
    public byte[] Y(long j10) {
        e0(j10);
        return this.f49652b.Y(j10);
    }

    @Override // okio.g
    public String Y0() {
        this.f49652b.S(this.f49651a);
        return this.f49652b.Y0();
    }

    public long b(byte b10) {
        return c(b10, 0L, Long.MAX_VALUE);
    }

    public long c(byte b10, long j10, long j11) {
        boolean z10 = true;
        if (!this.f49653c) {
            if (0 > j10 || j10 > j11) {
                z10 = false;
            }
            if (z10) {
                while (j10 < j11) {
                    long v10 = this.f49652b.v(b10, j10, j11);
                    if (v10 != -1) {
                        return v10;
                    }
                    long C0 = this.f49652b.C0();
                    if (C0 >= j11 || this.f49651a.read(this.f49652b, 8192L) == -1) {
                        return -1L;
                    }
                    j10 = Math.max(j10, C0);
                }
                return -1L;
            }
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f49653c) {
            this.f49653c = true;
            this.f49651a.close();
            this.f49652b.c();
        }
    }

    public boolean d(long j10, h bytes, int i10, int i11) {
        kotlin.jvm.internal.r.g(bytes, "bytes");
        if (!this.f49653c) {
            if (j10 >= 0 && i10 >= 0 && i11 >= 0 && bytes.u() - i10 >= i11) {
                for (int i12 = 0; i12 < i11; i12++) {
                    long j11 = i12 + j10;
                    if (U(1 + j11) && this.f49652b.u(j11) == bytes.e(i10 + i12)) {
                    }
                }
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.g
    public void e0(long j10) {
        if (U(j10)) {
            return;
        }
        throw new EOFException();
    }

    public int f() {
        e0(4L);
        return this.f49652b.i0();
    }

    @Override // okio.g
    public long i1(b0 sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        long j10 = 0;
        while (this.f49651a.read(this.f49652b, 8192L) != -1) {
            long k10 = this.f49652b.k();
            if (k10 > 0) {
                j10 += k10;
                sink.write(this.f49652b, k10);
            }
        }
        if (this.f49652b.C0() > 0) {
            long C0 = j10 + this.f49652b.C0();
            e eVar = this.f49652b;
            sink.write(eVar, eVar.C0());
            return C0;
        }
        return j10;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f49653c;
    }

    @Override // okio.g
    public void j(e sink, long j10) {
        kotlin.jvm.internal.r.g(sink, "sink");
        try {
            e0(j10);
            this.f49652b.j(sink, j10);
        } catch (EOFException e10) {
            sink.S(this.f49652b);
            throw e10;
        }
    }

    public short k() {
        e0(2L);
        return this.f49652b.o0();
    }

    @Override // okio.g
    public String l(long j10) {
        boolean z10;
        long j11;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (j10 == Long.MAX_VALUE) {
                j11 = Long.MAX_VALUE;
            } else {
                j11 = j10 + 1;
            }
            long c10 = c((byte) 10, 0L, j11);
            if (c10 != -1) {
                return ll.a.d(this.f49652b, c10);
            }
            if (j11 < Long.MAX_VALUE && U(j11) && this.f49652b.u(j11 - 1) == 13 && U(1 + j11) && this.f49652b.u(j11) == 10) {
                return ll.a.d(this.f49652b, j11);
            }
            e eVar = new e();
            e eVar2 = this.f49652b;
            eVar2.r(eVar, 0L, Math.min(32, eVar2.C0()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f49652b.C0(), j10) + " content=" + eVar.O0().j() + (char) 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j10).toString());
    }

    @Override // okio.g
    public h l0(long j10) {
        e0(j10);
        return this.f49652b.l0(j10);
    }

    @Override // okio.g
    public boolean o(long j10, h bytes) {
        kotlin.jvm.internal.r.g(bytes, "bytes");
        return d(j10, bytes, 0, bytes.u());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0031, code lost:
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
        r1 = new java.lang.StringBuilder();
        r1.append("Expected leading [0-9a-fA-F] character but was 0x");
        r3 = kotlin.text.c.a(16);
        r3 = kotlin.text.c.a(r3);
        r2 = java.lang.Integer.toString(r2, r3);
        kotlin.jvm.internal.r.f(r2, "toString(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // okio.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long o1() {
        /*
            r5 = this;
            r0 = 1
            r5.e0(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r5.U(r2)
            if (r2 == 0) goto L5e
            okio.e r2 = r5.f49652b
            long r3 = (long) r0
            byte r2 = r2.u(r3)
            r3 = 48
            if (r2 < r3) goto L1e
            r3 = 57
            if (r2 <= r3) goto L2f
        L1e:
            r3 = 97
            if (r2 < r3) goto L26
            r3 = 102(0x66, float:1.43E-43)
            if (r2 <= r3) goto L2f
        L26:
            r3 = 65
            if (r2 < r3) goto L31
            r3 = 70
            if (r2 <= r3) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L6
        L31:
            if (r0 == 0) goto L34
            goto L5e
        L34:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r3)
            r3 = 16
            int r3 = kotlin.text.b.a(r3)
            int r3 = kotlin.text.b.a(r3)
            java.lang.String r2 = java.lang.Integer.toString(r2, r3)
            java.lang.String r3 = "toString(this, checkRadix(radix))"
            kotlin.jvm.internal.r.f(r2, r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L5e:
            okio.e r0 = r5.f49652b
            long r0 = r0.o1()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.x.o1():long");
    }

    @Override // okio.g
    public InputStream p1() {
        return new a();
    }

    @Override // okio.g
    public g peek() {
        return q.d(new v(this));
    }

    @Override // okio.g
    public int r1(t options) {
        kotlin.jvm.internal.r.g(options, "options");
        if (!this.f49653c) {
            while (true) {
                int e10 = ll.a.e(this.f49652b, options, true);
                if (e10 != -2) {
                    if (e10 != -1) {
                        this.f49652b.skip(options.g()[e10].u());
                        return e10;
                    }
                } else if (this.f49651a.read(this.f49652b, 8192L) == -1) {
                    break;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.d0
    public long read(e sink, long j10) {
        kotlin.jvm.internal.r.g(sink, "sink");
        if (j10 >= 0) {
            if (!this.f49653c) {
                if (this.f49652b.C0() == 0 && this.f49651a.read(this.f49652b, 8192L) == -1) {
                    return -1L;
                }
                return this.f49652b.read(sink, Math.min(j10, this.f49652b.C0()));
            }
            throw new IllegalStateException("closed".toString());
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }

    @Override // okio.g
    public byte readByte() {
        e0(1L);
        return this.f49652b.readByte();
    }

    @Override // okio.g
    public void readFully(byte[] sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        try {
            e0(sink.length);
            this.f49652b.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f49652b.C0() > 0) {
                e eVar = this.f49652b;
                int read = eVar.read(sink, i10, (int) eVar.C0());
                if (read != -1) {
                    i10 += read;
                } else {
                    throw new AssertionError();
                }
            }
            throw e10;
        }
    }

    @Override // okio.g
    public int readInt() {
        e0(4L);
        return this.f49652b.readInt();
    }

    @Override // okio.g
    public long readLong() {
        e0(8L);
        return this.f49652b.readLong();
    }

    @Override // okio.g
    public short readShort() {
        e0(2L);
        return this.f49652b.readShort();
    }

    @Override // okio.g
    public void skip(long j10) {
        if (!this.f49653c) {
            while (j10 > 0) {
                if (this.f49652b.C0() == 0 && this.f49651a.read(this.f49652b, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j10, this.f49652b.C0());
                this.f49652b.skip(min);
                j10 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.g
    public byte[] t0() {
        this.f49652b.S(this.f49651a);
        return this.f49652b.t0();
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f49651a.timeout();
    }

    public String toString() {
        return "buffer(" + this.f49651a + ')';
    }

    @Override // okio.g
    public boolean v0() {
        if (!this.f49653c) {
            if (this.f49652b.v0() && this.f49651a.read(this.f49652b, 8192L) == -1) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed".toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
        if (r4 == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
        r1 = new java.lang.StringBuilder();
        r1.append("Expected a digit or '-' but was 0x");
        r2 = kotlin.text.c.a(16);
        r2 = kotlin.text.c.a(r2);
        r2 = java.lang.Integer.toString(r8, r2);
        kotlin.jvm.internal.r.f(r2, "toString(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // okio.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long x0() {
        /*
            r10 = this;
            r0 = 1
            r10.e0(r0)
            r2 = 0
            r4 = r2
        L8:
            long r6 = r4 + r0
            boolean r8 = r10.U(r6)
            if (r8 == 0) goto L56
            okio.e r8 = r10.f49652b
            byte r8 = r8.u(r4)
            r9 = 48
            if (r8 < r9) goto L1e
            r9 = 57
            if (r8 <= r9) goto L27
        L1e:
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L29
            r5 = 45
            if (r8 == r5) goto L27
            goto L29
        L27:
            r4 = r6
            goto L8
        L29:
            if (r4 == 0) goto L2c
            goto L56
        L2c:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected a digit or '-' but was 0x"
            r1.append(r2)
            r2 = 16
            int r2 = kotlin.text.b.a(r2)
            int r2 = kotlin.text.b.a(r2)
            java.lang.String r2 = java.lang.Integer.toString(r8, r2)
            java.lang.String r3 = "toString(this, checkRadix(radix))"
            kotlin.jvm.internal.r.f(r2, r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L56:
            okio.e r0 = r10.f49652b
            long r0 = r0.x0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.x.x0():long");
    }

    @Override // okio.g, okio.f
    public e z() {
        return this.f49652b;
    }

    /* compiled from: RealBufferedSource.kt */
    /* loaded from: classes5.dex */
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() {
            x xVar = x.this;
            if (!xVar.f49653c) {
                return (int) Math.min(xVar.f49652b.C0(), Integer.MAX_VALUE);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            x.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            x xVar = x.this;
            if (!xVar.f49653c) {
                if (xVar.f49652b.C0() == 0) {
                    x xVar2 = x.this;
                    if (xVar2.f49651a.read(xVar2.f49652b, 8192L) == -1) {
                        return -1;
                    }
                }
                return x.this.f49652b.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            throw new IOException("closed");
        }

        public String toString() {
            return x.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i10, int i11) {
            kotlin.jvm.internal.r.g(data, "data");
            if (!x.this.f49653c) {
                b.b(data.length, i10, i11);
                if (x.this.f49652b.C0() == 0) {
                    x xVar = x.this;
                    if (xVar.f49651a.read(xVar.f49652b, 8192L) == -1) {
                        return -1;
                    }
                }
                return x.this.f49652b.read(data, i10, i11);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        if (this.f49652b.C0() == 0 && this.f49651a.read(this.f49652b, 8192L) == -1) {
            return -1;
        }
        return this.f49652b.read(sink);
    }
}
