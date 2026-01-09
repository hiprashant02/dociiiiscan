package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
/* compiled from: GzipSource.kt */
/* loaded from: classes5.dex */
public final class n implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private byte f49624a;

    /* renamed from: b  reason: collision with root package name */
    private final x f49625b;

    /* renamed from: c  reason: collision with root package name */
    private final Inflater f49626c;

    /* renamed from: d  reason: collision with root package name */
    private final o f49627d;

    /* renamed from: e  reason: collision with root package name */
    private final CRC32 f49628e;

    public n(d0 source) {
        kotlin.jvm.internal.r.g(source, "source");
        x xVar = new x(source);
        this.f49625b = xVar;
        Inflater inflater = new Inflater(true);
        this.f49626c = inflater;
        this.f49627d = new o((g) xVar, inflater);
        this.f49628e = new CRC32();
    }

    private final void b(String str, int i10, int i11) {
        if (i11 == i10) {
            return;
        }
        String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3));
        kotlin.jvm.internal.r.f(format, "format(this, *args)");
        throw new IOException(format);
    }

    private final void c() {
        boolean z10;
        boolean z11;
        boolean z12;
        this.f49625b.e0(10L);
        byte u10 = this.f49625b.f49652b.u(3L);
        boolean z13 = true;
        if (((u10 >> 1) & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f(this.f49625b.f49652b, 0L, 10L);
        }
        b("ID1ID2", 8075, this.f49625b.readShort());
        this.f49625b.skip(8L);
        if (((u10 >> 2) & 1) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            this.f49625b.e0(2L);
            if (z10) {
                f(this.f49625b.f49652b, 0L, 2L);
            }
            long o02 = this.f49625b.f49652b.o0() & 65535;
            this.f49625b.e0(o02);
            if (z10) {
                f(this.f49625b.f49652b, 0L, o02);
            }
            this.f49625b.skip(o02);
        }
        if (((u10 >> 3) & 1) == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            long b10 = this.f49625b.b((byte) 0);
            if (b10 != -1) {
                if (z10) {
                    f(this.f49625b.f49652b, 0L, b10 + 1);
                }
                this.f49625b.skip(b10 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((u10 >> 4) & 1) != 1) {
            z13 = false;
        }
        if (z13) {
            long b11 = this.f49625b.b((byte) 0);
            if (b11 != -1) {
                if (z10) {
                    f(this.f49625b.f49652b, 0L, b11 + 1);
                }
                this.f49625b.skip(b11 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z10) {
            b("FHCRC", this.f49625b.k(), (short) this.f49628e.getValue());
            this.f49628e.reset();
        }
    }

    private final void d() {
        b("CRC", this.f49625b.f(), (int) this.f49628e.getValue());
        b("ISIZE", this.f49625b.f(), (int) this.f49626c.getBytesWritten());
    }

    private final void f(e eVar, long j10, long j11) {
        int i10;
        y yVar = eVar.f49599a;
        kotlin.jvm.internal.r.d(yVar);
        while (true) {
            int i11 = yVar.f49658c;
            int i12 = yVar.f49657b;
            if (j10 < i11 - i12) {
                break;
            }
            j10 -= i11 - i12;
            yVar = yVar.f49661f;
            kotlin.jvm.internal.r.d(yVar);
        }
        while (j11 > 0) {
            int min = (int) Math.min(yVar.f49658c - i10, j11);
            this.f49628e.update(yVar.f49656a, (int) (yVar.f49657b + j10), min);
            j11 -= min;
            yVar = yVar.f49661f;
            kotlin.jvm.internal.r.d(yVar);
            j10 = 0;
        }
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f49627d.close();
    }

    @Override // okio.d0
    public long read(e sink, long j10) {
        boolean z10;
        kotlin.jvm.internal.r.g(sink, "sink");
        int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 == 0) {
                return 0L;
            }
            if (this.f49624a == 0) {
                c();
                this.f49624a = (byte) 1;
            }
            if (this.f49624a == 1) {
                long C0 = sink.C0();
                long read = this.f49627d.read(sink, j10);
                if (read != -1) {
                    f(sink, C0, read);
                    return read;
                }
                this.f49624a = (byte) 2;
            }
            if (this.f49624a == 2) {
                d();
                this.f49624a = (byte) 3;
                if (!this.f49625b.v0()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f49625b.timeout();
    }
}
