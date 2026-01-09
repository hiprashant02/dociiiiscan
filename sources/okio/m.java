package okio;

import java.util.zip.CRC32;
import java.util.zip.Deflater;
/* compiled from: GzipSink.kt */
/* loaded from: classes5.dex */
public final class m implements b0 {

    /* renamed from: a  reason: collision with root package name */
    private final w f49619a;

    /* renamed from: b  reason: collision with root package name */
    private final Deflater f49620b;

    /* renamed from: c  reason: collision with root package name */
    private final i f49621c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f49622d;

    /* renamed from: e  reason: collision with root package name */
    private final CRC32 f49623e;

    public m(b0 sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        w wVar = new w(sink);
        this.f49619a = wVar;
        Deflater deflater = new Deflater(-1, true);
        this.f49620b = deflater;
        this.f49621c = new i((f) wVar, deflater);
        this.f49623e = new CRC32();
        e eVar = wVar.f49648b;
        eVar.writeShort(8075);
        eVar.writeByte(8);
        eVar.writeByte(0);
        eVar.writeInt(0);
        eVar.writeByte(0);
        eVar.writeByte(0);
    }

    private final void b(e eVar, long j10) {
        y yVar = eVar.f49599a;
        kotlin.jvm.internal.r.d(yVar);
        while (j10 > 0) {
            int min = (int) Math.min(j10, yVar.f49658c - yVar.f49657b);
            this.f49623e.update(yVar.f49656a, yVar.f49657b, min);
            j10 -= min;
            yVar = yVar.f49661f;
            kotlin.jvm.internal.r.d(yVar);
        }
    }

    private final void c() {
        this.f49619a.b((int) this.f49623e.getValue());
        this.f49619a.b((int) this.f49620b.getBytesRead());
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f49622d) {
            return;
        }
        try {
            this.f49621c.c();
            c();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f49620b.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.f49619a.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.f49622d = true;
        if (th == null) {
            return;
        }
        throw th;
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() {
        this.f49621c.flush();
    }

    @Override // okio.b0
    public e0 timeout() {
        return this.f49619a.timeout();
    }

    @Override // okio.b0
    public void write(e source, long j10) {
        boolean z10;
        kotlin.jvm.internal.r.g(source, "source");
        int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 == 0) {
                return;
            }
            b(source, j10);
            this.f49621c.write(source, j10);
            return;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }
}
