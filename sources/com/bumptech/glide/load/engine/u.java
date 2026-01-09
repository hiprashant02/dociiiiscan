package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import g3.o;
import java.io.File;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ResourceCacheGenerator.java */
/* loaded from: classes.dex */
public class u implements f, d.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final f.a f9771a;

    /* renamed from: b  reason: collision with root package name */
    private final g<?> f9772b;

    /* renamed from: c  reason: collision with root package name */
    private int f9773c;

    /* renamed from: d  reason: collision with root package name */
    private int f9774d = -1;

    /* renamed from: e  reason: collision with root package name */
    private b3.b f9775e;

    /* renamed from: f  reason: collision with root package name */
    private List<g3.o<File, ?>> f9776f;

    /* renamed from: g  reason: collision with root package name */
    private int f9777g;

    /* renamed from: h  reason: collision with root package name */
    private volatile o.a<?> f9778h;

    /* renamed from: i  reason: collision with root package name */
    private File f9779i;

    /* renamed from: j  reason: collision with root package name */
    private v f9780j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(g<?> gVar, f.a aVar) {
        this.f9772b = gVar;
        this.f9771a = aVar;
    }

    private boolean b() {
        if (this.f9777g < this.f9776f.size()) {
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean a() {
        u3.b.a("ResourceCacheGenerator.startNext");
        try {
            List<b3.b> c10 = this.f9772b.c();
            boolean z10 = false;
            if (c10.isEmpty()) {
                return false;
            }
            List<Class<?>> m10 = this.f9772b.m();
            if (m10.isEmpty()) {
                if (File.class.equals(this.f9772b.r())) {
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f9772b.i() + " to " + this.f9772b.r());
            }
            while (true) {
                if (this.f9776f != null && b()) {
                    this.f9778h = null;
                    while (!z10 && b()) {
                        List<g3.o<File, ?>> list = this.f9776f;
                        int i10 = this.f9777g;
                        this.f9777g = i10 + 1;
                        this.f9778h = list.get(i10).a(this.f9779i, this.f9772b.t(), this.f9772b.f(), this.f9772b.k());
                        if (this.f9778h != null && this.f9772b.u(this.f9778h.f42805c.a())) {
                            this.f9778h.f42805c.e(this.f9772b.l(), this);
                            z10 = true;
                        }
                    }
                    return z10;
                }
                int i11 = this.f9774d + 1;
                this.f9774d = i11;
                if (i11 >= m10.size()) {
                    int i12 = this.f9773c + 1;
                    this.f9773c = i12;
                    if (i12 >= c10.size()) {
                        return false;
                    }
                    this.f9774d = 0;
                }
                b3.b bVar = c10.get(this.f9773c);
                Class<?> cls = m10.get(this.f9774d);
                this.f9780j = new v(this.f9772b.b(), bVar, this.f9772b.p(), this.f9772b.t(), this.f9772b.f(), this.f9772b.s(cls), cls, this.f9772b.k());
                File a10 = this.f9772b.d().a(this.f9780j);
                this.f9779i = a10;
                if (a10 != null) {
                    this.f9775e = bVar;
                    this.f9776f = this.f9772b.j(a10);
                    this.f9777g = 0;
                }
            }
        } finally {
            u3.b.e();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f9771a.c(this.f9780j, exc, this.f9778h.f42805c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        o.a<?> aVar = this.f9778h;
        if (aVar != null) {
            aVar.f42805c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f9771a.b(this.f9775e, obj, this.f9778h.f42805c, DataSource.RESOURCE_DISK_CACHE, this.f9780j);
    }
}
