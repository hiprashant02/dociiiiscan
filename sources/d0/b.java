package d0;

import androidx.camera.core.i1;
import androidx.camera.core.impl.g0;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
/* compiled from: ExifRotationAvailability.java */
/* loaded from: classes.dex */
public class b {
    public boolean a() {
        ImageCaptureRotationOptionQuirk imageCaptureRotationOptionQuirk = (ImageCaptureRotationOptionQuirk) androidx.camera.core.internal.compat.quirk.a.b(ImageCaptureRotationOptionQuirk.class);
        if (imageCaptureRotationOptionQuirk != null && !imageCaptureRotationOptionQuirk.g(g0.f2936i)) {
            return false;
        }
        return true;
    }

    public boolean b(i1 i1Var) {
        if (a() && ImageUtil.j(i1Var.getFormat())) {
            return true;
        }
        return false;
    }
}
