package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.camera.camera2.internal.CaptureSession;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.x1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* compiled from: Camera2RequestProcessor.java */
/* loaded from: classes.dex */
public class h2 implements androidx.camera.core.impl.x1 {

    /* renamed from: b  reason: collision with root package name */
    private CaptureSession f2305b;

    /* renamed from: c  reason: collision with root package name */
    private List<androidx.camera.core.impl.d2> f2306c;

    /* renamed from: e  reason: collision with root package name */
    private volatile SessionConfig f2308e;

    /* renamed from: a  reason: collision with root package name */
    private final Object f2304a = new Object();

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f2307d = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Camera2RequestProcessor.java */
    /* loaded from: classes.dex */
    public class a extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a  reason: collision with root package name */
        private final x1.a f2309a;

        /* renamed from: b  reason: collision with root package name */
        private final x1.b f2310b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f2311c;

        a(x1.b bVar, x1.a aVar, boolean z10) {
            this.f2309a = aVar;
            this.f2310b = bVar;
            this.f2311c = z10;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
            this.f2309a.onCaptureBufferLost(this.f2310b, j10, h2.this.h(surface));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            this.f2309a.onCaptureCompleted(this.f2310b, new h(totalCaptureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            this.f2309a.onCaptureFailed(this.f2310b, new g(CameraCaptureFailure.Reason.ERROR, captureFailure));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            this.f2309a.onCaptureProgressed(this.f2310b, new h(captureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            if (this.f2311c) {
                this.f2309a.onCaptureSequenceAborted(i10);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            if (this.f2311c) {
                this.f2309a.onCaptureSequenceCompleted(i10, j10);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            this.f2309a.onCaptureStarted(this.f2310b, j11, j10);
        }
    }

    public h2(CaptureSession captureSession, List<androidx.camera.core.impl.d2> list) {
        boolean z10 = captureSession.f2088i == CaptureSession.State.OPENED;
        androidx.core.util.i.b(z10, "CaptureSession state must be OPENED. Current state:" + captureSession.f2088i);
        this.f2305b = captureSession;
        this.f2306c = Collections.unmodifiableList(new ArrayList(list));
    }

    private boolean f(List<x1.b> list) {
        for (x1.b bVar : list) {
            if (!j(bVar)) {
                return false;
            }
        }
        return true;
    }

    private DeferrableSurface i(int i10) {
        synchronized (this.f2304a) {
            List<androidx.camera.core.impl.d2> list = this.f2306c;
            if (list == null) {
                return null;
            }
            for (androidx.camera.core.impl.d2 d2Var : list) {
                if (d2Var.t() == i10) {
                    return d2Var;
                }
            }
            return null;
        }
    }

    private boolean j(x1.b bVar) {
        if (bVar.getTargetOutputConfigIds().isEmpty()) {
            androidx.camera.core.n1.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: empty targetOutputConfigIds");
            return false;
        }
        for (Integer num : bVar.getTargetOutputConfigIds()) {
            if (i(num.intValue()) == null) {
                androidx.camera.core.n1.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: targetOutputConfigId(" + num + ") is not a valid id");
                return false;
            }
        }
        return true;
    }

    @Override // androidx.camera.core.impl.x1
    public int a(x1.b bVar, x1.a aVar) {
        synchronized (this.f2304a) {
            if (!this.f2307d && j(bVar) && this.f2305b != null) {
                SessionConfig.b bVar2 = new SessionConfig.b();
                bVar2.x(bVar.getTemplateId());
                bVar2.t(bVar.getParameters());
                bVar2.e(s2.f(new a(bVar, aVar, true)));
                if (this.f2308e != null) {
                    for (androidx.camera.core.impl.m mVar : this.f2308e.j()) {
                        bVar2.e(mVar);
                    }
                    androidx.camera.core.impl.i2 j10 = this.f2308e.k().j();
                    for (String str : j10.e()) {
                        bVar2.n(str, j10.d(str));
                    }
                }
                for (Integer num : bVar.getTargetOutputConfigIds()) {
                    bVar2.l(i(num.intValue()));
                }
                return this.f2305b.y(bVar2.o());
            }
            return -1;
        }
    }

    @Override // androidx.camera.core.impl.x1
    public void b() {
        CaptureSession captureSession;
        synchronized (this.f2304a) {
            if (!this.f2307d && (captureSession = this.f2305b) != null) {
                captureSession.E();
            }
        }
    }

    @Override // androidx.camera.core.impl.x1
    public void c() {
        CaptureSession captureSession;
        synchronized (this.f2304a) {
            if (!this.f2307d && (captureSession = this.f2305b) != null) {
                captureSession.n();
            }
        }
    }

    @Override // androidx.camera.core.impl.x1
    public int d(List<x1.b> list, x1.a aVar) {
        synchronized (this.f2304a) {
            if (!this.f2307d && f(list) && this.f2305b != null) {
                ArrayList arrayList = new ArrayList();
                boolean z10 = true;
                for (x1.b bVar : list) {
                    g0.a aVar2 = new g0.a();
                    aVar2.u(bVar.getTemplateId());
                    aVar2.r(bVar.getParameters());
                    aVar2.c(s2.f(new a(bVar, aVar, z10)));
                    for (Integer num : bVar.getTargetOutputConfigIds()) {
                        aVar2.f(i(num.intValue()));
                    }
                    arrayList.add(aVar2.h());
                    z10 = false;
                }
                return this.f2305b.w(arrayList);
            }
            return -1;
        }
    }

    @Override // androidx.camera.core.impl.x1
    public int e(x1.b bVar, x1.a aVar) {
        return d(Arrays.asList(bVar), aVar);
    }

    public void g() {
        synchronized (this.f2304a) {
            this.f2307d = true;
            this.f2305b = null;
            this.f2308e = null;
            this.f2306c = null;
        }
    }

    int h(Surface surface) {
        synchronized (this.f2304a) {
            List<androidx.camera.core.impl.d2> list = this.f2306c;
            if (list == null) {
                return -1;
            }
            for (androidx.camera.core.impl.d2 d2Var : list) {
                if (d2Var.j().get() == surface) {
                    return d2Var.t();
                }
                continue;
            }
            return -1;
        }
    }

    public void k(SessionConfig sessionConfig) {
        synchronized (this.f2304a) {
            this.f2308e = sessionConfig;
        }
    }
}
