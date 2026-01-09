package com.android.volley;

import android.os.Process;
import com.android.volley.a;
import java.util.concurrent.BlockingQueue;
/* compiled from: CacheDispatcher.java */
/* loaded from: classes.dex */
public class b extends Thread {

    /* renamed from: g  reason: collision with root package name */
    private static final boolean f8692g = g.f8728b;

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<Request<?>> f8693a;

    /* renamed from: b  reason: collision with root package name */
    private final BlockingQueue<Request<?>> f8694b;

    /* renamed from: c  reason: collision with root package name */
    private final com.android.volley.a f8695c;

    /* renamed from: d  reason: collision with root package name */
    private final t2.e f8696d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f8697e = false;

    /* renamed from: f  reason: collision with root package name */
    private final h f8698f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CacheDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Request f8699a;

        a(Request request) {
            this.f8699a = request;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.f8694b.put(this.f8699a);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public b(BlockingQueue<Request<?>> blockingQueue, BlockingQueue<Request<?>> blockingQueue2, com.android.volley.a aVar, t2.e eVar) {
        this.f8693a = blockingQueue;
        this.f8694b = blockingQueue2;
        this.f8695c = aVar;
        this.f8696d = eVar;
        this.f8698f = new h(this, blockingQueue2, eVar);
    }

    private void b() {
        c(this.f8693a.take());
    }

    void c(Request<?> request) {
        request.b("cache-queue-take");
        request.G(1);
        try {
            if (request.A()) {
                request.i("cache-discard-canceled");
                return;
            }
            a.C0146a c0146a = this.f8695c.get(request.m());
            if (c0146a == null) {
                request.b("cache-miss");
                if (!this.f8698f.c(request)) {
                    this.f8694b.put(request);
                }
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (c0146a.b(currentTimeMillis)) {
                request.b("cache-hit-expired");
                request.H(c0146a);
                if (!this.f8698f.c(request)) {
                    this.f8694b.put(request);
                }
                return;
            }
            request.b("cache-hit");
            f<?> F = request.F(new t2.d(c0146a.f8684a, c0146a.f8690g));
            request.b("cache-hit-parsed");
            if (!F.b()) {
                request.b("cache-parsing-failed");
                this.f8695c.b(request.m(), true);
                request.H(null);
                if (!this.f8698f.c(request)) {
                    this.f8694b.put(request);
                }
                return;
            }
            if (!c0146a.c(currentTimeMillis)) {
                this.f8696d.a(request, F);
            } else {
                request.b("cache-hit-refresh-needed");
                request.H(c0146a);
                F.f8726d = true;
                if (!this.f8698f.c(request)) {
                    this.f8696d.b(request, F, new a(request));
                } else {
                    this.f8696d.a(request, F);
                }
            }
        } finally {
            request.G(2);
        }
    }

    public void d() {
        this.f8697e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (f8692g) {
            g.e("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f8695c.a();
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f8697e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                g.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
