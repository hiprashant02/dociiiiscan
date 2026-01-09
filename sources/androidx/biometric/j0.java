package androidx.biometric;

import android.content.Context;
import android.util.Log;
/* compiled from: ErrorUtils.java */
/* loaded from: classes.dex */
class j0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, int i10) {
        if (context == null) {
            return "";
        }
        if (i10 != 1) {
            if (i10 != 7) {
                switch (i10) {
                    case 9:
                        break;
                    case 10:
                        return context.getString(R$string.fingerprint_error_user_canceled);
                    case 11:
                        return context.getString(R$string.fingerprint_error_no_fingerprints);
                    case 12:
                        return context.getString(R$string.fingerprint_error_hw_not_present);
                    default:
                        Log.e("BiometricUtils", "Unknown error code: " + i10);
                        return context.getString(R$string.default_error_msg);
                }
            }
            return context.getString(R$string.fingerprint_error_lockout);
        }
        return context.getString(R$string.fingerprint_error_hw_not_available);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 6:
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(int i10) {
        if (i10 != 7 && i10 != 9) {
            return false;
        }
        return true;
    }
}
