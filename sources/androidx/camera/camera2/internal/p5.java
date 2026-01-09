package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.y0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ZslControlImpl.java */
/* loaded from: classes.dex */
public final class p5 implements l5 {

    /* renamed from: a  reason: collision with root package name */
    private final q.c0 f2446a;

    /* renamed from: b  reason: collision with root package name */
    final e0.e f2447b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2448c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2449d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2450e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2451f;

    /* renamed from: g  reason: collision with root package name */
    androidx.camera.core.f2 f2452g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.camera.core.impl.m f2453h;

    /* renamed from: i  reason: collision with root package name */
    private DeferrableSurface f2454i;

    /* renamed from: j  reason: collision with root package name */
    ImageWriter f2455j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p5(q.c0 c0Var) {
        this.f2450e = false;
        this.f2451f = false;
        this.f2446a = c0Var;
        this.f2450e = q5.a(c0Var, 4);
        this.f2451f = androidx.camera.camera2.internal.compat.quirk.b.b(ZslDisablerQuirk.class) != null;
        this.f2447b = new e0.e(3, new e0.b() { // from class: androidx.camera.camera2.internal.o5
            @Override // e0.b
            public final void a(Object obj) {
                ((androidx.camera.core.i1) obj).close();
            }
        });
    }

    private void j() {
        e0.e eVar = this.f2447b;
        while (!eVar.c()) {
            eVar.a().close();
        }
        DeferrableSurface deferrableSurface = this.f2454i;
        if (deferrableSurface != null) {
            androidx.camera.core.f2 f2Var = this.f2452g;
            if (f2Var != null) {
                deferrableSurface.k().addListener(new n5(f2Var), androidx.camera.core.impl.utils.executor.a.d());
                this.f2452g = null;
            }
            deferrableSurface.d();
            this.f2454i = null;
        }
        ImageWriter imageWriter = this.f2455j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f2455j = null;
        }
    }

    private Map<Integer, Size> k(q.c0 c0Var) {
        StreamConfigurationMap streamConfigurationMap;
        int[] inputFormats;
        try {
            streamConfigurationMap = (StreamConfigurationMap) c0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e10) {
            androidx.camera.core.n1.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e10.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap != null && streamConfigurationMap.getInputFormats() != null) {
            HashMap hashMap = new HashMap();
            for (int i10 : streamConfigurationMap.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap.getInputSizes(i10);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new y.c(true));
                    hashMap.put(Integer.valueOf(i10), inputSizes[0]);
                }
            }
            return hashMap;
        }
        return new HashMap();
    }

    private boolean l(q.c0 c0Var, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) c0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i10)) == null) {
            return false;
        }
        for (int i11 : validOutputFormatsForInput) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(androidx.camera.core.impl.y0 y0Var) {
        try {
            androidx.camera.core.i1 c10 = y0Var.c();
            if (c10 != null) {
                this.f2447b.d(c10);
            }
        } catch (IllegalStateException e10) {
            androidx.camera.core.n1.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    @Override // androidx.camera.camera2.internal.l5
    public void a(SessionConfig.b bVar) {
        j();
        if (this.f2448c) {
            bVar.x(1);
        } else if (this.f2451f) {
            bVar.x(1);
        } else {
            Map<Integer, Size> k10 = k(this.f2446a);
            if (this.f2450e && !k10.isEmpty() && k10.containsKey(34) && l(this.f2446a, 34)) {
                Size size = k10.get(34);
                androidx.camera.core.q1 q1Var = new androidx.camera.core.q1(size.getWidth(), size.getHeight(), 34, 9);
                this.f2453h = q1Var.n();
                this.f2452g = new androidx.camera.core.f2(q1Var);
                q1Var.g(new y0.a() { // from class: androidx.camera.camera2.internal.m5
                    @Override // androidx.camera.core.impl.y0.a
                    public final void a(androidx.camera.core.impl.y0 y0Var) {
                        p5.this.m(y0Var);
                    }
                }, androidx.camera.core.impl.utils.executor.a.c());
                androidx.camera.core.impl.z0 z0Var = new androidx.camera.core.impl.z0(this.f2452g.a(), new Size(this.f2452g.getWidth(), this.f2452g.getHeight()), 34);
                this.f2454i = z0Var;
                androidx.camera.core.f2 f2Var = this.f2452g;
                com.google.common.util.concurrent.f<Void> k11 = z0Var.k();
                Objects.requireNonNull(f2Var);
                k11.addListener(new n5(f2Var), androidx.camera.core.impl.utils.executor.a.d());
                bVar.l(this.f2454i);
                bVar.e(this.f2453h);
                bVar.k(new a());
                bVar.u(new InputConfiguration(this.f2452g.getWidth(), this.f2452g.getHeight(), this.f2452g.d()));
                return;
            }
            bVar.x(1);
        }
    }

    @Override // androidx.camera.camera2.internal.l5
    public boolean b() {
        return this.f2448c;
    }

    @Override // androidx.camera.camera2.internal.l5
    public void c(boolean z10) {
        this.f2449d = z10;
    }

    @Override // androidx.camera.camera2.internal.l5
    public void d(boolean z10) {
        this.f2448c = z10;
    }

    @Override // androidx.camera.camera2.internal.l5
    public androidx.camera.core.i1 e() {
        try {
            return this.f2447b.a();
        } catch (NoSuchElementException unused) {
            androidx.camera.core.n1.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // androidx.camera.camera2.internal.l5
    public boolean f(androidx.camera.core.i1 i1Var) {
        Image V0 = i1Var.V0();
        ImageWriter imageWriter = this.f2455j;
        if (imageWriter != null && V0 != null) {
            try {
                b0.a.d(imageWriter, V0);
                return true;
            } catch (IllegalStateException e10) {
                androidx.camera.core.n1.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
            }
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.l5
    public boolean g() {
        return this.f2449d;
    }

    /* compiled from: ZslControlImpl.java */
    /* loaded from: classes.dex */
    class a extends CameraCaptureSession.StateCallback {
        a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                p5.this.f2455j = b0.a.c(inputSurface, 1);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }
    }
}
