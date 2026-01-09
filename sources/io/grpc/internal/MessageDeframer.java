package io.grpc.internal;

import io.grpc.Status;
import io.grpc.internal.d2;
import io.grpc.k;
import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.DataFormatException;
/* loaded from: classes5.dex */
public class MessageDeframer implements Closeable, x {

    /* renamed from: a  reason: collision with root package name */
    private b f45529a;

    /* renamed from: b  reason: collision with root package name */
    private int f45530b;

    /* renamed from: c  reason: collision with root package name */
    private final b2 f45531c;

    /* renamed from: d  reason: collision with root package name */
    private final h2 f45532d;

    /* renamed from: e  reason: collision with root package name */
    private io.grpc.r f45533e;

    /* renamed from: f  reason: collision with root package name */
    private GzipInflatingBuffer f45534f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f45535g;

    /* renamed from: h  reason: collision with root package name */
    private int f45536h;

    /* renamed from: k  reason: collision with root package name */
    private boolean f45539k;

    /* renamed from: l  reason: collision with root package name */
    private t f45540l;

    /* renamed from: n  reason: collision with root package name */
    private long f45542n;

    /* renamed from: q  reason: collision with root package name */
    private int f45545q;

    /* renamed from: i  reason: collision with root package name */
    private State f45537i = State.HEADER;

    /* renamed from: j  reason: collision with root package name */
    private int f45538j = 5;

    /* renamed from: m  reason: collision with root package name */
    private t f45541m = new t();

    /* renamed from: o  reason: collision with root package name */
    private boolean f45543o = false;

    /* renamed from: p  reason: collision with root package name */
    private int f45544p = -1;

    /* renamed from: r  reason: collision with root package name */
    private boolean f45546r = false;

    /* renamed from: s  reason: collision with root package name */
    private volatile boolean f45547s = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public enum State {
        HEADER,
        BODY
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f45548a;

        static {
            int[] iArr = new int[State.values().length];
            f45548a = iArr;
            try {
                iArr[State.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45548a[State.BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface b {
        void a(d2.a aVar);

        void b(int i10);

        void c(Throwable th2);

        void d(boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class c implements d2.a {

        /* renamed from: a  reason: collision with root package name */
        private InputStream f45549a;

        /* synthetic */ c(InputStream inputStream, a aVar) {
            this(inputStream);
        }

        @Override // io.grpc.internal.d2.a
        public InputStream next() {
            InputStream inputStream = this.f45549a;
            this.f45549a = null;
            return inputStream;
        }

        private c(InputStream inputStream) {
            this.f45549a = inputStream;
        }
    }

    public MessageDeframer(b bVar, io.grpc.r rVar, int i10, b2 b2Var, h2 h2Var) {
        this.f45529a = (b) com.google.common.base.o.o(bVar, "sink");
        this.f45533e = (io.grpc.r) com.google.common.base.o.o(rVar, "decompressor");
        this.f45530b = i10;
        this.f45531c = (b2) com.google.common.base.o.o(b2Var, "statsTraceCtx");
        this.f45532d = (h2) com.google.common.base.o.o(h2Var, "transportTracer");
    }

    private void n() {
        if (this.f45543o) {
            return;
        }
        this.f45543o = true;
        while (true) {
            try {
                if (this.f45547s || this.f45542n <= 0 || !w()) {
                    break;
                }
                int i10 = a.f45548a[this.f45537i.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        u();
                        this.f45542n--;
                    } else {
                        throw new AssertionError("Invalid state: " + this.f45537i);
                    }
                } else {
                    v();
                }
            } finally {
                this.f45543o = false;
            }
        }
        if (this.f45547s) {
            close();
            return;
        }
        if (this.f45546r && t()) {
            close();
        }
    }

    private InputStream q() {
        io.grpc.r rVar = this.f45533e;
        if (rVar != k.b.f46247a) {
            try {
                return new d(rVar.b(p1.c(this.f45540l, true)), this.f45530b, this.f45531c);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
        throw Status.f45253t.q("Can't decode compressed gRPC message as compression not configured").d();
    }

    private InputStream r() {
        this.f45531c.f(this.f45540l.A());
        return p1.c(this.f45540l, true);
    }

    private boolean s() {
        if (!isClosed() && !this.f45546r) {
            return false;
        }
        return true;
    }

    private boolean t() {
        GzipInflatingBuffer gzipInflatingBuffer = this.f45534f;
        if (gzipInflatingBuffer != null) {
            return gzipInflatingBuffer.T();
        }
        if (this.f45541m.A() == 0) {
            return true;
        }
        return false;
    }

    private void u() {
        InputStream r10;
        this.f45531c.e(this.f45544p, this.f45545q, -1L);
        this.f45545q = 0;
        if (this.f45539k) {
            r10 = q();
        } else {
            r10 = r();
        }
        this.f45540l = null;
        this.f45529a.a(new c(r10, null));
        this.f45537i = State.HEADER;
        this.f45538j = 5;
    }

    private void v() {
        boolean z10;
        int readUnsignedByte = this.f45540l.readUnsignedByte();
        if ((readUnsignedByte & 254) == 0) {
            if ((readUnsignedByte & 1) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f45539k = z10;
            int readInt = this.f45540l.readInt();
            this.f45538j = readInt;
            if (readInt >= 0 && readInt <= this.f45530b) {
                int i10 = this.f45544p + 1;
                this.f45544p = i10;
                this.f45531c.d(i10);
                this.f45532d.d();
                this.f45537i = State.BODY;
                return;
            }
            throw Status.f45248o.q(String.format("gRPC message exceeds maximum size %d: %d", Integer.valueOf(this.f45530b), Integer.valueOf(this.f45538j))).d();
        }
        throw Status.f45253t.q("gRPC frame header malformed: reserved bits not zero").d();
    }

    private boolean w() {
        int i10;
        int i11 = 0;
        try {
            if (this.f45540l == null) {
                this.f45540l = new t();
            }
            int i12 = 0;
            i10 = 0;
            while (true) {
                try {
                    int A = this.f45538j - this.f45540l.A();
                    if (A > 0) {
                        if (this.f45534f != null) {
                            try {
                                byte[] bArr = this.f45535g;
                                if (bArr == null || this.f45536h == bArr.length) {
                                    this.f45535g = new byte[Math.min(A, 2097152)];
                                    this.f45536h = 0;
                                }
                                int x10 = this.f45534f.x(this.f45535g, this.f45536h, Math.min(A, this.f45535g.length - this.f45536h));
                                i12 += this.f45534f.t();
                                i10 += this.f45534f.u();
                                if (x10 == 0) {
                                    if (i12 > 0) {
                                        this.f45529a.b(i12);
                                        if (this.f45537i == State.BODY) {
                                            if (this.f45534f != null) {
                                                this.f45531c.g(i10);
                                                this.f45545q += i10;
                                            } else {
                                                this.f45531c.g(i12);
                                                this.f45545q += i12;
                                            }
                                        }
                                    }
                                    return false;
                                }
                                this.f45540l.c(p1.f(this.f45535g, this.f45536h, x10));
                                this.f45536h += x10;
                            } catch (IOException e10) {
                                throw new RuntimeException(e10);
                            } catch (DataFormatException e11) {
                                throw new RuntimeException(e11);
                            }
                        } else if (this.f45541m.A() == 0) {
                            if (i12 > 0) {
                                this.f45529a.b(i12);
                                if (this.f45537i == State.BODY) {
                                    if (this.f45534f != null) {
                                        this.f45531c.g(i10);
                                        this.f45545q += i10;
                                    } else {
                                        this.f45531c.g(i12);
                                        this.f45545q += i12;
                                    }
                                }
                            }
                            return false;
                        } else {
                            int min = Math.min(A, this.f45541m.A());
                            i12 += min;
                            this.f45540l.c(this.f45541m.J(min));
                        }
                    } else if (i12 > 0) {
                        this.f45529a.b(i12);
                        if (this.f45537i == State.BODY) {
                            if (this.f45534f != null) {
                                this.f45531c.g(i10);
                                this.f45545q += i10;
                                return true;
                            }
                            this.f45531c.g(i12);
                            this.f45545q += i12;
                            return true;
                        }
                        return true;
                    } else {
                        return true;
                    }
                } catch (Throwable th2) {
                    int i13 = i12;
                    th = th2;
                    i11 = i13;
                    if (i11 > 0) {
                        this.f45529a.b(i11);
                        if (this.f45537i == State.BODY) {
                            if (this.f45534f != null) {
                                this.f45531c.g(i10);
                                this.f45545q += i10;
                            } else {
                                this.f45531c.g(i11);
                                this.f45545q += i11;
                            }
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            i10 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T() {
        this.f45547s = true;
    }

    @Override // io.grpc.internal.x
    public void b(int i10) {
        boolean z10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.e(z10, "numMessages must be > 0");
        if (isClosed()) {
            return;
        }
        this.f45542n += i10;
        n();
    }

    @Override // io.grpc.internal.x
    public void c(int i10) {
        this.f45530b = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, io.grpc.internal.x
    public void close() {
        boolean z10;
        if (isClosed()) {
            return;
        }
        t tVar = this.f45540l;
        boolean z11 = true;
        if (tVar != null && tVar.A() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        try {
            GzipInflatingBuffer gzipInflatingBuffer = this.f45534f;
            if (gzipInflatingBuffer != null) {
                if (!z10 && !gzipInflatingBuffer.v()) {
                    z11 = false;
                }
                this.f45534f.close();
                z10 = z11;
            }
            t tVar2 = this.f45541m;
            if (tVar2 != null) {
                tVar2.close();
            }
            t tVar3 = this.f45540l;
            if (tVar3 != null) {
                tVar3.close();
            }
            this.f45534f = null;
            this.f45541m = null;
            this.f45540l = null;
            this.f45529a.d(z10);
        } catch (Throwable th2) {
            this.f45534f = null;
            this.f45541m = null;
            this.f45540l = null;
            throw th2;
        }
    }

    @Override // io.grpc.internal.x
    public void d(io.grpc.r rVar) {
        boolean z10;
        if (this.f45534f == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "Already set full stream decompressor");
        this.f45533e = (io.grpc.r) com.google.common.base.o.o(rVar, "Can't pass an empty decompressor");
    }

    @Override // io.grpc.internal.x
    public void f(o1 o1Var) {
        com.google.common.base.o.o(o1Var, "data");
        boolean z10 = true;
        try {
            if (!s()) {
                GzipInflatingBuffer gzipInflatingBuffer = this.f45534f;
                if (gzipInflatingBuffer != null) {
                    gzipInflatingBuffer.r(o1Var);
                } else {
                    this.f45541m.c(o1Var);
                }
                z10 = false;
                n();
            }
        } finally {
            if (z10) {
                o1Var.close();
            }
        }
    }

    public boolean isClosed() {
        if (this.f45541m == null && this.f45534f == null) {
            return true;
        }
        return false;
    }

    @Override // io.grpc.internal.x
    public void k() {
        if (isClosed()) {
            return;
        }
        if (t()) {
            close();
        } else {
            this.f45546r = true;
        }
    }

    public void x(GzipInflatingBuffer gzipInflatingBuffer) {
        boolean z10;
        boolean z11 = true;
        if (this.f45533e == k.b.f46247a) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "per-message decompressor already set");
        if (this.f45534f != null) {
            z11 = false;
        }
        com.google.common.base.o.u(z11, "full stream decompressor already set");
        this.f45534f = (GzipInflatingBuffer) com.google.common.base.o.o(gzipInflatingBuffer, "Can't pass a null full stream decompressor");
        this.f45541m = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(b bVar) {
        this.f45529a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static final class d extends FilterInputStream {

        /* renamed from: a  reason: collision with root package name */
        private final int f45550a;

        /* renamed from: b  reason: collision with root package name */
        private final b2 f45551b;

        /* renamed from: c  reason: collision with root package name */
        private long f45552c;

        /* renamed from: d  reason: collision with root package name */
        private long f45553d;

        /* renamed from: e  reason: collision with root package name */
        private long f45554e;

        d(InputStream inputStream, int i10, b2 b2Var) {
            super(inputStream);
            this.f45554e = -1L;
            this.f45550a = i10;
            this.f45551b = b2Var;
        }

        private void b() {
            long j10 = this.f45553d;
            long j11 = this.f45552c;
            if (j10 > j11) {
                this.f45551b.f(j10 - j11);
                this.f45552c = this.f45553d;
            }
        }

        private void c() {
            long j10 = this.f45553d;
            int i10 = this.f45550a;
            if (j10 <= i10) {
                return;
            }
            throw Status.f45248o.q(String.format("Decompressed gRPC message exceeds maximum size %d", Integer.valueOf(i10))).d();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i10) {
            ((FilterInputStream) this).in.mark(i10);
            this.f45554e = this.f45553d;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            int read = ((FilterInputStream) this).in.read();
            if (read != -1) {
                this.f45553d++;
            }
            c();
            b();
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() {
            if (((FilterInputStream) this).in.markSupported()) {
                if (this.f45554e != -1) {
                    ((FilterInputStream) this).in.reset();
                    this.f45553d = this.f45554e;
                } else {
                    throw new IOException("Mark not set");
                }
            } else {
                throw new IOException("Mark not supported");
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j10) {
            long skip = ((FilterInputStream) this).in.skip(j10);
            this.f45553d += skip;
            c();
            b();
            return skip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            int read = ((FilterInputStream) this).in.read(bArr, i10, i11);
            if (read != -1) {
                this.f45553d += read;
            }
            c();
            b();
            return read;
        }
    }
}
