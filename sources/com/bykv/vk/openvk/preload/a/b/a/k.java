package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.n;
import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.r;
/* compiled from: TreeTypeAdapter.java */
/* loaded from: classes.dex */
public final class k<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    private final n<T> f10119a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.g<T> f10120b;

    /* renamed from: c  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.d f10121c;

    /* renamed from: d  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.c.a<T> f10122d;

    /* renamed from: g  reason: collision with root package name */
    private q<T> f10125g;

    /* renamed from: f  reason: collision with root package name */
    private final k<T>.a f10124f = new a(this, (byte) 0);

    /* renamed from: e  reason: collision with root package name */
    private final r f10123e = null;

    /* compiled from: TreeTypeAdapter.java */
    /* loaded from: classes.dex */
    final class a {
        private a() {
        }

        /* synthetic */ a(k kVar, byte b10) {
            this();
        }
    }

    public k(n<T> nVar, com.bykv.vk.openvk.preload.a.g<T> gVar, com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        this.f10119a = nVar;
        this.f10120b = gVar;
        this.f10121c = dVar;
        this.f10122d = aVar;
    }

    private q<T> b() {
        q<T> qVar = this.f10125g;
        if (qVar != null) {
            return qVar;
        }
        q<T> a10 = this.f10121c.a((r) null, this.f10122d);
        this.f10125g = a10;
        return a10;
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) {
        if (this.f10120b == null) {
            return b().a(aVar);
        }
        if (com.bykv.vk.openvk.preload.falconx.a.a.a(aVar) instanceof com.bykv.vk.openvk.preload.a.j) {
            return null;
        }
        return this.f10120b.a();
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10) {
        n<T> nVar = this.f10119a;
        if (nVar == null) {
            b().a(cVar, t10);
        } else if (t10 == null) {
            cVar.h();
        } else {
            com.bykv.vk.openvk.preload.falconx.a.a.a(nVar.a(), cVar);
        }
    }
}
