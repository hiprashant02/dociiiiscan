package okio;

import java.io.OutputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JvmOkio.kt */
/* loaded from: classes5.dex */
public final class u implements b0 {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f49639a;

    /* renamed from: b  reason: collision with root package name */
    private final e0 f49640b;

    public u(OutputStream out, e0 timeout) {
        kotlin.jvm.internal.r.g(out, "out");
        kotlin.jvm.internal.r.g(timeout, "timeout");
        this.f49639a = out;
        this.f49640b = timeout;
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f49639a.close();
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() {
        this.f49639a.flush();
    }

    @Override // okio.b0
    public e0 timeout() {
        return this.f49640b;
    }

    public String toString() {
        return "sink(" + this.f49639a + ')';
    }

    @Override // okio.b0
    public void write(e source, long j10) {
        kotlin.jvm.internal.r.g(source, "source");
        b.b(source.C0(), 0L, j10);
        while (j10 > 0) {
            this.f49640b.throwIfReached();
            y yVar = source.f49599a;
            kotlin.jvm.internal.r.d(yVar);
            int min = (int) Math.min(j10, yVar.f49658c - yVar.f49657b);
            this.f49639a.write(yVar.f49656a, yVar.f49657b, min);
            yVar.f49657b += min;
            long j11 = min;
            j10 -= j11;
            source.B0(source.C0() - j11);
            if (yVar.f49657b == yVar.f49658c) {
                source.f49599a = yVar.b();
                z.b(yVar);
            }
        }
    }
}
