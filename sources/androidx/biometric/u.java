package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* compiled from: BiometricManager.java */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private final d f1911a;

    /* renamed from: b  reason: collision with root package name */
    private final BiometricManager f1912b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.core.hardware.fingerprint.a f1913c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricManager.java */
    /* loaded from: classes.dex */
    public static class a {
        static int a(BiometricManager biometricManager) {
            int canAuthenticate;
            canAuthenticate = biometricManager.canAuthenticate();
            return canAuthenticate;
        }

        static BiometricManager b(Context context) {
            return s.a(context.getSystemService(BiometricManager.class));
        }

        static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricManager.java */
    /* loaded from: classes.dex */
    public static class b {
        static int a(BiometricManager biometricManager, int i10) {
            int canAuthenticate;
            canAuthenticate = biometricManager.canAuthenticate(i10);
            return canAuthenticate;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricManager.java */
    /* loaded from: classes.dex */
    public static class c implements d {

        /* renamed from: a  reason: collision with root package name */
        private final Context f1914a;

        c(Context context) {
            this.f1914a = context.getApplicationContext();
        }

        @Override // androidx.biometric.u.d
        public boolean a() {
            if (l0.a(this.f1914a) != null) {
                return true;
            }
            return false;
        }

        @Override // androidx.biometric.u.d
        public boolean b() {
            return l0.b(this.f1914a);
        }

        @Override // androidx.biometric.u.d
        public boolean c() {
            return i0.a(this.f1914a, Build.MODEL);
        }

        @Override // androidx.biometric.u.d
        public androidx.core.hardware.fingerprint.a d() {
            return androidx.core.hardware.fingerprint.a.b(this.f1914a);
        }

        @Override // androidx.biometric.u.d
        public BiometricManager e() {
            return a.b(this.f1914a);
        }

        @Override // androidx.biometric.u.d
        public boolean f() {
            return m0.a(this.f1914a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricManager.java */
    /* loaded from: classes.dex */
    public interface d {
        boolean a();

        boolean b();

        boolean c();

        androidx.core.hardware.fingerprint.a d();

        BiometricManager e();

        boolean f();
    }

    u(d dVar) {
        BiometricManager biometricManager;
        this.f1911a = dVar;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            biometricManager = dVar.e();
        } else {
            biometricManager = null;
        }
        this.f1912b = biometricManager;
        this.f1913c = i10 <= 29 ? dVar.d() : null;
    }

    private int b(int i10) {
        if (!androidx.biometric.d.e(i10)) {
            return -2;
        }
        if (i10 == 0 || !this.f1911a.a()) {
            return 12;
        }
        if (androidx.biometric.d.c(i10)) {
            if (this.f1911a.b()) {
                return 0;
            }
            return 11;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 29) {
            if (androidx.biometric.d.f(i10)) {
                return f();
            }
            return e();
        } else if (i11 == 28) {
            if (!this.f1911a.f()) {
                return 12;
            }
            return d();
        } else {
            return c();
        }
    }

    private int c() {
        androidx.core.hardware.fingerprint.a aVar = this.f1913c;
        if (aVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        } else if (!aVar.e()) {
            return 12;
        } else {
            if (!this.f1913c.d()) {
                return 11;
            }
            return 0;
        }
    }

    private int d() {
        if (!this.f1911a.b()) {
            return c();
        }
        if (c() == 0) {
            return 0;
        }
        return -1;
    }

    private int e() {
        BiometricPrompt.CryptoObject d10;
        Method c10 = a.c();
        if (c10 != null && (d10 = y.d(y.a())) != null) {
            try {
                Object invoke = c10.invoke(this.f1912b, d10);
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e10);
            }
        }
        int f10 = f();
        if (!this.f1911a.c() && f10 == 0) {
            return d();
        }
        return f10;
    }

    private int f() {
        BiometricManager biometricManager = this.f1912b;
        if (biometricManager == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        return a.a(biometricManager);
    }

    public static u g(Context context) {
        return new u(new c(context));
    }

    public int a(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            BiometricManager biometricManager = this.f1912b;
            if (biometricManager == null) {
                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                return 1;
            }
            return b.a(biometricManager, i10);
        }
        return b(i10);
    }
}
