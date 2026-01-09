package t;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.g0;
import java.util.List;
import p.a;
/* compiled from: TorchStateReset.java */
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f52739a;

    public a0() {
        boolean z10;
        if (androidx.camera.camera2.internal.compat.quirk.b.b(TorchIsClosedAfterImageCapturingQuirk.class) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f52739a = z10;
    }

    public g0 a(g0 g0Var) {
        g0.a aVar = new g0.a();
        aVar.u(g0Var.k());
        for (DeferrableSurface deferrableSurface : g0Var.i()) {
            aVar.f(deferrableSurface);
        }
        aVar.e(g0Var.g());
        a.C0657a c0657a = new a.C0657a();
        c0657a.f(CaptureRequest.FLASH_MODE, 0);
        aVar.e(c0657a.b());
        return aVar.h();
    }

    public boolean b(List<CaptureRequest> list, boolean z10) {
        if (this.f52739a && z10) {
            for (CaptureRequest captureRequest : list) {
                Integer num = (Integer) captureRequest.get(CaptureRequest.FLASH_MODE);
                if (num != null && num.intValue() == 2) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
