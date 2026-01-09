package okio;

import com.facebook.spectrum.image.ImageSize;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import okhttp3.internal.connection.RealConnection;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: Buffer.kt */
/* loaded from: classes5.dex */
public final class e implements g, f, Cloneable, ByteChannel {

    /* renamed from: a  reason: collision with root package name */
    public y f49599a;

    /* renamed from: b  reason: collision with root package name */
    private long f49600b;

    /* compiled from: Buffer.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public e f49601a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f49602b;

        /* renamed from: c  reason: collision with root package name */
        private y f49603c;

        /* renamed from: e  reason: collision with root package name */
        public byte[] f49605e;

        /* renamed from: d  reason: collision with root package name */
        public long f49604d = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f49606f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f49607g = -1;

        public final y b() {
            return this.f49603c;
        }

        public final int c() {
            boolean z10;
            long j10;
            long j11 = this.f49604d;
            e eVar = this.f49601a;
            kotlin.jvm.internal.r.d(eVar);
            if (j11 != eVar.C0()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                long j12 = this.f49604d;
                if (j12 == -1) {
                    j10 = 0;
                } else {
                    j10 = j12 + (this.f49607g - this.f49606f);
                }
                return f(j10);
            }
            throw new IllegalStateException("no more bytes".toString());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            boolean z10;
            if (this.f49601a != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f49601a = null;
                k(null);
                this.f49604d = -1L;
                this.f49605e = null;
                this.f49606f = -1;
                this.f49607g = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        public final long d(long j10) {
            boolean z10;
            e eVar = this.f49601a;
            if (eVar != null) {
                if (this.f49602b) {
                    long C0 = eVar.C0();
                    int i10 = (j10 > C0 ? 1 : (j10 == C0 ? 0 : -1));
                    int i11 = 1;
                    if (i10 <= 0) {
                        if (j10 >= 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            long j11 = C0 - j10;
                            while (true) {
                                if (j11 <= 0) {
                                    break;
                                }
                                y yVar = eVar.f49599a;
                                kotlin.jvm.internal.r.d(yVar);
                                y yVar2 = yVar.f49662g;
                                kotlin.jvm.internal.r.d(yVar2);
                                int i12 = yVar2.f49658c;
                                long j12 = i12 - yVar2.f49657b;
                                if (j12 <= j11) {
                                    eVar.f49599a = yVar2.b();
                                    z.b(yVar2);
                                    j11 -= j12;
                                } else {
                                    yVar2.f49658c = i12 - ((int) j11);
                                    break;
                                }
                            }
                            k(null);
                            this.f49604d = j10;
                            this.f49605e = null;
                            this.f49606f = -1;
                            this.f49607g = -1;
                        } else {
                            throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
                        }
                    } else if (i10 > 0) {
                        long j13 = j10 - C0;
                        boolean z11 = true;
                        while (j13 > 0) {
                            y R0 = eVar.R0(i11);
                            int min = (int) Math.min(j13, 8192 - R0.f49658c);
                            R0.f49658c += min;
                            j13 -= min;
                            if (z11) {
                                k(R0);
                                this.f49604d = C0;
                                this.f49605e = R0.f49656a;
                                int i13 = R0.f49658c;
                                this.f49606f = i13 - min;
                                this.f49607g = i13;
                                z11 = false;
                            }
                            i11 = 1;
                        }
                    }
                    eVar.B0(j10);
                    return C0;
                }
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        public final int f(long j10) {
            y yVar;
            e eVar = this.f49601a;
            if (eVar != null) {
                int i10 = (j10 > (-1L) ? 1 : (j10 == (-1L) ? 0 : -1));
                if (i10 >= 0 && j10 <= eVar.C0()) {
                    if (i10 != 0 && j10 != eVar.C0()) {
                        long C0 = eVar.C0();
                        y yVar2 = eVar.f49599a;
                        long j11 = 0;
                        if (b() != null) {
                            long j12 = this.f49604d;
                            int i11 = this.f49606f;
                            y b10 = b();
                            kotlin.jvm.internal.r.d(b10);
                            long j13 = j12 - (i11 - b10.f49657b);
                            if (j13 > j10) {
                                yVar = yVar2;
                                yVar2 = b();
                                C0 = j13;
                            } else {
                                yVar = b();
                                j11 = j13;
                            }
                        } else {
                            yVar = yVar2;
                        }
                        if (C0 - j10 > j10 - j11) {
                            while (true) {
                                kotlin.jvm.internal.r.d(yVar);
                                int i12 = yVar.f49658c;
                                int i13 = yVar.f49657b;
                                if (j10 < (i12 - i13) + j11) {
                                    break;
                                }
                                j11 += i12 - i13;
                                yVar = yVar.f49661f;
                            }
                        } else {
                            while (C0 > j10) {
                                kotlin.jvm.internal.r.d(yVar2);
                                yVar2 = yVar2.f49662g;
                                kotlin.jvm.internal.r.d(yVar2);
                                C0 -= yVar2.f49658c - yVar2.f49657b;
                            }
                            j11 = C0;
                            yVar = yVar2;
                        }
                        if (this.f49602b) {
                            kotlin.jvm.internal.r.d(yVar);
                            if (yVar.f49659d) {
                                y f10 = yVar.f();
                                if (eVar.f49599a == yVar) {
                                    eVar.f49599a = f10;
                                }
                                yVar = yVar.c(f10);
                                y yVar3 = yVar.f49662g;
                                kotlin.jvm.internal.r.d(yVar3);
                                yVar3.b();
                            }
                        }
                        k(yVar);
                        this.f49604d = j10;
                        kotlin.jvm.internal.r.d(yVar);
                        this.f49605e = yVar.f49656a;
                        int i14 = yVar.f49657b + ((int) (j10 - j11));
                        this.f49606f = i14;
                        int i15 = yVar.f49658c;
                        this.f49607g = i15;
                        return i15 - i14;
                    }
                    k(null);
                    this.f49604d = j10;
                    this.f49605e = null;
                    this.f49606f = -1;
                    this.f49607g = -1;
                    return -1;
                }
                throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + eVar.C0());
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        public final void k(y yVar) {
            this.f49603c = yVar;
        }
    }

    /* compiled from: Buffer.kt */
    /* loaded from: classes5.dex */
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            e.this.writeByte(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) {
            kotlin.jvm.internal.r.g(data, "data");
            e.this.write(data, i10, i11);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ a c0(e eVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = okio.b.d();
        }
        return eVar.a0(aVar);
    }

    public final void B0(long j10) {
        this.f49600b = j10;
    }

    public final long C0() {
        return this.f49600b;
    }

    public final h G0() {
        boolean z10;
        if (C0() <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return I0((int) C0());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + C0()).toString());
    }

    public final h I0(int i10) {
        if (i10 == 0) {
            return h.f49611e;
        }
        okio.b.b(C0(), 0L, i10);
        y yVar = this.f49599a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            kotlin.jvm.internal.r.d(yVar);
            int i14 = yVar.f49658c;
            int i15 = yVar.f49657b;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                yVar = yVar.f49661f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i13];
        int[] iArr = new int[i13 * 2];
        y yVar2 = this.f49599a;
        int i16 = 0;
        while (i11 < i10) {
            kotlin.jvm.internal.r.d(yVar2);
            bArr[i16] = yVar2.f49656a;
            i11 += yVar2.f49658c - yVar2.f49657b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = yVar2.f49657b;
            yVar2.f49659d = true;
            i16++;
            yVar2 = yVar2.f49661f;
        }
        return new a0(bArr, iArr);
    }

    @Override // okio.g
    public String K0(Charset charset) {
        kotlin.jvm.internal.r.g(charset, "charset");
        return q0(this.f49600b, charset);
    }

    @Override // okio.g
    public h O0() {
        return l0(C0());
    }

    public final y R0(int i10) {
        boolean z10 = true;
        if ((i10 < 1 || i10 > 8192) ? false : false) {
            y yVar = this.f49599a;
            if (yVar == null) {
                y c10 = z.c();
                this.f49599a = c10;
                c10.f49662g = c10;
                c10.f49661f = c10;
                return c10;
            }
            kotlin.jvm.internal.r.d(yVar);
            y yVar2 = yVar.f49662g;
            kotlin.jvm.internal.r.d(yVar2);
            if (yVar2.f49658c + i10 <= 8192 && yVar2.f49660e) {
                return yVar2;
            }
            return yVar2.c(z.c());
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    @Override // okio.f
    public long S(d0 source) {
        kotlin.jvm.internal.r.g(source, "source");
        long j10 = 0;
        while (true) {
            long read = source.read(this, 8192L);
            if (read != -1) {
                j10 += read;
            } else {
                return j10;
            }
        }
    }

    public long T(h targetBytes, long j10) {
        boolean z10;
        int i10;
        int i11;
        kotlin.jvm.internal.r.g(targetBytes, "targetBytes");
        long j11 = 0;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            y yVar = this.f49599a;
            if (yVar == null) {
                return -1L;
            }
            if (C0() - j10 < j10) {
                j11 = C0();
                while (j11 > j10) {
                    yVar = yVar.f49662g;
                    kotlin.jvm.internal.r.d(yVar);
                    j11 -= yVar.f49658c - yVar.f49657b;
                }
                if (targetBytes.u() == 2) {
                    byte e10 = targetBytes.e(0);
                    byte e11 = targetBytes.e(1);
                    while (j11 < C0()) {
                        byte[] bArr = yVar.f49656a;
                        i10 = (int) ((yVar.f49657b + j10) - j11);
                        int i12 = yVar.f49658c;
                        while (i10 < i12) {
                            byte b10 = bArr[i10];
                            if (b10 != e10 && b10 != e11) {
                                i10++;
                            }
                            i11 = yVar.f49657b;
                        }
                        j11 += yVar.f49658c - yVar.f49657b;
                        yVar = yVar.f49661f;
                        kotlin.jvm.internal.r.d(yVar);
                        j10 = j11;
                    }
                    return -1L;
                }
                byte[] k10 = targetBytes.k();
                while (j11 < C0()) {
                    byte[] bArr2 = yVar.f49656a;
                    i10 = (int) ((yVar.f49657b + j10) - j11);
                    int i13 = yVar.f49658c;
                    while (i10 < i13) {
                        byte b11 = bArr2[i10];
                        for (byte b12 : k10) {
                            if (b11 == b12) {
                                i11 = yVar.f49657b;
                            }
                        }
                        i10++;
                    }
                    j11 += yVar.f49658c - yVar.f49657b;
                    yVar = yVar.f49661f;
                    kotlin.jvm.internal.r.d(yVar);
                    j10 = j11;
                }
                return -1L;
            }
            while (true) {
                long j12 = (yVar.f49658c - yVar.f49657b) + j11;
                if (j12 > j10) {
                    break;
                }
                yVar = yVar.f49661f;
                kotlin.jvm.internal.r.d(yVar);
                j11 = j12;
            }
            if (targetBytes.u() == 2) {
                byte e12 = targetBytes.e(0);
                byte e13 = targetBytes.e(1);
                while (j11 < C0()) {
                    byte[] bArr3 = yVar.f49656a;
                    i10 = (int) ((yVar.f49657b + j10) - j11);
                    int i14 = yVar.f49658c;
                    while (i10 < i14) {
                        byte b13 = bArr3[i10];
                        if (b13 != e12 && b13 != e13) {
                            i10++;
                        }
                        i11 = yVar.f49657b;
                    }
                    j11 += yVar.f49658c - yVar.f49657b;
                    yVar = yVar.f49661f;
                    kotlin.jvm.internal.r.d(yVar);
                    j10 = j11;
                }
                return -1L;
            }
            byte[] k11 = targetBytes.k();
            while (j11 < C0()) {
                byte[] bArr4 = yVar.f49656a;
                i10 = (int) ((yVar.f49657b + j10) - j11);
                int i15 = yVar.f49658c;
                while (i10 < i15) {
                    byte b14 = bArr4[i10];
                    for (byte b15 : k11) {
                        if (b14 == b15) {
                            i11 = yVar.f49657b;
                        }
                    }
                    i10++;
                }
                j11 += yVar.f49658c - yVar.f49657b;
                yVar = yVar.f49661f;
                kotlin.jvm.internal.r.d(yVar);
                j10 = j11;
            }
            return -1L;
            return (i10 - i11) + j11;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
    }

    @Override // okio.f
    /* renamed from: T0 */
    public e c1(h byteString) {
        kotlin.jvm.internal.r.g(byteString, "byteString");
        byteString.z(this, 0, byteString.u());
        return this;
    }

    @Override // okio.g
    public boolean U(long j10) {
        if (this.f49600b >= j10) {
            return true;
        }
        return false;
    }

    public boolean V(long j10, h bytes, int i10, int i11) {
        kotlin.jvm.internal.r.g(bytes, "bytes");
        if (j10 < 0 || i10 < 0 || i11 < 0 || C0() - j10 < i11 || bytes.u() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (u(i12 + j10) != bytes.e(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.g
    public String W() {
        return l(Long.MAX_VALUE);
    }

    public e X0(d0 source, long j10) {
        kotlin.jvm.internal.r.g(source, "source");
        while (j10 > 0) {
            long read = source.read(this, j10);
            if (read != -1) {
                j10 -= read;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @Override // okio.g
    public byte[] Y(long j10) {
        boolean z10;
        if (j10 >= 0 && j10 <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (C0() >= j10) {
                byte[] bArr = new byte[(int) j10];
                readFully(bArr);
                return bArr;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j10).toString());
    }

    @Override // okio.g
    public String Y0() {
        return q0(this.f49600b, kotlin.text.e.f48076b);
    }

    @Override // okio.f
    /* renamed from: Z0 */
    public e write(byte[] source) {
        kotlin.jvm.internal.r.g(source, "source");
        return write(source, 0, source.length);
    }

    public final a a0(a unsafeCursor) {
        kotlin.jvm.internal.r.g(unsafeCursor, "unsafeCursor");
        return ll.a.a(this, unsafeCursor);
    }

    @Override // okio.f
    /* renamed from: a1 */
    public e write(byte[] source, int i10, int i11) {
        kotlin.jvm.internal.r.g(source, "source");
        long j10 = i11;
        okio.b.b(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            y R0 = R0(1);
            int min = Math.min(i12 - i10, 8192 - R0.f49658c);
            int i13 = i10 + min;
            yj.i.d(source, R0.f49656a, R0.f49658c, i10, i13);
            R0.f49658c += min;
            i10 = i13;
        }
        B0(C0() + j10);
        return this;
    }

    @Override // okio.f
    /* renamed from: b1 */
    public e writeByte(int i10) {
        y R0 = R0(1);
        byte[] bArr = R0.f49656a;
        int i11 = R0.f49658c;
        R0.f49658c = i11 + 1;
        bArr[i11] = (byte) i10;
        B0(C0() + 1);
        return this;
    }

    public final void c() {
        skip(C0());
    }

    /* renamed from: d */
    public e clone() {
        return q();
    }

    @Override // okio.g
    public void e0(long j10) {
        if (this.f49600b >= j10) {
            return;
        }
        throw new EOFException();
    }

    @Override // okio.f
    /* renamed from: e1 */
    public e g0(long j10) {
        boolean z10;
        int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
        if (i10 == 0) {
            return writeByte(48);
        }
        int i11 = 1;
        if (i10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return Q("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 < 100000000) {
            if (j10 < 10000) {
                if (j10 < 100) {
                    if (j10 >= 10) {
                        i11 = 2;
                    }
                } else if (j10 < 1000) {
                    i11 = 3;
                } else {
                    i11 = 4;
                }
            } else if (j10 < 1000000) {
                if (j10 < 100000) {
                    i11 = 5;
                } else {
                    i11 = 6;
                }
            } else if (j10 < 10000000) {
                i11 = 7;
            } else {
                i11 = 8;
            }
        } else if (j10 < 1000000000000L) {
            if (j10 < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                if (j10 < 1000000000) {
                    i11 = 9;
                } else {
                    i11 = 10;
                }
            } else if (j10 < 100000000000L) {
                i11 = 11;
            } else {
                i11 = 12;
            }
        } else if (j10 < 1000000000000000L) {
            if (j10 < 10000000000000L) {
                i11 = 13;
            } else if (j10 < 100000000000000L) {
                i11 = 14;
            } else {
                i11 = 15;
            }
        } else if (j10 < 100000000000000000L) {
            if (j10 < 10000000000000000L) {
                i11 = 16;
            } else {
                i11 = 17;
            }
        } else if (j10 < 1000000000000000000L) {
            i11 = 18;
        } else {
            i11 = 19;
        }
        if (z10) {
            i11++;
        }
        y R0 = R0(i11);
        byte[] bArr = R0.f49656a;
        int i12 = R0.f49658c + i11;
        while (j10 != 0) {
            long j11 = 10;
            i12--;
            bArr[i12] = ll.a.b()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i12 - 1] = 45;
        }
        R0.f49658c += i11;
        B0(C0() + i11);
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (C0() == eVar.C0()) {
                if (C0() == 0) {
                    return true;
                }
                y yVar = this.f49599a;
                kotlin.jvm.internal.r.d(yVar);
                y yVar2 = eVar.f49599a;
                kotlin.jvm.internal.r.d(yVar2);
                int i10 = yVar.f49657b;
                int i11 = yVar2.f49657b;
                long j10 = 0;
                while (j10 < C0()) {
                    long min = Math.min(yVar.f49658c - i10, yVar2.f49658c - i11);
                    long j11 = 0;
                    while (j11 < min) {
                        int i12 = i10 + 1;
                        int i13 = i11 + 1;
                        if (yVar.f49656a[i10] == yVar2.f49656a[i11]) {
                            j11++;
                            i10 = i12;
                            i11 = i13;
                        }
                    }
                    if (i10 == yVar.f49658c) {
                        yVar = yVar.f49661f;
                        kotlin.jvm.internal.r.d(yVar);
                        i10 = yVar.f49657b;
                    }
                    if (i11 == yVar2.f49658c) {
                        yVar2 = yVar2.f49661f;
                        kotlin.jvm.internal.r.d(yVar2);
                        i11 = yVar2.f49657b;
                    }
                    j10 += min;
                }
                return true;
            }
        }
        return false;
    }

    @Override // okio.f
    /* renamed from: f1 */
    public e N0(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + 3) / 4);
        y R0 = R0(i10);
        byte[] bArr = R0.f49656a;
        int i11 = R0.f49658c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = ll.a.b()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        R0.f49658c += i10;
        B0(C0() + i10);
        return this;
    }

    public int hashCode() {
        y yVar = this.f49599a;
        if (yVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = yVar.f49658c;
            for (int i12 = yVar.f49657b; i12 < i11; i12++) {
                i10 = (i10 * 31) + yVar.f49656a[i12];
            }
            yVar = yVar.f49661f;
            kotlin.jvm.internal.r.d(yVar);
        } while (yVar != this.f49599a);
        return i10;
    }

    public int i0() {
        return okio.b.h(readInt());
    }

    @Override // okio.g
    public long i1(b0 sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        long C0 = C0();
        if (C0 > 0) {
            sink.write(this, C0);
        }
        return C0;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // okio.g
    public void j(e sink, long j10) {
        kotlin.jvm.internal.r.g(sink, "sink");
        if (C0() >= j10) {
            sink.write(this, j10);
        } else {
            sink.write(this, C0());
            throw new EOFException();
        }
    }

    public final long k() {
        long C0 = C0();
        if (C0 == 0) {
            return 0L;
        }
        y yVar = this.f49599a;
        kotlin.jvm.internal.r.d(yVar);
        y yVar2 = yVar.f49662g;
        kotlin.jvm.internal.r.d(yVar2);
        int i10 = yVar2.f49658c;
        if (i10 < 8192 && yVar2.f49660e) {
            C0 -= i10 - yVar2.f49657b;
        }
        return C0;
    }

    @Override // okio.f
    /* renamed from: k1 */
    public e writeInt(int i10) {
        y R0 = R0(4);
        byte[] bArr = R0.f49656a;
        int i11 = R0.f49658c;
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
        bArr[i14] = (byte) (i10 & LoaderCallbackInterface.INIT_FAILED);
        R0.f49658c = i14 + 1;
        B0(C0() + 4);
        return this;
    }

    @Override // okio.g
    public String l(long j10) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            long j11 = Long.MAX_VALUE;
            if (j10 != Long.MAX_VALUE) {
                j11 = j10 + 1;
            }
            long v10 = v((byte) 10, 0L, j11);
            if (v10 != -1) {
                return ll.a.d(this, v10);
            }
            if (j11 < C0() && u(j11 - 1) == 13 && u(j11) == 10) {
                return ll.a.d(this, j11);
            }
            e eVar = new e();
            r(eVar, 0L, Math.min(32, C0()));
            throw new EOFException("\\n not found: limit=" + Math.min(C0(), j10) + " content=" + eVar.O0().j() + (char) 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j10).toString());
    }

    @Override // okio.g
    public h l0(long j10) {
        boolean z10;
        if (j10 >= 0 && j10 <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (C0() >= j10) {
                if (j10 >= 4096) {
                    h I0 = I0((int) j10);
                    skip(j10);
                    return I0;
                }
                return new h(Y(j10));
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j10).toString());
    }

    public e m1(int i10) {
        return writeInt(okio.b.h(i10));
    }

    @Override // okio.f
    public OutputStream n1() {
        return new c();
    }

    @Override // okio.g
    public boolean o(long j10, h bytes) {
        kotlin.jvm.internal.r.g(bytes, "bytes");
        return V(j10, bytes, 0, bytes.u());
    }

    public short o0() {
        return okio.b.i(readShort());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa A[EDGE_INSN: B:43:0x00aa->B:38:0x00aa ?: BREAK  , SYNTHETIC] */
    @Override // okio.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long o1() {
        /*
            r14 = this;
            long r0 = r14.C0()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb4
            r0 = 0
            r1 = r0
            r4 = r2
        Ld:
            okio.y r6 = r14.f49599a
            kotlin.jvm.internal.r.d(r6)
            byte[] r7 = r6.f49656a
            int r8 = r6.f49657b
            int r9 = r6.f49658c
        L18:
            if (r8 >= r9) goto L96
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L27
            r11 = 57
            if (r10 > r11) goto L27
            int r11 = r10 + (-48)
            goto L3f
        L27:
            r11 = 97
            if (r10 < r11) goto L34
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L34
            int r11 = r10 + (-97)
        L31:
            int r11 = r11 + 10
            goto L3f
        L34:
            r11 = 65
            if (r10 < r11) goto L77
            r11 = 70
            if (r10 > r11) goto L77
            int r11 = r10 + (-65)
            goto L31
        L3f:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4f
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L4f:
            okio.e r0 = new okio.e
            r0.<init>()
            okio.e r0 = r0.N0(r4)
            okio.e r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.Y0()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L77:
            if (r0 == 0) goto L7b
            r1 = 1
            goto L96
        L7b:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = okio.b.j(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L96:
            if (r8 != r9) goto La2
            okio.y r7 = r6.b()
            r14.f49599a = r7
            okio.z.b(r6)
            goto La4
        La2:
            r6.f49657b = r8
        La4:
            if (r1 != 0) goto Laa
            okio.y r6 = r14.f49599a
            if (r6 != 0) goto Ld
        Laa:
            long r1 = r14.C0()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.B0(r1)
            return r4
        Lb4:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.e.o1():long");
    }

    @Override // okio.g
    public InputStream p1() {
        return new b();
    }

    @Override // okio.g
    public g peek() {
        return q.d(new v(this));
    }

    public final e q() {
        e eVar = new e();
        if (C0() != 0) {
            y yVar = this.f49599a;
            kotlin.jvm.internal.r.d(yVar);
            y d10 = yVar.d();
            eVar.f49599a = d10;
            d10.f49662g = d10;
            d10.f49661f = d10;
            for (y yVar2 = yVar.f49661f; yVar2 != yVar; yVar2 = yVar2.f49661f) {
                y yVar3 = d10.f49662g;
                kotlin.jvm.internal.r.d(yVar3);
                kotlin.jvm.internal.r.d(yVar2);
                yVar3.c(yVar2.d());
            }
            eVar.B0(C0());
        }
        return eVar;
    }

    public String q0(long j10, Charset charset) {
        boolean z10;
        kotlin.jvm.internal.r.g(charset, "charset");
        int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
        if (i10 >= 0 && j10 <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f49600b >= j10) {
                if (i10 == 0) {
                    return "";
                }
                y yVar = this.f49599a;
                kotlin.jvm.internal.r.d(yVar);
                int i11 = yVar.f49657b;
                if (i11 + j10 > yVar.f49658c) {
                    return new String(Y(j10), charset);
                }
                int i12 = (int) j10;
                String str = new String(yVar.f49656a, i11, i12, charset);
                int i13 = yVar.f49657b + i12;
                yVar.f49657b = i13;
                this.f49600b -= j10;
                if (i13 == yVar.f49658c) {
                    this.f49599a = yVar.b();
                    z.b(yVar);
                }
                return str;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j10).toString());
    }

    public final e r(e out, long j10, long j11) {
        kotlin.jvm.internal.r.g(out, "out");
        okio.b.b(C0(), j10, j11);
        if (j11 != 0) {
            out.B0(out.C0() + j11);
            y yVar = this.f49599a;
            while (true) {
                kotlin.jvm.internal.r.d(yVar);
                int i10 = yVar.f49658c;
                int i11 = yVar.f49657b;
                if (j10 < i10 - i11) {
                    break;
                }
                j10 -= i10 - i11;
                yVar = yVar.f49661f;
            }
            while (j11 > 0) {
                kotlin.jvm.internal.r.d(yVar);
                y d10 = yVar.d();
                int i12 = d10.f49657b + ((int) j10);
                d10.f49657b = i12;
                d10.f49658c = Math.min(i12 + ((int) j11), d10.f49658c);
                y yVar2 = out.f49599a;
                if (yVar2 == null) {
                    d10.f49662g = d10;
                    d10.f49661f = d10;
                    out.f49599a = d10;
                } else {
                    kotlin.jvm.internal.r.d(yVar2);
                    y yVar3 = yVar2.f49662g;
                    kotlin.jvm.internal.r.d(yVar3);
                    yVar3.c(d10);
                }
                j11 -= d10.f49658c - d10.f49657b;
                yVar = yVar.f49661f;
                j10 = 0;
            }
        }
        return this;
    }

    @Override // okio.g
    public int r1(t options) {
        kotlin.jvm.internal.r.g(options, "options");
        int f10 = ll.a.f(this, options, false, 2, null);
        if (f10 == -1) {
            return -1;
        }
        skip(options.g()[f10].u());
        return f10;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        y yVar = this.f49599a;
        if (yVar == null) {
            return -1;
        }
        int min = Math.min(sink.remaining(), yVar.f49658c - yVar.f49657b);
        sink.put(yVar.f49656a, yVar.f49657b, min);
        int i10 = yVar.f49657b + min;
        yVar.f49657b = i10;
        this.f49600b -= min;
        if (i10 == yVar.f49658c) {
            this.f49599a = yVar.b();
            z.b(yVar);
        }
        return min;
    }

    @Override // okio.g
    public byte readByte() {
        if (C0() != 0) {
            y yVar = this.f49599a;
            kotlin.jvm.internal.r.d(yVar);
            int i10 = yVar.f49657b;
            int i11 = yVar.f49658c;
            int i12 = i10 + 1;
            byte b10 = yVar.f49656a[i10];
            B0(C0() - 1);
            if (i12 == i11) {
                this.f49599a = yVar.b();
                z.b(yVar);
            } else {
                yVar.f49657b = i12;
            }
            return b10;
        }
        throw new EOFException();
    }

    @Override // okio.g
    public void readFully(byte[] sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int read = read(sink, i10, sink.length - i10);
            if (read != -1) {
                i10 += read;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.g
    public int readInt() {
        if (C0() >= 4) {
            y yVar = this.f49599a;
            kotlin.jvm.internal.r.d(yVar);
            int i10 = yVar.f49657b;
            int i11 = yVar.f49658c;
            if (i11 - i10 < 4) {
                return ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            }
            byte[] bArr = yVar.f49656a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            int i14 = ((bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            int i15 = i13 + 1;
            int i16 = i14 | ((bArr[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            int i17 = i15 + 1;
            int i18 = i16 | (bArr[i15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            B0(C0() - 4);
            if (i17 == i11) {
                this.f49599a = yVar.b();
                z.b(yVar);
            } else {
                yVar.f49657b = i17;
            }
            return i18;
        }
        throw new EOFException();
    }

    @Override // okio.g
    public long readLong() {
        if (C0() >= 8) {
            y yVar = this.f49599a;
            kotlin.jvm.internal.r.d(yVar);
            int i10 = yVar.f49657b;
            int i11 = yVar.f49658c;
            if (i11 - i10 < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = yVar.f49656a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int i17 = i16 + 1;
            long j10 = ((bArr[i10] & 255) << 56) | ((bArr[i12] & 255) << 48) | ((bArr[i13] & 255) << 40) | ((bArr[i14] & 255) << 32) | ((bArr[i15] & 255) << 24) | ((bArr[i16] & 255) << 16);
            int i18 = i17 + 1;
            int i19 = i18 + 1;
            long j11 = j10 | ((bArr[i17] & 255) << 8) | (bArr[i18] & 255);
            B0(C0() - 8);
            if (i19 == i11) {
                this.f49599a = yVar.b();
                z.b(yVar);
            } else {
                yVar.f49657b = i19;
            }
            return j11;
        }
        throw new EOFException();
    }

    @Override // okio.g
    public short readShort() {
        if (C0() >= 2) {
            y yVar = this.f49599a;
            kotlin.jvm.internal.r.d(yVar);
            int i10 = yVar.f49657b;
            int i11 = yVar.f49658c;
            if (i11 - i10 < 2) {
                return (short) (((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            }
            byte[] bArr = yVar.f49656a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            int i14 = ((bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            B0(C0() - 2);
            if (i13 == i11) {
                this.f49599a = yVar.b();
                z.b(yVar);
            } else {
                yVar.f49657b = i13;
            }
            return (short) i14;
        }
        throw new EOFException();
    }

    public String s0(long j10) {
        return q0(j10, kotlin.text.e.f48076b);
    }

    public e s1(long j10) {
        y R0 = R0(8);
        byte[] bArr = R0.f49656a;
        int i10 = R0.f49658c;
        int i11 = i10 + 1;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((j10 >>> 48) & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((j10 >>> 40) & 255);
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((j10 >>> 32) & 255);
        int i15 = i14 + 1;
        bArr[i14] = (byte) ((j10 >>> 24) & 255);
        int i16 = i15 + 1;
        bArr[i15] = (byte) ((j10 >>> 16) & 255);
        int i17 = i16 + 1;
        bArr[i16] = (byte) ((j10 >>> 8) & 255);
        bArr[i17] = (byte) (j10 & 255);
        R0.f49658c = i17 + 1;
        B0(C0() + 8);
        return this;
    }

    @Override // okio.g
    public void skip(long j10) {
        while (j10 > 0) {
            y yVar = this.f49599a;
            if (yVar != null) {
                int min = (int) Math.min(j10, yVar.f49658c - yVar.f49657b);
                long j11 = min;
                B0(C0() - j11);
                j10 -= j11;
                int i10 = yVar.f49657b + min;
                yVar.f49657b = i10;
                if (i10 == yVar.f49658c) {
                    this.f49599a = yVar.b();
                    z.b(yVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.g
    public byte[] t0() {
        return Y(C0());
    }

    @Override // okio.f
    /* renamed from: t1 */
    public e writeShort(int i10) {
        y R0 = R0(2);
        byte[] bArr = R0.f49656a;
        int i11 = R0.f49658c;
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
        bArr[i12] = (byte) (i10 & LoaderCallbackInterface.INIT_FAILED);
        R0.f49658c = i12 + 1;
        B0(C0() + 2);
        return this;
    }

    @Override // okio.d0
    public e0 timeout() {
        return e0.NONE;
    }

    public String toString() {
        return G0().toString();
    }

    public final byte u(long j10) {
        okio.b.b(C0(), j10, 1L);
        y yVar = this.f49599a;
        if (yVar != null) {
            if (C0() - j10 < j10) {
                long C0 = C0();
                while (C0 > j10) {
                    yVar = yVar.f49662g;
                    kotlin.jvm.internal.r.d(yVar);
                    C0 -= yVar.f49658c - yVar.f49657b;
                }
                kotlin.jvm.internal.r.d(yVar);
                return yVar.f49656a[(int) ((yVar.f49657b + j10) - C0)];
            }
            long j11 = 0;
            while (true) {
                long j12 = (yVar.f49658c - yVar.f49657b) + j11;
                if (j12 <= j10) {
                    yVar = yVar.f49661f;
                    kotlin.jvm.internal.r.d(yVar);
                    j11 = j12;
                } else {
                    kotlin.jvm.internal.r.d(yVar);
                    return yVar.f49656a[(int) ((yVar.f49657b + j10) - j11)];
                }
            }
        } else {
            kotlin.jvm.internal.r.d(null);
            throw null;
        }
    }

    public int u0() {
        int i10;
        int i11;
        int i12;
        if (C0() != 0) {
            byte u10 = u(0L);
            boolean z10 = false;
            if ((u10 & 128) == 0) {
                i10 = u10 & Byte.MAX_VALUE;
                i12 = 0;
                i11 = 1;
            } else if ((u10 & 224) == 192) {
                i10 = u10 & 31;
                i11 = 2;
                i12 = 128;
            } else if ((u10 & 240) == 224) {
                i10 = u10 & 15;
                i11 = 3;
                i12 = 2048;
            } else if ((u10 & 248) == 240) {
                i10 = u10 & 7;
                i11 = 4;
                i12 = ImageSize.MAX_IMAGE_SIDE_DIMENSION;
            } else {
                skip(1L);
                return 65533;
            }
            long j10 = i11;
            if (C0() >= j10) {
                for (int i13 = 1; i13 < i11; i13++) {
                    long j11 = i13;
                    byte u11 = u(j11);
                    if ((u11 & 192) == 128) {
                        i10 = (i10 << 6) | (u11 & 63);
                    } else {
                        skip(j11);
                        return 65533;
                    }
                }
                skip(j10);
                if (i10 > 1114111) {
                    return 65533;
                }
                if (55296 <= i10 && i10 < 57344) {
                    z10 = true;
                }
                if (z10 || i10 < i12) {
                    return 65533;
                }
                return i10;
            }
            throw new EOFException("size < " + i11 + ": " + C0() + " (to read code point prefixed 0x" + okio.b.j(u10) + ')');
        }
        throw new EOFException();
    }

    public e u1(String string, int i10, int i11, Charset charset) {
        boolean z10;
        boolean z11;
        kotlin.jvm.internal.r.g(string, "string");
        kotlin.jvm.internal.r.g(charset, "charset");
        boolean z12 = true;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 > string.length()) {
                    z12 = false;
                }
                if (z12) {
                    if (kotlin.jvm.internal.r.b(charset, kotlin.text.e.f48076b)) {
                        return y1(string, i10, i11);
                    }
                    String substring = string.substring(i10, i11);
                    kotlin.jvm.internal.r.f(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    byte[] bytes = substring.getBytes(charset);
                    kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
                    return write(bytes, 0, bytes.length);
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
    }

    public long v(byte b10, long j10, long j11) {
        y yVar;
        int i10;
        long j12 = 0;
        boolean z10 = false;
        if (0 <= j10 && j10 <= j11) {
            z10 = true;
        }
        if (z10) {
            if (j11 > C0()) {
                j11 = C0();
            }
            if (j10 == j11 || (yVar = this.f49599a) == null) {
                return -1L;
            }
            if (C0() - j10 < j10) {
                j12 = C0();
                while (j12 > j10) {
                    yVar = yVar.f49662g;
                    kotlin.jvm.internal.r.d(yVar);
                    j12 -= yVar.f49658c - yVar.f49657b;
                }
                while (j12 < j11) {
                    byte[] bArr = yVar.f49656a;
                    int min = (int) Math.min(yVar.f49658c, (yVar.f49657b + j11) - j12);
                    i10 = (int) ((yVar.f49657b + j10) - j12);
                    while (i10 < min) {
                        if (bArr[i10] != b10) {
                            i10++;
                        }
                    }
                    j12 += yVar.f49658c - yVar.f49657b;
                    yVar = yVar.f49661f;
                    kotlin.jvm.internal.r.d(yVar);
                    j10 = j12;
                }
                return -1L;
            }
            while (true) {
                long j13 = (yVar.f49658c - yVar.f49657b) + j12;
                if (j13 > j10) {
                    break;
                }
                yVar = yVar.f49661f;
                kotlin.jvm.internal.r.d(yVar);
                j12 = j13;
            }
            while (j12 < j11) {
                byte[] bArr2 = yVar.f49656a;
                int min2 = (int) Math.min(yVar.f49658c, (yVar.f49657b + j11) - j12);
                i10 = (int) ((yVar.f49657b + j10) - j12);
                while (i10 < min2) {
                    if (bArr2[i10] != b10) {
                        i10++;
                    }
                }
                j12 += yVar.f49658c - yVar.f49657b;
                yVar = yVar.f49661f;
                kotlin.jvm.internal.r.d(yVar);
                j10 = j12;
            }
            return -1L;
            return (i10 - yVar.f49657b) + j12;
        }
        throw new IllegalArgumentException(("size=" + C0() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
    }

    @Override // okio.g
    public boolean v0() {
        if (this.f49600b == 0) {
            return true;
        }
        return false;
    }

    public e v1(String string, Charset charset) {
        kotlin.jvm.internal.r.g(string, "string");
        kotlin.jvm.internal.r.g(charset, "charset");
        return u1(string, 0, string.length(), charset);
    }

    public long w(h bytes) {
        kotlin.jvm.internal.r.g(bytes, "bytes");
        return x(bytes, 0L);
    }

    public final e w1(OutputStream out, long j10) {
        kotlin.jvm.internal.r.g(out, "out");
        okio.b.b(this.f49600b, 0L, j10);
        y yVar = this.f49599a;
        while (j10 > 0) {
            kotlin.jvm.internal.r.d(yVar);
            int min = (int) Math.min(j10, yVar.f49658c - yVar.f49657b);
            out.write(yVar.f49656a, yVar.f49657b, min);
            int i10 = yVar.f49657b + min;
            yVar.f49657b = i10;
            long j11 = min;
            this.f49600b -= j11;
            j10 -= j11;
            if (i10 == yVar.f49658c) {
                y b10 = yVar.b();
                this.f49599a = b10;
                z.b(yVar);
                yVar = b10;
            }
        }
        return this;
    }

    public long x(h bytes, long j10) {
        boolean z10;
        boolean z11;
        long j11 = j10;
        kotlin.jvm.internal.r.g(bytes, "bytes");
        if (bytes.u() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            long j12 = 0;
            if (j11 >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                y yVar = this.f49599a;
                if (yVar != null) {
                    if (C0() - j11 < j11) {
                        long C0 = C0();
                        while (C0 > j11) {
                            yVar = yVar.f49662g;
                            kotlin.jvm.internal.r.d(yVar);
                            C0 -= yVar.f49658c - yVar.f49657b;
                        }
                        byte[] k10 = bytes.k();
                        byte b10 = k10[0];
                        int u10 = bytes.u();
                        long C02 = (C0() - u10) + 1;
                        while (C0 < C02) {
                            byte[] bArr = yVar.f49656a;
                            long j13 = C0;
                            int min = (int) Math.min(yVar.f49658c, (yVar.f49657b + C02) - C0);
                            for (int i10 = (int) ((yVar.f49657b + j11) - j13); i10 < min; i10++) {
                                if (bArr[i10] == b10 && ll.a.c(yVar, i10 + 1, k10, 1, u10)) {
                                    return (i10 - yVar.f49657b) + j13;
                                }
                            }
                            C0 = j13 + (yVar.f49658c - yVar.f49657b);
                            yVar = yVar.f49661f;
                            kotlin.jvm.internal.r.d(yVar);
                            j11 = C0;
                        }
                    } else {
                        while (true) {
                            long j14 = (yVar.f49658c - yVar.f49657b) + j12;
                            if (j14 > j11) {
                                break;
                            }
                            yVar = yVar.f49661f;
                            kotlin.jvm.internal.r.d(yVar);
                            j12 = j14;
                        }
                        byte[] k11 = bytes.k();
                        byte b11 = k11[0];
                        int u11 = bytes.u();
                        long C03 = (C0() - u11) + 1;
                        while (j12 < C03) {
                            byte[] bArr2 = yVar.f49656a;
                            long j15 = C03;
                            int min2 = (int) Math.min(yVar.f49658c, (yVar.f49657b + C03) - j12);
                            for (int i11 = (int) ((yVar.f49657b + j11) - j12); i11 < min2; i11++) {
                                if (bArr2[i11] == b11 && ll.a.c(yVar, i11 + 1, k11, 1, u11)) {
                                    return (i11 - yVar.f49657b) + j12;
                                }
                            }
                            j12 += yVar.f49658c - yVar.f49657b;
                            yVar = yVar.f49661f;
                            kotlin.jvm.internal.r.d(yVar);
                            j11 = j12;
                            C03 = j15;
                        }
                    }
                }
                return -1L;
            }
            throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
        }
        throw new IllegalArgumentException("bytes is empty".toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x009b, code lost:
        B0(C0() - r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a4, code lost:
        if (r2 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a8, code lost:
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
        if (r1 >= r14) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b3, code lost:
        if (C0() == 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b5, code lost:
        if (r2 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b7, code lost:
        r1 = "Expected a digit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ba, code lost:
        r1 = "Expected a digit or '-'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00df, code lost:
        throw new java.lang.NumberFormatException(r1 + " but was 0x" + okio.b.j(u(0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e5, code lost:
        throw new java.io.EOFException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e6, code lost:
        if (r2 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ea, code lost:
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
        return r8;
     */
    @Override // okio.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long x0() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.e.x0():long");
    }

    @Override // okio.f
    /* renamed from: x1 */
    public e Q(String string) {
        kotlin.jvm.internal.r.g(string, "string");
        return y1(string, 0, string.length());
    }

    public long y(h targetBytes) {
        kotlin.jvm.internal.r.g(targetBytes, "targetBytes");
        return T(targetBytes, 0L);
    }

    public e y1(String string, int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        char charAt;
        char c10;
        boolean z13;
        kotlin.jvm.internal.r.g(string, "string");
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 <= string.length()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    while (i10 < i11) {
                        char charAt2 = string.charAt(i10);
                        if (charAt2 < 128) {
                            y R0 = R0(1);
                            byte[] bArr = R0.f49656a;
                            int i12 = R0.f49658c - i10;
                            int min = Math.min(i11, 8192 - i12);
                            int i13 = i10 + 1;
                            bArr[i10 + i12] = (byte) charAt2;
                            while (true) {
                                i10 = i13;
                                if (i10 >= min || (charAt = string.charAt(i10)) >= 128) {
                                    break;
                                }
                                i13 = i10 + 1;
                                bArr[i10 + i12] = (byte) charAt;
                            }
                            int i14 = R0.f49658c;
                            int i15 = (i12 + i10) - i14;
                            R0.f49658c = i14 + i15;
                            B0(C0() + i15);
                        } else {
                            if (charAt2 < 2048) {
                                y R02 = R0(2);
                                byte[] bArr2 = R02.f49656a;
                                int i16 = R02.f49658c;
                                bArr2[i16] = (byte) ((charAt2 >> 6) | 192);
                                bArr2[i16 + 1] = (byte) ((charAt2 & '?') | 128);
                                R02.f49658c = i16 + 2;
                                B0(C0() + 2);
                            } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                                int i17 = i10 + 1;
                                if (i17 < i11) {
                                    c10 = string.charAt(i17);
                                } else {
                                    c10 = 0;
                                }
                                if (charAt2 <= 56319) {
                                    if (56320 <= c10 && c10 < 57344) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        int i18 = (((charAt2 & 1023) << 10) | (c10 & 1023)) + ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                                        y R03 = R0(4);
                                        byte[] bArr3 = R03.f49656a;
                                        int i19 = R03.f49658c;
                                        bArr3[i19] = (byte) ((i18 >> 18) | 240);
                                        bArr3[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                                        bArr3[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                                        bArr3[i19 + 3] = (byte) ((i18 & 63) | 128);
                                        R03.f49658c = i19 + 4;
                                        B0(C0() + 4);
                                        i10 += 2;
                                    }
                                }
                                writeByte(63);
                                i10 = i17;
                            } else {
                                y R04 = R0(3);
                                byte[] bArr4 = R04.f49656a;
                                int i20 = R04.f49658c;
                                bArr4[i20] = (byte) ((charAt2 >> '\f') | 224);
                                bArr4[i20 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                                bArr4[i20 + 2] = (byte) ((charAt2 & '?') | 128);
                                R04.f49658c = i20 + 3;
                                B0(C0() + 3);
                            }
                            i10++;
                        }
                    }
                    return this;
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
    }

    public e z1(int i10) {
        if (i10 < 128) {
            writeByte(i10);
        } else if (i10 < 2048) {
            y R0 = R0(2);
            byte[] bArr = R0.f49656a;
            int i11 = R0.f49658c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            R0.f49658c = i11 + 2;
            B0(C0() + 2);
        } else {
            boolean z10 = false;
            if (55296 <= i10 && i10 < 57344) {
                z10 = true;
            }
            if (z10) {
                writeByte(63);
            } else if (i10 < 65536) {
                y R02 = R0(3);
                byte[] bArr2 = R02.f49656a;
                int i12 = R02.f49658c;
                bArr2[i12] = (byte) ((i10 >> 12) | 224);
                bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
                bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
                R02.f49658c = i12 + 3;
                B0(C0() + 3);
            } else if (i10 <= 1114111) {
                y R03 = R0(4);
                byte[] bArr3 = R03.f49656a;
                int i13 = R03.f49658c;
                bArr3[i13] = (byte) ((i10 >> 18) | 240);
                bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
                R03.f49658c = i13 + 4;
                B0(C0() + 4);
            } else {
                throw new IllegalArgumentException("Unexpected code point: 0x" + okio.b.k(i10));
            }
        }
        return this;
    }

    /* compiled from: Buffer.kt */
    /* loaded from: classes5.dex */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(e.this.C0(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (e.this.C0() > 0) {
                return e.this.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            return -1;
        }

        public String toString() {
            return e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i10, int i11) {
            kotlin.jvm.internal.r.g(sink, "sink");
            return e.this.read(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.r.g(source, "source");
        int remaining = source.remaining();
        int i10 = remaining;
        while (i10 > 0) {
            y R0 = R0(1);
            int min = Math.min(i10, 8192 - R0.f49658c);
            source.get(R0.f49656a, R0.f49658c, min);
            i10 -= min;
            R0.f49658c += min;
        }
        this.f49600b += remaining;
        return remaining;
    }

    public int read(byte[] sink, int i10, int i11) {
        kotlin.jvm.internal.r.g(sink, "sink");
        okio.b.b(sink.length, i10, i11);
        y yVar = this.f49599a;
        if (yVar == null) {
            return -1;
        }
        int min = Math.min(i11, yVar.f49658c - yVar.f49657b);
        byte[] bArr = yVar.f49656a;
        int i12 = yVar.f49657b;
        yj.i.d(bArr, sink, i10, i12, i12 + min);
        yVar.f49657b += min;
        B0(C0() - min);
        if (yVar.f49657b == yVar.f49658c) {
            this.f49599a = yVar.b();
            z.b(yVar);
        }
        return min;
    }

    @Override // okio.b0
    public void write(e source, long j10) {
        y yVar;
        y yVar2;
        kotlin.jvm.internal.r.g(source, "source");
        if (source != this) {
            okio.b.b(source.C0(), 0L, j10);
            while (j10 > 0) {
                y yVar3 = source.f49599a;
                kotlin.jvm.internal.r.d(yVar3);
                int i10 = yVar3.f49658c;
                kotlin.jvm.internal.r.d(source.f49599a);
                if (j10 < i10 - yVar.f49657b) {
                    y yVar4 = this.f49599a;
                    if (yVar4 != null) {
                        kotlin.jvm.internal.r.d(yVar4);
                        yVar2 = yVar4.f49662g;
                    } else {
                        yVar2 = null;
                    }
                    if (yVar2 != null && yVar2.f49660e) {
                        if ((yVar2.f49658c + j10) - (yVar2.f49659d ? 0 : yVar2.f49657b) <= 8192) {
                            y yVar5 = source.f49599a;
                            kotlin.jvm.internal.r.d(yVar5);
                            yVar5.g(yVar2, (int) j10);
                            source.B0(source.C0() - j10);
                            B0(C0() + j10);
                            return;
                        }
                    }
                    y yVar6 = source.f49599a;
                    kotlin.jvm.internal.r.d(yVar6);
                    source.f49599a = yVar6.e((int) j10);
                }
                y yVar7 = source.f49599a;
                kotlin.jvm.internal.r.d(yVar7);
                long j11 = yVar7.f49658c - yVar7.f49657b;
                source.f49599a = yVar7.b();
                y yVar8 = this.f49599a;
                if (yVar8 == null) {
                    this.f49599a = yVar7;
                    yVar7.f49662g = yVar7;
                    yVar7.f49661f = yVar7;
                } else {
                    kotlin.jvm.internal.r.d(yVar8);
                    y yVar9 = yVar8.f49662g;
                    kotlin.jvm.internal.r.d(yVar9);
                    yVar9.c(yVar7).a();
                }
                source.B0(source.C0() - j11);
                B0(C0() + j11);
                j10 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // okio.d0
    public long read(e sink, long j10) {
        kotlin.jvm.internal.r.g(sink, "sink");
        if (j10 >= 0) {
            if (C0() == 0) {
                return -1L;
            }
            if (j10 > C0()) {
                j10 = C0();
            }
            sink.write(this, j10);
            return j10;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }

    public e b() {
        return this;
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.f, okio.b0, java.io.Flushable
    public void flush() {
    }

    @Override // okio.f
    /* renamed from: s */
    public e H() {
        return this;
    }

    @Override // okio.f
    /* renamed from: t */
    public e M() {
        return this;
    }

    @Override // okio.g, okio.f
    public e z() {
        return this;
    }
}
