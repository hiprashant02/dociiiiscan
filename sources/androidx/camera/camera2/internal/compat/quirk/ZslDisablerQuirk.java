package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
/* loaded from: classes.dex */
public class ZslDisablerQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f2217a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1");

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f2218b = Arrays.asList("MI 8");

    private static boolean c(List<String> list) {
        for (String str : list) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean d() {
        if ("samsung".equalsIgnoreCase(Build.BRAND) && c(f2217a)) {
            return true;
        }
        return false;
    }

    private static boolean e() {
        if ("xiaomi".equalsIgnoreCase(Build.BRAND) && c(f2218b)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f() {
        if (!d() && !e()) {
            return false;
        }
        return true;
    }
}
