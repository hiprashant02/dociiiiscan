package t;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import p.a;
/* compiled from: ImageCapturePixelHDRPlus.java */
/* loaded from: classes.dex */
public class k {
    public void a(int i10, a.C0657a c0657a) {
        CaptureRequest.Key key;
        CaptureRequest.Key key2;
        if (((ImageCapturePixelHDRPlusQuirk) androidx.camera.camera2.internal.compat.quirk.b.b(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i10 == 0) {
            key = CaptureRequest.CONTROL_ENABLE_ZSL;
            c0657a.f(key, Boolean.TRUE);
        } else if (i10 == 1) {
            key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
            c0657a.f(key2, Boolean.FALSE);
        }
    }
}
