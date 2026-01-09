package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.g4;
import androidx.camera.camera2.internal.q4;
import androidx.camera.core.CameraState;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.o2;
import androidx.concurrent.futures.c;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class Camera2CameraImpl implements CameraInternal {
    private g4 A;
    private final e3 B;
    private final q4.b C;
    private final Set<String> D;
    private androidx.camera.core.impl.q E;
    final Object F;
    private androidx.camera.core.impl.c2 G;
    boolean H;
    private final g3 I;
    private final q.c0 J;
    private final r.f K;
    private final p4 L;
    private final h M;

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.o2 f2025a;

    /* renamed from: b  reason: collision with root package name */
    private final q.r0 f2026b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f2027c;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledExecutorService f2028d;

    /* renamed from: e  reason: collision with root package name */
    volatile InternalState f2029e = InternalState.INITIALIZED;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.camera.core.impl.e1<CameraInternal.State> f2030f;

    /* renamed from: g  reason: collision with root package name */
    private final p2 f2031g;

    /* renamed from: h  reason: collision with root package name */
    private final v f2032h;

    /* renamed from: i  reason: collision with root package name */
    private final i f2033i;

    /* renamed from: j  reason: collision with root package name */
    final s0 f2034j;

    /* renamed from: k  reason: collision with root package name */
    CameraDevice f2035k;

    /* renamed from: l  reason: collision with root package name */
    int f2036l;

    /* renamed from: m  reason: collision with root package name */
    b3 f2037m;

    /* renamed from: n  reason: collision with root package name */
    final AtomicInteger f2038n;

    /* renamed from: o  reason: collision with root package name */
    c.a<Void> f2039o;

    /* renamed from: p  reason: collision with root package name */
    final Map<b3, com.google.common.util.concurrent.f<Void>> f2040p;

    /* renamed from: q  reason: collision with root package name */
    private int f2041q;

    /* renamed from: r  reason: collision with root package name */
    final e f2042r;

    /* renamed from: s  reason: collision with root package name */
    final f f2043s;

    /* renamed from: t  reason: collision with root package name */
    final w.a f2044t;

    /* renamed from: u  reason: collision with root package name */
    final androidx.camera.core.impl.d0 f2045u;

    /* renamed from: v  reason: collision with root package name */
    private final boolean f2046v;

    /* renamed from: w  reason: collision with root package name */
    private final boolean f2047w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f2048x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f2049y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f2050z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum InternalState {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* loaded from: classes.dex */
    class a implements androidx.camera.camera2.internal.f {
        a() {
        }

        @Override // androidx.camera.camera2.internal.f
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // androidx.camera.camera2.internal.f
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f2052a;

        b(c.a aVar) {
            this.f2052a = aVar;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.U("openCameraConfigAndClose camera closed");
            this.f2052a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.U("openCameraConfigAndClose camera disconnected");
            this.f2052a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.U("openCameraConfigAndClose camera error " + i10);
            this.f2052a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            Camera2CameraImpl.this.U("openCameraConfigAndClose camera opened");
            com.google.common.util.concurrent.f R = Camera2CameraImpl.this.R(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            R.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.n0
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, Camera2CameraImpl.this.f2027c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b3 f2056a;

        d(b3 b3Var) {
            this.f2056a = b3Var;
        }

        @Override // z.c
        public void a(Throwable th2) {
            if (th2 instanceof DeferrableSurface.SurfaceClosedException) {
                SessionConfig W = Camera2CameraImpl.this.W(((DeferrableSurface.SurfaceClosedException) th2).a());
                if (W != null) {
                    Camera2CameraImpl.this.C0(W);
                }
            } else if (th2 instanceof CancellationException) {
                Camera2CameraImpl.this.U("Unable to configure camera cancelled");
            } else {
                InternalState internalState = Camera2CameraImpl.this.f2029e;
                InternalState internalState2 = InternalState.OPENED;
                if (internalState == internalState2) {
                    Camera2CameraImpl.this.I0(internalState2, CameraState.a.b(4, th2));
                }
                androidx.camera.core.n1.d("Camera2CameraImpl", "Unable to configure camera " + Camera2CameraImpl.this, th2);
                Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                if (camera2CameraImpl.f2037m == this.f2056a) {
                    camera2CameraImpl.F0(false);
                }
            }
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r22) {
            if (Camera2CameraImpl.this.f2044t.c() == 2 && Camera2CameraImpl.this.f2029e == InternalState.OPENED) {
                Camera2CameraImpl.this.H0(InternalState.CONFIGURED);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class e extends CameraManager.AvailabilityCallback implements d0.c {

        /* renamed from: a  reason: collision with root package name */
        private final String f2058a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f2059b = true;

        e(String str) {
            this.f2058a = str;
        }

        @Override // androidx.camera.core.impl.d0.c
        public void a() {
            if (Camera2CameraImpl.this.f2029e == InternalState.PENDING_OPEN) {
                Camera2CameraImpl.this.Q0(false);
            }
        }

        boolean b() {
            return this.f2059b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (!this.f2058a.equals(str)) {
                return;
            }
            this.f2059b = true;
            if (Camera2CameraImpl.this.f2029e == InternalState.PENDING_OPEN) {
                Camera2CameraImpl.this.Q0(false);
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (!this.f2058a.equals(str)) {
                return;
            }
            this.f2059b = false;
        }
    }

    /* loaded from: classes.dex */
    final class f implements d0.b {
        f() {
        }

        @Override // androidx.camera.core.impl.d0.b
        public void a() {
            if (Camera2CameraImpl.this.f2029e == InternalState.OPENED) {
                Camera2CameraImpl.this.A0();
            }
        }
    }

    /* loaded from: classes.dex */
    final class g implements CameraControlInternal.c {
        g() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.c
        public void a() {
            Camera2CameraImpl.this.R0();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.c
        public void b(List<androidx.camera.core.impl.g0> list) {
            Camera2CameraImpl.this.K0((List) androidx.core.util.i.g(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class i extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f2068a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledExecutorService f2069b;

        /* renamed from: c  reason: collision with root package name */
        private b f2070c;

        /* renamed from: d  reason: collision with root package name */
        ScheduledFuture<?> f2071d;

        /* renamed from: e  reason: collision with root package name */
        private final a f2072e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a {

            /* renamed from: a  reason: collision with root package name */
            private final long f2074a;

            /* renamed from: b  reason: collision with root package name */
            private long f2075b = -1;

            a(long j10) {
                this.f2074a = j10;
            }

            boolean a() {
                boolean z10;
                if (b() >= d()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    return true;
                }
                e();
                return false;
            }

            long b() {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (this.f2075b == -1) {
                    this.f2075b = uptimeMillis;
                }
                return uptimeMillis - this.f2075b;
            }

            int c() {
                if (!i.this.f()) {
                    return 700;
                }
                long b10 = b();
                if (b10 <= 120000) {
                    return 1000;
                }
                if (b10 <= 300000) {
                    return 2000;
                }
                return 4000;
            }

            int d() {
                if (!i.this.f()) {
                    long j10 = this.f2074a;
                    if (j10 <= 0) {
                        return 10000;
                    }
                    return Math.min((int) j10, 10000);
                }
                long j11 = this.f2074a;
                if (j11 <= 0) {
                    return 1800000;
                }
                return Math.min((int) j11, 1800000);
            }

            void e() {
                this.f2075b = -1L;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private Executor f2077a;

            /* renamed from: b  reason: collision with root package name */
            private boolean f2078b = false;

            b(Executor executor) {
                this.f2077a = executor;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void c() {
                boolean z10;
                if (!this.f2078b) {
                    if (Camera2CameraImpl.this.f2029e != InternalState.REOPENING && Camera2CameraImpl.this.f2029e != InternalState.REOPENING_QUIRK) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    androidx.core.util.i.i(z10);
                    if (i.this.f()) {
                        Camera2CameraImpl.this.P0(true);
                    } else {
                        Camera2CameraImpl.this.Q0(true);
                    }
                }
            }

            void b() {
                this.f2078b = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2077a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2CameraImpl.i.b.this.c();
                    }
                });
            }
        }

        i(Executor executor, ScheduledExecutorService scheduledExecutorService, long j10) {
            this.f2068a = executor;
            this.f2069b = scheduledExecutorService;
            this.f2072e = new a(j10);
        }

        private void b(CameraDevice cameraDevice, int i10) {
            boolean z10;
            int i11;
            if (Camera2CameraImpl.this.f2029e != InternalState.OPENING && Camera2CameraImpl.this.f2029e != InternalState.OPENED && Camera2CameraImpl.this.f2029e != InternalState.CONFIGURED && Camera2CameraImpl.this.f2029e != InternalState.REOPENING && Camera2CameraImpl.this.f2029e != InternalState.REOPENING_QUIRK) {
                z10 = false;
            } else {
                z10 = true;
            }
            androidx.core.util.i.j(z10, "Attempt to handle open error from non open state: " + Camera2CameraImpl.this.f2029e);
            if (i10 != 1 && i10 != 2 && i10 != 4) {
                androidx.camera.core.n1.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + Camera2CameraImpl.a0(i10) + " closing camera.");
                if (i10 == 3) {
                    i11 = 5;
                } else {
                    i11 = 6;
                }
                Camera2CameraImpl.this.I0(InternalState.CLOSING, CameraState.a.a(i11));
                Camera2CameraImpl.this.P(false);
                return;
            }
            androidx.camera.core.n1.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), Camera2CameraImpl.a0(i10)));
            c(i10);
        }

        private void c(int i10) {
            boolean z10;
            int i11 = 1;
            if (Camera2CameraImpl.this.f2036l != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 != 1) {
                if (i10 != 2) {
                    i11 = 3;
                }
            } else {
                i11 = 2;
            }
            Camera2CameraImpl.this.I0(InternalState.REOPENING, CameraState.a.a(i11));
            Camera2CameraImpl.this.P(false);
        }

        boolean a() {
            if (this.f2071d == null) {
                return false;
            }
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.U("Cancelling scheduled re-open: " + this.f2070c);
            this.f2070c.b();
            this.f2070c = null;
            this.f2071d.cancel(false);
            this.f2071d = null;
            return true;
        }

        void d() {
            this.f2072e.e();
        }

        void e() {
            boolean z10;
            boolean z11 = true;
            if (this.f2070c == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.i(z10);
            if (this.f2071d != null) {
                z11 = false;
            }
            androidx.core.util.i.i(z11);
            if (this.f2072e.a()) {
                this.f2070c = new b(this.f2068a);
                Camera2CameraImpl.this.U("Attempting camera re-open in " + this.f2072e.c() + "ms: " + this.f2070c + " activeResuming = " + Camera2CameraImpl.this.H);
                this.f2071d = this.f2069b.schedule(this.f2070c, (long) this.f2072e.c(), TimeUnit.MILLISECONDS);
                return;
            }
            androidx.camera.core.n1.c("Camera2CameraImpl", "Camera reopening attempted for " + this.f2072e.d() + "ms without success.");
            Camera2CameraImpl.this.J0(InternalState.PENDING_OPEN, null, false);
        }

        boolean f() {
            int i10;
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            if (camera2CameraImpl.H && ((i10 = camera2CameraImpl.f2036l) == 1 || i10 == 2)) {
                return true;
            }
            return false;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            boolean z10;
            Camera2CameraImpl.this.U("CameraDevice.onClosed()");
            if (Camera2CameraImpl.this.f2035k == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "Unexpected onClose callback on camera device: " + cameraDevice);
            int ordinal = Camera2CameraImpl.this.f2029e.ordinal();
            if (ordinal != 1 && ordinal != 4) {
                if (ordinal != 5 && ordinal != 6) {
                    throw new IllegalStateException("Camera closed while in state: " + Camera2CameraImpl.this.f2029e);
                }
                Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                if (camera2CameraImpl.f2036l != 0) {
                    camera2CameraImpl.U("Camera closed due to error: " + Camera2CameraImpl.a0(Camera2CameraImpl.this.f2036l));
                    e();
                    return;
                }
                camera2CameraImpl.Q0(false);
                return;
            }
            androidx.core.util.i.i(Camera2CameraImpl.this.e0());
            Camera2CameraImpl.this.S();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.U("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.f2035k = cameraDevice;
            camera2CameraImpl.f2036l = i10;
            camera2CameraImpl.M.b();
            int ordinal = Camera2CameraImpl.this.f2029e.ordinal();
            if (ordinal != 1) {
                switch (ordinal) {
                    case 4:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        androidx.camera.core.n1.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), Camera2CameraImpl.a0(i10), Camera2CameraImpl.this.f2029e.name()));
                        b(cameraDevice, i10);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + Camera2CameraImpl.this.f2029e);
                }
            }
            androidx.camera.core.n1.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), Camera2CameraImpl.a0(i10), Camera2CameraImpl.this.f2029e.name()));
            Camera2CameraImpl.this.P(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.U("CameraDevice.onOpened()");
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.f2035k = cameraDevice;
            camera2CameraImpl.f2036l = 0;
            d();
            int ordinal = Camera2CameraImpl.this.f2029e.ordinal();
            if (ordinal != 1 && ordinal != 4) {
                if (ordinal != 5 && ordinal != 6 && ordinal != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + Camera2CameraImpl.this.f2029e);
                }
                Camera2CameraImpl.this.H0(InternalState.OPENED);
                androidx.camera.core.impl.d0 d0Var = Camera2CameraImpl.this.f2045u;
                String id2 = cameraDevice.getId();
                Camera2CameraImpl camera2CameraImpl2 = Camera2CameraImpl.this;
                if (d0Var.j(id2, camera2CameraImpl2.f2044t.b(camera2CameraImpl2.f2035k.getId()))) {
                    Camera2CameraImpl.this.A0();
                    return;
                }
                return;
            }
            androidx.core.util.i.i(Camera2CameraImpl.this.e0());
            Camera2CameraImpl.this.f2035k.close();
            Camera2CameraImpl.this.f2035k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class j {
        static j a(String str, Class<?> cls, SessionConfig sessionConfig, androidx.camera.core.impl.p2<?> p2Var, Size size, androidx.camera.core.impl.f2 f2Var, List<UseCaseConfigFactory.CaptureType> list) {
            return new androidx.camera.camera2.internal.d(str, cls, sessionConfig, p2Var, size, f2Var, list);
        }

        static j b(UseCase useCase, boolean z10) {
            SessionConfig v10;
            String c02 = Camera2CameraImpl.c0(useCase);
            Class<?> cls = useCase.getClass();
            if (z10) {
                v10 = useCase.x();
            } else {
                v10 = useCase.v();
            }
            return a(c02, cls, v10, useCase.j(), useCase.f(), useCase.e(), Camera2CameraImpl.Z(useCase));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract List<UseCaseConfigFactory.CaptureType> c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract SessionConfig d();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract androidx.camera.core.impl.f2 e();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Size f();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract androidx.camera.core.impl.p2<?> g();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String h();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Class<?> i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Camera2CameraImpl(Context context, q.r0 r0Var, String str, s0 s0Var, w.a aVar, androidx.camera.core.impl.d0 d0Var, Executor executor, Handler handler, g3 g3Var, long j10) {
        androidx.camera.core.impl.e1<CameraInternal.State> e1Var = new androidx.camera.core.impl.e1<>();
        this.f2030f = e1Var;
        this.f2036l = 0;
        this.f2038n = new AtomicInteger(0);
        this.f2040p = new LinkedHashMap();
        this.f2041q = 0;
        this.f2048x = false;
        this.f2049y = false;
        this.f2050z = true;
        this.D = new HashSet();
        this.E = androidx.camera.core.impl.t.a();
        this.F = new Object();
        this.H = false;
        this.M = new h(this, null);
        this.f2026b = r0Var;
        this.f2044t = aVar;
        this.f2045u = d0Var;
        ScheduledExecutorService e10 = androidx.camera.core.impl.utils.executor.a.e(handler);
        this.f2028d = e10;
        Executor f10 = androidx.camera.core.impl.utils.executor.a.f(executor);
        this.f2027c = f10;
        this.f2033i = new i(f10, e10, j10);
        this.f2025a = new androidx.camera.core.impl.o2(str);
        e1Var.g(CameraInternal.State.CLOSED);
        p2 p2Var = new p2(d0Var);
        this.f2031g = p2Var;
        e3 e3Var = new e3(f10);
        this.B = e3Var;
        this.I = g3Var;
        try {
            q.c0 c10 = r0Var.c(str);
            this.J = c10;
            v vVar = new v(c10, e10, f10, new g(), s0Var.f());
            this.f2032h = vVar;
            this.f2034j = s0Var;
            s0Var.p(vVar);
            s0Var.s(p2Var.a());
            this.K = r.f.a(c10);
            this.f2037m = v0();
            this.C = new q4.b(f10, e10, handler, e3Var, s0Var.f(), androidx.camera.camera2.internal.compat.quirk.b.c());
            this.f2046v = s0Var.f().a(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.f2047w = s0Var.f().a(LegacyCameraSurfaceCleanupQuirk.class);
            e eVar = new e(str);
            this.f2042r = eVar;
            f fVar = new f();
            this.f2043s = fVar;
            d0Var.g(this, f10, fVar, eVar);
            r0Var.g(f10, eVar);
            this.L = new p4(context, str, r0Var, new a());
        } catch (CameraAccessExceptionCompat e11) {
            throw q2.a(e11);
        }
    }

    private void B0() {
        int ordinal = this.f2029e.ordinal();
        boolean z10 = false;
        if (ordinal != 2 && ordinal != 3) {
            if (ordinal != 4) {
                U("open() ignored due to being in state: " + this.f2029e);
                return;
            }
            H0(InternalState.REOPENING);
            if (!e0() && !this.f2049y && this.f2036l == 0) {
                if (this.f2035k != null) {
                    z10 = true;
                }
                androidx.core.util.i.j(z10, "Camera Device should be open if session close is not complete");
                H0(InternalState.OPENED);
                A0();
                return;
            }
            return;
        }
        P0(false);
    }

    private void E0() {
        if (this.A != null) {
            androidx.camera.core.impl.o2 o2Var = this.f2025a;
            o2Var.w(this.A.f() + this.A.hashCode());
            androidx.camera.core.impl.o2 o2Var2 = this.f2025a;
            o2Var2.x(this.A.f() + this.A.hashCode());
            this.A.c();
            this.A = null;
        }
    }

    private void G0(final String str, final SessionConfig sessionConfig, final androidx.camera.core.impl.p2<?> p2Var, final androidx.camera.core.impl.f2 f2Var, final List<UseCaseConfigFactory.CaptureType> list) {
        this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.z
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.this.t0(str, sessionConfig, p2Var, f2Var, list);
            }
        });
    }

    private Collection<j> L0(Collection<UseCase> collection) {
        ArrayList arrayList = new ArrayList();
        for (UseCase useCase : collection) {
            arrayList.add(j.b(useCase, this.f2050z));
        }
        return arrayList;
    }

    private void M() {
        g4 g4Var = this.A;
        if (g4Var != null) {
            String b02 = b0(g4Var);
            androidx.camera.core.impl.o2 o2Var = this.f2025a;
            SessionConfig h10 = this.A.h();
            androidx.camera.core.impl.p2<?> i10 = this.A.i();
            UseCaseConfigFactory.CaptureType captureType = UseCaseConfigFactory.CaptureType.METERING_REPEATING;
            o2Var.v(b02, h10, i10, null, Collections.singletonList(captureType));
            this.f2025a.u(b02, this.A.h(), this.A.i(), null, Collections.singletonList(captureType));
        }
    }

    private void N() {
        SessionConfig c10 = this.f2025a.g().c();
        androidx.camera.core.impl.g0 k10 = c10.k();
        int size = k10.i().size();
        int size2 = c10.o().size();
        if (!c10.o().isEmpty()) {
            if (k10.i().isEmpty()) {
                if (this.A == null) {
                    this.A = new g4(this.f2034j.m(), this.I, new g4.c() { // from class: androidx.camera.camera2.internal.d0
                        @Override // androidx.camera.camera2.internal.g4.c
                        public final void a() {
                            Camera2CameraImpl.this.g0();
                        }
                    });
                }
                if (f0()) {
                    M();
                } else {
                    androidx.camera.core.n1.c("Camera2CameraImpl", "Failed to add a repeating surface, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
                }
            } else if (size2 == 1 && size == 1) {
                E0();
            } else if (size >= 2) {
                E0();
            } else if (this.A != null && !f0()) {
                E0();
            } else {
                androidx.camera.core.n1.a("Camera2CameraImpl", "No need to remove a previous mMeteringRepeating, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
            }
        }
    }

    private void N0(Collection<j> collection) {
        Size f10;
        boolean isEmpty = this.f2025a.h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (j jVar : collection) {
            if (!this.f2025a.o(jVar.h())) {
                this.f2025a.v(jVar.h(), jVar.d(), jVar.g(), jVar.e(), jVar.c());
                arrayList.add(jVar.h());
                if (jVar.i() == androidx.camera.core.z1.class && (f10 = jVar.f()) != null) {
                    rational = new Rational(f10.getWidth(), f10.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        U("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (isEmpty) {
            this.f2032h.k0(true);
            this.f2032h.R();
        }
        N();
        S0();
        R0();
        F0(false);
        if (this.f2029e == InternalState.OPENED) {
            A0();
        } else {
            B0();
        }
        if (rational != null) {
            this.f2032h.l0(rational);
        }
    }

    private boolean O(g0.a aVar) {
        if (!aVar.m().isEmpty()) {
            androidx.camera.core.n1.l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        for (SessionConfig sessionConfig : this.f2025a.f()) {
            androidx.camera.core.impl.g0 k10 = sessionConfig.k();
            List<DeferrableSurface> i10 = k10.i();
            if (!i10.isEmpty()) {
                if (k10.h() != 0) {
                    aVar.t(k10.h());
                }
                if (k10.l() != 0) {
                    aVar.w(k10.l());
                }
                for (DeferrableSurface deferrableSurface : i10) {
                    aVar.f(deferrableSurface);
                }
            }
        }
        if (aVar.m().isEmpty()) {
            androidx.camera.core.n1.l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public void l0(Collection<j> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (j jVar : collection) {
            if (this.f2025a.o(jVar.h())) {
                this.f2025a.t(jVar.h());
                arrayList.add(jVar.h());
                if (jVar.i() == androidx.camera.core.z1.class) {
                    z10 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        U("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z10) {
            this.f2032h.l0(null);
        }
        N();
        if (this.f2025a.i().isEmpty()) {
            this.f2032h.n0(false);
        } else {
            S0();
        }
        if (this.f2025a.h().isEmpty()) {
            this.f2032h.y();
            F0(false);
            this.f2032h.k0(false);
            this.f2037m = v0();
            Q();
            return;
        }
        R0();
        F0(false);
        if (this.f2029e == InternalState.OPENED) {
            A0();
        }
    }

    private void Q() {
        U("Closing camera.");
        boolean z10 = true;
        switch (this.f2029e.ordinal()) {
            case 3:
                if (this.f2035k != null) {
                    z10 = false;
                }
                androidx.core.util.i.i(z10);
                H0(InternalState.INITIALIZED);
                return;
            case 4:
            default:
                U("close() ignored due to being in state: " + this.f2029e);
                return;
            case 5:
            case 6:
            case 7:
                if (!this.f2033i.a() && !this.M.c()) {
                    z10 = false;
                }
                this.M.a();
                H0(InternalState.CLOSING);
                if (z10) {
                    androidx.core.util.i.i(e0());
                    S();
                    return;
                }
                return;
            case 8:
            case 9:
                H0(InternalState.CLOSING);
                P(false);
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.util.concurrent.f<Void> R(CameraDevice cameraDevice) {
        final CaptureSession captureSession = new CaptureSession(this.K);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final androidx.camera.core.impl.z0 z0Var = new androidx.camera.core.impl.z0(surface);
        z0Var.k().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.y
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.i0(surface, surfaceTexture);
            }
        }, androidx.camera.core.impl.utils.executor.a.a());
        SessionConfig.b bVar = new SessionConfig.b();
        bVar.h(z0Var);
        bVar.x(1);
        U("Start configAndClose.");
        return z.d.a(z.n.I(captureSession.a(bVar.o(), cameraDevice, this.C.a()))).e(new z.a() { // from class: androidx.camera.camera2.internal.e0
            @Override // z.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                com.google.common.util.concurrent.f j02;
                j02 = Camera2CameraImpl.j0(CaptureSession.this, z0Var, (Void) obj);
                return j02;
            }
        }, this.f2027c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        boolean z10;
        if (this.f2029e != InternalState.RELEASING && this.f2029e != InternalState.CLOSING) {
            z10 = false;
        } else {
            z10 = true;
        }
        androidx.core.util.i.i(z10);
        androidx.core.util.i.i(this.f2040p.isEmpty());
        if (!this.f2048x) {
            X();
        } else if (this.f2049y) {
            U("Ignored since configAndClose is processing");
        } else if (!this.f2042r.b()) {
            this.f2048x = false;
            X();
            U("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            U("Open camera to configAndClose");
            com.google.common.util.concurrent.f<Void> y02 = y0();
            this.f2049y = true;
            y02.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.j0
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraImpl.this.k0();
                }
            }, this.f2027c);
        }
    }

    private void S0() {
        boolean z10 = false;
        for (androidx.camera.core.impl.p2<?> p2Var : this.f2025a.i()) {
            z10 |= p2Var.K(false);
        }
        this.f2032h.n0(z10);
    }

    private CameraDevice.StateCallback T() {
        ArrayList arrayList = new ArrayList(this.f2025a.g().c().c());
        arrayList.add(this.B.c());
        arrayList.add(this.f2033i);
        return m2.a(arrayList);
    }

    private void V(String str, Throwable th2) {
        androidx.camera.core.n1.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th2);
    }

    private int Y() {
        synchronized (this.F) {
            if (this.f2044t.c() == 2) {
                return 1;
            }
            return 0;
        }
    }

    static List<UseCaseConfigFactory.CaptureType> Z(UseCase useCase) {
        if (useCase.g() == null) {
            return null;
        }
        return j0.h.i0(useCase);
    }

    static String a0(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return "UNKNOWN ERROR";
                            }
                            return "ERROR_CAMERA_SERVICE";
                        }
                        return "ERROR_CAMERA_DEVICE";
                    }
                    return "ERROR_CAMERA_DISABLED";
                }
                return "ERROR_MAX_CAMERAS_IN_USE";
            }
            return "ERROR_CAMERA_IN_USE";
        }
        return "ERROR_NONE";
    }

    static String b0(g4 g4Var) {
        return g4Var.f() + g4Var.hashCode();
    }

    static String c0(UseCase useCase) {
        return useCase.o() + useCase.hashCode();
    }

    private boolean f0() {
        ArrayList arrayList = new ArrayList();
        int Y = Y();
        for (o2.b bVar : this.f2025a.j()) {
            if (bVar.c() == null || bVar.c().get(0) != UseCaseConfigFactory.CaptureType.METERING_REPEATING) {
                if (bVar.e() != null && bVar.c() != null) {
                    SessionConfig d10 = bVar.d();
                    androidx.camera.core.impl.p2<?> f10 = bVar.f();
                    for (DeferrableSurface deferrableSurface : d10.o()) {
                        arrayList.add(androidx.camera.core.impl.a.a(this.L.M(Y, f10.n(), deferrableSurface.h()), f10.n(), deferrableSurface.h(), bVar.e().b(), bVar.c(), bVar.e().d(), f10.y(null)));
                    }
                } else {
                    androidx.camera.core.n1.l("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
            }
        }
        androidx.core.util.i.g(this.A);
        HashMap hashMap = new HashMap();
        hashMap.put(this.A.i(), Collections.singletonList(this.A.e()));
        try {
            this.L.A(Y, arrayList, hashMap, false, false);
            U("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e10) {
            V("Surface combination with metering repeating  not supported!", e10);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0() {
        if (!d0()) {
            return;
        }
        G0(b0(this.A), this.A.h(), this.A.i(), null, Collections.singletonList(UseCaseConfigFactory.CaptureType.METERING_REPEATING));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(List list) {
        try {
            N0(list);
        } finally {
            this.f2032h.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i0(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.f j0(CaptureSession captureSession, DeferrableSurface deferrableSurface, Void r22) {
        captureSession.close();
        deferrableSurface.d();
        return captureSession.e(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0() {
        this.f2049y = false;
        this.f2048x = false;
        U("OpenCameraConfigAndClose is done, state: " + this.f2029e);
        int ordinal = this.f2029e.ordinal();
        if (ordinal != 1 && ordinal != 4) {
            if (ordinal != 6) {
                U("OpenCameraConfigAndClose finished while in state: " + this.f2029e);
                return;
            } else if (this.f2036l != 0) {
                U("OpenCameraConfigAndClose in error: " + a0(this.f2036l));
                this.f2033i.e();
                return;
            } else {
                Q0(false);
                return;
            }
        }
        androidx.core.util.i.i(e0());
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(c.a aVar) {
        g4 g4Var = this.A;
        if (g4Var == null) {
            aVar.c(Boolean.FALSE);
            return;
        }
        aVar.c(Boolean.valueOf(this.f2025a.o(b0(g4Var))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n0(final c.a aVar) {
        try {
            this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.g0
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraImpl.this.m0(aVar);
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(String str, SessionConfig sessionConfig, androidx.camera.core.impl.p2 p2Var, androidx.camera.core.impl.f2 f2Var, List list) {
        U("Use case " + str + " ACTIVE");
        this.f2025a.u(str, sessionConfig, p2Var, f2Var, list);
        this.f2025a.y(str, sessionConfig, p2Var, f2Var, list);
        R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(String str) {
        U("Use case " + str + " INACTIVE");
        this.f2025a.x(str);
        R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(String str, SessionConfig sessionConfig, androidx.camera.core.impl.p2 p2Var, androidx.camera.core.impl.f2 f2Var, List list) {
        U("Use case " + str + " UPDATED");
        this.f2025a.y(str, sessionConfig, p2Var, f2Var, list);
        R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r0(c.a aVar) {
        try {
            ArrayList arrayList = new ArrayList(this.f2025a.g().c().c());
            arrayList.add(this.B.c());
            arrayList.add(new b(aVar));
            this.f2026b.f(this.f2034j.b(), this.f2027c, m2.a(arrayList));
            return "configAndCloseTask";
        } catch (CameraAccessExceptionCompat | SecurityException e10) {
            V("Unable to open camera for configAndClose: " + e10.getMessage(), e10);
            aVar.f(e10);
            return "configAndCloseTask";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s0(SessionConfig.d dVar, SessionConfig sessionConfig) {
        dVar.a(sessionConfig, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(String str, SessionConfig sessionConfig, androidx.camera.core.impl.p2 p2Var, androidx.camera.core.impl.f2 f2Var, List list) {
        U("Use case " + str + " RESET");
        this.f2025a.y(str, sessionConfig, p2Var, f2Var, list);
        N();
        F0(false);
        R0();
        if (this.f2029e == InternalState.OPENED) {
            A0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(boolean z10) {
        this.H = z10;
        if (z10 && this.f2029e == InternalState.PENDING_OPEN) {
            P0(false);
        }
    }

    private b3 v0() {
        synchronized (this.F) {
            if (this.G == null) {
                return new CaptureSession(this.K, this.f2034j.f());
            }
            return new ProcessingCaptureSession(this.G, this.f2034j, this.K, this.f2027c, this.f2028d);
        }
    }

    private void w0(List<UseCase> list) {
        for (UseCase useCase : list) {
            String c02 = c0(useCase);
            if (!this.D.contains(c02)) {
                this.D.add(c02);
                useCase.M();
                useCase.K();
            }
        }
    }

    private void x0(List<UseCase> list) {
        for (UseCase useCase : list) {
            String c02 = c0(useCase);
            if (this.D.contains(c02)) {
                useCase.N();
                this.D.remove(c02);
            }
        }
    }

    private com.google.common.util.concurrent.f<Void> y0() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.c0
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object r02;
                r02 = Camera2CameraImpl.this.r0(aVar);
                return r02;
            }
        });
    }

    private void z0(boolean z10) {
        if (!z10) {
            this.f2033i.d();
        }
        this.f2033i.a();
        this.M.a();
        U("Opening camera.");
        H0(InternalState.OPENING);
        try {
            this.f2026b.f(this.f2034j.b(), this.f2027c, T());
        } catch (CameraAccessExceptionCompat e10) {
            U("Unable to open camera due to " + e10.getMessage());
            if (e10.d() != 10001) {
                this.M.d();
            } else {
                I0(InternalState.INITIALIZED, CameraState.a.b(7, e10));
            }
        } catch (SecurityException e11) {
            U("Unable to open camera due to " + e11.getMessage());
            H0(InternalState.REOPENING);
            this.f2033i.e();
        }
    }

    void A0() {
        boolean z10;
        if (this.f2029e == InternalState.OPENED) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.i(z10);
        SessionConfig.g g10 = this.f2025a.g();
        if (!g10.f()) {
            U("Unable to create capture session due to conflicting configurations");
        } else if (!this.f2045u.j(this.f2035k.getId(), this.f2044t.b(this.f2035k.getId()))) {
            U("Unable to create capture session in camera operating mode = " + this.f2044t.c());
        } else {
            HashMap hashMap = new HashMap();
            n4.m(this.f2025a.h(), this.f2025a.i(), hashMap);
            this.f2037m.i(hashMap);
            b3 b3Var = this.f2037m;
            z.n.j(b3Var.a(g10.c(), (CameraDevice) androidx.core.util.i.g(this.f2035k), this.C.a()), new d(b3Var), this.f2027c);
        }
    }

    void C0(final SessionConfig sessionConfig) {
        ScheduledExecutorService d10 = androidx.camera.core.impl.utils.executor.a.d();
        final SessionConfig.d d11 = sessionConfig.d();
        if (d11 != null) {
            V("Posting surface closed", new Throwable());
            d10.execute(new Runnable() { // from class: androidx.camera.camera2.internal.l0
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraImpl.s0(SessionConfig.d.this, sessionConfig);
                }
            });
        }
    }

    com.google.common.util.concurrent.f<Void> D0(b3 b3Var, boolean z10) {
        b3Var.close();
        com.google.common.util.concurrent.f<Void> e10 = b3Var.e(z10);
        U("Releasing session in state " + this.f2029e.name());
        this.f2040p.put(b3Var, e10);
        z.n.j(e10, new c(b3Var), androidx.camera.core.impl.utils.executor.a.a());
        return e10;
    }

    void F0(boolean z10) {
        boolean z11;
        if (this.f2037m != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        androidx.core.util.i.i(z11);
        U("Resetting Capture Session");
        b3 b3Var = this.f2037m;
        SessionConfig g10 = b3Var.g();
        List<androidx.camera.core.impl.g0> f10 = b3Var.f();
        b3 v02 = v0();
        this.f2037m = v02;
        v02.h(g10);
        this.f2037m.b(f10);
        if (this.f2029e.ordinal() != 8) {
            U("Skipping Capture Session state check due to current camera state: " + this.f2029e + " and previous session status: " + b3Var.c());
        } else if (this.f2046v && b3Var.c()) {
            U("Close camera before creating new session");
            H0(InternalState.REOPENING_QUIRK);
        }
        if (this.f2047w && b3Var.c()) {
            U("ConfigAndClose is required when close the camera.");
            this.f2048x = true;
        }
        D0(b3Var, z10);
    }

    void H0(InternalState internalState) {
        I0(internalState, null);
    }

    void I0(InternalState internalState, CameraState.a aVar) {
        J0(internalState, aVar, true);
    }

    void J0(InternalState internalState, CameraState.a aVar, boolean z10) {
        CameraInternal.State state;
        U("Transitioning camera internal state: " + this.f2029e + " --> " + internalState);
        M0(internalState, aVar);
        this.f2029e = internalState;
        switch (internalState.ordinal()) {
            case 0:
                state = CameraInternal.State.RELEASED;
                break;
            case 1:
                state = CameraInternal.State.RELEASING;
                break;
            case 2:
                state = CameraInternal.State.CLOSED;
                break;
            case 3:
                state = CameraInternal.State.PENDING_OPEN;
                break;
            case 4:
            case 5:
                state = CameraInternal.State.CLOSING;
                break;
            case 6:
            case 7:
                state = CameraInternal.State.OPENING;
                break;
            case 8:
                state = CameraInternal.State.OPEN;
                break;
            case 9:
                state = CameraInternal.State.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + internalState);
        }
        this.f2045u.e(this, state, z10);
        this.f2030f.g(state);
        this.f2031g.c(state, aVar);
    }

    void K0(List<androidx.camera.core.impl.g0> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.g0 g0Var : list) {
            g0.a k10 = g0.a.k(g0Var);
            if (g0Var.k() == 5 && g0Var.d() != null) {
                k10.o(g0Var.d());
            }
            if (!g0Var.i().isEmpty() || !g0Var.n() || O(k10)) {
                arrayList.add(k10.h());
            }
        }
        U("Issue capture request");
        this.f2037m.b(arrayList);
    }

    void M0(InternalState internalState, CameraState.a aVar) {
        int i10;
        if (y1.a.d()) {
            y1.a.f("CX:C2State[" + this + b9.i.f23668e, internalState.ordinal());
            if (aVar != null) {
                this.f2041q++;
            }
            if (this.f2041q > 0) {
                String str = "CX:C2StateErrorCode[" + this + b9.i.f23668e;
                if (aVar != null) {
                    i10 = aVar.d();
                } else {
                    i10 = 0;
                }
                y1.a.f(str, i10);
            }
        }
    }

    void P(boolean z10) {
        boolean z11;
        if (this.f2029e != InternalState.CLOSING && this.f2029e != InternalState.RELEASING && (this.f2029e != InternalState.REOPENING || this.f2036l == 0)) {
            z11 = false;
        } else {
            z11 = true;
        }
        androidx.core.util.i.j(z11, "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f2029e + " (error: " + a0(this.f2036l) + ")");
        F0(z10);
        this.f2037m.d();
    }

    void P0(boolean z10) {
        U("Attempting to force open the camera.");
        if (!this.f2045u.i(this)) {
            U("No cameras available. Waiting for available camera before opening camera.");
            H0(InternalState.PENDING_OPEN);
            return;
        }
        z0(z10);
    }

    void Q0(boolean z10) {
        boolean z11;
        U("Attempting to open the camera.");
        if (this.f2042r.b() && this.f2045u.i(this)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            U("No cameras available. Waiting for available camera before opening camera.");
            H0(InternalState.PENDING_OPEN);
            return;
        }
        z0(z10);
    }

    void R0() {
        SessionConfig.g e10 = this.f2025a.e();
        if (e10.f()) {
            this.f2032h.m0(e10.c().p());
            e10.b(this.f2032h.H());
            this.f2037m.h(e10.c());
            return;
        }
        this.f2032h.j0();
        this.f2037m.h(this.f2032h.H());
    }

    void U(String str) {
        V(str, null);
    }

    SessionConfig W(DeferrableSurface deferrableSurface) {
        for (SessionConfig sessionConfig : this.f2025a.h()) {
            if (sessionConfig.o().contains(deferrableSurface)) {
                return sessionConfig;
            }
        }
        return null;
    }

    void X() {
        boolean z10;
        if (this.f2029e != InternalState.RELEASING && this.f2029e != InternalState.CLOSING) {
            z10 = false;
        } else {
            z10 = true;
        }
        androidx.core.util.i.i(z10);
        androidx.core.util.i.i(this.f2040p.isEmpty());
        this.f2035k = null;
        if (this.f2029e == InternalState.CLOSING) {
            H0(InternalState.INITIALIZED);
            return;
        }
        this.f2026b.h(this.f2042r);
        H0(InternalState.RELEASED);
        c.a<Void> aVar = this.f2039o;
        if (aVar != null) {
            aVar.c(null);
            this.f2039o = null;
        }
    }

    @Override // androidx.camera.core.UseCase.a
    public void a(UseCase useCase) {
        SessionConfig v10;
        androidx.core.util.i.g(useCase);
        final String c02 = c0(useCase);
        if (this.f2050z) {
            v10 = useCase.x();
        } else {
            v10 = useCase.v();
        }
        final SessionConfig sessionConfig = v10;
        final androidx.camera.core.impl.p2<?> j10 = useCase.j();
        final androidx.camera.core.impl.f2 e10 = useCase.e();
        final List<UseCaseConfigFactory.CaptureType> Z = Z(useCase);
        this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.this.o0(c02, sessionConfig, j10, e10, Z);
            }
        });
    }

    @Override // androidx.camera.core.UseCase.a
    public void d(UseCase useCase) {
        SessionConfig v10;
        androidx.core.util.i.g(useCase);
        final String c02 = c0(useCase);
        if (this.f2050z) {
            v10 = useCase.x();
        } else {
            v10 = useCase.v();
        }
        final SessionConfig sessionConfig = v10;
        final androidx.camera.core.impl.p2<?> j10 = useCase.j();
        final androidx.camera.core.impl.f2 e10 = useCase.e();
        final List<UseCaseConfigFactory.CaptureType> Z = Z(useCase);
        this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.m0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.this.q0(c02, sessionConfig, j10, e10, Z);
            }
        });
    }

    boolean d0() {
        try {
            return ((Boolean) androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.f0
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object n02;
                    n02 = Camera2CameraImpl.this.n0(aVar);
                    return n02;
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e10);
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public CameraControlInternal e() {
        return this.f2032h;
    }

    boolean e0() {
        return this.f2040p.isEmpty();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public androidx.camera.core.impl.q f() {
        return this.E;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void g(final boolean z10) {
        this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.i0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.this.u0(z10);
            }
        });
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void h(Collection<UseCase> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f2032h.R();
        w0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(L0(arrayList));
        try {
            this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.b0
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraImpl.this.h0(arrayList2);
                }
            });
        } catch (RejectedExecutionException e10) {
            V("Unable to attach use cases.", e10);
            this.f2032h.y();
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void i(Collection<UseCase> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(L0(arrayList));
        x0(new ArrayList(arrayList));
        this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.a0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.this.l0(arrayList2);
            }
        });
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public androidx.camera.core.impl.w j() {
        return this.f2034j;
    }

    @Override // androidx.camera.core.UseCase.a
    public void l(UseCase useCase) {
        SessionConfig v10;
        androidx.core.util.i.g(useCase);
        if (this.f2050z) {
            v10 = useCase.x();
        } else {
            v10 = useCase.v();
        }
        androidx.camera.core.impl.p2<?> j10 = useCase.j();
        androidx.camera.core.impl.f2 e10 = useCase.e();
        List<UseCaseConfigFactory.CaptureType> Z = Z(useCase);
        G0(c0(useCase), v10, j10, e10, Z);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void m(androidx.camera.core.impl.q qVar) {
        if (qVar == null) {
            qVar = androidx.camera.core.impl.t.a();
        }
        androidx.camera.core.impl.c2 X = qVar.X(null);
        this.E = qVar;
        synchronized (this.F) {
            this.G = X;
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public androidx.camera.core.impl.k1<CameraInternal.State> n() {
        return this.f2030f;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void p(boolean z10) {
        this.f2050z = z10;
    }

    @Override // androidx.camera.core.UseCase.a
    public void q(UseCase useCase) {
        androidx.core.util.i.g(useCase);
        final String c02 = c0(useCase);
        this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.h0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.this.p0(c02);
            }
        });
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f2034j.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class h {

        /* renamed from: a  reason: collision with root package name */
        private a f2063a;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public class a {

            /* renamed from: a  reason: collision with root package name */
            private final ScheduledFuture<?> f2065a;

            /* renamed from: b  reason: collision with root package name */
            private final AtomicBoolean f2066b = new AtomicBoolean(false);

            a() {
                this.f2065a = Camera2CameraImpl.this.f2028d.schedule(new Runnable() { // from class: androidx.camera.camera2.internal.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2CameraImpl.h.a.this.d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d() {
                if (this.f2066b.getAndSet(true)) {
                    return;
                }
                Camera2CameraImpl.this.f2027c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2CameraImpl.h.a.this.e();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                if (Camera2CameraImpl.this.f2029e != InternalState.OPENING) {
                    Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                    camera2CameraImpl.U("Camera skip reopen at state: " + Camera2CameraImpl.this.f2029e);
                    return;
                }
                Camera2CameraImpl.this.U("Camera onError timeout, reopen it.");
                Camera2CameraImpl.this.H0(InternalState.REOPENING);
                Camera2CameraImpl.this.f2033i.e();
            }

            public void c() {
                this.f2066b.set(true);
                this.f2065a.cancel(true);
            }

            public boolean f() {
                return this.f2066b.get();
            }
        }

        private h() {
            this.f2063a = null;
        }

        public void a() {
            a aVar = this.f2063a;
            if (aVar != null) {
                aVar.c();
            }
            this.f2063a = null;
        }

        public void b() {
            Camera2CameraImpl.this.U("Camera receive onErrorCallback");
            a();
        }

        public boolean c() {
            a aVar = this.f2063a;
            if (aVar != null && !aVar.f()) {
                return true;
            }
            return false;
        }

        public void d() {
            if (Camera2CameraImpl.this.f2029e != InternalState.OPENING) {
                Camera2CameraImpl.this.U("Don't need the onError timeout handler.");
                return;
            }
            Camera2CameraImpl.this.U("Camera waiting for onError.");
            a();
            this.f2063a = new a();
        }

        /* synthetic */ h(Camera2CameraImpl camera2CameraImpl, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b3 f2054a;

        c(b3 b3Var) {
            this.f2054a = b3Var;
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r22) {
            Camera2CameraImpl.this.f2040p.remove(this.f2054a);
            int ordinal = Camera2CameraImpl.this.f2029e.ordinal();
            if (ordinal != 1 && ordinal != 4) {
                if (ordinal == 5 || (ordinal == 6 && Camera2CameraImpl.this.f2036l != 0)) {
                    Camera2CameraImpl.this.U("Camera reopen required. Checking if the current camera can be closed safely.");
                } else {
                    return;
                }
            }
            if (Camera2CameraImpl.this.e0()) {
                Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                if (camera2CameraImpl.f2035k != null) {
                    camera2CameraImpl.U("closing camera");
                    q.a.a(Camera2CameraImpl.this.f2035k);
                    Camera2CameraImpl.this.f2035k = null;
                }
            }
        }

        @Override // z.c
        public void a(Throwable th2) {
        }
    }
}
