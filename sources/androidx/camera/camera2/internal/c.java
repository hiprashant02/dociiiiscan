package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.camera2.internal.j5;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.c;
import p.a;
/* compiled from: AndroidRZoomImpl.java */
/* loaded from: classes.dex */
final class c implements j5.b {

    /* renamed from: a  reason: collision with root package name */
    private final q.c0 f2168a;

    /* renamed from: b  reason: collision with root package name */
    private final Range<Float> f2169b;

    /* renamed from: d  reason: collision with root package name */
    private c.a<Void> f2171d;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2173f;

    /* renamed from: c  reason: collision with root package name */
    private float f2170c = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    private float f2172e = 1.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(q.c0 c0Var) {
        CameraCharacteristics.Key key;
        this.f2173f = false;
        this.f2168a = c0Var;
        key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
        this.f2169b = (Range) c0Var.a(key);
        this.f2173f = c0Var.d();
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public void a(TotalCaptureResult totalCaptureResult) {
        CaptureRequest.Key key;
        Float f10;
        if (this.f2171d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            if (request != null) {
                key = CaptureRequest.CONTROL_ZOOM_RATIO;
                f10 = (Float) request.get(key);
            } else {
                f10 = null;
            }
            if (f10 == null) {
                return;
            }
            if (this.f2172e == f10.floatValue()) {
                this.f2171d.c(null);
                this.f2171d = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public float b() {
        return this.f2169b.getLower().floatValue();
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public void c() {
        this.f2170c = 1.0f;
        c.a<Void> aVar = this.f2171d;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f2171d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public float d() {
        return this.f2169b.getUpper().floatValue();
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public Rect e() {
        return (Rect) androidx.core.util.i.g((Rect) this.f2168a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // androidx.camera.camera2.internal.j5.b
    public void f(a.C0657a c0657a) {
        CaptureRequest.Key key;
        key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float valueOf = Float.valueOf(this.f2170c);
        Config.OptionPriority optionPriority = Config.OptionPriority.REQUIRED;
        c0657a.g(key, valueOf, optionPriority);
        if (this.f2173f) {
            r.a.a(c0657a, optionPriority);
        }
    }
}
