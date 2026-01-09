package androidx.camera.core;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.c2;
import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import androidx.camera.core.y;
import androidx.concurrent.futures.c;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class CameraX {

    /* renamed from: o  reason: collision with root package name */
    private static final Object f2664o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private static final SparseArray<Integer> f2665p = new SparseArray<>();

    /* renamed from: a  reason: collision with root package name */
    final androidx.camera.core.impl.a0 f2666a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f2667b;

    /* renamed from: c  reason: collision with root package name */
    private final y f2668c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f2669d;

    /* renamed from: e  reason: collision with root package name */
    private final Handler f2670e;

    /* renamed from: f  reason: collision with root package name */
    private final HandlerThread f2671f;

    /* renamed from: g  reason: collision with root package name */
    private androidx.camera.core.impl.v f2672g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.camera.core.impl.u f2673h;

    /* renamed from: i  reason: collision with root package name */
    private UseCaseConfigFactory f2674i;

    /* renamed from: j  reason: collision with root package name */
    private final c2 f2675j;

    /* renamed from: k  reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f2676k;

    /* renamed from: l  reason: collision with root package name */
    private InternalInitState f2677l;

    /* renamed from: m  reason: collision with root package name */
    private com.google.common.util.concurrent.f<Void> f2678m;

    /* renamed from: n  reason: collision with root package name */
    private final Integer f2679n;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum InternalInitState {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public CameraX(Context context, y.b bVar) {
        this(context, bVar, new androidx.camera.core.impl.t1());
    }

    private static y.b g(Context context) {
        String str;
        Application b10 = y.f.b(context);
        if (b10 instanceof y.b) {
            return (y.b) b10;
        }
        try {
            Context a10 = y.f.a(context);
            Bundle bundle = a10.getPackageManager().getServiceInfo(new ComponentName(a10, MetadataHolderService.class), 640).metaData;
            if (bundle != null) {
                str = bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER");
            } else {
                str = null;
            }
            if (str == null) {
                n1.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                return null;
            }
            return (y.b) Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            n1.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e10);
            return null;
        }
    }

    private static void j(Integer num) {
        synchronized (f2664o) {
            if (num == null) {
                return;
            }
            androidx.core.util.i.c(num.intValue(), 3, 6, "minLogLevel");
            SparseArray<Integer> sparseArray = f2665p;
            int i10 = 1;
            if (sparseArray.get(num.intValue()) != null) {
                i10 = 1 + sparseArray.get(num.intValue()).intValue();
            }
            sparseArray.put(num.intValue(), Integer.valueOf(i10));
            r();
        }
    }

    private void k(final Executor executor, final long j10, final int i10, final Context context, final c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.w
            @Override // java.lang.Runnable
            public final void run() {
                CameraX.this.n(context, executor, i10, aVar, j10);
            }
        });
    }

    private com.google.common.util.concurrent.f<Void> l(final Context context) {
        boolean z10;
        com.google.common.util.concurrent.f<Void> a10;
        synchronized (this.f2667b) {
            if (this.f2677l == InternalInitState.UNINITIALIZED) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "CameraX.initInternal() should only be called once per instance");
            this.f2677l = InternalInitState.INITIALIZING;
            a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.core.v
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object o10;
                    o10 = CameraX.this.o(context, aVar);
                    return o10;
                }
            });
        }
        return a10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(Executor executor, long j10, int i10, Context context, c.a aVar) {
        k(executor, j10, i10 + 1, context, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(Context context, final Executor executor, final int i10, final c.a aVar, final long j10) {
        v.a a02;
        y1.a.a("CX:initAndRetryRecursively");
        final Context a10 = y.f.a(context);
        try {
            try {
                a02 = this.f2668c.a0(null);
            } finally {
                y1.a.b();
            }
        } catch (InitializationException | CameraValidator.CameraIdListIncorrectException | RuntimeException e10) {
            androidx.camera.core.impl.y yVar = new androidx.camera.core.impl.y(j10, i10, e10);
            c2.c b10 = this.f2675j.b(yVar);
            q(yVar);
            if (b10.d() && i10 < Integer.MAX_VALUE) {
                n1.m("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e10);
                androidx.core.os.j.b(this.f2670e, new Runnable() { // from class: androidx.camera.core.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        CameraX.this.m(executor, j10, i10, a10, aVar);
                    }
                }, "retry_token", b10.b());
            } else {
                synchronized (this.f2667b) {
                    this.f2677l = InternalInitState.INITIALIZING_ERROR;
                }
                if (b10.c()) {
                    p();
                    aVar.c(null);
                } else if (e10 instanceof CameraValidator.CameraIdListIncorrectException) {
                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator.CameraIdListIncorrectException) e10).a();
                    n1.d("CameraX", str, e10);
                    aVar.f(new InitializationException(new CameraUnavailableException(3, str)));
                } else if (e10 instanceof InitializationException) {
                    aVar.f(e10);
                } else {
                    aVar.f(new InitializationException(e10));
                }
            }
        }
        if (a02 != null) {
            androidx.camera.core.impl.e0 a11 = androidx.camera.core.impl.e0.a(this.f2669d, this.f2670e);
            u Y = this.f2668c.Y(null);
            this.f2672g = a02.a(a10, a11, Y, this.f2668c.b0());
            u.a d02 = this.f2668c.d0(null);
            if (d02 != null) {
                this.f2673h = d02.a(a10, this.f2672g.c(), this.f2672g.b());
                UseCaseConfigFactory.b g02 = this.f2668c.g0(null);
                if (g02 != null) {
                    this.f2674i = g02.a(a10);
                    if (executor instanceof q) {
                        ((q) executor).c(this.f2672g);
                    }
                    this.f2666a.b(this.f2672g);
                    CameraValidator.a(a10, this.f2666a, Y);
                    if (i10 > 1) {
                        q(null);
                    }
                    p();
                    aVar.c(null);
                    return;
                }
                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
            }
            throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
        }
        throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(Context context, c.a aVar) {
        k(this.f2669d, SystemClock.elapsedRealtime(), 1, context, aVar);
        return "CameraX initInternal";
    }

    private void p() {
        synchronized (this.f2667b) {
            this.f2677l = InternalInitState.INITIALIZED;
        }
    }

    private void q(c2.b bVar) {
        int i10;
        if (y1.a.d()) {
            if (bVar != null) {
                i10 = bVar.getStatus();
            } else {
                i10 = -1;
            }
            y1.a.f("CX:CameraProvider-RetryStatus", i10);
        }
    }

    private static void r() {
        SparseArray<Integer> sparseArray = f2665p;
        if (sparseArray.size() == 0) {
            n1.i();
        } else if (sparseArray.get(3) != null) {
            n1.j(3);
        } else if (sparseArray.get(4) != null) {
            n1.j(4);
        } else if (sparseArray.get(5) != null) {
            n1.j(5);
        } else if (sparseArray.get(6) != null) {
            n1.j(6);
        }
    }

    private static void s(Context context, androidx.camera.core.impl.r1 r1Var, m.a<Context, androidx.camera.core.impl.r1> aVar) {
        if (r1Var != null) {
            n1.a("CameraX", "QuirkSettings from CameraXConfig: " + r1Var);
        } else {
            r1Var = aVar.apply(context);
            n1.a("CameraX", "QuirkSettings from app metadata: " + r1Var);
        }
        if (r1Var == null) {
            r1Var = androidx.camera.core.impl.s1.f3039b;
            n1.a("CameraX", "QuirkSettings by default: " + r1Var);
        }
        androidx.camera.core.impl.s1.b().d(r1Var);
    }

    public androidx.camera.core.impl.u d() {
        androidx.camera.core.impl.u uVar = this.f2673h;
        if (uVar != null) {
            return uVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public androidx.camera.core.impl.v e() {
        androidx.camera.core.impl.v vVar = this.f2672g;
        if (vVar != null) {
            return vVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public androidx.camera.core.impl.a0 f() {
        return this.f2666a;
    }

    public UseCaseConfigFactory h() {
        UseCaseConfigFactory useCaseConfigFactory = this.f2674i;
        if (useCaseConfigFactory != null) {
            return useCaseConfigFactory;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public com.google.common.util.concurrent.f<Void> i() {
        return this.f2676k;
    }

    CameraX(Context context, y.b bVar, m.a<Context, androidx.camera.core.impl.r1> aVar) {
        this.f2666a = new androidx.camera.core.impl.a0();
        this.f2667b = new Object();
        this.f2677l = InternalInitState.UNINITIALIZED;
        this.f2678m = z.n.p(null);
        if (bVar != null) {
            this.f2668c = bVar.getCameraXConfig();
        } else {
            y.b g10 = g(context);
            if (g10 != null) {
                this.f2668c = g10.getCameraXConfig();
            } else {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
        }
        s(context, this.f2668c.e0(), aVar);
        Executor Z = this.f2668c.Z(null);
        Handler f02 = this.f2668c.f0(null);
        this.f2669d = Z == null ? new q() : Z;
        if (f02 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f2671f = handlerThread;
            handlerThread.start();
            this.f2670e = androidx.core.os.j.a(handlerThread.getLooper());
        } else {
            this.f2671f = null;
            this.f2670e = f02;
        }
        Integer num = (Integer) this.f2668c.g(y.O, null);
        this.f2679n = num;
        j(num);
        this.f2675j = new c2.a(this.f2668c.c0()).a();
        this.f2676k = l(context);
    }
}
