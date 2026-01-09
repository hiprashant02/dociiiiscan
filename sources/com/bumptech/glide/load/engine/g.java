package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DecodeJob;
import g3.o;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DecodeHelper.java */
/* loaded from: classes.dex */
public final class g<Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final List<o.a<?>> f9657a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<b3.b> f9658b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private com.bumptech.glide.d f9659c;

    /* renamed from: d  reason: collision with root package name */
    private Object f9660d;

    /* renamed from: e  reason: collision with root package name */
    private int f9661e;

    /* renamed from: f  reason: collision with root package name */
    private int f9662f;

    /* renamed from: g  reason: collision with root package name */
    private Class<?> f9663g;

    /* renamed from: h  reason: collision with root package name */
    private DecodeJob.e f9664h;

    /* renamed from: i  reason: collision with root package name */
    private b3.d f9665i;

    /* renamed from: j  reason: collision with root package name */
    private Map<Class<?>, b3.g<?>> f9666j;

    /* renamed from: k  reason: collision with root package name */
    private Class<Transcode> f9667k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f9668l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f9669m;

    /* renamed from: n  reason: collision with root package name */
    private b3.b f9670n;

    /* renamed from: o  reason: collision with root package name */
    private Priority f9671o;

    /* renamed from: p  reason: collision with root package name */
    private i f9672p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f9673q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f9674r;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f9659c = null;
        this.f9660d = null;
        this.f9670n = null;
        this.f9663g = null;
        this.f9667k = null;
        this.f9665i = null;
        this.f9671o = null;
        this.f9666j = null;
        this.f9672p = null;
        this.f9657a.clear();
        this.f9668l = false;
        this.f9658b.clear();
        this.f9669m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d3.b b() {
        return this.f9659c.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<b3.b> c() {
        if (!this.f9669m) {
            this.f9669m = true;
            this.f9658b.clear();
            List<o.a<?>> g10 = g();
            int size = g10.size();
            for (int i10 = 0; i10 < size; i10++) {
                o.a<?> aVar = g10.get(i10);
                if (!this.f9658b.contains(aVar.f42803a)) {
                    this.f9658b.add(aVar.f42803a);
                }
                for (int i11 = 0; i11 < aVar.f42804b.size(); i11++) {
                    if (!this.f9658b.contains(aVar.f42804b.get(i11))) {
                        this.f9658b.add(aVar.f42804b.get(i11));
                    }
                }
            }
        }
        return this.f9658b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e3.a d() {
        return this.f9664h.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i e() {
        return this.f9672p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f9662f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<o.a<?>> g() {
        if (!this.f9668l) {
            this.f9668l = true;
            this.f9657a.clear();
            List i10 = this.f9659c.i().i(this.f9660d);
            int size = i10.size();
            for (int i11 = 0; i11 < size; i11++) {
                o.a<?> a10 = ((g3.o) i10.get(i11)).a(this.f9660d, this.f9661e, this.f9662f, this.f9665i);
                if (a10 != null) {
                    this.f9657a.add(a10);
                }
            }
        }
        return this.f9657a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Data> r<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f9659c.i().h(cls, this.f9663g, this.f9667k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Class<?> i() {
        return this.f9660d.getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<g3.o<File, ?>> j(File file) {
        return this.f9659c.i().i(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b3.d k() {
        return this.f9665i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Priority l() {
        return this.f9671o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Class<?>> m() {
        return this.f9659c.i().j(this.f9660d.getClass(), this.f9663g, this.f9667k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Z> b3.f<Z> n(t<Z> tVar) {
        return this.f9659c.i().k(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> com.bumptech.glide.load.data.e<T> o(T t10) {
        return this.f9659c.i().l(t10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b3.b p() {
        return this.f9670n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <X> b3.a<X> q(X x10) {
        return this.f9659c.i().m(x10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Class<?> r() {
        return (Class<Transcode>) this.f9667k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Z> b3.g<Z> s(Class<Z> cls) {
        b3.g<Z> gVar = (b3.g<Z>) this.f9666j.get(cls);
        if (gVar == null) {
            Iterator<Map.Entry<Class<?>, b3.g<?>>> it2 = this.f9666j.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, b3.g<?>> next = it2.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    gVar = (b3.g<Z>) next.getValue();
                    break;
                }
            }
        }
        if (gVar == null) {
            if (this.f9666j.isEmpty() && this.f9673q) {
                throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
            }
            return i3.n.c();
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int t() {
        return this.f9661e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean u(Class<?> cls) {
        if (h(cls) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public <R> void v(com.bumptech.glide.d dVar, Object obj, b3.b bVar, int i10, int i11, i iVar, Class<?> cls, Class<R> cls2, Priority priority, b3.d dVar2, Map<Class<?>, b3.g<?>> map, boolean z10, boolean z11, DecodeJob.e eVar) {
        this.f9659c = dVar;
        this.f9660d = obj;
        this.f9670n = bVar;
        this.f9661e = i10;
        this.f9662f = i11;
        this.f9672p = iVar;
        this.f9663g = cls;
        this.f9664h = eVar;
        this.f9667k = cls2;
        this.f9671o = priority;
        this.f9665i = dVar2;
        this.f9666j = map;
        this.f9673q = z10;
        this.f9674r = z11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean w(t<?> tVar) {
        return this.f9659c.i().n(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x() {
        return this.f9674r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y(b3.b bVar) {
        List<o.a<?>> g10 = g();
        int size = g10.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (g10.get(i10).f42803a.equals(bVar)) {
                return true;
            }
        }
        return false;
    }
}
