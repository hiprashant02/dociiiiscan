package okio;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Okio.kt */
/* loaded from: classes5.dex */
public final class d implements b0 {
    @Override // okio.b0
    public e0 timeout() {
        return e0.NONE;
    }

    @Override // okio.b0
    public void write(e source, long j10) {
        kotlin.jvm.internal.r.g(source, "source");
        source.skip(j10);
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() {
    }
}
