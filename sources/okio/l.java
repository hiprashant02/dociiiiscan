package okio;

import java.util.concurrent.TimeUnit;
/* compiled from: ForwardingTimeout.kt */
/* loaded from: classes5.dex */
public class l extends e0 {

    /* renamed from: a  reason: collision with root package name */
    private e0 f49618a;

    public l(e0 delegate) {
        kotlin.jvm.internal.r.g(delegate, "delegate");
        this.f49618a = delegate;
    }

    public final e0 a() {
        return this.f49618a;
    }

    public final l b(e0 delegate) {
        kotlin.jvm.internal.r.g(delegate, "delegate");
        this.f49618a = delegate;
        return this;
    }

    @Override // okio.e0
    public e0 clearDeadline() {
        return this.f49618a.clearDeadline();
    }

    @Override // okio.e0
    public e0 clearTimeout() {
        return this.f49618a.clearTimeout();
    }

    @Override // okio.e0
    public long deadlineNanoTime() {
        return this.f49618a.deadlineNanoTime();
    }

    @Override // okio.e0
    public boolean hasDeadline() {
        return this.f49618a.hasDeadline();
    }

    @Override // okio.e0
    public void throwIfReached() {
        this.f49618a.throwIfReached();
    }

    @Override // okio.e0
    public e0 timeout(long j10, TimeUnit unit) {
        kotlin.jvm.internal.r.g(unit, "unit");
        return this.f49618a.timeout(j10, unit);
    }

    @Override // okio.e0
    public long timeoutNanos() {
        return this.f49618a.timeoutNanos();
    }

    @Override // okio.e0
    public e0 deadlineNanoTime(long j10) {
        return this.f49618a.deadlineNanoTime(j10);
    }
}
