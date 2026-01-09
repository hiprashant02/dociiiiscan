package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import t.h;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SynchronizedCaptureSessionImpl.java */
/* loaded from: classes.dex */
public class a5 extends w4 {

    /* renamed from: o  reason: collision with root package name */
    private final ScheduledExecutorService f2155o;

    /* renamed from: p  reason: collision with root package name */
    private final Object f2156p;

    /* renamed from: q  reason: collision with root package name */
    private List<DeferrableSurface> f2157q;

    /* renamed from: r  reason: collision with root package name */
    com.google.common.util.concurrent.f<List<Void>> f2158r;

    /* renamed from: s  reason: collision with root package name */
    private final t.i f2159s;

    /* renamed from: t  reason: collision with root package name */
    private final t.h f2160t;

    /* renamed from: u  reason: collision with root package name */
    private final t.t f2161u;

    /* renamed from: v  reason: collision with root package name */
    private final t.v f2162v;

    /* renamed from: w  reason: collision with root package name */
    private final AtomicBoolean f2163w;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a5(androidx.camera.core.impl.v1 v1Var, androidx.camera.core.impl.v1 v1Var2, e3 e3Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(e3Var, executor, scheduledExecutorService, handler);
        this.f2156p = new Object();
        boolean z10 = false;
        this.f2163w = new AtomicBoolean(false);
        this.f2159s = new t.i(v1Var, v1Var2);
        this.f2161u = new t.t((v1Var.a(CaptureSessionStuckQuirk.class) || v1Var.a(IncorrectCaptureStateQuirk.class)) ? true : true);
        this.f2160t = new t.h(v1Var2);
        this.f2162v = new t.v(v1Var2);
        this.f2155o = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        O("Session call super.close()");
        super.close();
    }

    private void N() {
        for (q4 q4Var : this.f2564b.d()) {
            q4Var.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(q4 q4Var) {
        super.s(q4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.f Q(CameraDevice cameraDevice, r.f0 f0Var, List list, List list2) {
        if (this.f2162v.a()) {
            N();
        }
        O("start openCaptureSession");
        return super.n(cameraDevice, f0Var, list);
    }

    void O(String str) {
        androidx.camera.core.n1.a("SyncCaptureSessionImpl", b9.i.f23666d + this + "] " + str);
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4
    public void close() {
        if (!this.f2163w.compareAndSet(false, true)) {
            O("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f2162v.a()) {
            try {
                O("Call abortCaptures() before closing session.");
                c();
            } catch (Exception e10) {
                O("Exception when calling abortCaptures()" + e10);
            }
        }
        O("Session call close()");
        this.f2161u.e().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.x4
            @Override // java.lang.Runnable
            public final void run() {
                a5.this.E();
            }
        }, a());
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4
    public void e() {
        super.e();
        this.f2161u.i();
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4
    public void f(int i10) {
        super.f(i10);
        if (i10 == 5) {
            synchronized (this.f2156p) {
                if (D() && this.f2157q != null) {
                    O("Close DeferrableSurfaces for CameraDevice error.");
                    for (DeferrableSurface deferrableSurface : this.f2157q) {
                        deferrableSurface.d();
                    }
                }
            }
        }
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4
    public int h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.h(captureRequest, this.f2161u.d(captureCallback));
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4.a
    public com.google.common.util.concurrent.f<List<Surface>> j(List<DeferrableSurface> list, long j10) {
        com.google.common.util.concurrent.f<List<Surface>> j11;
        synchronized (this.f2156p) {
            this.f2157q = list;
            j11 = super.j(list, j10);
        }
        return j11;
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4
    public int k(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.k(list, this.f2161u.d(captureCallback));
    }

    @Override // androidx.camera.camera2.internal.q4
    public com.google.common.util.concurrent.f<Void> m() {
        return z.n.z(1500L, this.f2155o, this.f2161u.e());
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4.a
    public com.google.common.util.concurrent.f<Void> n(final CameraDevice cameraDevice, final r.f0 f0Var, final List<DeferrableSurface> list) {
        com.google.common.util.concurrent.f<Void> B;
        synchronized (this.f2156p) {
            List<q4> d10 = this.f2564b.d();
            ArrayList arrayList = new ArrayList();
            for (q4 q4Var : d10) {
                arrayList.add(q4Var.m());
            }
            com.google.common.util.concurrent.f<List<Void>> F = z.n.F(arrayList);
            this.f2158r = F;
            B = z.n.B(z.d.a(F).e(new z.a() { // from class: androidx.camera.camera2.internal.y4
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f Q;
                    Q = a5.this.Q(cameraDevice, f0Var, list, (List) obj);
                    return Q;
                }
            }, a()));
        }
        return B;
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4.c
    public void q(q4 q4Var) {
        synchronized (this.f2156p) {
            this.f2159s.a(this.f2157q);
        }
        O("onClosed()");
        super.q(q4Var);
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4.c
    public void s(q4 q4Var) {
        O("Session onConfigured()");
        this.f2160t.c(q4Var, this.f2564b.e(), this.f2564b.d(), new h.a() { // from class: androidx.camera.camera2.internal.z4
            @Override // t.h.a
            public final void a(q4 q4Var2) {
                a5.this.P(q4Var2);
            }
        });
    }

    @Override // androidx.camera.camera2.internal.w4, androidx.camera.camera2.internal.q4.a
    public boolean stop() {
        boolean stop;
        synchronized (this.f2156p) {
            if (D()) {
                this.f2159s.a(this.f2157q);
            } else {
                com.google.common.util.concurrent.f<List<Void>> fVar = this.f2158r;
                if (fVar != null) {
                    fVar.cancel(true);
                }
            }
            stop = super.stop();
        }
        return stop;
    }
}
