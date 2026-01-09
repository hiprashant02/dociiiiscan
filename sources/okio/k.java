package okio;
/* compiled from: ForwardingSource.kt */
/* loaded from: classes5.dex */
public abstract class k implements d0 {
    private final d0 delegate;

    public k(d0 delegate) {
        kotlin.jvm.internal.r.g(delegate, "delegate");
        this.delegate = delegate;
    }

    /* renamed from: -deprecated_delegate  reason: not valid java name */
    public final d0 m245deprecated_delegate() {
        return this.delegate;
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final d0 delegate() {
        return this.delegate;
    }

    @Override // okio.d0
    public long read(e sink, long j10) {
        kotlin.jvm.internal.r.g(sink, "sink");
        return this.delegate.read(sink, j10);
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
