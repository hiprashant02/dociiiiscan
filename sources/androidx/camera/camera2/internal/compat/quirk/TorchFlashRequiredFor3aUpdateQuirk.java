package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.v;
import androidx.camera.core.impl.q1;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import q.c0;
/* loaded from: classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements q1 {

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f2214b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* renamed from: a  reason: collision with root package name */
    private final c0 f2215a;

    public TorchFlashRequiredFor3aUpdateQuirk(c0 c0Var) {
        this.f2215a = c0Var;
    }

    private static boolean c(c0 c0Var) {
        if (d() && g(c0Var)) {
            return true;
        }
        return false;
    }

    private static boolean d() {
        for (String str : f2214b) {
            if (Build.MODEL.toUpperCase(Locale.US).equals(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean e(c0 c0Var) {
        if (Build.VERSION.SDK_INT < 28 || v.K(c0Var, 5) != 5) {
            return false;
        }
        return true;
    }

    private static boolean g(c0 c0Var) {
        if (((Integer) c0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean h(c0 c0Var) {
        return c(c0Var);
    }

    public boolean f() {
        return !e(this.f2215a);
    }
}
