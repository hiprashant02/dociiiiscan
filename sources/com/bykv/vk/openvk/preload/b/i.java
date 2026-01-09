package com.bykv.vk.openvk.preload.b;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealInterceptorChain.java */
/* loaded from: classes.dex */
public final class i implements b {

    /* renamed from: a  reason: collision with root package name */
    protected e f10359a;

    /* renamed from: b  reason: collision with root package name */
    private int f10360b;

    /* renamed from: c  reason: collision with root package name */
    private List<h> f10361c;

    /* renamed from: d  reason: collision with root package name */
    private d f10362d;

    /* compiled from: RealInterceptorChain.java */
    /* loaded from: classes.dex */
    static final class a extends Exception {
        a(Throwable th2) {
            super(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(List<h> list, int i10, e eVar, d dVar) {
        this.f10361c = list;
        this.f10360b = i10;
        this.f10359a = eVar;
        this.f10362d = dVar;
    }

    private d c(Class cls) {
        d dVar = this.f10362d;
        while (dVar != null && dVar.getClass() != cls) {
            dVar = dVar.f10341a;
        }
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(Object obj) {
        d dVar = this.f10362d;
        if (dVar != null) {
            dVar.f10343c = obj;
            dVar.e();
        }
        if (this.f10360b >= this.f10361c.size()) {
            return obj;
        }
        h hVar = this.f10361c.get(this.f10360b);
        Class<? extends d> cls = hVar.f10353a;
        d dVar2 = (d) this.f10359a.a(cls);
        if (dVar2 != null) {
            com.bykv.vk.openvk.preload.b.b.a a10 = hVar.a();
            i iVar = new i(this.f10361c, this.f10360b + 1, this.f10359a, dVar2);
            dVar2.a(iVar, this.f10362d, obj, a10, hVar.b());
            dVar2.c();
            try {
                Object a11 = dVar2.a(iVar, obj);
                dVar2.d();
                return a11;
            } catch (a e10) {
                dVar2.c(e10.getCause());
                throw e10;
            } catch (Throwable th2) {
                dVar2.b(th2);
                throw new a(th2);
            }
        }
        throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + cls);
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object b(Class cls) {
        d c10 = c(cls);
        if (c10 != null) {
            return c10.f10343c;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(Class cls) {
        d c10 = c(cls);
        if (c10 != null) {
            return c10.f10342b;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }
}
