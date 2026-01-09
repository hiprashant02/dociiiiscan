package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.impl.q1;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
/* loaded from: classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<Pair<String, String>> f2197a = new HashSet();

    static {
        c("sprd", "lemp");
        c("sprd", "DM20C");
    }

    private static void c(String str, String str2) {
        Set<Pair<String, String>> set = f2197a;
        Locale locale = Locale.US;
        set.add(new Pair<>(str.toLowerCase(locale), str2.toLowerCase(locale)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d() {
        Set<Pair<String, String>> set = f2197a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
