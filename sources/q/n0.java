package q;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.core.n1;
import java.util.ArrayList;
import java.util.List;
import q.d0;
/* compiled from: CameraDeviceCompatBaseImpl.java */
/* loaded from: classes.dex */
class n0 implements d0.a {

    /* renamed from: a  reason: collision with root package name */
    final CameraDevice f50672a;

    /* renamed from: b  reason: collision with root package name */
    final Object f50673b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraDeviceCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Handler f50674a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Handler handler) {
            this.f50674a = handler;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n0(CameraDevice cameraDevice, Object obj) {
        this.f50672a = (CameraDevice) androidx.core.util.i.g(cameraDevice);
        this.f50673b = obj;
    }

    private static void b(CameraDevice cameraDevice, List<r.k> list) {
        String id2 = cameraDevice.getId();
        for (r.k kVar : list) {
            String c10 = kVar.c();
            if (c10 != null && !c10.isEmpty()) {
                n1.l("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + c10 + ". Ignoring.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(CameraDevice cameraDevice, r.f0 f0Var) {
        androidx.core.util.i.g(cameraDevice);
        androidx.core.util.i.g(f0Var);
        androidx.core.util.i.g(f0Var.e());
        List<r.k> c10 = f0Var.c();
        if (c10 != null) {
            if (f0Var.a() != null) {
                b(cameraDevice, c10);
                return;
            }
            throw new IllegalArgumentException("Invalid executor");
        }
        throw new IllegalArgumentException("Invalid output configurations");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Surface> d(List<r.k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (r.k kVar : list) {
            arrayList.add(kVar.d());
        }
        return arrayList;
    }
}
