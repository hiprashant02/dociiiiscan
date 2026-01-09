package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.b;
import com.bumptech.glide.load.engine.j;
import java.util.List;
import java.util.Map;
import t3.f;
/* compiled from: GlideContext.java */
/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: k  reason: collision with root package name */
    static final i<?, ?> f9499k = new a();

    /* renamed from: a  reason: collision with root package name */
    private final d3.b f9500a;

    /* renamed from: b  reason: collision with root package name */
    private final f.b<Registry> f9501b;

    /* renamed from: c  reason: collision with root package name */
    private final q3.f f9502c;

    /* renamed from: d  reason: collision with root package name */
    private final b.a f9503d;

    /* renamed from: e  reason: collision with root package name */
    private final List<com.bumptech.glide.request.g<Object>> f9504e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Class<?>, i<?, ?>> f9505f;

    /* renamed from: g  reason: collision with root package name */
    private final j f9506g;

    /* renamed from: h  reason: collision with root package name */
    private final e f9507h;

    /* renamed from: i  reason: collision with root package name */
    private final int f9508i;

    /* renamed from: j  reason: collision with root package name */
    private com.bumptech.glide.request.h f9509j;

    public d(Context context, d3.b bVar, f.b<Registry> bVar2, q3.f fVar, b.a aVar, Map<Class<?>, i<?, ?>> map, List<com.bumptech.glide.request.g<Object>> list, j jVar, e eVar, int i10) {
        super(context.getApplicationContext());
        this.f9500a = bVar;
        this.f9502c = fVar;
        this.f9503d = aVar;
        this.f9504e = list;
        this.f9505f = map;
        this.f9506g = jVar;
        this.f9507h = eVar;
        this.f9508i = i10;
        this.f9501b = t3.f.a(bVar2);
    }

    public <X> q3.i<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.f9502c.a(imageView, cls);
    }

    public d3.b b() {
        return this.f9500a;
    }

    public List<com.bumptech.glide.request.g<Object>> c() {
        return this.f9504e;
    }

    public synchronized com.bumptech.glide.request.h d() {
        if (this.f9509j == null) {
            this.f9509j = this.f9503d.build().V();
        }
        return this.f9509j;
    }

    public <T> i<?, T> e(Class<T> cls) {
        i<?, T> iVar = (i<?, T>) this.f9505f.get(cls);
        if (iVar == null) {
            for (Map.Entry<Class<?>, i<?, ?>> entry : this.f9505f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    iVar = (i<?, T>) entry.getValue();
                }
            }
        }
        return iVar == null ? (i<?, T>) f9499k : iVar;
    }

    public j f() {
        return this.f9506g;
    }

    public e g() {
        return this.f9507h;
    }

    public int h() {
        return this.f9508i;
    }

    public Registry i() {
        return this.f9501b.get();
    }
}
