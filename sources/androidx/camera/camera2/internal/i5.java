package androidx.camera.camera2.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: VideoUsageControl.kt */
/* loaded from: classes.dex */
public final class i5 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f2326a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f2327b;

    public i5(Executor executor) {
        kotlin.jvm.internal.r.g(executor, "executor");
        this.f2326a = executor;
        this.f2327b = new AtomicInteger(0);
    }

    public final int a() {
        return this.f2327b.get();
    }

    public final void b() {
        this.f2327b.set(0);
        androidx.camera.core.n1.a("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }
}
