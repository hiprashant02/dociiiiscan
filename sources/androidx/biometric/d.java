package androidx.biometric;

import android.os.Build;
import androidx.biometric.BiometricPrompt;
import org.opencv.android.LoaderCallbackInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthenticatorUtils.java */
/* loaded from: classes.dex */
public class d {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(int i10) {
        if (i10 != 15) {
            if (i10 != 255) {
                if (i10 != 32768) {
                    if (i10 != 32783) {
                        if (i10 != 33023) {
                            return String.valueOf(i10);
                        }
                        return "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
                    }
                    return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
                }
                return "DEVICE_CREDENTIAL";
            }
            return "BIOMETRIC_WEAK";
        }
        return "BIOMETRIC_STRONG";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        int i10;
        if (dVar.a() != 0) {
            return dVar.a();
        }
        if (cVar != null) {
            i10 = 15;
        } else {
            i10 = LoaderCallbackInterface.INIT_FAILED;
        }
        if (dVar.g()) {
            return 32768 | i10;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(int i10) {
        if ((i10 & 32768) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(int i10) {
        if ((i10 & 32767) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(int i10) {
        if (i10 == 15 || i10 == 255) {
            return true;
        }
        if (i10 != 32768) {
            if (i10 != 32783) {
                if (i10 == 33023 || i10 == 0) {
                    return true;
                }
                return false;
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 28 || i11 > 29) {
                return true;
            }
            return false;
        } else if (Build.VERSION.SDK_INT >= 30) {
            return true;
        } else {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(int i10) {
        if ((i10 & LoaderCallbackInterface.INIT_FAILED) == 255) {
            return true;
        }
        return false;
    }
}
