package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.MultiResolutionStreamInfo;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.b5;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.k2;
import androidx.camera.camera2.internal.q4;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.utils.SurfaceUtil;
import androidx.concurrent.futures.c;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.b9;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class CaptureSession implements b3 {

    /* renamed from: a  reason: collision with root package name */
    final Object f2080a;

    /* renamed from: b  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g0> f2081b;

    /* renamed from: c  reason: collision with root package name */
    private final c f2082c;

    /* renamed from: d  reason: collision with root package name */
    q4.a f2083d;

    /* renamed from: e  reason: collision with root package name */
    q4 f2084e;

    /* renamed from: f  reason: collision with root package name */
    SessionConfig f2085f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<DeferrableSurface, Surface> f2086g;

    /* renamed from: h  reason: collision with root package name */
    List<DeferrableSurface> f2087h;

    /* renamed from: i  reason: collision with root package name */
    State f2088i;

    /* renamed from: j  reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f2089j;

    /* renamed from: k  reason: collision with root package name */
    c.a<Void> f2090k;

    /* renamed from: l  reason: collision with root package name */
    private Map<DeferrableSurface, Long> f2091l;

    /* renamed from: m  reason: collision with root package name */
    private final t.w f2092m;

    /* renamed from: n  reason: collision with root package name */
    private final t.a0 f2093n;

    /* renamed from: o  reason: collision with root package name */
    private final t.t f2094o;

    /* renamed from: p  reason: collision with root package name */
    private final r.f f2095p;

    /* renamed from: q  reason: collision with root package name */
    private final t.z f2096q;

    /* renamed from: r  reason: collision with root package name */
    private final boolean f2097r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum State {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends CameraCaptureSession.CaptureCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (CaptureSession.this.f2080a) {
                SessionConfig sessionConfig = CaptureSession.this.f2085f;
                if (sessionConfig == null) {
                    return;
                }
                androidx.camera.core.impl.g0 k10 = sessionConfig.k();
                androidx.camera.core.n1.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                CaptureSession captureSession = CaptureSession.this;
                captureSession.b(Collections.singletonList(captureSession.f2093n.a(k10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class c extends q4.c {
        c() {
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void r(q4 q4Var) {
            synchronized (CaptureSession.this.f2080a) {
                switch (CaptureSession.this.f2088i.ordinal()) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                        throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + CaptureSession.this.f2088i);
                    case 3:
                    case 5:
                    case 6:
                        CaptureSession.this.s();
                        break;
                    case 7:
                        androidx.camera.core.n1.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                        break;
                }
                androidx.camera.core.n1.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + CaptureSession.this.f2088i);
            }
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void s(q4 q4Var) {
            synchronized (CaptureSession.this.f2080a) {
                switch (CaptureSession.this.f2088i.ordinal()) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                        throw new IllegalStateException("onConfigured() should not be possible in state: " + CaptureSession.this.f2088i);
                    case 3:
                        CaptureSession captureSession = CaptureSession.this;
                        captureSession.f2088i = State.OPENED;
                        captureSession.f2084e = q4Var;
                        androidx.camera.core.n1.a("CaptureSession", "Attempting to send capture request onConfigured");
                        CaptureSession captureSession2 = CaptureSession.this;
                        captureSession2.y(captureSession2.f2085f);
                        CaptureSession.this.x();
                        break;
                    case 5:
                        CaptureSession.this.f2084e = q4Var;
                        break;
                    case 6:
                        q4Var.close();
                        break;
                }
                androidx.camera.core.n1.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + CaptureSession.this.f2088i);
            }
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void t(q4 q4Var) {
            synchronized (CaptureSession.this.f2080a) {
                if (CaptureSession.this.f2088i.ordinal() != 0) {
                    androidx.camera.core.n1.a("CaptureSession", "CameraCaptureSession.onReady() " + CaptureSession.this.f2088i);
                } else {
                    throw new IllegalStateException("onReady() should not be possible in state: " + CaptureSession.this.f2088i);
                }
            }
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void u(q4 q4Var) {
            synchronized (CaptureSession.this.f2080a) {
                if (CaptureSession.this.f2088i != State.UNINITIALIZED) {
                    androidx.camera.core.n1.a("CaptureSession", "onSessionFinished()");
                    CaptureSession.this.s();
                } else {
                    throw new IllegalStateException("onSessionFinished() should not be possible in state: " + CaptureSession.this.f2088i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CaptureSession(r.f fVar) {
        this(fVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        synchronized (this.f2080a) {
            if (this.f2081b.isEmpty()) {
                return;
            }
            w(this.f2081b);
            this.f2081b.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object C(c.a aVar) {
        boolean z10;
        String str;
        synchronized (this.f2080a) {
            if (this.f2090k == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "Release completer expected to be null");
            this.f2090k = aVar;
            str = "Release[session=" + this + b9.i.f23668e;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public com.google.common.util.concurrent.f<Void> B(List<Surface> list, SessionConfig sessionConfig, CameraDevice cameraDevice) {
        r.k kVar;
        synchronized (this.f2080a) {
            int ordinal = this.f2088i.ordinal();
            if (ordinal != 0 && ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 4) {
                        return z.n.n(new CancellationException("openCaptureSession() not execute in state: " + this.f2088i));
                    }
                } else {
                    this.f2086g.clear();
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        this.f2086g.put(this.f2087h.get(i10), list.get(i10));
                    }
                    this.f2088i = State.OPENING;
                    androidx.camera.core.n1.a("CaptureSession", "Opening capture session.");
                    q4.c w10 = b5.w(this.f2082c, new b5.a(sessionConfig.l()));
                    p.a aVar = new p.a(sessionConfig.f());
                    g0.a k10 = g0.a.k(sessionConfig.k());
                    Map hashMap = new HashMap();
                    if (this.f2097r && Build.VERSION.SDK_INT >= 35) {
                        hashMap = r(v(sessionConfig.h()), this.f2086g);
                    }
                    ArrayList arrayList = new ArrayList();
                    String c02 = aVar.c0(null);
                    for (SessionConfig.f fVar : sessionConfig.h()) {
                        if (this.f2097r && Build.VERSION.SDK_INT >= 35) {
                            kVar = (r.k) hashMap.get(fVar);
                        } else {
                            kVar = null;
                        }
                        if (kVar == null) {
                            kVar = t(fVar, this.f2086g, c02);
                            if (this.f2091l.containsKey(fVar.f())) {
                                kVar.h(this.f2091l.get(fVar.f()).longValue());
                            }
                        }
                        arrayList.add(kVar);
                    }
                    r.f0 i11 = this.f2083d.i(sessionConfig.m(), u(arrayList), w10);
                    if (sessionConfig.p() == 5 && sessionConfig.g() != null) {
                        i11.f(r.j.b(sessionConfig.g()));
                    }
                    try {
                        CaptureRequest f10 = d2.f(k10.h(), cameraDevice, this.f2096q);
                        if (f10 != null) {
                            i11.g(f10);
                        }
                        return this.f2083d.n(cameraDevice, i11, this.f2087h);
                    } catch (CameraAccessException e10) {
                        return z.n.n(e10);
                    }
                }
            }
            return z.n.n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f2088i));
        }
    }

    private CameraCaptureSession.CaptureCallback p(List<androidx.camera.core.impl.m> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        for (androidx.camera.core.impl.m mVar : list) {
            arrayList.add(t2.a(mVar));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return t0.a(arrayList);
    }

    private static List<OutputConfiguration> q(List<MultiResolutionStreamInfo> list, int i10) {
        try {
            return (List) OutputConfiguration.class.getMethod("createInstancesForMultiResolutionOutput", Collection.class, Integer.TYPE).invoke(null, list, Integer.valueOf(i10));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            androidx.camera.core.n1.c("CaptureSession", "Failed to create instances for multi-resolution output, " + e10.getMessage());
            return null;
        }
    }

    private static Map<SessionConfig.f, r.k> r(Map<Integer, List<SessionConfig.f>> map, Map<DeferrableSurface, Surface> map2) {
        HashMap hashMap = new HashMap();
        for (Integer num : map.keySet()) {
            int intValue = num.intValue();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (SessionConfig.f fVar : map.get(Integer.valueOf(intValue))) {
                SurfaceUtil.a a10 = SurfaceUtil.a(map2.get(fVar.f()));
                if (i10 == 0) {
                    i10 = a10.f3066a;
                }
                v2.a();
                int i11 = a10.f3067b;
                int i12 = a10.f3068c;
                String d10 = fVar.d();
                Objects.requireNonNull(d10);
                arrayList.add(u2.a(i11, i12, d10));
            }
            if (i10 != 0 && !arrayList.isEmpty()) {
                List<OutputConfiguration> q10 = q(arrayList, i10);
                if (q10 != null) {
                    for (SessionConfig.f fVar2 : map.get(Integer.valueOf(intValue))) {
                        OutputConfiguration remove = q10.remove(0);
                        remove.addSurface(map2.get(fVar2.f()));
                        hashMap.put(fVar2, new r.k(remove));
                    }
                }
            } else {
                androidx.camera.core.n1.c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i10 + ", streamInfos size: " + arrayList.size());
            }
        }
        return hashMap;
    }

    private r.k t(SessionConfig.f fVar, Map<DeferrableSurface, Surface> map, String str) {
        long j10;
        DynamicRangeProfiles d10;
        Surface surface = map.get(fVar.f());
        androidx.core.util.i.h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        r.k kVar = new r.k(fVar.g(), surface);
        if (str != null) {
            kVar.g(str);
        } else {
            kVar.g(fVar.d());
        }
        if (fVar.c() == 0) {
            kVar.f(1);
        } else if (fVar.c() == 1) {
            kVar.f(2);
        }
        if (!fVar.e().isEmpty()) {
            kVar.b();
            for (DeferrableSurface deferrableSurface : fVar.e()) {
                Surface surface2 = map.get(deferrableSurface);
                androidx.core.util.i.h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                kVar.a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT >= 33 && (d10 = this.f2095p.d()) != null) {
            androidx.camera.core.b0 b10 = fVar.b();
            Long a10 = r.c.a(b10, d10);
            if (a10 == null) {
                androidx.camera.core.n1.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + b10);
            } else {
                j10 = a10.longValue();
                kVar.e(j10);
                return kVar;
            }
        }
        j10 = 1;
        kVar.e(j10);
        return kVar;
    }

    private List<r.k> u(List<r.k> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (r.k kVar : list) {
            if (!arrayList.contains(kVar.d())) {
                arrayList.add(kVar.d());
                arrayList2.add(kVar);
            }
        }
        return arrayList2;
    }

    private static Map<Integer, List<SessionConfig.f>> v(Collection<SessionConfig.f> collection) {
        HashMap hashMap = new HashMap();
        for (SessionConfig.f fVar : collection) {
            if (fVar.g() > 0 && fVar.e().isEmpty()) {
                List list = (List) hashMap.get(Integer.valueOf(fVar.g()));
                if (list == null) {
                    list = new ArrayList();
                    hashMap.put(Integer.valueOf(fVar.g()), list);
                }
                list.add(fVar);
            }
        }
        HashMap hashMap2 = new HashMap();
        for (Integer num : hashMap.keySet()) {
            int intValue = num.intValue();
            if (((List) hashMap.get(Integer.valueOf(intValue))).size() >= 2) {
                hashMap2.put(Integer.valueOf(intValue), (List) hashMap.get(Integer.valueOf(intValue)));
            }
        }
        return hashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (this.f2080a) {
            if (this.f2088i == State.OPENED) {
                y(this.f2085f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E() {
        synchronized (this.f2080a) {
            if (this.f2088i != State.OPENED) {
                androidx.camera.core.n1.c("CaptureSession", "Unable to stop repeating. Incorrect state:" + this.f2088i);
                return;
            }
            try {
                this.f2084e.b();
            } catch (CameraAccessException e10) {
                androidx.camera.core.n1.d("CaptureSession", "Unable to stop repeating.", e10);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public com.google.common.util.concurrent.f<Void> a(final SessionConfig sessionConfig, final CameraDevice cameraDevice, q4.a aVar) {
        synchronized (this.f2080a) {
            if (this.f2088i.ordinal() != 1) {
                androidx.camera.core.n1.c("CaptureSession", "Open not allowed in state: " + this.f2088i);
                return z.n.n(new IllegalStateException("open() should not allow the state: " + this.f2088i));
            }
            this.f2088i = State.GET_SURFACE;
            ArrayList arrayList = new ArrayList(sessionConfig.o());
            this.f2087h = arrayList;
            this.f2083d = aVar;
            z.d e10 = z.d.a(aVar.j(arrayList, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL)).e(new z.a() { // from class: androidx.camera.camera2.internal.z2
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f B;
                    B = CaptureSession.this.B(sessionConfig, cameraDevice, (List) obj);
                    return B;
                }
            }, this.f2083d.a());
            z.n.j(e10, new a(), this.f2083d.a());
            return z.n.B(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public void b(List<androidx.camera.core.impl.g0> list) {
        synchronized (this.f2080a) {
            switch (this.f2088i.ordinal()) {
                case 0:
                    throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f2088i);
                case 1:
                case 2:
                case 3:
                    this.f2081b.addAll(list);
                    break;
                case 4:
                    this.f2081b.addAll(list);
                    x();
                    break;
                case 5:
                case 6:
                case 7:
                    throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
            }
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public boolean c() {
        boolean z10;
        synchronized (this.f2080a) {
            State state = this.f2088i;
            if (state != State.OPENED && state != State.OPENING) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    @Override // androidx.camera.camera2.internal.b3
    public void close() {
        synchronized (this.f2080a) {
            int ordinal = this.f2088i.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3 || ordinal == 4) {
                            q4.a aVar = this.f2083d;
                            androidx.core.util.i.h(aVar, "The Opener shouldn't null in state:" + this.f2088i);
                            this.f2083d.stop();
                            this.f2088i = State.CLOSED;
                            this.f2094o.i();
                            this.f2085f = null;
                        }
                    } else {
                        q4.a aVar2 = this.f2083d;
                        androidx.core.util.i.h(aVar2, "The Opener shouldn't null in state:" + this.f2088i);
                        this.f2083d.stop();
                    }
                }
                this.f2088i = State.RELEASED;
            } else {
                throw new IllegalStateException("close() should not be possible in state: " + this.f2088i);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public void d() {
        ArrayList<androidx.camera.core.impl.g0> arrayList;
        synchronized (this.f2080a) {
            if (!this.f2081b.isEmpty()) {
                arrayList = new ArrayList(this.f2081b);
                this.f2081b.clear();
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            for (androidx.camera.core.impl.g0 g0Var : arrayList) {
                for (androidx.camera.core.impl.m mVar : g0Var.c()) {
                    mVar.a(g0Var.f());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[Catch: all -> 0x00a7, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0009, B:28:0x00a0, B:7:0x000e, B:10:0x0014, B:14:0x0020, B:13:0x0019, B:15:0x0025, B:17:0x004e, B:18:0x0052, B:20:0x0056, B:21:0x0061, B:22:0x0063, B:24:0x0065, B:25:0x0082, B:26:0x0087, B:27:0x009f), top: B:34:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056 A[Catch: all -> 0x00a7, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0009, B:28:0x00a0, B:7:0x000e, B:10:0x0014, B:14:0x0020, B:13:0x0019, B:15:0x0025, B:17:0x004e, B:18:0x0052, B:20:0x0056, B:21:0x0061, B:22:0x0063, B:24:0x0065, B:25:0x0082, B:26:0x0087, B:27:0x009f), top: B:34:0x0003, inners: #1 }] */
    @Override // androidx.camera.camera2.internal.b3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.common.util.concurrent.f<java.lang.Void> e(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2080a
            monitor-enter(r0)
            androidx.camera.camera2.internal.CaptureSession$State r1 = r3.f2088i     // Catch: java.lang.Throwable -> La7
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> La7
            switch(r1) {
                case 0: goto L87;
                case 1: goto L82;
                case 2: goto L65;
                case 3: goto L25;
                case 4: goto Le;
                case 5: goto Le;
                case 6: goto L52;
                default: goto Lc;
            }     // Catch: java.lang.Throwable -> La7
        Lc:
            goto La0
        Le:
            androidx.camera.camera2.internal.q4 r1 = r3.f2084e     // Catch: java.lang.Throwable -> La7
            if (r1 == 0) goto L25
            if (r4 == 0) goto L20
            r1.c()     // Catch: android.hardware.camera2.CameraAccessException -> L18 java.lang.Throwable -> La7
            goto L20
        L18:
            r4 = move-exception
            java.lang.String r1 = "CaptureSession"
            java.lang.String r2 = "Unable to abort captures."
            androidx.camera.core.n1.d(r1, r2, r4)     // Catch: java.lang.Throwable -> La7
        L20:
            androidx.camera.camera2.internal.q4 r4 = r3.f2084e     // Catch: java.lang.Throwable -> La7
            r4.close()     // Catch: java.lang.Throwable -> La7
        L25:
            androidx.camera.camera2.internal.CaptureSession$State r4 = androidx.camera.camera2.internal.CaptureSession.State.RELEASING     // Catch: java.lang.Throwable -> La7
            r3.f2088i = r4     // Catch: java.lang.Throwable -> La7
            t.t r4 = r3.f2094o     // Catch: java.lang.Throwable -> La7
            r4.i()     // Catch: java.lang.Throwable -> La7
            androidx.camera.camera2.internal.q4$a r4 = r3.f2083d     // Catch: java.lang.Throwable -> La7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r1.<init>()     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> La7
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2088i     // Catch: java.lang.Throwable -> La7
            r1.append(r2)     // Catch: java.lang.Throwable -> La7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La7
            androidx.core.util.i.h(r4, r1)     // Catch: java.lang.Throwable -> La7
            androidx.camera.camera2.internal.q4$a r4 = r3.f2083d     // Catch: java.lang.Throwable -> La7
            boolean r4 = r4.stop()     // Catch: java.lang.Throwable -> La7
            if (r4 == 0) goto L52
            r3.s()     // Catch: java.lang.Throwable -> La7
            goto La0
        L52:
            com.google.common.util.concurrent.f<java.lang.Void> r4 = r3.f2089j     // Catch: java.lang.Throwable -> La7
            if (r4 != 0) goto L61
            androidx.camera.camera2.internal.y2 r4 = new androidx.camera.camera2.internal.y2     // Catch: java.lang.Throwable -> La7
            r4.<init>()     // Catch: java.lang.Throwable -> La7
            com.google.common.util.concurrent.f r4 = androidx.concurrent.futures.c.a(r4)     // Catch: java.lang.Throwable -> La7
            r3.f2089j = r4     // Catch: java.lang.Throwable -> La7
        L61:
            com.google.common.util.concurrent.f<java.lang.Void> r4 = r3.f2089j     // Catch: java.lang.Throwable -> La7
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La7
            return r4
        L65:
            androidx.camera.camera2.internal.q4$a r4 = r3.f2083d     // Catch: java.lang.Throwable -> La7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r1.<init>()     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch: java.lang.Throwable -> La7
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2088i     // Catch: java.lang.Throwable -> La7
            r1.append(r2)     // Catch: java.lang.Throwable -> La7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La7
            androidx.core.util.i.h(r4, r1)     // Catch: java.lang.Throwable -> La7
            androidx.camera.camera2.internal.q4$a r4 = r3.f2083d     // Catch: java.lang.Throwable -> La7
            r4.stop()     // Catch: java.lang.Throwable -> La7
        L82:
            androidx.camera.camera2.internal.CaptureSession$State r4 = androidx.camera.camera2.internal.CaptureSession.State.RELEASED     // Catch: java.lang.Throwable -> La7
            r3.f2088i = r4     // Catch: java.lang.Throwable -> La7
            goto La0
        L87:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r1.<init>()     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = "release() should not be possible in state: "
            r1.append(r2)     // Catch: java.lang.Throwable -> La7
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.f2088i     // Catch: java.lang.Throwable -> La7
            r1.append(r2)     // Catch: java.lang.Throwable -> La7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La7
            r4.<init>(r1)     // Catch: java.lang.Throwable -> La7
            throw r4     // Catch: java.lang.Throwable -> La7
        La0:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La7
            r4 = 0
            com.google.common.util.concurrent.f r4 = z.n.p(r4)
            return r4
        La7:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La7
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.CaptureSession.e(boolean):com.google.common.util.concurrent.f");
    }

    @Override // androidx.camera.camera2.internal.b3
    public List<androidx.camera.core.impl.g0> f() {
        List<androidx.camera.core.impl.g0> unmodifiableList;
        synchronized (this.f2080a) {
            unmodifiableList = Collections.unmodifiableList(this.f2081b);
        }
        return unmodifiableList;
    }

    @Override // androidx.camera.camera2.internal.b3
    public SessionConfig g() {
        SessionConfig sessionConfig;
        synchronized (this.f2080a) {
            sessionConfig = this.f2085f;
        }
        return sessionConfig;
    }

    @Override // androidx.camera.camera2.internal.b3
    public void h(SessionConfig sessionConfig) {
        synchronized (this.f2080a) {
            switch (this.f2088i.ordinal()) {
                case 0:
                    throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f2088i);
                case 1:
                case 2:
                case 3:
                    this.f2085f = sessionConfig;
                    break;
                case 4:
                    this.f2085f = sessionConfig;
                    if (sessionConfig == null) {
                        return;
                    }
                    if (!this.f2086g.keySet().containsAll(sessionConfig.o())) {
                        androidx.camera.core.n1.c("CaptureSession", "Does not have the proper configured lists");
                        return;
                    }
                    androidx.camera.core.n1.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                    y(this.f2085f);
                    break;
                case 5:
                case 6:
                case 7:
                    throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
            }
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public void i(Map<DeferrableSurface, Long> map) {
        synchronized (this.f2080a) {
            this.f2091l = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        synchronized (this.f2080a) {
            if (this.f2088i != State.OPENED) {
                androidx.camera.core.n1.c("CaptureSession", "Unable to abort captures. Incorrect state:" + this.f2088i);
                return;
            }
            try {
                this.f2084e.c();
            } catch (CameraAccessException e10) {
                androidx.camera.core.n1.d("CaptureSession", "Unable to abort captures.", e10);
            }
        }
    }

    void s() {
        State state = this.f2088i;
        State state2 = State.RELEASED;
        if (state == state2) {
            androidx.camera.core.n1.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f2088i = state2;
        this.f2084e = null;
        c.a<Void> aVar = this.f2090k;
        if (aVar != null) {
            aVar.c(null);
            this.f2090k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int w(List<androidx.camera.core.impl.g0> list) {
        k2 k2Var;
        ArrayList arrayList;
        boolean z10;
        boolean z11;
        synchronized (this.f2080a) {
            if (this.f2088i != State.OPENED) {
                androidx.camera.core.n1.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                return -1;
            } else if (list.isEmpty()) {
                return -1;
            } else {
                try {
                    k2Var = new k2();
                    arrayList = new ArrayList();
                    androidx.camera.core.n1.a("CaptureSession", "Issuing capture request.");
                    z10 = false;
                    for (androidx.camera.core.impl.g0 g0Var : list) {
                        if (g0Var.i().isEmpty()) {
                            androidx.camera.core.n1.a("CaptureSession", "Skipping issuing empty capture request.");
                        } else {
                            Iterator<DeferrableSurface> it2 = g0Var.i().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    DeferrableSurface next = it2.next();
                                    if (!this.f2086g.containsKey(next)) {
                                        androidx.camera.core.n1.a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                                        z11 = false;
                                        break;
                                    }
                                } else {
                                    z11 = true;
                                    break;
                                }
                            }
                            if (z11) {
                                if (g0Var.k() == 2) {
                                    z10 = true;
                                }
                                g0.a k10 = g0.a.k(g0Var);
                                if (g0Var.k() == 5 && g0Var.d() != null) {
                                    k10.o(g0Var.d());
                                }
                                SessionConfig sessionConfig = this.f2085f;
                                if (sessionConfig != null) {
                                    k10.e(sessionConfig.k().g());
                                }
                                k10.e(g0Var.g());
                                CaptureRequest e10 = d2.e(k10.h(), this.f2084e.g(), this.f2086g, false, this.f2096q);
                                if (e10 == null) {
                                    androidx.camera.core.n1.a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                ArrayList arrayList2 = new ArrayList();
                                for (androidx.camera.core.impl.m mVar : g0Var.c()) {
                                    t2.b(mVar, arrayList2);
                                }
                                k2Var.a(e10, arrayList2);
                                arrayList.add(e10);
                            }
                        }
                    }
                } catch (CameraAccessException e11) {
                    androidx.camera.core.n1.c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                }
                if (!arrayList.isEmpty()) {
                    if (this.f2092m.a(arrayList, z10)) {
                        this.f2084e.b();
                        k2Var.c(new k2.a() { // from class: androidx.camera.camera2.internal.a3
                            @Override // androidx.camera.camera2.internal.k2.a
                            public final void a(CameraCaptureSession cameraCaptureSession, int i10, boolean z12) {
                                CaptureSession.this.z(cameraCaptureSession, i10, z12);
                            }
                        });
                    }
                    if (this.f2093n.b(arrayList, z10)) {
                        k2Var.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new b()));
                    }
                    return this.f2084e.k(arrayList, k2Var);
                }
                androidx.camera.core.n1.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                return -1;
            }
        }
    }

    void x() {
        this.f2094o.e().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.x2
            @Override // java.lang.Runnable
            public final void run() {
                CaptureSession.this.A();
            }
        }, androidx.camera.core.impl.utils.executor.a.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int y(SessionConfig sessionConfig) {
        synchronized (this.f2080a) {
            if (sessionConfig == null) {
                androidx.camera.core.n1.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            } else if (this.f2088i != State.OPENED) {
                androidx.camera.core.n1.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                return -1;
            } else {
                androidx.camera.core.impl.g0 k10 = sessionConfig.k();
                if (k10.i().isEmpty()) {
                    androidx.camera.core.n1.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.f2084e.b();
                    } catch (CameraAccessException e10) {
                        androidx.camera.core.n1.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    androidx.camera.core.n1.a("CaptureSession", "Issuing request for session.");
                    CaptureRequest e11 = d2.e(k10, this.f2084e.g(), this.f2086g, true, this.f2096q);
                    if (e11 == null) {
                        androidx.camera.core.n1.a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    return this.f2084e.h(e11, this.f2094o.d(p(k10.c(), new CameraCaptureSession.CaptureCallback[0])));
                } catch (CameraAccessException e12) {
                    androidx.camera.core.n1.c("CaptureSession", "Unable to access camera: " + e12.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CaptureSession(r.f fVar, boolean z10) {
        this(fVar, new androidx.camera.core.impl.v1(Collections.emptyList()), z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CaptureSession(r.f fVar, androidx.camera.core.impl.v1 v1Var) {
        this(fVar, v1Var, false);
    }

    CaptureSession(r.f fVar, androidx.camera.core.impl.v1 v1Var, boolean z10) {
        this.f2080a = new Object();
        this.f2081b = new ArrayList();
        this.f2086g = new HashMap();
        this.f2087h = Collections.emptyList();
        this.f2088i = State.UNINITIALIZED;
        this.f2091l = new HashMap();
        this.f2092m = new t.w();
        this.f2093n = new t.a0();
        this.f2088i = State.INITIALIZED;
        this.f2095p = fVar;
        this.f2082c = new c();
        this.f2094o = new t.t(v1Var.a(CaptureNoResponseQuirk.class));
        this.f2096q = new t.z(v1Var);
        this.f2097r = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements z.c<Void> {
        a() {
        }

        @Override // z.c
        public void a(Throwable th2) {
            synchronized (CaptureSession.this.f2080a) {
                CaptureSession.this.f2083d.stop();
                int ordinal = CaptureSession.this.f2088i.ordinal();
                if ((ordinal == 3 || ordinal == 5 || ordinal == 6) && !(th2 instanceof CancellationException)) {
                    androidx.camera.core.n1.m("CaptureSession", "Opening session with fail " + CaptureSession.this.f2088i, th2);
                    CaptureSession.this.s();
                }
            }
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
        }
    }
}
