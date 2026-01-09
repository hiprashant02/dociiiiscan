package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.v;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import p.a;
/* compiled from: ExposureControl.java */
/* loaded from: classes.dex */
public class j3 {

    /* renamed from: a  reason: collision with root package name */
    private final v f2333a;

    /* renamed from: b  reason: collision with root package name */
    private final k3 f2334b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f2335c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2336d = false;

    /* renamed from: e  reason: collision with root package name */
    private c.a<Integer> f2337e;

    /* renamed from: f  reason: collision with root package name */
    private v.c f2338f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j3(v vVar, q.c0 c0Var, Executor executor) {
        this.f2333a = vVar;
        this.f2334b = new k3(c0Var, 0);
        this.f2335c = executor;
    }

    private void a() {
        c.a<Integer> aVar = this.f2337e;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.f2337e = null;
        }
        v.c cVar = this.f2338f;
        if (cVar != null) {
            this.f2333a.h0(cVar);
            this.f2338f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z10) {
        if (z10 == this.f2336d) {
            return;
        }
        this.f2336d = z10;
        if (!z10) {
            this.f2334b.b(0);
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(a.C0657a c0657a) {
        c0657a.g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f2334b.a()), Config.OptionPriority.REQUIRED);
    }
}
