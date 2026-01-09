package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.q1;
import com.nimbusds.jose.shaded.json.parser.JSONParser;
/* loaded from: classes.dex */
public class ExtraSupportedOutputSizeQuirk implements q1 {
    private Size[] d() {
        return new Size[]{new Size(1440, 1080), new Size(JSONParser.MODE_JSON_SIMPLE, 720)};
    }

    private static boolean e() {
        if ("motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f() {
        return e();
    }

    public Size[] c(int i10) {
        if (i10 == 34 && e()) {
            return d();
        }
        return new Size[0];
    }
}
