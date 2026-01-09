package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class ImageCapturePixelHDRPlusQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f2203a = Arrays.asList("Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        if (f2203a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }
}
