package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.o;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import e3.a;
import e3.h;
import java.util.Map;
import java.util.concurrent.Executor;
import u3.a;
/* compiled from: Engine.java */
/* loaded from: classes.dex */
public class j implements l, h.a, o.a {

    /* renamed from: i  reason: collision with root package name */
    private static final boolean f9685i = Log.isLoggable("Engine", 2);

    /* renamed from: a  reason: collision with root package name */
    private final q f9686a;

    /* renamed from: b  reason: collision with root package name */
    private final n f9687b;

    /* renamed from: c  reason: collision with root package name */
    private final e3.h f9688c;

    /* renamed from: d  reason: collision with root package name */
    private final b f9689d;

    /* renamed from: e  reason: collision with root package name */
    private final w f9690e;

    /* renamed from: f  reason: collision with root package name */
    private final c f9691f;

    /* renamed from: g  reason: collision with root package name */
    private final a f9692g;

    /* renamed from: h  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f9693h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final DecodeJob.e f9694a;

        /* renamed from: b  reason: collision with root package name */
        final androidx.core.util.f<DecodeJob<?>> f9695b = u3.a.d(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, new C0161a());

        /* renamed from: c  reason: collision with root package name */
        private int f9696c;

        /* compiled from: Engine.java */
        /* renamed from: com.bumptech.glide.load.engine.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0161a implements a.d<DecodeJob<?>> {
            C0161a() {
            }

            @Override // u3.a.d
            /* renamed from: a */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.f9694a, aVar.f9695b);
            }
        }

        a(DecodeJob.e eVar) {
            this.f9694a = eVar;
        }

        <R> DecodeJob<R> a(com.bumptech.glide.d dVar, Object obj, m mVar, b3.b bVar, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, b3.g<?>> map, boolean z10, boolean z11, boolean z12, b3.d dVar2, DecodeJob.b<R> bVar2) {
            DecodeJob decodeJob = (DecodeJob) t3.k.d(this.f9695b.b());
            int i12 = this.f9696c;
            this.f9696c = i12 + 1;
            return decodeJob.n(dVar, obj, mVar, bVar, i10, i11, cls, cls2, priority, iVar, map, z10, z11, z12, dVar2, bVar2, i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final f3.a f9698a;

        /* renamed from: b  reason: collision with root package name */
        final f3.a f9699b;

        /* renamed from: c  reason: collision with root package name */
        final f3.a f9700c;

        /* renamed from: d  reason: collision with root package name */
        final f3.a f9701d;

        /* renamed from: e  reason: collision with root package name */
        final l f9702e;

        /* renamed from: f  reason: collision with root package name */
        final o.a f9703f;

        /* renamed from: g  reason: collision with root package name */
        final androidx.core.util.f<k<?>> f9704g = u3.a.d(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, new a());

        /* compiled from: Engine.java */
        /* loaded from: classes.dex */
        class a implements a.d<k<?>> {
            a() {
            }

            @Override // u3.a.d
            /* renamed from: a */
            public k<?> create() {
                b bVar = b.this;
                return new k<>(bVar.f9698a, bVar.f9699b, bVar.f9700c, bVar.f9701d, bVar.f9702e, bVar.f9703f, bVar.f9704g);
            }
        }

        b(f3.a aVar, f3.a aVar2, f3.a aVar3, f3.a aVar4, l lVar, o.a aVar5) {
            this.f9698a = aVar;
            this.f9699b = aVar2;
            this.f9700c = aVar3;
            this.f9701d = aVar4;
            this.f9702e = lVar;
            this.f9703f = aVar5;
        }

        <R> k<R> a(b3.b bVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((k) t3.k.d(this.f9704g.b())).l(bVar, z10, z11, z12, z13);
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    private static class c implements DecodeJob.e {

        /* renamed from: a  reason: collision with root package name */
        private final a.InterfaceC0513a f9706a;

        /* renamed from: b  reason: collision with root package name */
        private volatile e3.a f9707b;

        c(a.InterfaceC0513a interfaceC0513a) {
            this.f9706a = interfaceC0513a;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.e
        public e3.a a() {
            if (this.f9707b == null) {
                synchronized (this) {
                    if (this.f9707b == null) {
                        this.f9707b = this.f9706a.build();
                    }
                    if (this.f9707b == null) {
                        this.f9707b = new e3.b();
                    }
                }
            }
            return this.f9707b;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public class d {

        /* renamed from: a  reason: collision with root package name */
        private final k<?> f9708a;

        /* renamed from: b  reason: collision with root package name */
        private final com.bumptech.glide.request.i f9709b;

        d(com.bumptech.glide.request.i iVar, k<?> kVar) {
            this.f9709b = iVar;
            this.f9708a = kVar;
        }

        public void a() {
            synchronized (j.this) {
                this.f9708a.r(this.f9709b);
            }
        }
    }

    public j(e3.h hVar, a.InterfaceC0513a interfaceC0513a, f3.a aVar, f3.a aVar2, f3.a aVar3, f3.a aVar4, boolean z10) {
        this(hVar, interfaceC0513a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z10);
    }

    private o<?> e(b3.b bVar) {
        t<?> c10 = this.f9688c.c(bVar);
        if (c10 == null) {
            return null;
        }
        if (c10 instanceof o) {
            return (o) c10;
        }
        return new o<>(c10, true, true, bVar, this);
    }

    private o<?> g(b3.b bVar) {
        o<?> e10 = this.f9693h.e(bVar);
        if (e10 != null) {
            e10.a();
        }
        return e10;
    }

    private o<?> h(b3.b bVar) {
        o<?> e10 = e(bVar);
        if (e10 != null) {
            e10.a();
            this.f9693h.a(bVar, e10);
        }
        return e10;
    }

    private o<?> i(m mVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        o<?> g10 = g(mVar);
        if (g10 != null) {
            if (f9685i) {
                j("Loaded resource from active resources", j10, mVar);
            }
            return g10;
        }
        o<?> h10 = h(mVar);
        if (h10 == null) {
            return null;
        }
        if (f9685i) {
            j("Loaded resource from cache", j10, mVar);
        }
        return h10;
    }

    private static void j(String str, long j10, b3.b bVar) {
        Log.v("Engine", str + " in " + t3.g.a(j10) + "ms, key: " + bVar);
    }

    private <R> d l(com.bumptech.glide.d dVar, Object obj, b3.b bVar, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, b3.g<?>> map, boolean z10, boolean z11, b3.d dVar2, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar2, Executor executor, m mVar, long j10) {
        k<?> a10 = this.f9686a.a(mVar, z15);
        if (a10 != null) {
            a10.b(iVar2, executor);
            if (f9685i) {
                j("Added to existing load", j10, mVar);
            }
            return new d(iVar2, a10);
        }
        k<R> a11 = this.f9689d.a(mVar, z12, z13, z14, z15);
        DecodeJob<R> a12 = this.f9692g.a(dVar, obj, mVar, bVar, i10, i11, cls, cls2, priority, iVar, map, z10, z11, z15, dVar2, a11);
        this.f9686a.c(mVar, a11);
        a11.b(iVar2, executor);
        a11.s(a12);
        if (f9685i) {
            j("Started new load", j10, mVar);
        }
        return new d(iVar2, a11);
    }

    @Override // e3.h.a
    public void a(t<?> tVar) {
        this.f9690e.a(tVar, true);
    }

    @Override // com.bumptech.glide.load.engine.o.a
    public void b(b3.b bVar, o<?> oVar) {
        this.f9693h.d(bVar);
        if (oVar.d()) {
            this.f9688c.e(bVar, oVar);
        } else {
            this.f9690e.a(oVar, false);
        }
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void c(k<?> kVar, b3.b bVar, o<?> oVar) {
        if (oVar != null) {
            if (oVar.d()) {
                this.f9693h.a(bVar, oVar);
            }
        }
        this.f9686a.d(bVar, kVar);
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void d(k<?> kVar, b3.b bVar) {
        this.f9686a.d(bVar, kVar);
    }

    public <R> d f(com.bumptech.glide.d dVar, Object obj, b3.b bVar, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, b3.g<?>> map, boolean z10, boolean z11, b3.d dVar2, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar2, Executor executor) {
        long b10 = f9685i ? t3.g.b() : 0L;
        m a10 = this.f9687b.a(obj, bVar, i10, i11, map, cls, cls2, dVar2);
        synchronized (this) {
            o<?> i12 = i(a10, z12, b10);
            if (i12 == null) {
                return l(dVar, obj, bVar, i10, i11, cls, cls2, priority, iVar, map, z10, z11, dVar2, z12, z13, z14, z15, iVar2, executor, a10, b10);
            }
            iVar2.c(i12, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    public void k(t<?> tVar) {
        if (tVar instanceof o) {
            ((o) tVar).e();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    j(e3.h hVar, a.InterfaceC0513a interfaceC0513a, f3.a aVar, f3.a aVar2, f3.a aVar3, f3.a aVar4, q qVar, n nVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, w wVar, boolean z10) {
        this.f9688c = hVar;
        c cVar = new c(interfaceC0513a);
        this.f9691f = cVar;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z10) : aVar5;
        this.f9693h = aVar7;
        aVar7.f(this);
        this.f9687b = nVar == null ? new n() : nVar;
        this.f9686a = qVar == null ? new q() : qVar;
        this.f9689d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f9692g = aVar6 == null ? new a(cVar) : aVar6;
        this.f9690e = wVar == null ? new w() : wVar;
        hVar.d(this);
    }
}
