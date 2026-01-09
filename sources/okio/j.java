package okio;
/* compiled from: ForwardingSink.kt */
/* loaded from: classes5.dex */
public abstract class j implements b0 {
    private final b0 delegate;

    public j(b0 delegate) {
        kotlin.jvm.internal.r.g(delegate, "delegate");
        this.delegate = delegate;
    }

    /* renamed from: -deprecated_delegate  reason: not valid java name */
    public final b0 m244deprecated_delegate() {
        return this.delegate;
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final b0 delegate() {
        return this.delegate;
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() {
        this.delegate.flush();
    }

    @Override // okio.b0
    public e0 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // okio.b0
    public void write(e source, long j10) {
        kotlin.jvm.internal.r.g(source, "source");
        this.delegate.write(source, j10);
    }
}
