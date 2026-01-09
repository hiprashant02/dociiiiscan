package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.b;
import com.bumptech.glide.e;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.manager.n;
import d3.k;
import e3.a;
import e3.i;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* compiled from: GlideBuilder.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: c  reason: collision with root package name */
    private j f9483c;

    /* renamed from: d  reason: collision with root package name */
    private d3.d f9484d;

    /* renamed from: e  reason: collision with root package name */
    private d3.b f9485e;

    /* renamed from: f  reason: collision with root package name */
    private e3.h f9486f;

    /* renamed from: g  reason: collision with root package name */
    private f3.a f9487g;

    /* renamed from: h  reason: collision with root package name */
    private f3.a f9488h;

    /* renamed from: i  reason: collision with root package name */
    private a.InterfaceC0513a f9489i;

    /* renamed from: j  reason: collision with root package name */
    private e3.i f9490j;

    /* renamed from: k  reason: collision with root package name */
    private com.bumptech.glide.manager.c f9491k;

    /* renamed from: n  reason: collision with root package name */
    private n.b f9494n;

    /* renamed from: o  reason: collision with root package name */
    private f3.a f9495o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f9496p;

    /* renamed from: q  reason: collision with root package name */
    private List<com.bumptech.glide.request.g<Object>> f9497q;

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, i<?, ?>> f9481a = new androidx.collection.a();

    /* renamed from: b  reason: collision with root package name */
    private final e.a f9482b = new e.a();

    /* renamed from: l  reason: collision with root package name */
    private int f9492l = 4;

    /* renamed from: m  reason: collision with root package name */
    private b.a f9493m = new a();

    /* compiled from: GlideBuilder.java */
    /* loaded from: classes.dex */
    class a implements b.a {
        a() {
        }

        @Override // com.bumptech.glide.b.a
        public com.bumptech.glide.request.h build() {
            return new com.bumptech.glide.request.h();
        }
    }

    /* compiled from: GlideBuilder.java */
    /* loaded from: classes.dex */
    static final class b {
        b() {
        }
    }

    /* compiled from: GlideBuilder.java */
    /* renamed from: com.bumptech.glide.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0156c {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bumptech.glide.b a(Context context, List<o3.b> list, o3.a aVar) {
        if (this.f9487g == null) {
            this.f9487g = f3.a.h();
        }
        if (this.f9488h == null) {
            this.f9488h = f3.a.f();
        }
        if (this.f9495o == null) {
            this.f9495o = f3.a.d();
        }
        if (this.f9490j == null) {
            this.f9490j = new i.a(context).a();
        }
        if (this.f9491k == null) {
            this.f9491k = new com.bumptech.glide.manager.e();
        }
        if (this.f9484d == null) {
            int b10 = this.f9490j.b();
            if (b10 > 0) {
                this.f9484d = new k(b10);
            } else {
                this.f9484d = new d3.e();
            }
        }
        if (this.f9485e == null) {
            this.f9485e = new d3.i(this.f9490j.a());
        }
        if (this.f9486f == null) {
            this.f9486f = new e3.g(this.f9490j.d());
        }
        if (this.f9489i == null) {
            this.f9489i = new e3.f(context);
        }
        if (this.f9483c == null) {
            this.f9483c = new j(this.f9486f, this.f9489i, this.f9488h, this.f9487g, f3.a.i(), this.f9495o, this.f9496p);
        }
        List<com.bumptech.glide.request.g<Object>> list2 = this.f9497q;
        if (list2 == null) {
            this.f9497q = Collections.emptyList();
        } else {
            this.f9497q = Collections.unmodifiableList(list2);
        }
        e b11 = this.f9482b.b();
        return new com.bumptech.glide.b(context, this.f9483c, this.f9486f, this.f9484d, this.f9485e, new n(this.f9494n), this.f9491k, this.f9492l, this.f9493m, this.f9481a, this.f9497q, list, aVar, b11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(n.b bVar) {
        this.f9494n = bVar;
    }
}
