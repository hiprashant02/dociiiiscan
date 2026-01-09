package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.C0813b;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.b  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0813b extends AbstractC1167z3 {

    /* renamed from: b  reason: collision with root package name */
    public final long f22250b;

    /* renamed from: c  reason: collision with root package name */
    public final RunnableC0798a f22251c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f22252d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f22253e;

    /* renamed from: f  reason: collision with root package name */
    public final Handler f22254f;

    /* renamed from: g  reason: collision with root package name */
    public ScheduledExecutorService f22255g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0813b(long j10, A3 listener) {
        super(listener);
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f22250b = j10;
        this.f22251c = new RunnableC0798a(this);
        this.f22252d = new AtomicBoolean(false);
        this.f22253e = new AtomicBoolean(false);
        this.f22254f = new Handler(Looper.getMainLooper());
    }

    public static final StackTraceElement[] a(C0813b c0813b) {
        c0813b.getClass();
        return Looper.getMainLooper().getThread().getStackTrace();
    }

    public static final void b(C0813b this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.f22252d.getAndSet(true)) {
            return;
        }
        ScheduledExecutorService scheduledExecutorService = this$0.f22255g;
        if (scheduledExecutorService == null || scheduledExecutorService.scheduleAtFixedRate(this$0.f22251c, 0L, this$0.f22250b, TimeUnit.MILLISECONDS) == null) {
            ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC1029p5("ANRWatchDog"));
            this$0.f22255g = newSingleThreadScheduledExecutor;
            if (newSingleThreadScheduledExecutor != null) {
                newSingleThreadScheduledExecutor.scheduleAtFixedRate(this$0.f22251c, 0L, this$0.f22250b, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // com.inmobi.media.AbstractC1167z3
    public final void a() {
        Runnable runnable = new Runnable() { // from class: af.y4
            @Override // java.lang.Runnable
            public final void run() {
                C0813b.b(C0813b.this);
            }
        };
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        kotlin.jvm.internal.r.g(runnable, "runnable");
        Xc.f22080a.execute(runnable);
    }

    @Override // com.inmobi.media.AbstractC1167z3
    public final void b() {
        if (this.f22252d.getAndSet(false)) {
            this.f22252d.set(false);
            this.f22253e.set(false);
            ScheduledExecutorService scheduledExecutorService = this.f22255g;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            this.f22255g = null;
        }
    }
}
