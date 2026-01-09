package io.grpc.internal;

import io.grpc.internal.r;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: Http2Ping.java */
/* loaded from: classes5.dex */
public class r0 {

    /* renamed from: g  reason: collision with root package name */
    private static final Logger f45924g = Logger.getLogger(r0.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final long f45925a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.common.base.s f45926b;

    /* renamed from: c  reason: collision with root package name */
    private Map<r.a, Executor> f45927c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private boolean f45928d;

    /* renamed from: e  reason: collision with root package name */
    private Throwable f45929e;

    /* renamed from: f  reason: collision with root package name */
    private long f45930f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Ping.java */
    /* loaded from: classes5.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r.a f45931a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f45932b;

        a(r.a aVar, long j10) {
            this.f45931a = aVar;
            this.f45932b = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f45931a.b(this.f45932b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Ping.java */
    /* loaded from: classes5.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r.a f45933a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Throwable f45934b;

        b(r.a aVar, Throwable th2) {
            this.f45933a = aVar;
            this.f45934b = th2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f45933a.a(this.f45934b);
        }
    }

    public r0(long j10, com.google.common.base.s sVar) {
        this.f45925a = j10;
        this.f45926b = sVar;
    }

    private static Runnable b(r.a aVar, long j10) {
        return new a(aVar, j10);
    }

    private static Runnable c(r.a aVar, Throwable th2) {
        return new b(aVar, th2);
    }

    private static void e(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (Throwable th2) {
            f45924g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
        }
    }

    public static void g(r.a aVar, Executor executor, Throwable th2) {
        e(executor, c(aVar, th2));
    }

    public void a(r.a aVar, Executor executor) {
        Runnable b10;
        synchronized (this) {
            if (!this.f45928d) {
                this.f45927c.put(aVar, executor);
                return;
            }
            Throwable th2 = this.f45929e;
            if (th2 != null) {
                b10 = c(aVar, th2);
            } else {
                b10 = b(aVar, this.f45930f);
            }
            e(executor, b10);
        }
    }

    public boolean d() {
        synchronized (this) {
            if (this.f45928d) {
                return false;
            }
            this.f45928d = true;
            long d10 = this.f45926b.d(TimeUnit.NANOSECONDS);
            this.f45930f = d10;
            Map<r.a, Executor> map = this.f45927c;
            this.f45927c = null;
            for (Map.Entry<r.a, Executor> entry : map.entrySet()) {
                e(entry.getValue(), b(entry.getKey(), d10));
            }
            return true;
        }
    }

    public void f(Throwable th2) {
        synchronized (this) {
            if (this.f45928d) {
                return;
            }
            this.f45928d = true;
            this.f45929e = th2;
            Map<r.a, Executor> map = this.f45927c;
            this.f45927c = null;
            for (Map.Entry<r.a, Executor> entry : map.entrySet()) {
                g(entry.getKey(), entry.getValue(), th2);
            }
        }
    }

    public long h() {
        return this.f45925a;
    }
}
