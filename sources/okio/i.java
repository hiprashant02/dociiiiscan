package okio;

import java.io.IOException;
import java.util.zip.Deflater;
/* compiled from: DeflaterSink.kt */
/* loaded from: classes5.dex */
public final class i implements b0 {

    /* renamed from: a  reason: collision with root package name */
    private final f f49615a;

    /* renamed from: b  reason: collision with root package name */
    private final Deflater f49616b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49617c;

    public i(f sink, Deflater deflater) {
        kotlin.jvm.internal.r.g(sink, "sink");
        kotlin.jvm.internal.r.g(deflater, "deflater");
        this.f49615a = sink;
        this.f49616b = deflater;
    }

    private final void b(boolean z10) {
        y R0;
        int deflate;
        e z11 = this.f49615a.z();
        while (true) {
            R0 = z11.R0(1);
            if (z10) {
                try {
                    Deflater deflater = this.f49616b;
                    byte[] bArr = R0.f49656a;
                    int i10 = R0.f49658c;
                    deflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.f49616b;
                byte[] bArr2 = R0.f49656a;
                int i11 = R0.f49658c;
                deflate = deflater2.deflate(bArr2, i11, 8192 - i11);
            }
            if (deflate > 0) {
                R0.f49658c += deflate;
                z11.B0(z11.C0() + deflate);
                this.f49615a.M();
            } else if (this.f49616b.needsInput()) {
                break;
            }
        }
        if (R0.f49657b == R0.f49658c) {
            z11.f49599a = R0.b();
            z.b(R0);
        }
    }

    public final void c() {
        this.f49616b.finish();
        b(false);
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f49617c) {
            return;
        }
        try {
            c();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f49616b.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.f49615a.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.f49617c = true;
        if (th == null) {
            return;
        }
        throw th;
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() {
        b(true);
        this.f49615a.flush();
    }

    @Override // okio.b0
    public e0 timeout() {
        return this.f49615a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f49615a + ')';
    }

    @Override // okio.b0
    public void write(e source, long j10) {
        kotlin.jvm.internal.r.g(source, "source");
        b.b(source.C0(), 0L, j10);
        while (j10 > 0) {
            y yVar = source.f49599a;
            kotlin.jvm.internal.r.d(yVar);
            int min = (int) Math.min(j10, yVar.f49658c - yVar.f49657b);
            this.f49616b.setInput(yVar.f49656a, yVar.f49657b, min);
            b(false);
            long j11 = min;
            source.B0(source.C0() - j11);
            int i10 = yVar.f49657b + min;
            yVar.f49657b = i10;
            if (i10 == yVar.f49658c) {
                source.f49599a = yVar.b();
                z.b(yVar);
            }
            j10 -= j11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(b0 sink, Deflater deflater) {
        this(q.c(sink), deflater);
        kotlin.jvm.internal.r.g(sink, "sink");
        kotlin.jvm.internal.r.g(deflater, "deflater");
    }
}
