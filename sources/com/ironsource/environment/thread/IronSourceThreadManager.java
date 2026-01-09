package com.ironsource.environment.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.ironsource.jr;
import com.ironsource.o9;
import com.ironsource.zj;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.j;
import xj.l;
/* loaded from: classes4.dex */
public final class IronSourceThreadManager {

    /* renamed from: a */
    private static boolean f24195a;

    /* renamed from: c */
    private static final Handler f24197c;

    /* renamed from: d */
    private static final zj f24198d;

    /* renamed from: e */
    private static final zj f24199e;

    /* renamed from: f */
    private static final zj f24200f;

    /* renamed from: g */
    private static final j f24201g;

    /* renamed from: h */
    private static final j f24202h;
    public static final IronSourceThreadManager INSTANCE = new IronSourceThreadManager();

    /* renamed from: b */
    private static final Handler f24196b = new Handler(Looper.getMainLooper());

    /* loaded from: classes4.dex */
    static final class a extends s implements jk.a<jr> {

        /* renamed from: a */
        public static final a f24203a = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final jr invoke() {
            return new jr(0, null, null, 7, null);
        }
    }

    /* loaded from: classes4.dex */
    static final class b extends s implements jk.a<zj> {

        /* renamed from: a */
        public static final b f24204a = new b();

        b() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final zj invoke() {
            zj zjVar = new zj("managersThread");
            zjVar.start();
            zjVar.a();
            return zjVar;
        }
    }

    static {
        j a10;
        j a11;
        HandlerThread handlerThread = new HandlerThread("IronSourceInitiatorHandler");
        handlerThread.start();
        f24197c = new Handler(handlerThread.getLooper());
        zj zjVar = new zj("mediationBackground");
        zjVar.start();
        zjVar.a();
        f24198d = zjVar;
        zj zjVar2 = new zj("adapterBackground");
        zjVar2.start();
        zjVar2.a();
        f24199e = zjVar2;
        zj zjVar3 = new zj("publisher-callbacks");
        zjVar3.start();
        zjVar3.a();
        f24200f = zjVar3;
        a10 = l.a(a.f24203a);
        f24201g = a10;
        a11 = l.a(b.f24204a);
        f24202h = a11;
    }

    private IronSourceThreadManager() {
    }

    private final jr a() {
        return (jr) f24201g.getValue();
    }

    public static /* synthetic */ void postAdapterBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        ironSourceThreadManager.postAdapterBackgroundTask(runnable, j10);
    }

    public static /* synthetic */ void postMediationBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        ironSourceThreadManager.postMediationBackgroundTask(runnable, j10);
    }

    public static /* synthetic */ void postOnUiThreadTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        ironSourceThreadManager.postOnUiThreadTask(runnable, j10);
    }

    public static /* synthetic */ void postPublisherCallback$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        ironSourceThreadManager.postPublisherCallback(runnable, j10);
    }

    public final void executeTasks(boolean z10, boolean z11, List<? extends Runnable> tasks) {
        r.g(tasks, "tasks");
        if (!z10) {
            for (Runnable runnable : tasks) {
                runnable.run();
            }
        } else if (!z11) {
            for (Runnable runnable2 : tasks) {
                postMediationBackgroundTask$default(INSTANCE, runnable2, 0L, 2, null);
            }
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(tasks.size());
            for (Runnable runnable3 : tasks) {
                postMediationBackgroundTask$default(INSTANCE, new com.ironsource.environment.thread.b(runnable3, countDownLatch), 0L, 2, null);
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException e10) {
                o9.d().a(e10);
            }
        }
    }

    public final Handler getInitHandler() {
        return f24197c;
    }

    public final zj getSharedManagersThread() {
        return (zj) f24202h.getValue();
    }

    public final ThreadPoolExecutor getThreadPoolExecutor() {
        return new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors(), Long.MAX_VALUE, TimeUnit.NANOSECONDS, new LinkedBlockingQueue());
    }

    public final boolean getUseSharedExecutorService() {
        return f24195a;
    }

    public final void postAdapterBackgroundTask(Runnable action) {
        r.g(action, "action");
        postAdapterBackgroundTask$default(this, action, 0L, 2, null);
    }

    public final void postMediationBackgroundTask(Runnable action) {
        r.g(action, "action");
        postMediationBackgroundTask$default(this, action, 0L, 2, null);
    }

    public final void postOnUiThreadTask(Runnable action) {
        r.g(action, "action");
        postOnUiThreadTask$default(this, action, 0L, 2, null);
    }

    public final void postPublisherCallback(Runnable action) {
        r.g(action, "action");
        postPublisherCallback$default(this, action, 0L, 2, null);
    }

    public final void removeAdapterBackgroundTask(Runnable action) {
        r.g(action, "action");
        if (a(action)) {
            a().remove(action);
        } else {
            f24199e.b(action);
        }
    }

    public final void removeMediationBackgroundTask(Runnable action) {
        r.g(action, "action");
        if (a(action)) {
            a().remove(action);
        } else {
            f24198d.b(action);
        }
    }

    public final void removeUiThreadTask(Runnable action) {
        r.g(action, "action");
        f24196b.removeCallbacks(action);
    }

    public final void setUseSharedExecutorService(boolean z10) {
        f24195a = z10;
    }

    public static final void a(Runnable it2, CountDownLatch latch) {
        r.g(it2, "$it");
        r.g(latch, "$latch");
        it2.run();
        new com.ironsource.environment.thread.a(latch).run();
    }

    public final void postAdapterBackgroundTask(Runnable action, long j10) {
        r.g(action, "action");
        if (f24195a) {
            a().schedule(action, j10, TimeUnit.MILLISECONDS);
        } else {
            f24199e.a(action, j10);
        }
    }

    public final void postMediationBackgroundTask(Runnable action, long j10) {
        r.g(action, "action");
        if (f24195a) {
            a().schedule(action, j10, TimeUnit.MILLISECONDS);
        } else {
            f24198d.a(action, j10);
        }
    }

    public final void postOnUiThreadTask(Runnable action, long j10) {
        r.g(action, "action");
        f24196b.postDelayed(action, j10);
    }

    public final void postPublisherCallback(Runnable action, long j10) {
        r.g(action, "action");
        f24200f.a(action, j10);
    }

    public static final void a(CountDownLatch latch) {
        r.g(latch, "$latch");
        latch.countDown();
    }

    private final boolean a(Runnable runnable) {
        return f24195a && a().getQueue().contains(runnable);
    }
}
