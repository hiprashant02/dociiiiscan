package com.android.volley;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;
/* compiled from: NetworkDispatcher.java */
/* loaded from: classes.dex */
public class d extends Thread {

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<Request<?>> f8707a;

    /* renamed from: b  reason: collision with root package name */
    private final t2.c f8708b;

    /* renamed from: c  reason: collision with root package name */
    private final a f8709c;

    /* renamed from: d  reason: collision with root package name */
    private final t2.e f8710d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f8711e = false;

    public d(BlockingQueue<Request<?>> blockingQueue, t2.c cVar, a aVar, t2.e eVar) {
        this.f8707a = blockingQueue;
        this.f8708b = cVar;
        this.f8709c = aVar;
        this.f8710d = eVar;
    }

    private void a(Request<?> request) {
        TrafficStats.setThreadStatsTag(request.x());
    }

    private void b(Request<?> request, VolleyError volleyError) {
        this.f8710d.c(request, request.E(volleyError));
    }

    private void c() {
        d(this.f8707a.take());
    }

    void d(Request<?> request) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        request.G(3);
        try {
            try {
                try {
                    request.b("network-queue-take");
                } catch (VolleyError e10) {
                    e10.a(SystemClock.elapsedRealtime() - elapsedRealtime);
                    b(request, e10);
                    request.C();
                }
            } catch (Exception e11) {
                g.d(e11, "Unhandled exception %s", e11.toString());
                VolleyError volleyError = new VolleyError(e11);
                volleyError.a(SystemClock.elapsedRealtime() - elapsedRealtime);
                this.f8710d.c(request, volleyError);
                request.C();
            }
            if (request.A()) {
                request.i("network-discard-cancelled");
                request.C();
                return;
            }
            a(request);
            t2.d a10 = this.f8708b.a(request);
            request.b("network-http-complete");
            if (a10.f52797e && request.z()) {
                request.i("not-modified");
                request.C();
                return;
            }
            f<?> F = request.F(a10);
            request.b("network-parse-complete");
            if (request.M() && F.f8724b != null) {
                this.f8709c.c(request.m(), F.f8724b);
                request.b("network-cache-written");
            }
            request.B();
            this.f8710d.a(request, F);
            request.D(F);
        } finally {
            request.G(4);
        }
    }

    public void e() {
        this.f8711e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                c();
            } catch (InterruptedException unused) {
                if (this.f8711e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                g.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
