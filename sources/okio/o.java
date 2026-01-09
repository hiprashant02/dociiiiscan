package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
/* compiled from: InflaterSource.kt */
/* loaded from: classes5.dex */
public final class o implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private final g f49629a;

    /* renamed from: b  reason: collision with root package name */
    private final Inflater f49630b;

    /* renamed from: c  reason: collision with root package name */
    private int f49631c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f49632d;

    public o(g source, Inflater inflater) {
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(inflater, "inflater");
        this.f49629a = source;
        this.f49630b = inflater;
    }

    private final void d() {
        int i10 = this.f49631c;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f49630b.getRemaining();
        this.f49631c -= remaining;
        this.f49629a.skip(remaining);
    }

    public final long b(e sink, long j10) {
        boolean z10;
        kotlin.jvm.internal.r.g(sink, "sink");
        int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!this.f49632d) {
                if (i10 == 0) {
                    return 0L;
                }
                try {
                    y R0 = sink.R0(1);
                    c();
                    int inflate = this.f49630b.inflate(R0.f49656a, R0.f49658c, (int) Math.min(j10, 8192 - R0.f49658c));
                    d();
                    if (inflate > 0) {
                        R0.f49658c += inflate;
                        long j11 = inflate;
                        sink.B0(sink.C0() + j11);
                        return j11;
                    }
                    if (R0.f49657b == R0.f49658c) {
                        sink.f49599a = R0.b();
                        z.b(R0);
                    }
                    return 0L;
                } catch (DataFormatException e10) {
                    throw new IOException(e10);
                }
            }
            throw new IllegalStateException("closed".toString());
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }

    public final boolean c() {
        if (!this.f49630b.needsInput()) {
            return false;
        }
        if (this.f49629a.v0()) {
            return true;
        }
        y yVar = this.f49629a.z().f49599a;
        kotlin.jvm.internal.r.d(yVar);
        int i10 = yVar.f49658c;
        int i11 = yVar.f49657b;
        int i12 = i10 - i11;
        this.f49631c = i12;
        this.f49630b.setInput(yVar.f49656a, i11, i12);
        return false;
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f49632d) {
            return;
        }
        this.f49630b.end();
        this.f49632d = true;
        this.f49629a.close();
    }

    @Override // okio.d0
    public long read(e sink, long j10) {
        kotlin.jvm.internal.r.g(sink, "sink");
        do {
            long b10 = b(sink, j10);
            if (b10 > 0) {
                return b10;
            }
            if (this.f49630b.finished() || this.f49630b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f49629a.v0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f49629a.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(d0 source, Inflater inflater) {
        this(q.d(source), inflater);
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(inflater, "inflater");
    }
}
