package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import v.j;
/* compiled from: Camera2CaptureRequestBuilder.java */
/* loaded from: classes.dex */
class d2 {

    /* compiled from: Camera2CaptureRequestBuilder.java */
    /* loaded from: classes.dex */
    static class a {
        static CaptureRequest.Builder a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    private static void a(androidx.camera.core.impl.g0 g0Var, CaptureRequest.Builder builder) {
        if (!g0Var.e().equals(androidx.camera.core.impl.f2.f2931a)) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, g0Var.e());
        }
    }

    private static void b(CaptureRequest.Builder builder, Config config) {
        v.j c10 = j.a.e(config).c();
        for (Config.a<?> aVar : c10.e()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            try {
                builder.set(key, c10.a(aVar));
            } catch (IllegalArgumentException unused) {
                androidx.camera.core.n1.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    private static void c(CaptureRequest.Builder builder, int i10, t.z zVar) {
        for (Map.Entry<CaptureRequest.Key<?>, Object> entry : zVar.a(i10).entrySet()) {
            builder.set(entry.getKey(), entry.getValue());
        }
    }

    static void d(androidx.camera.core.impl.g0 g0Var, CaptureRequest.Builder builder) {
        if (g0Var.h() != 1 && g0Var.l() != 1) {
            if (g0Var.h() == 2) {
                builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
                return;
            } else if (g0Var.l() == 2) {
                builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                return;
            } else {
                return;
            }
        }
        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
    }

    public static CaptureRequest e(androidx.camera.core.impl.g0 g0Var, CameraDevice cameraDevice, Map<DeferrableSurface, Surface> map, boolean z10, t.z zVar) {
        CaptureRequest.Builder createCaptureRequest;
        int i10;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> g10 = g(g0Var.i(), map);
        if (g10.isEmpty()) {
            return null;
        }
        androidx.camera.core.impl.o d10 = g0Var.d();
        if (g0Var.k() == 5 && d10 != null && (d10.f() instanceof TotalCaptureResult)) {
            androidx.camera.core.n1.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            createCaptureRequest = a.a(cameraDevice, (TotalCaptureResult) d10.f());
        } else {
            androidx.camera.core.n1.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (g0Var.k() == 5) {
                if (z10) {
                    i10 = 1;
                } else {
                    i10 = 2;
                }
                createCaptureRequest = cameraDevice.createCaptureRequest(i10);
            } else {
                createCaptureRequest = cameraDevice.createCaptureRequest(g0Var.k());
            }
        }
        c(createCaptureRequest, g0Var.k(), zVar);
        a(g0Var, createCaptureRequest);
        d(g0Var, createCaptureRequest);
        Config g11 = g0Var.g();
        Config.a<Integer> aVar = androidx.camera.core.impl.g0.f2936i;
        if (g11.b(aVar)) {
            createCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) g0Var.g().a(aVar));
        }
        Config g12 = g0Var.g();
        Config.a<Integer> aVar2 = androidx.camera.core.impl.g0.f2937j;
        if (g12.b(aVar2)) {
            createCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) g0Var.g().a(aVar2)).byteValue()));
        }
        b(createCaptureRequest, g0Var.g());
        for (Surface surface : g10) {
            createCaptureRequest.addTarget(surface);
        }
        createCaptureRequest.setTag(g0Var.j());
        return createCaptureRequest.build();
    }

    public static CaptureRequest f(androidx.camera.core.impl.g0 g0Var, CameraDevice cameraDevice, t.z zVar) {
        if (cameraDevice == null) {
            return null;
        }
        androidx.camera.core.n1.a("Camera2CaptureRequestBuilder", "template type = " + g0Var.k());
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(g0Var.k());
        c(createCaptureRequest, g0Var.k(), zVar);
        b(createCaptureRequest, g0Var.g());
        return createCaptureRequest.build();
    }

    private static List<Surface> g(List<DeferrableSurface> list, Map<DeferrableSurface, Surface> map) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface deferrableSurface : list) {
            Surface surface = map.get(deferrableSurface);
            if (surface != null) {
                arrayList.add(surface);
            } else {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
        }
        return arrayList;
    }
}
