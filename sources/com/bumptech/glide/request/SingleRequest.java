package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.load.engine.t;
import com.ironsource.b9;
import java.util.List;
import java.util.concurrent.Executor;
import t3.l;
/* loaded from: classes.dex */
public final class SingleRequest<R> implements e, q3.g, i {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;

    /* renamed from: a  reason: collision with root package name */
    private int f9938a;

    /* renamed from: b  reason: collision with root package name */
    private final String f9939b;

    /* renamed from: c  reason: collision with root package name */
    private final u3.c f9940c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f9941d;

    /* renamed from: e  reason: collision with root package name */
    private final g<R> f9942e;

    /* renamed from: f  reason: collision with root package name */
    private final RequestCoordinator f9943f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f9944g;

    /* renamed from: h  reason: collision with root package name */
    private final com.bumptech.glide.d f9945h;

    /* renamed from: i  reason: collision with root package name */
    private final Object f9946i;

    /* renamed from: j  reason: collision with root package name */
    private final Class<R> f9947j;

    /* renamed from: k  reason: collision with root package name */
    private final a<?> f9948k;

    /* renamed from: l  reason: collision with root package name */
    private final int f9949l;

    /* renamed from: m  reason: collision with root package name */
    private final int f9950m;

    /* renamed from: n  reason: collision with root package name */
    private final Priority f9951n;

    /* renamed from: o  reason: collision with root package name */
    private final q3.h<R> f9952o;

    /* renamed from: p  reason: collision with root package name */
    private final List<g<R>> f9953p;

    /* renamed from: q  reason: collision with root package name */
    private final r3.g<? super R> f9954q;

    /* renamed from: r  reason: collision with root package name */
    private final Executor f9955r;

    /* renamed from: s  reason: collision with root package name */
    private t<R> f9956s;

    /* renamed from: t  reason: collision with root package name */
    private j.d f9957t;

    /* renamed from: u  reason: collision with root package name */
    private long f9958u;

    /* renamed from: v  reason: collision with root package name */
    private volatile com.bumptech.glide.load.engine.j f9959v;

    /* renamed from: w  reason: collision with root package name */
    private Status f9960w;

    /* renamed from: x  reason: collision with root package name */
    private Drawable f9961x;

    /* renamed from: y  reason: collision with root package name */
    private Drawable f9962y;

    /* renamed from: z  reason: collision with root package name */
    private Drawable f9963z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, a<?> aVar, int i10, int i11, Priority priority, q3.h<R> hVar, g<R> gVar, List<g<R>> list, RequestCoordinator requestCoordinator, com.bumptech.glide.load.engine.j jVar, r3.g<? super R> gVar2, Executor executor) {
        this.f9939b = E ? String.valueOf(super.hashCode()) : null;
        this.f9940c = u3.c.a();
        this.f9941d = obj;
        this.f9944g = context;
        this.f9945h = dVar;
        this.f9946i = obj2;
        this.f9947j = cls;
        this.f9948k = aVar;
        this.f9949l = i10;
        this.f9950m = i11;
        this.f9951n = priority;
        this.f9952o = hVar;
        this.f9942e = gVar;
        this.f9953p = list;
        this.f9943f = requestCoordinator;
        this.f9959v = jVar;
        this.f9954q = gVar2;
        this.f9955r = executor;
        this.f9960w = Status.PENDING;
        if (this.D == null && dVar.g().a(c.C0156c.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(t<R> tVar, R r10, DataSource dataSource, boolean z10) {
        boolean z11;
        boolean s10 = s();
        this.f9960w = Status.COMPLETE;
        this.f9956s = tVar;
        if (this.f9945h.h() <= 3) {
            Log.d("Glide", "Finished loading " + r10.getClass().getSimpleName() + " from " + dataSource + " for " + this.f9946i + " with size [" + this.A + "x" + this.B + "] in " + t3.g.a(this.f9958u) + " ms");
        }
        x();
        boolean z12 = true;
        this.C = true;
        try {
            List<g<R>> list = this.f9953p;
            if (list != null) {
                z11 = false;
                for (g<R> gVar : list) {
                    boolean b10 = z11 | gVar.b(r10, this.f9946i, this.f9952o, dataSource, s10);
                    if (gVar instanceof c) {
                        z11 = ((c) gVar).d(r10, this.f9946i, this.f9952o, dataSource, s10, z10) | b10;
                    } else {
                        z11 = b10;
                    }
                }
            } else {
                z11 = false;
            }
            g<R> gVar2 = this.f9942e;
            if (gVar2 == null || !gVar2.b(r10, this.f9946i, this.f9952o, dataSource, s10)) {
                z12 = false;
            }
            if (!(z11 | z12)) {
                this.f9952o.a(r10, this.f9954q.a(dataSource, s10));
            }
            this.C = false;
            u3.b.f("GlideRequest", this.f9938a);
        } catch (Throwable th2) {
            this.C = false;
            throw th2;
        }
    }

    private void B() {
        Drawable drawable;
        if (!l()) {
            return;
        }
        if (this.f9946i == null) {
            drawable = q();
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = p();
        }
        if (drawable == null) {
            drawable = r();
        }
        this.f9952o.i(drawable);
    }

    private void j() {
        if (!this.C) {
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    private boolean k() {
        RequestCoordinator requestCoordinator = this.f9943f;
        if (requestCoordinator != null && !requestCoordinator.j(this)) {
            return false;
        }
        return true;
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f9943f;
        if (requestCoordinator != null && !requestCoordinator.c(this)) {
            return false;
        }
        return true;
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f9943f;
        if (requestCoordinator != null && !requestCoordinator.d(this)) {
            return false;
        }
        return true;
    }

    private void n() {
        j();
        this.f9940c.c();
        this.f9952o.g(this);
        j.d dVar = this.f9957t;
        if (dVar != null) {
            dVar.a();
            this.f9957t = null;
        }
    }

    private void o(Object obj) {
        List<g<R>> list = this.f9953p;
        if (list == null) {
            return;
        }
        for (g<R> gVar : list) {
            if (gVar instanceof c) {
                ((c) gVar).a(obj);
            }
        }
    }

    private Drawable p() {
        if (this.f9961x == null) {
            Drawable t10 = this.f9948k.t();
            this.f9961x = t10;
            if (t10 == null && this.f9948k.s() > 0) {
                this.f9961x = t(this.f9948k.s());
            }
        }
        return this.f9961x;
    }

    private Drawable q() {
        if (this.f9963z == null) {
            Drawable u10 = this.f9948k.u();
            this.f9963z = u10;
            if (u10 == null && this.f9948k.v() > 0) {
                this.f9963z = t(this.f9948k.v());
            }
        }
        return this.f9963z;
    }

    private Drawable r() {
        if (this.f9962y == null) {
            Drawable A = this.f9948k.A();
            this.f9962y = A;
            if (A == null && this.f9948k.B() > 0) {
                this.f9962y = t(this.f9948k.B());
            }
        }
        return this.f9962y;
    }

    private boolean s() {
        RequestCoordinator requestCoordinator = this.f9943f;
        if (requestCoordinator != null && requestCoordinator.getRoot().a()) {
            return false;
        }
        return true;
    }

    private Drawable t(int i10) {
        Resources.Theme theme;
        if (this.f9948k.G() != null) {
            theme = this.f9948k.G();
        } else {
            theme = this.f9944g.getTheme();
        }
        return k3.i.a(this.f9944g, i10, theme);
    }

    private void u(String str) {
        Log.v("GlideRequest", str + " this: " + this.f9939b);
    }

    private static int v(int i10, float f10) {
        if (i10 != Integer.MIN_VALUE) {
            return Math.round(f10 * i10);
        }
        return i10;
    }

    private void w() {
        RequestCoordinator requestCoordinator = this.f9943f;
        if (requestCoordinator != null) {
            requestCoordinator.e(this);
        }
    }

    private void x() {
        RequestCoordinator requestCoordinator = this.f9943f;
        if (requestCoordinator != null) {
            requestCoordinator.g(this);
        }
    }

    public static <R> SingleRequest<R> y(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, a<?> aVar, int i10, int i11, Priority priority, q3.h<R> hVar, g<R> gVar, List<g<R>> list, RequestCoordinator requestCoordinator, com.bumptech.glide.load.engine.j jVar, r3.g<? super R> gVar2, Executor executor) {
        return new SingleRequest<>(context, dVar, obj, obj2, cls, aVar, i10, i11, priority, hVar, gVar, list, requestCoordinator, jVar, gVar2, executor);
    }

    private void z(GlideException glideException, int i10) {
        boolean z10;
        this.f9940c.c();
        synchronized (this.f9941d) {
            glideException.k(this.D);
            int h10 = this.f9945h.h();
            if (h10 <= i10) {
                Log.w("Glide", "Load failed for [" + this.f9946i + "] with dimensions [" + this.A + "x" + this.B + b9.i.f23668e, glideException);
                if (h10 <= 4) {
                    glideException.g("Glide");
                }
            }
            this.f9957t = null;
            this.f9960w = Status.FAILED;
            w();
            boolean z11 = true;
            this.C = true;
            List<g<R>> list = this.f9953p;
            if (list != null) {
                z10 = false;
                for (g<R> gVar : list) {
                    z10 |= gVar.c(glideException, this.f9946i, this.f9952o, s());
                }
            } else {
                z10 = false;
            }
            g<R> gVar2 = this.f9942e;
            if (gVar2 == null || !gVar2.c(glideException, this.f9946i, this.f9952o, s())) {
                z11 = false;
            }
            if (!(z10 | z11)) {
                B();
            }
            this.C = false;
            u3.b.f("GlideRequest", this.f9938a);
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean a() {
        boolean z10;
        synchronized (this.f9941d) {
            if (this.f9960w == Status.COMPLETE) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean b() {
        boolean z10;
        synchronized (this.f9941d) {
            if (this.f9960w == Status.COMPLETE) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.i
    public void c(t<?> tVar, DataSource dataSource, boolean z10) {
        Object obj;
        String str;
        this.f9940c.c();
        t<?> tVar2 = null;
        try {
            synchronized (this.f9941d) {
                try {
                    this.f9957t = null;
                    if (tVar == null) {
                        d(new GlideException("Expected to receive a Resource<R> with an object of " + this.f9947j + " inside, but instead got null."));
                        return;
                    }
                    Object obj2 = tVar.get();
                    try {
                        if (obj2 != null && this.f9947j.isAssignableFrom(obj2.getClass())) {
                            if (!m()) {
                                this.f9956s = null;
                                this.f9960w = Status.COMPLETE;
                                u3.b.f("GlideRequest", this.f9938a);
                                this.f9959v.k(tVar);
                                return;
                            }
                            A(tVar, obj2, dataSource, z10);
                            return;
                        }
                        this.f9956s = null;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected to receive an object of ");
                        sb2.append(this.f9947j);
                        sb2.append(" but instead got ");
                        if (obj2 != null) {
                            obj = obj2.getClass();
                        } else {
                            obj = "";
                        }
                        sb2.append(obj);
                        sb2.append("{");
                        sb2.append(obj2);
                        sb2.append("} inside Resource{");
                        sb2.append(tVar);
                        sb2.append("}.");
                        if (obj2 != null) {
                            str = "";
                        } else {
                            str = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
                        }
                        sb2.append(str);
                        d(new GlideException(sb2.toString()));
                        this.f9959v.k(tVar);
                    } catch (Throwable th2) {
                        tVar2 = tVar;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (tVar2 != null) {
                this.f9959v.k(tVar2);
            }
            throw th4;
        }
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        synchronized (this.f9941d) {
            j();
            this.f9940c.c();
            Status status = this.f9960w;
            Status status2 = Status.CLEARED;
            if (status == status2) {
                return;
            }
            n();
            t<R> tVar = this.f9956s;
            if (tVar != null) {
                this.f9956s = null;
            } else {
                tVar = null;
            }
            if (k()) {
                this.f9952o.f(r());
            }
            u3.b.f("GlideRequest", this.f9938a);
            this.f9960w = status2;
            if (tVar != null) {
                this.f9959v.k(tVar);
            }
        }
    }

    @Override // com.bumptech.glide.request.i
    public void d(GlideException glideException) {
        z(glideException, 5);
    }

    @Override // q3.g
    public void e(int i10, int i11) {
        Object obj;
        this.f9940c.c();
        Object obj2 = this.f9941d;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = E;
                    if (z10) {
                        u("Got onSizeReady in " + t3.g.a(this.f9958u));
                    }
                    if (this.f9960w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        this.f9960w = status;
                        float F = this.f9948k.F();
                        this.A = v(i10, F);
                        this.B = v(i11, F);
                        if (z10) {
                            u("finished setup for calling load in " + t3.g.a(this.f9958u));
                        }
                        obj = obj2;
                        try {
                            this.f9957t = this.f9959v.f(this.f9945h, this.f9946i, this.f9948k.E(), this.A, this.B, this.f9948k.D(), this.f9947j, this.f9951n, this.f9948k.r(), this.f9948k.H(), this.f9948k.S(), this.f9948k.O(), this.f9948k.x(), this.f9948k.M(), this.f9948k.J(), this.f9948k.I(), this.f9948k.w(), this, this.f9955r);
                            if (this.f9960w != status) {
                                this.f9957t = null;
                            }
                            if (z10) {
                                u("finished onSizeReady in " + t3.g.a(this.f9958u));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean f() {
        boolean z10;
        synchronized (this.f9941d) {
            if (this.f9960w == Status.CLEARED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.i
    public Object g() {
        this.f9940c.c();
        return this.f9941d;
    }

    @Override // com.bumptech.glide.request.e
    public boolean h(e eVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        a<?> aVar;
        Priority priority;
        int i12;
        int i13;
        int i14;
        Object obj2;
        Class<R> cls2;
        a<?> aVar2;
        Priority priority2;
        int i15;
        if (!(eVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f9941d) {
            i10 = this.f9949l;
            i11 = this.f9950m;
            obj = this.f9946i;
            cls = this.f9947j;
            aVar = this.f9948k;
            priority = this.f9951n;
            List<g<R>> list = this.f9953p;
            if (list != null) {
                i12 = list.size();
            } else {
                i12 = 0;
            }
        }
        SingleRequest singleRequest = (SingleRequest) eVar;
        synchronized (singleRequest.f9941d) {
            i13 = singleRequest.f9949l;
            i14 = singleRequest.f9950m;
            obj2 = singleRequest.f9946i;
            cls2 = singleRequest.f9947j;
            aVar2 = singleRequest.f9948k;
            priority2 = singleRequest.f9951n;
            List<g<R>> list2 = singleRequest.f9953p;
            if (list2 != null) {
                i15 = list2.size();
            } else {
                i15 = 0;
            }
        }
        if (i10 == i13 && i11 == i14 && l.d(obj, obj2) && cls.equals(cls2) && l.c(aVar, aVar2) && priority == priority2 && i12 == i15) {
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.request.e
    public void i() {
        int i10;
        synchronized (this.f9941d) {
            j();
            this.f9940c.c();
            this.f9958u = t3.g.b();
            Object obj = this.f9946i;
            if (obj == null) {
                if (l.u(this.f9949l, this.f9950m)) {
                    this.A = this.f9949l;
                    this.B = this.f9950m;
                }
                if (q() == null) {
                    i10 = 5;
                } else {
                    i10 = 3;
                }
                z(new GlideException("Received null model"), i10);
                return;
            }
            Status status = this.f9960w;
            Status status2 = Status.RUNNING;
            if (status != status2) {
                if (status == Status.COMPLETE) {
                    c(this.f9956s, DataSource.MEMORY_CACHE, false);
                    return;
                }
                o(obj);
                this.f9938a = u3.b.b("GlideRequest");
                Status status3 = Status.WAITING_FOR_SIZE;
                this.f9960w = status3;
                if (l.u(this.f9949l, this.f9950m)) {
                    e(this.f9949l, this.f9950m);
                } else {
                    this.f9952o.j(this);
                }
                Status status4 = this.f9960w;
                if ((status4 == status2 || status4 == status3) && l()) {
                    this.f9952o.d(r());
                }
                if (E) {
                    u("finished run method in " + t3.g.a(this.f9958u));
                }
                return;
            }
            throw new IllegalArgumentException("Cannot restart a running request");
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f9941d) {
            Status status = this.f9960w;
            if (status != Status.RUNNING && status != Status.WAITING_FOR_SIZE) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        synchronized (this.f9941d) {
            if (isRunning()) {
                clear();
            }
        }
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.f9941d) {
            obj = this.f9946i;
            cls = this.f9947j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + b9.i.f23668e;
    }
}
