package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import q.c0;
/* loaded from: classes.dex */
public class ImageCaptureFlashNotFireQuirk implements UseTorchAsFlashQuirk {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f2201a = Arrays.asList("itel w6004");

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f2202b = Arrays.asList("sm-j700f", "sm-j710f");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(c0 c0Var) {
        boolean z10;
        List<String> list = f2202b;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        if (list.contains(str.toLowerCase(locale)) && ((Integer) c0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean contains = f2201a.contains(str.toLowerCase(locale));
        if (z10 || contains) {
            return true;
        }
        return false;
    }
}
