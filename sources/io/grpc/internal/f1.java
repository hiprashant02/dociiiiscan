package io.grpc.internal;

import io.grpc.Status;
import io.grpc.k;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
/* compiled from: MessageFramer.java */
/* loaded from: classes5.dex */
public class f1 implements n0 {

    /* renamed from: a  reason: collision with root package name */
    private final d f45724a;

    /* renamed from: c  reason: collision with root package name */
    private i2 f45726c;

    /* renamed from: h  reason: collision with root package name */
    private final j2 f45731h;

    /* renamed from: i  reason: collision with root package name */
    private final b2 f45732i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f45733j;

    /* renamed from: k  reason: collision with root package name */
    private int f45734k;

    /* renamed from: m  reason: collision with root package name */
    private long f45736m;

    /* renamed from: b  reason: collision with root package name */
    private int f45725b = -1;

    /* renamed from: d  reason: collision with root package name */
    private io.grpc.m f45727d = k.b.f46247a;

    /* renamed from: e  reason: collision with root package name */
    private boolean f45728e = true;

    /* renamed from: f  reason: collision with root package name */
    private final c f45729f = new c();

    /* renamed from: g  reason: collision with root package name */
    private final ByteBuffer f45730g = ByteBuffer.allocate(5);

    /* renamed from: l  reason: collision with root package name */
    private int f45735l = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MessageFramer.java */
    /* loaded from: classes5.dex */
    public class c extends OutputStream {
        private c() {
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            write(new byte[]{(byte) i10}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            f1.this.n(bArr, i10, i11);
        }
    }

    /* compiled from: MessageFramer.java */
    /* loaded from: classes5.dex */
    public interface d {
        void p(i2 i2Var, boolean z10, boolean z11, int i10);
    }

    public f1(d dVar, j2 j2Var, b2 b2Var) {
        this.f45724a = (d) com.google.common.base.o.o(dVar, "sink");
        this.f45731h = (j2) com.google.common.base.o.o(j2Var, "bufferAllocator");
        this.f45732i = (b2) com.google.common.base.o.o(b2Var, "statsTraceCtx");
    }

    private void f(boolean z10, boolean z11) {
        i2 i2Var = this.f45726c;
        this.f45726c = null;
        this.f45724a.p(i2Var, z10, z11, this.f45734k);
        this.f45734k = 0;
    }

    private int g(InputStream inputStream) {
        if (!(inputStream instanceof io.grpc.j0) && !(inputStream instanceof ByteArrayInputStream)) {
            return -1;
        }
        return inputStream.available();
    }

    private void h() {
        i2 i2Var = this.f45726c;
        if (i2Var != null) {
            i2Var.release();
            this.f45726c = null;
        }
    }

    private void j() {
        if (!isClosed()) {
            return;
        }
        throw new IllegalStateException("Framer already closed");
    }

    private void k(b bVar, boolean z10) {
        int A = bVar.A();
        this.f45730g.clear();
        this.f45730g.put(z10 ? (byte) 1 : (byte) 0).putInt(A);
        i2 a10 = this.f45731h.a(5);
        a10.write(this.f45730g.array(), 0, this.f45730g.position());
        if (A == 0) {
            this.f45726c = a10;
            return;
        }
        this.f45724a.p(a10, false, false, this.f45734k - 1);
        this.f45734k = 1;
        List list = bVar.f45737a;
        for (int i10 = 0; i10 < list.size() - 1; i10++) {
            this.f45724a.p((i2) list.get(i10), false, false, 0);
        }
        this.f45726c = (i2) list.get(list.size() - 1);
        this.f45736m = A;
    }

    private int l(InputStream inputStream, int i10) {
        b bVar = new b();
        OutputStream c10 = this.f45727d.c(bVar);
        try {
            int o10 = o(inputStream, c10);
            c10.close();
            int i11 = this.f45725b;
            if (i11 >= 0 && o10 > i11) {
                throw Status.f45248o.q(String.format("message too large %d > %d", Integer.valueOf(o10), Integer.valueOf(this.f45725b))).d();
            }
            k(bVar, true);
            return o10;
        } catch (Throwable th2) {
            c10.close();
            throw th2;
        }
    }

    private int m(InputStream inputStream, int i10) {
        int i11 = this.f45725b;
        if (i11 >= 0 && i10 > i11) {
            throw Status.f45248o.q(String.format("message too large %d > %d", Integer.valueOf(i10), Integer.valueOf(this.f45725b))).d();
        }
        this.f45730g.clear();
        this.f45730g.put((byte) 0).putInt(i10);
        if (this.f45726c == null) {
            this.f45726c = this.f45731h.a(this.f45730g.position() + i10);
        }
        n(this.f45730g.array(), 0, this.f45730g.position());
        return o(inputStream, this.f45729f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            i2 i2Var = this.f45726c;
            if (i2Var != null && i2Var.a() == 0) {
                f(false, false);
            }
            if (this.f45726c == null) {
                this.f45726c = this.f45731h.a(i11);
            }
            int min = Math.min(i11, this.f45726c.a());
            this.f45726c.write(bArr, i10, min);
            i10 += min;
            i11 -= min;
        }
    }

    private static int o(InputStream inputStream, OutputStream outputStream) {
        boolean z10;
        if (inputStream instanceof io.grpc.t) {
            return ((io.grpc.t) inputStream).b(outputStream);
        }
        long b10 = com.google.common.io.a.b(inputStream, outputStream);
        if (b10 <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.i(z10, "Message size overflow: %s", b10);
        return (int) b10;
    }

    private int p(InputStream inputStream, int i10) {
        if (i10 != -1) {
            this.f45736m = i10;
            return m(inputStream, i10);
        }
        b bVar = new b();
        int o10 = o(inputStream, bVar);
        int i11 = this.f45725b;
        if (i11 >= 0 && o10 > i11) {
            throw Status.f45248o.q(String.format("message too large %d > %d", Integer.valueOf(o10), Integer.valueOf(this.f45725b))).d();
        }
        k(bVar, false);
        return o10;
    }

    @Override // io.grpc.internal.n0
    public void b(InputStream inputStream) {
        boolean z10;
        int p10;
        j();
        this.f45734k++;
        int i10 = this.f45735l + 1;
        this.f45735l = i10;
        this.f45736m = 0L;
        this.f45732i.i(i10);
        if (this.f45728e && this.f45727d != k.b.f46247a) {
            z10 = true;
        } else {
            z10 = false;
        }
        try {
            int g10 = g(inputStream);
            if (g10 != 0 && z10) {
                p10 = l(inputStream, g10);
            } else {
                p10 = p(inputStream, g10);
            }
            if (g10 != -1 && p10 != g10) {
                throw Status.f45253t.q(String.format("Message length inaccurate %s != %s", Integer.valueOf(p10), Integer.valueOf(g10))).d();
            }
            long j10 = p10;
            this.f45732i.k(j10);
            this.f45732i.l(this.f45736m);
            this.f45732i.j(this.f45735l, this.f45736m, j10);
        } catch (IOException e10) {
            throw Status.f45253t.q("Failed to frame message").p(e10).d();
        } catch (RuntimeException e11) {
            throw Status.f45253t.q("Failed to frame message").p(e11).d();
        }
    }

    @Override // io.grpc.internal.n0
    public void close() {
        if (!isClosed()) {
            this.f45733j = true;
            i2 i2Var = this.f45726c;
            if (i2Var != null && i2Var.A() == 0) {
                h();
            }
            f(true, true);
        }
    }

    @Override // io.grpc.internal.n0
    public void d(int i10) {
        boolean z10;
        if (this.f45725b == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "max size already set");
        this.f45725b = i10;
    }

    @Override // io.grpc.internal.n0
    public void flush() {
        i2 i2Var = this.f45726c;
        if (i2Var != null && i2Var.A() > 0) {
            f(false, true);
        }
    }

    @Override // io.grpc.internal.n0
    /* renamed from: i */
    public f1 a(io.grpc.m mVar) {
        this.f45727d = (io.grpc.m) com.google.common.base.o.o(mVar, "Can't pass an empty compressor");
        return this;
    }

    @Override // io.grpc.internal.n0
    public boolean isClosed() {
        return this.f45733j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MessageFramer.java */
    /* loaded from: classes5.dex */
    public final class b extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private final List<i2> f45737a;

        /* renamed from: b  reason: collision with root package name */
        private i2 f45738b;

        private b() {
            this.f45737a = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int A() {
            int i10 = 0;
            for (i2 i2Var : this.f45737a) {
                i10 += i2Var.A();
            }
            return i10;
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            i2 i2Var = this.f45738b;
            if (i2Var != null && i2Var.a() > 0) {
                this.f45738b.b((byte) i10);
            } else {
                write(new byte[]{(byte) i10}, 0, 1);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            if (this.f45738b == null) {
                i2 a10 = f1.this.f45731h.a(i11);
                this.f45738b = a10;
                this.f45737a.add(a10);
            }
            while (i11 > 0) {
                int min = Math.min(i11, this.f45738b.a());
                if (min == 0) {
                    i2 a11 = f1.this.f45731h.a(Math.max(i11, this.f45738b.A() * 2));
                    this.f45738b = a11;
                    this.f45737a.add(a11);
                } else {
                    this.f45738b.write(bArr, i10, min);
                    i10 += min;
                    i11 -= min;
                }
            }
        }
    }
}
