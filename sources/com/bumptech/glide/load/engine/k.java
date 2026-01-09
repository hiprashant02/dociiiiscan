package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import u3.a;
/* compiled from: EngineJob.java */
/* loaded from: classes.dex */
class k<R> implements DecodeJob.b<R>, a.f {

    /* renamed from: z  reason: collision with root package name */
    private static final c f9711z = new c();

    /* renamed from: a  reason: collision with root package name */
    final e f9712a;

    /* renamed from: b  reason: collision with root package name */
    private final u3.c f9713b;

    /* renamed from: c  reason: collision with root package name */
    private final o.a f9714c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.core.util.f<k<?>> f9715d;

    /* renamed from: e  reason: collision with root package name */
    private final c f9716e;

    /* renamed from: f  reason: collision with root package name */
    private final l f9717f;

    /* renamed from: g  reason: collision with root package name */
    private final f3.a f9718g;

    /* renamed from: h  reason: collision with root package name */
    private final f3.a f9719h;

    /* renamed from: i  reason: collision with root package name */
    private final f3.a f9720i;

    /* renamed from: j  reason: collision with root package name */
    private final f3.a f9721j;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicInteger f9722k;

    /* renamed from: l  reason: collision with root package name */
    private b3.b f9723l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f9724m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f9725n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f9726o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f9727p;

    /* renamed from: q  reason: collision with root package name */
    private t<?> f9728q;

    /* renamed from: r  reason: collision with root package name */
    DataSource f9729r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f9730s;

    /* renamed from: t  reason: collision with root package name */
    GlideException f9731t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f9732u;

    /* renamed from: v  reason: collision with root package name */
    o<?> f9733v;

    /* renamed from: w  reason: collision with root package name */
    private DecodeJob<R> f9734w;

    /* renamed from: x  reason: collision with root package name */
    private volatile boolean f9735x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f9736y;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final com.bumptech.glide.request.i f9737a;

        a(com.bumptech.glide.request.i iVar) {
            this.f9737a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f9737a.g()) {
                synchronized (k.this) {
                    if (k.this.f9712a.b(this.f9737a)) {
                        k.this.f(this.f9737a);
                    }
                    k.this.i();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final com.bumptech.glide.request.i f9739a;

        b(com.bumptech.glide.request.i iVar) {
            this.f9739a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f9739a.g()) {
                synchronized (k.this) {
                    if (k.this.f9712a.b(this.f9739a)) {
                        k.this.f9733v.a();
                        k.this.g(this.f9739a);
                        k.this.r(this.f9739a);
                    }
                    k.this.i();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public static class c {
        c() {
        }

        public <R> o<R> a(t<R> tVar, boolean z10, b3.b bVar, o.a aVar) {
            return new o<>(tVar, z10, true, bVar, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        final com.bumptech.glide.request.i f9741a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f9742b;

        d(com.bumptech.glide.request.i iVar, Executor executor) {
            this.f9741a = iVar;
            this.f9742b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f9741a.equals(((d) obj).f9741a);
            }
            return false;
        }

        public int hashCode() {
            return this.f9741a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public static final class e implements Iterable<d> {

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f9743a;

        e() {
            this(new ArrayList(2));
        }

        private static d d(com.bumptech.glide.request.i iVar) {
            return new d(iVar, t3.e.a());
        }

        void a(com.bumptech.glide.request.i iVar, Executor executor) {
            this.f9743a.add(new d(iVar, executor));
        }

        boolean b(com.bumptech.glide.request.i iVar) {
            return this.f9743a.contains(d(iVar));
        }

        e c() {
            return new e(new ArrayList(this.f9743a));
        }

        void clear() {
            this.f9743a.clear();
        }

        void e(com.bumptech.glide.request.i iVar) {
            this.f9743a.remove(d(iVar));
        }

        boolean isEmpty() {
            return this.f9743a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f9743a.iterator();
        }

        int size() {
            return this.f9743a.size();
        }

        e(List<d> list) {
            this.f9743a = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(f3.a aVar, f3.a aVar2, f3.a aVar3, f3.a aVar4, l lVar, o.a aVar5, androidx.core.util.f<k<?>> fVar) {
        this(aVar, aVar2, aVar3, aVar4, lVar, aVar5, fVar, f9711z);
    }

    private f3.a j() {
        if (this.f9725n) {
            return this.f9720i;
        }
        if (this.f9726o) {
            return this.f9721j;
        }
        return this.f9719h;
    }

    private boolean m() {
        if (!this.f9732u && !this.f9730s && !this.f9735x) {
            return false;
        }
        return true;
    }

    private synchronized void q() {
        if (this.f9723l != null) {
            this.f9712a.clear();
            this.f9723l = null;
            this.f9733v = null;
            this.f9728q = null;
            this.f9732u = false;
            this.f9735x = false;
            this.f9730s = false;
            this.f9736y = false;
            this.f9734w.w(false);
            this.f9734w = null;
            this.f9731t = null;
            this.f9729r = null;
            this.f9715d.a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // u3.a.f
    public u3.c a() {
        return this.f9713b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b(com.bumptech.glide.request.i iVar, Executor executor) {
        this.f9713b.c();
        this.f9712a.a(iVar, executor);
        boolean z10 = true;
        if (this.f9730s) {
            k(1);
            executor.execute(new b(iVar));
        } else if (this.f9732u) {
            k(1);
            executor.execute(new a(iVar));
        } else {
            if (this.f9735x) {
                z10 = false;
            }
            t3.k.a(z10, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(t<R> tVar, DataSource dataSource, boolean z10) {
        synchronized (this) {
            this.f9728q = tVar;
            this.f9729r = dataSource;
            this.f9736y = z10;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void d(GlideException glideException) {
        synchronized (this) {
            this.f9731t = glideException;
        }
        n();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void e(DecodeJob<?> decodeJob) {
        j().execute(decodeJob);
    }

    void f(com.bumptech.glide.request.i iVar) {
        try {
            iVar.d(this.f9731t);
        } catch (Throwable th2) {
            throw new com.bumptech.glide.load.engine.b(th2);
        }
    }

    void g(com.bumptech.glide.request.i iVar) {
        try {
            iVar.c(this.f9733v, this.f9729r, this.f9736y);
        } catch (Throwable th2) {
            throw new com.bumptech.glide.load.engine.b(th2);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.f9735x = true;
        this.f9734w.e();
        this.f9717f.d(this, this.f9723l);
    }

    void i() {
        boolean z10;
        o<?> oVar;
        synchronized (this) {
            this.f9713b.c();
            t3.k.a(m(), "Not yet complete!");
            int decrementAndGet = this.f9722k.decrementAndGet();
            if (decrementAndGet >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            t3.k.a(z10, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                oVar = this.f9733v;
                q();
            } else {
                oVar = null;
            }
        }
        if (oVar != null) {
            oVar.e();
        }
    }

    synchronized void k(int i10) {
        o<?> oVar;
        t3.k.a(m(), "Not yet complete!");
        if (this.f9722k.getAndAdd(i10) == 0 && (oVar = this.f9733v) != null) {
            oVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized k<R> l(b3.b bVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f9723l = bVar;
        this.f9724m = z10;
        this.f9725n = z11;
        this.f9726o = z12;
        this.f9727p = z13;
        return this;
    }

    void n() {
        synchronized (this) {
            this.f9713b.c();
            if (this.f9735x) {
                q();
            } else if (!this.f9712a.isEmpty()) {
                if (!this.f9732u) {
                    this.f9732u = true;
                    b3.b bVar = this.f9723l;
                    e c10 = this.f9712a.c();
                    k(c10.size() + 1);
                    this.f9717f.c(this, bVar, null);
                    Iterator<d> it2 = c10.iterator();
                    while (it2.hasNext()) {
                        d next = it2.next();
                        next.f9742b.execute(new a(next.f9741a));
                    }
                    i();
                    return;
                }
                throw new IllegalStateException("Already failed once");
            } else {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
        }
    }

    void o() {
        synchronized (this) {
            this.f9713b.c();
            if (this.f9735x) {
                this.f9728q.recycle();
                q();
            } else if (!this.f9712a.isEmpty()) {
                if (!this.f9730s) {
                    this.f9733v = this.f9716e.a(this.f9728q, this.f9724m, this.f9723l, this.f9714c);
                    this.f9730s = true;
                    e c10 = this.f9712a.c();
                    k(c10.size() + 1);
                    this.f9717f.c(this, this.f9723l, this.f9733v);
                    Iterator<d> it2 = c10.iterator();
                    while (it2.hasNext()) {
                        d next = it2.next();
                        next.f9742b.execute(new b(next.f9741a));
                    }
                    i();
                    return;
                }
                throw new IllegalStateException("Already have resource");
            } else {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f9727p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void r(com.bumptech.glide.request.i iVar) {
        boolean z10;
        this.f9713b.c();
        this.f9712a.e(iVar);
        if (this.f9712a.isEmpty()) {
            h();
            if (!this.f9730s && !this.f9732u) {
                z10 = false;
                if (z10 && this.f9722k.get() == 0) {
                    q();
                }
            }
            z10 = true;
            if (z10) {
                q();
            }
        }
    }

    public synchronized void s(DecodeJob<R> decodeJob) {
        f3.a j10;
        this.f9734w = decodeJob;
        if (decodeJob.D()) {
            j10 = this.f9718g;
        } else {
            j10 = j();
        }
        j10.execute(decodeJob);
    }

    k(f3.a aVar, f3.a aVar2, f3.a aVar3, f3.a aVar4, l lVar, o.a aVar5, androidx.core.util.f<k<?>> fVar, c cVar) {
        this.f9712a = new e();
        this.f9713b = u3.c.a();
        this.f9722k = new AtomicInteger();
        this.f9718g = aVar;
        this.f9719h = aVar2;
        this.f9720i = aVar3;
        this.f9721j = aVar4;
        this.f9717f = lVar;
        this.f9714c = aVar5;
        this.f9715d = fVar;
        this.f9716e = cVar;
    }
}
