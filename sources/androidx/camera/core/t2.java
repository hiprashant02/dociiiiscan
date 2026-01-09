package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.t2;
import androidx.concurrent.futures.c;
import com.ironsource.b9;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: SurfaceRequest.java */
/* loaded from: classes.dex */
public final class t2 {

    /* renamed from: p  reason: collision with root package name */
    public static final Range<Integer> f3340p = androidx.camera.core.impl.f2.f2931a;

    /* renamed from: a  reason: collision with root package name */
    private final Object f3341a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Size f3342b;

    /* renamed from: c  reason: collision with root package name */
    private final b0 f3343c;

    /* renamed from: d  reason: collision with root package name */
    private final Range<Integer> f3344d;

    /* renamed from: e  reason: collision with root package name */
    private final CameraInternal f3345e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f3346f;

    /* renamed from: g  reason: collision with root package name */
    final com.google.common.util.concurrent.f<Surface> f3347g;

    /* renamed from: h  reason: collision with root package name */
    private final c.a<Surface> f3348h;

    /* renamed from: i  reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f3349i;

    /* renamed from: j  reason: collision with root package name */
    private final c.a<Void> f3350j;

    /* renamed from: k  reason: collision with root package name */
    private final c.a<Void> f3351k;

    /* renamed from: l  reason: collision with root package name */
    private final DeferrableSurface f3352l;

    /* renamed from: m  reason: collision with root package name */
    private h f3353m;

    /* renamed from: n  reason: collision with root package name */
    private i f3354n;

    /* renamed from: o  reason: collision with root package name */
    private Executor f3355o;

    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    class a implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f3356a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f3357b;

        a(c.a aVar, com.google.common.util.concurrent.f fVar) {
            this.f3356a = aVar;
            this.f3357b = fVar;
        }

        @Override // z.c
        public void a(Throwable th2) {
            if (th2 instanceof f) {
                androidx.core.util.i.i(this.f3357b.cancel(false));
            } else {
                androidx.core.util.i.i(this.f3356a.c(null));
            }
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r22) {
            androidx.core.util.i.i(this.f3356a.c(null));
        }
    }

    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    class b extends DeferrableSurface {
        b(Size size, int i10) {
            super(size, i10);
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        protected com.google.common.util.concurrent.f<Surface> r() {
            return t2.this.f3347g;
        }
    }

    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    class c implements z.c<Surface> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f3360a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f3361b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f3362c;

        c(com.google.common.util.concurrent.f fVar, c.a aVar, String str) {
            this.f3360a = fVar;
            this.f3361b = aVar;
            this.f3362c = str;
        }

        @Override // z.c
        public void a(Throwable th2) {
            if (th2 instanceof CancellationException) {
                c.a aVar = this.f3361b;
                androidx.core.util.i.i(aVar.f(new f(this.f3362c + " cancelled.", th2)));
                return;
            }
            this.f3361b.c(null);
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Surface surface) {
            z.n.C(this.f3360a, this.f3361b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    public class d implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.a f3364a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Surface f3365b;

        d(androidx.core.util.a aVar, Surface surface) {
            this.f3364a = aVar;
            this.f3365b = surface;
        }

        @Override // z.c
        public void a(Throwable th2) {
            androidx.core.util.i.j(th2 instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.f3364a.accept(g.c(1, this.f3365b));
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r32) {
            this.f3364a.accept(g.c(0, this.f3365b));
        }
    }

    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    private static final class f extends RuntimeException {
        f(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    public static abstract class g {
        static g c(int i10, Surface surface) {
            return new l(i10, surface);
        }

        public abstract int a();

        public abstract Surface b();
    }

    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    public static abstract class h {
        public static h g(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
            return new m(rect, i10, i11, z10, matrix, z11);
        }

        public abstract Rect a();

        public abstract int b();

        public abstract Matrix c();

        public abstract int d();

        public abstract boolean e();

        public abstract boolean f();
    }

    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    public interface i {
        void a(h hVar);
    }

    public t2(Size size, CameraInternal cameraInternal, boolean z10, b0 b0Var, Range<Integer> range, Runnable runnable) {
        this.f3342b = size;
        this.f3345e = cameraInternal;
        this.f3346f = z10;
        this.f3343c = b0Var;
        this.f3344d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + b9.i.f23668e;
        final AtomicReference atomicReference = new AtomicReference(null);
        com.google.common.util.concurrent.f a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.core.k2
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object t10;
                t10 = t2.t(atomicReference, str, aVar);
                return t10;
            }
        });
        c.a<Void> aVar = (c.a) androidx.core.util.i.g((c.a) atomicReference.get());
        this.f3351k = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        com.google.common.util.concurrent.f<Void> a11 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.core.l2
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar2) {
                Object u10;
                u10 = t2.u(atomicReference2, str, aVar2);
                return u10;
            }
        });
        this.f3349i = a11;
        z.n.j(a11, new a(aVar, a10), androidx.camera.core.impl.utils.executor.a.a());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        com.google.common.util.concurrent.f<Surface> a12 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.core.m2
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar2) {
                Object v10;
                v10 = t2.v(atomicReference3, str, aVar2);
                return v10;
            }
        });
        this.f3347g = a12;
        this.f3348h = (c.a) androidx.core.util.i.g((c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f3352l = bVar;
        com.google.common.util.concurrent.f<Void> k10 = bVar.k();
        z.n.j(a12, new c(k10, (c.a) androidx.core.util.i.g((c.a) atomicReference2.get()), str), androidx.camera.core.impl.utils.executor.a.a());
        k10.addListener(new Runnable() { // from class: androidx.camera.core.n2
            @Override // java.lang.Runnable
            public final void run() {
                t2.this.w();
            }
        }, androidx.camera.core.impl.utils.executor.a.a());
        this.f3350j = p(androidx.camera.core.impl.utils.executor.a.a(), runnable);
    }

    private c.a<Void> p(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        z.n.j(androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.core.p2
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object s10;
                s10 = t2.this.s(atomicReference, aVar);
                return s10;
            }
        }), new e(runnable), executor);
        return (c.a) androidx.core.util.i.g((c.a) atomicReference.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s(AtomicReference atomicReference, c.a aVar) {
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + hashCode() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object t(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object u(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object v(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.f3347g.cancel(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(androidx.core.util.a aVar, Surface surface) {
        aVar.accept(g.c(3, surface));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(androidx.core.util.a aVar, Surface surface) {
        aVar.accept(g.c(4, surface));
    }

    public void B(final Surface surface, Executor executor, final androidx.core.util.a<g> aVar) {
        if (!this.f3348h.c(surface) && !this.f3347g.isCancelled()) {
            androidx.core.util.i.i(this.f3347g.isDone());
            try {
                this.f3347g.get();
                executor.execute(new Runnable() { // from class: androidx.camera.core.q2
                    @Override // java.lang.Runnable
                    public final void run() {
                        t2.x(androidx.core.util.a.this, surface);
                    }
                });
                return;
            } catch (InterruptedException | ExecutionException unused) {
                executor.execute(new Runnable() { // from class: androidx.camera.core.r2
                    @Override // java.lang.Runnable
                    public final void run() {
                        t2.y(androidx.core.util.a.this, surface);
                    }
                });
                return;
            }
        }
        z.n.j(this.f3349i, new d(aVar, surface), executor);
    }

    public void C(Executor executor, final i iVar) {
        final h hVar;
        synchronized (this.f3341a) {
            this.f3354n = iVar;
            this.f3355o = executor;
            hVar = this.f3353m;
        }
        if (hVar != null) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.s2
                @Override // java.lang.Runnable
                public final void run() {
                    t2.i.this.a(hVar);
                }
            });
        }
    }

    public void D(final h hVar) {
        final i iVar;
        Executor executor;
        synchronized (this.f3341a) {
            this.f3353m = hVar;
            iVar = this.f3354n;
            executor = this.f3355o;
        }
        if (iVar != null && executor != null) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.o2
                @Override // java.lang.Runnable
                public final void run() {
                    t2.i.this.a(hVar);
                }
            });
        }
    }

    public boolean E() {
        return this.f3348h.f(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }

    public void j(Executor executor, Runnable runnable) {
        this.f3351k.a(runnable, executor);
    }

    public void k() {
        synchronized (this.f3341a) {
            this.f3354n = null;
            this.f3355o = null;
        }
    }

    public CameraInternal l() {
        return this.f3345e;
    }

    public DeferrableSurface m() {
        return this.f3352l;
    }

    public b0 n() {
        return this.f3343c;
    }

    public Size o() {
        return this.f3342b;
    }

    public boolean q() {
        E();
        return this.f3350j.c(null);
    }

    public boolean r() {
        return this.f3346f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SurfaceRequest.java */
    /* loaded from: classes.dex */
    public class e implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f3367a;

        e(Runnable runnable) {
            this.f3367a = runnable;
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
            this.f3367a.run();
        }

        @Override // z.c
        public void a(Throwable th2) {
        }
    }
}
