package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.engine.o;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
/* compiled from: ActiveResources.java */
/* loaded from: classes.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f9631a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f9632b;

    /* renamed from: c  reason: collision with root package name */
    final Map<b3.b, c> f9633c;

    /* renamed from: d  reason: collision with root package name */
    private final ReferenceQueue<o<?>> f9634d;

    /* renamed from: e  reason: collision with root package name */
    private o.a f9635e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f9636f;

    /* compiled from: ActiveResources.java */
    /* renamed from: com.bumptech.glide.load.engine.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class ThreadFactoryC0159a implements ThreadFactory {

        /* compiled from: ActiveResources.java */
        /* renamed from: com.bumptech.glide.load.engine.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0160a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Runnable f9637a;

            RunnableC0160a(Runnable runnable) {
                this.f9637a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f9637a.run();
            }
        }

        ThreadFactoryC0159a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0160a(runnable), "glide-active-resources");
        }
    }

    /* compiled from: ActiveResources.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    /* loaded from: classes.dex */
    public static final class c extends WeakReference<o<?>> {

        /* renamed from: a  reason: collision with root package name */
        final b3.b f9640a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f9641b;

        /* renamed from: c  reason: collision with root package name */
        t<?> f9642c;

        c(b3.b bVar, o<?> oVar, ReferenceQueue<? super o<?>> referenceQueue, boolean z10) {
            super(oVar, referenceQueue);
            t<?> tVar;
            this.f9640a = (b3.b) t3.k.d(bVar);
            if (oVar.d() && z10) {
                tVar = (t) t3.k.d(oVar.c());
            } else {
                tVar = null;
            }
            this.f9642c = tVar;
            this.f9641b = oVar.d();
        }

        void a() {
            this.f9642c = null;
            clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0159a()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(b3.b bVar, o<?> oVar) {
        c put = this.f9633c.put(bVar, new c(bVar, oVar, this.f9634d, this.f9631a));
        if (put != null) {
            put.a();
        }
    }

    void b() {
        while (!this.f9636f) {
            try {
                c((c) this.f9634d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        t<?> tVar;
        synchronized (this) {
            this.f9633c.remove(cVar.f9640a);
            if (cVar.f9641b && (tVar = cVar.f9642c) != null) {
                this.f9635e.b(cVar.f9640a, new o<>(tVar, true, false, cVar.f9640a, this.f9635e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void d(b3.b bVar) {
        c remove = this.f9633c.remove(bVar);
        if (remove != null) {
            remove.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized o<?> e(b3.b bVar) {
        c cVar = this.f9633c.get(bVar);
        if (cVar == null) {
            return null;
        }
        o<?> oVar = cVar.get();
        if (oVar == null) {
            c(cVar);
        }
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(o.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f9635e = aVar;
            }
        }
    }

    a(boolean z10, Executor executor) {
        this.f9633c = new HashMap();
        this.f9634d = new ReferenceQueue<>();
        this.f9631a = z10;
        this.f9632b = executor;
        executor.execute(new b());
    }
}
