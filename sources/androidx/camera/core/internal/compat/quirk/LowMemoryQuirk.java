package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
/* loaded from: classes.dex */
public class LowMemoryQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f3179a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        return f3179a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
