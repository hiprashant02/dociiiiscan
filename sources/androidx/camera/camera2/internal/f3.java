package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.j5;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.c;
import p.a;
/* compiled from: CropRegionZoomImpl.java */
/* loaded from: classes.dex */
final class f3 implements j5.b {

    /* renamed from: a  reason: collision with root package name */
    private final q.c0 f2257a;

    /* renamed from: c  reason: collision with root package name */
    private c.a<Void> f2259c;

    /* renamed from: b  reason: collision with root package name */
    private Rect f2258b = null;

    /* renamed from: d  reason: collision with root package name */
    private Rect f2260d = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f3(q.c0 c0Var) {
        this.f2257a = c0Var;
    }

    private Rect g() {
        return (Rect) androidx.core.util.i.g((Rect) this.f2257a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public void a(TotalCaptureResult totalCaptureResult) {
        Rect rect;
        if (this.f2259c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            if (request == null) {
                rect = null;
            } else {
                rect = (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            }
            Rect rect2 = this.f2260d;
            if (rect2 != null && rect2.equals(rect)) {
                this.f2259c.c(null);
                this.f2259c = null;
                this.f2260d = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public float b() {
        return 1.0f;
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public void c() {
        this.f2260d = null;
        this.f2258b = null;
        c.a<Void> aVar = this.f2259c;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f2259c = null;
        }
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public float d() {
        Float f10 = (Float) this.f2257a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        if (f10.floatValue() < b()) {
            return b();
        }
        return f10.floatValue();
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public Rect e() {
        Rect rect = this.f2258b;
        if (rect == null) {
            return g();
        }
        return rect;
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public void f(a.C0657a c0657a) {
        Rect rect = this.f2258b;
        if (rect != null) {
            c0657a.g(CaptureRequest.SCALER_CROP_REGION, rect, Config.OptionPriority.REQUIRED);
        }
    }
}
