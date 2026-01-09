package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.concurrent.futures.c;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public abstract class DeferrableSurface {

    /* renamed from: k  reason: collision with root package name */
    public static final Size f2826k = new Size(0, 0);

    /* renamed from: l  reason: collision with root package name */
    private static final boolean f2827l = androidx.camera.core.n1.f("DeferrableSurface");

    /* renamed from: m  reason: collision with root package name */
    private static final AtomicInteger f2828m = new AtomicInteger(0);

    /* renamed from: n  reason: collision with root package name */
    private static final AtomicInteger f2829n = new AtomicInteger(0);

    /* renamed from: a  reason: collision with root package name */
    private final Object f2830a;

    /* renamed from: b  reason: collision with root package name */
    private int f2831b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2832c;

    /* renamed from: d  reason: collision with root package name */
    private c.a<Void> f2833d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f2834e;

    /* renamed from: f  reason: collision with root package name */
    private c.a<Void> f2835f;

    /* renamed from: g  reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f2836g;

    /* renamed from: h  reason: collision with root package name */
    private final Size f2837h;

    /* renamed from: i  reason: collision with root package name */
    private final int f2838i;

    /* renamed from: j  reason: collision with root package name */
    Class<?> f2839j;

    /* loaded from: classes.dex */
    public static final class SurfaceClosedException extends Exception {

        /* renamed from: a  reason: collision with root package name */
        DeferrableSurface f2840a;

        public SurfaceClosedException(String str, DeferrableSurface deferrableSurface) {
            super(str);
            this.f2840a = deferrableSurface;
        }

        public DeferrableSurface a() {
            return this.f2840a;
        }
    }

    /* loaded from: classes.dex */
    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(String str) {
            super(str);
        }
    }

    public DeferrableSurface() {
        this(f2826k, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(c.a aVar) {
        synchronized (this.f2830a) {
            this.f2833d = aVar;
        }
        return "DeferrableSurface-termination(" + this + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(c.a aVar) {
        synchronized (this.f2830a) {
            this.f2835f = aVar;
        }
        return "DeferrableSurface-close(" + this + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str) {
        try {
            this.f2834e.get();
            q("Surface terminated", f2829n.decrementAndGet(), f2828m.get());
        } catch (Exception e10) {
            androidx.camera.core.n1.c("DeferrableSurface", "Unexpected surface termination for " + this + "\nStack Trace:\n" + str);
            synchronized (this.f2830a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", this, Boolean.valueOf(this.f2832c), Integer.valueOf(this.f2831b)), e10);
            }
        }
    }

    private void q(String str, int i10, int i11) {
        if (!f2827l && androidx.camera.core.n1.f("DeferrableSurface")) {
            androidx.camera.core.n1.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        androidx.camera.core.n1.a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public void d() {
        c.a<Void> aVar;
        synchronized (this.f2830a) {
            if (!this.f2832c) {
                this.f2832c = true;
                this.f2835f.c(null);
                if (this.f2831b == 0) {
                    aVar = this.f2833d;
                    this.f2833d = null;
                } else {
                    aVar = null;
                }
                if (androidx.camera.core.n1.f("DeferrableSurface")) {
                    androidx.camera.core.n1.a("DeferrableSurface", "surface closed,  useCount=" + this.f2831b + " closed=true " + this);
                }
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void e() {
        c.a<Void> aVar;
        synchronized (this.f2830a) {
            int i10 = this.f2831b;
            if (i10 != 0) {
                int i11 = i10 - 1;
                this.f2831b = i11;
                if (i11 == 0 && this.f2832c) {
                    aVar = this.f2833d;
                    this.f2833d = null;
                } else {
                    aVar = null;
                }
                if (androidx.camera.core.n1.f("DeferrableSurface")) {
                    androidx.camera.core.n1.a("DeferrableSurface", "use count-1,  useCount=" + this.f2831b + " closed=" + this.f2832c + TokenAuthenticationScheme.SCHEME_DELIMITER + this);
                    if (this.f2831b == 0) {
                        q("Surface no longer in use", f2829n.get(), f2828m.decrementAndGet());
                    }
                }
            } else {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public com.google.common.util.concurrent.f<Void> f() {
        return z.n.B(this.f2836g);
    }

    public Class<?> g() {
        return this.f2839j;
    }

    public Size h() {
        return this.f2837h;
    }

    public int i() {
        return this.f2838i;
    }

    public final com.google.common.util.concurrent.f<Surface> j() {
        synchronized (this.f2830a) {
            if (this.f2832c) {
                return z.n.n(new SurfaceClosedException("DeferrableSurface already closed.", this));
            }
            return r();
        }
    }

    public com.google.common.util.concurrent.f<Void> k() {
        return z.n.B(this.f2834e);
    }

    public void l() {
        synchronized (this.f2830a) {
            int i10 = this.f2831b;
            if (i10 == 0 && this.f2832c) {
                throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
            }
            this.f2831b = i10 + 1;
            if (androidx.camera.core.n1.f("DeferrableSurface")) {
                if (this.f2831b == 1) {
                    q("New surface in use", f2829n.get(), f2828m.incrementAndGet());
                }
                androidx.camera.core.n1.a("DeferrableSurface", "use count+1, useCount=" + this.f2831b + TokenAuthenticationScheme.SCHEME_DELIMITER + this);
            }
        }
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f2830a) {
            z10 = this.f2832c;
        }
        return z10;
    }

    protected abstract com.google.common.util.concurrent.f<Surface> r();

    public void s(Class<?> cls) {
        this.f2839j = cls;
    }

    public DeferrableSurface(Size size, int i10) {
        this.f2830a = new Object();
        this.f2831b = 0;
        this.f2832c = false;
        this.f2837h = size;
        this.f2838i = i10;
        com.google.common.util.concurrent.f<Void> a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.core.impl.j0
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object n10;
                n10 = DeferrableSurface.this.n(aVar);
                return n10;
            }
        });
        this.f2834e = a10;
        this.f2836g = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.core.impl.k0
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object o10;
                o10 = DeferrableSurface.this.o(aVar);
                return o10;
            }
        });
        if (androidx.camera.core.n1.f("DeferrableSurface")) {
            q("Surface created", f2829n.incrementAndGet(), f2828m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            a10.addListener(new Runnable() { // from class: androidx.camera.core.impl.l0
                @Override // java.lang.Runnable
                public final void run() {
                    DeferrableSurface.this.p(stackTraceString);
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
        }
    }
}
