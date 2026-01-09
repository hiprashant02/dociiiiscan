package y;

import androidx.camera.core.n1;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
/* compiled from: CameraOrientationUtil.java */
/* loaded from: classes.dex */
public final class b {
    public static int a(int i10, int i11, boolean z10) {
        int i12;
        if (z10) {
            i12 = ((i11 - i10) + 360) % 360;
        } else {
            i12 = (i11 + i10) % 360;
        }
        if (n1.h("CameraOrientationUtil")) {
            n1.a("CameraOrientationUtil", String.format("getRelativeImageRotation: destRotationDegrees=%s, sourceRotationDegrees=%s, isOppositeFacing=%s, result=%s", Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), Integer.valueOf(i12)));
        }
        return i12;
    }

    public static int b(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return SubsamplingScaleImageView.ORIENTATION_270;
                    }
                    throw new IllegalArgumentException("Unsupported surface rotation: " + i10);
                }
                return SubsamplingScaleImageView.ORIENTATION_180;
            }
            return 90;
        }
        return 0;
    }
}
