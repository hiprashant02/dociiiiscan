package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.core.impl.q1;
import java.util.List;
import q.c0;
import q.z0;
/* loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private final z0 f2187a;

    /* renamed from: b  reason: collision with root package name */
    private List<Size> f2188b = null;

    public CamcorderProfileResolutionQuirk(c0 c0Var) {
        this.f2187a = c0Var.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(c0 c0Var) {
        Integer num = (Integer) c0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }
}
