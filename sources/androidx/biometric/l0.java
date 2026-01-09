package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
/* compiled from: KeyguardUtils.java */
/* loaded from: classes.dex */
class l0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: KeyguardUtils.java */
    /* loaded from: classes.dex */
    public static class a {
        static KeyguardManager a(Context context) {
            return (KeyguardManager) context.getSystemService(KeyguardManager.class);
        }

        static boolean b(KeyguardManager keyguardManager) {
            return keyguardManager.isDeviceSecure();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static KeyguardManager a(Context context) {
        return a.a(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(Context context) {
        KeyguardManager a10 = a(context);
        if (a10 == null) {
            return false;
        }
        return a.b(a10);
    }
}
