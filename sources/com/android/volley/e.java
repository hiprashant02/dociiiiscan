package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: RequestQueue.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f8712a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Request<?>> f8713b;

    /* renamed from: c  reason: collision with root package name */
    private final PriorityBlockingQueue<Request<?>> f8714c;

    /* renamed from: d  reason: collision with root package name */
    private final PriorityBlockingQueue<Request<?>> f8715d;

    /* renamed from: e  reason: collision with root package name */
    private final com.android.volley.a f8716e;

    /* renamed from: f  reason: collision with root package name */
    private final t2.c f8717f;

    /* renamed from: g  reason: collision with root package name */
    private final t2.e f8718g;

    /* renamed from: h  reason: collision with root package name */
    private final d[] f8719h;

    /* renamed from: i  reason: collision with root package name */
    private com.android.volley.b f8720i;

    /* renamed from: j  reason: collision with root package name */
    private final List<b> f8721j;

    /* renamed from: k  reason: collision with root package name */
    private final List<a> f8722k;

    /* compiled from: RequestQueue.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(Request<?> request, int i10);
    }

    /* compiled from: RequestQueue.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(Request<T> request);
    }

    public e(com.android.volley.a aVar, t2.c cVar, int i10, t2.e eVar) {
        this.f8712a = new AtomicInteger();
        this.f8713b = new HashSet();
        this.f8714c = new PriorityBlockingQueue<>();
        this.f8715d = new PriorityBlockingQueue<>();
        this.f8721j = new ArrayList();
        this.f8722k = new ArrayList();
        this.f8716e = aVar;
        this.f8717f = cVar;
        this.f8719h = new d[i10];
        this.f8718g = eVar;
    }

    public <T> Request<T> a(Request<T> request) {
        request.J(this);
        synchronized (this.f8713b) {
            this.f8713b.add(request);
        }
        request.L(e());
        request.b("add-to-queue");
        f(request, 0);
        b(request);
        return request;
    }

    <T> void b(Request<T> request) {
        if (!request.M()) {
            g(request);
        } else {
            this.f8714c.add(request);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> void c(Request<T> request) {
        synchronized (this.f8713b) {
            this.f8713b.remove(request);
        }
        synchronized (this.f8721j) {
            for (b bVar : this.f8721j) {
                bVar.a(request);
            }
        }
        f(request, 5);
    }

    public com.android.volley.a d() {
        return this.f8716e;
    }

    public int e() {
        return this.f8712a.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Request<?> request, int i10) {
        synchronized (this.f8722k) {
            for (a aVar : this.f8722k) {
                aVar.a(request, i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> void g(Request<T> request) {
        this.f8715d.add(request);
    }

    public void h() {
        i();
        com.android.volley.b bVar = new com.android.volley.b(this.f8714c, this.f8715d, this.f8716e, this.f8718g);
        this.f8720i = bVar;
        bVar.start();
        for (int i10 = 0; i10 < this.f8719h.length; i10++) {
            d dVar = new d(this.f8715d, this.f8717f, this.f8716e, this.f8718g);
            this.f8719h[i10] = dVar;
            dVar.start();
        }
    }

    public void i() {
        d[] dVarArr;
        com.android.volley.b bVar = this.f8720i;
        if (bVar != null) {
            bVar.d();
        }
        for (d dVar : this.f8719h) {
            if (dVar != null) {
                dVar.e();
            }
        }
    }

    public e(com.android.volley.a aVar, t2.c cVar, int i10) {
        this(aVar, cVar, i10, new c(new Handler(Looper.getMainLooper())));
    }

    public e(com.android.volley.a aVar, t2.c cVar) {
        this(aVar, cVar, 4);
    }
}
