package androidx.biometric;

import android.content.Context;
import android.content.pm.PackageManager;
/* compiled from: PackageUtils.java */
/* loaded from: classes.dex */
class m0 {

    /* compiled from: PackageUtils.java */
    /* loaded from: classes.dex */
    private static class a {
        static boolean a(PackageManager packageManager) {
            return packageManager.hasSystemFeature("android.hardware.fingerprint");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context) {
        if (context != null && context.getPackageManager() != null && a.a(context.getPackageManager())) {
            return true;
        }
        return false;
    }
}
