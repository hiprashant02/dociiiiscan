package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f2211a = Arrays.asList("NEXUS 4");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d() {
        "GOOGLE".equalsIgnoreCase(Build.BRAND);
        return false;
    }

    public int c() {
        return 2;
    }
}
