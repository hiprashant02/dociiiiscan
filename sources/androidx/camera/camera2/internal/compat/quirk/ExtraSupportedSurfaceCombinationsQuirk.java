package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.q1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
/* loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private static final g2 f2193a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final g2 f2194b = d();

    /* renamed from: c  reason: collision with root package name */
    private static final Set<String> f2195c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));

    /* renamed from: d  reason: collision with root package name */
    private static final Set<String> f2196d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));

    private static g2 c() {
        g2 g2Var = new g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        g2Var.a(SurfaceConfig.a(configType, SurfaceConfig.ConfigSize.VGA));
        g2Var.a(SurfaceConfig.a(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
        g2Var.a(SurfaceConfig.a(configType, SurfaceConfig.ConfigSize.MAXIMUM));
        return g2Var;
    }

    private static g2 d() {
        g2 g2Var = new g2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        g2Var.a(SurfaceConfig.a(configType, SurfaceConfig.ConfigSize.PREVIEW));
        g2Var.a(SurfaceConfig.a(configType, SurfaceConfig.ConfigSize.VGA));
        g2Var.a(SurfaceConfig.a(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
        return g2Var;
    }

    private List<g2> f(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(f2193a);
        }
        return arrayList;
    }

    private static boolean g() {
        String str = Build.DEVICE;
        if (!"heroqltevzw".equalsIgnoreCase(str) && !"heroqltetmo".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean h() {
        if (!g() && !i() && !j()) {
            return false;
        }
        return true;
    }

    private static boolean i() {
        if (!"google".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return f2195c.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    private static boolean j() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        for (String str : f2196d) {
            if (upperCase.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public List<g2> e(String str) {
        if (g()) {
            return f(str);
        }
        if (!i() && !j()) {
            return Collections.emptyList();
        }
        return Collections.singletonList(f2194b);
    }
}
