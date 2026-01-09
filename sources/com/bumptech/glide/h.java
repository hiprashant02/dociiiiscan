package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.manager.b;
import com.bumptech.glide.manager.j;
import com.bumptech.glide.manager.k;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.manager.p;
import com.bumptech.glide.manager.r;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import t3.l;
/* compiled from: RequestManager.java */
/* loaded from: classes.dex */
public class h implements ComponentCallbacks2, k {

    /* renamed from: m  reason: collision with root package name */
    private static final com.bumptech.glide.request.h f9518m = com.bumptech.glide.request.h.v0(Bitmap.class).V();

    /* renamed from: n  reason: collision with root package name */
    private static final com.bumptech.glide.request.h f9519n = com.bumptech.glide.request.h.v0(m3.c.class).V();

    /* renamed from: o  reason: collision with root package name */
    private static final com.bumptech.glide.request.h f9520o = com.bumptech.glide.request.h.w0(com.bumptech.glide.load.engine.i.f9682c).f0(Priority.LOW).o0(true);

    /* renamed from: a  reason: collision with root package name */
    protected final com.bumptech.glide.b f9521a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f9522b;

    /* renamed from: c  reason: collision with root package name */
    final j f9523c;

    /* renamed from: d  reason: collision with root package name */
    private final p f9524d;

    /* renamed from: e  reason: collision with root package name */
    private final o f9525e;

    /* renamed from: f  reason: collision with root package name */
    private final r f9526f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f9527g;

    /* renamed from: h  reason: collision with root package name */
    private final com.bumptech.glide.manager.b f9528h;

    /* renamed from: i  reason: collision with root package name */
    private final CopyOnWriteArrayList<com.bumptech.glide.request.g<Object>> f9529i;

    /* renamed from: j  reason: collision with root package name */
    private com.bumptech.glide.request.h f9530j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f9531k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f9532l;

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f9523c.c(hVar);
        }
    }

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    private class b implements b.a {

        /* renamed from: a  reason: collision with root package name */
        private final p f9534a;

        b(p pVar) {
            this.f9534a = pVar;
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z10) {
            if (z10) {
                synchronized (h.this) {
                    this.f9534a.e();
                }
            }
        }
    }

    public h(com.bumptech.glide.b bVar, j jVar, o oVar, Context context) {
        this(bVar, jVar, oVar, new p(), bVar.g(), context);
    }

    private void C(q3.h<?> hVar) {
        boolean B = B(hVar);
        com.bumptech.glide.request.e e10 = hVar.e();
        if (!B && !this.f9521a.p(hVar) && e10 != null) {
            hVar.h(null);
            e10.clear();
        }
    }

    private synchronized void m() {
        for (q3.h<?> hVar : this.f9526f.c()) {
            l(hVar);
        }
        this.f9526f.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void A(q3.h<?> hVar, com.bumptech.glide.request.e eVar) {
        this.f9526f.k(hVar);
        this.f9524d.g(eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean B(q3.h<?> hVar) {
        com.bumptech.glide.request.e e10 = hVar.e();
        if (e10 == null) {
            return true;
        }
        if (this.f9524d.a(e10)) {
            this.f9526f.l(hVar);
            hVar.h(null);
            return true;
        }
        return false;
    }

    public <ResourceType> g<ResourceType> b(Class<ResourceType> cls) {
        return new g<>(this.f9521a, this, cls, this.f9522b);
    }

    public g<Bitmap> c() {
        return b(Bitmap.class).a(f9518m);
    }

    public g<Drawable> k() {
        return b(Drawable.class);
    }

    public void l(q3.h<?> hVar) {
        if (hVar == null) {
            return;
        }
        C(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<com.bumptech.glide.request.g<Object>> n() {
        return this.f9529i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized com.bumptech.glide.request.h o() {
        return this.f9530j;
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void onDestroy() {
        this.f9526f.onDestroy();
        m();
        this.f9524d.b();
        this.f9523c.b(this);
        this.f9523c.b(this.f9528h);
        l.w(this.f9527g);
        this.f9521a.s(this);
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void onStart() {
        y();
        this.f9526f.onStart();
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void onStop() {
        this.f9526f.onStop();
        if (this.f9532l) {
            m();
        } else {
            x();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f9531k) {
            w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> i<?, T> p(Class<T> cls) {
        return this.f9521a.i().e(cls);
    }

    public g<Drawable> q(Bitmap bitmap) {
        return k().L0(bitmap);
    }

    public g<Drawable> r(Uri uri) {
        return k().M0(uri);
    }

    public g<Drawable> s(File file) {
        return k().N0(file);
    }

    public g<Drawable> t(Integer num) {
        return k().O0(num);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f9524d + ", treeNode=" + this.f9525e + "}";
    }

    public g<Drawable> u(String str) {
        return k().Q0(str);
    }

    public synchronized void v() {
        this.f9524d.c();
    }

    public synchronized void w() {
        v();
        for (h hVar : this.f9525e.a()) {
            hVar.v();
        }
    }

    public synchronized void x() {
        this.f9524d.d();
    }

    public synchronized void y() {
        this.f9524d.f();
    }

    protected synchronized void z(com.bumptech.glide.request.h hVar) {
        this.f9530j = hVar.clone().b();
    }

    h(com.bumptech.glide.b bVar, j jVar, o oVar, p pVar, com.bumptech.glide.manager.c cVar, Context context) {
        this.f9526f = new r();
        a aVar = new a();
        this.f9527g = aVar;
        this.f9521a = bVar;
        this.f9523c = jVar;
        this.f9525e = oVar;
        this.f9524d = pVar;
        this.f9522b = context;
        com.bumptech.glide.manager.b a10 = cVar.a(context.getApplicationContext(), new b(pVar));
        this.f9528h = a10;
        bVar.o(this);
        if (l.r()) {
            l.v(aVar);
        } else {
            jVar.c(this);
        }
        jVar.c(a10);
        this.f9529i = new CopyOnWriteArrayList<>(bVar.i().c());
        z(bVar.i().d());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
