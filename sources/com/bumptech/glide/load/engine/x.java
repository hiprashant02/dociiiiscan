package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import g3.o;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SourceGenerator.java */
/* loaded from: classes.dex */
public class x implements f, f.a {

    /* renamed from: a  reason: collision with root package name */
    private final g<?> f9792a;

    /* renamed from: b  reason: collision with root package name */
    private final f.a f9793b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f9794c;

    /* renamed from: d  reason: collision with root package name */
    private volatile c f9795d;

    /* renamed from: e  reason: collision with root package name */
    private volatile Object f9796e;

    /* renamed from: f  reason: collision with root package name */
    private volatile o.a<?> f9797f;

    /* renamed from: g  reason: collision with root package name */
    private volatile d f9798g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SourceGenerator.java */
    /* loaded from: classes.dex */
    public class a implements d.a<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o.a f9799a;

        a(o.a aVar) {
            this.f9799a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (x.this.g(this.f9799a)) {
                x.this.i(this.f9799a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (x.this.g(this.f9799a)) {
                x.this.h(this.f9799a, obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(g<?> gVar, f.a aVar) {
        this.f9792a = gVar;
        this.f9793b = aVar;
    }

    private boolean e(Object obj) {
        long b10 = t3.g.b();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.e<T> o10 = this.f9792a.o(obj);
            Object a10 = o10.a();
            b3.a<X> q10 = this.f9792a.q(a10);
            e eVar = new e(q10, a10, this.f9792a.k());
            d dVar = new d(this.f9797f.f42803a, this.f9792a.p());
            e3.a d10 = this.f9792a.d();
            d10.b(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + q10 + ", duration: " + t3.g.a(b10));
            }
            if (d10.a(dVar) != null) {
                this.f9798g = dVar;
                this.f9795d = new c(Collections.singletonList(this.f9797f.f42803a), this.f9792a, this);
                this.f9797f.f42805c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f9798g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f9793b.b(this.f9797f.f42803a, o10.a(), this.f9797f.f42805c, this.f9797f.f42805c.d(), this.f9797f.f42803a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (!z10) {
                    this.f9797f.f42805c.b();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean f() {
        if (this.f9794c < this.f9792a.g().size()) {
            return true;
        }
        return false;
    }

    private void j(o.a<?> aVar) {
        this.f9797f.f42805c.e(this.f9792a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean a() {
        if (this.f9796e != null) {
            Object obj = this.f9796e;
            this.f9796e = null;
            try {
                if (!e(obj)) {
                    return true;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e10);
                }
            }
        }
        if (this.f9795d != null && this.f9795d.a()) {
            return true;
        }
        this.f9795d = null;
        this.f9797f = null;
        boolean z10 = false;
        while (!z10 && f()) {
            List<o.a<?>> g10 = this.f9792a.g();
            int i10 = this.f9794c;
            this.f9794c = i10 + 1;
            this.f9797f = g10.get(i10);
            if (this.f9797f != null && (this.f9792a.e().c(this.f9797f.f42805c.d()) || this.f9792a.u(this.f9797f.f42805c.a()))) {
                j(this.f9797f);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b(b3.b bVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, b3.b bVar2) {
        this.f9793b.b(bVar, obj, dVar, this.f9797f.f42805c.d(), bVar);
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void c(b3.b bVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        this.f9793b.c(bVar, exc, dVar, this.f9797f.f42805c.d());
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        o.a<?> aVar = this.f9797f;
        if (aVar != null) {
            aVar.f42805c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void d() {
        throw new UnsupportedOperationException();
    }

    boolean g(o.a<?> aVar) {
        o.a<?> aVar2 = this.f9797f;
        if (aVar2 != null && aVar2 == aVar) {
            return true;
        }
        return false;
    }

    void h(o.a<?> aVar, Object obj) {
        i e10 = this.f9792a.e();
        if (obj != null && e10.c(aVar.f42805c.d())) {
            this.f9796e = obj;
            this.f9793b.d();
            return;
        }
        f.a aVar2 = this.f9793b;
        b3.b bVar = aVar.f42803a;
        com.bumptech.glide.load.data.d<?> dVar = aVar.f42805c;
        aVar2.b(bVar, obj, dVar, dVar.d(), this.f9798g);
    }

    void i(o.a<?> aVar, Exception exc) {
        f.a aVar2 = this.f9793b;
        d dVar = this.f9798g;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.f42805c;
        aVar2.c(dVar, exc, dVar2, dVar2.d());
    }
}
