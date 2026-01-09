package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
/* compiled from: FingerprintManagerCompat.java */
@Deprecated
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4672a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: androidx.core.hardware.fingerprint.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0052a extends FingerprintManager.AuthenticationCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f4673a;

        C0052a(c cVar) {
            this.f4673a = cVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i10, CharSequence charSequence) {
            this.f4673a.a(i10, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f4673a.b();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            this.f4673a.c(i10, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f4673a.d(new d(a.f(b.b(authenticationResult))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static class b {
        static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static FingerprintManager c(Context context) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        static boolean d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        static boolean e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        public static e f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() == null) {
                return null;
            }
            return new e(cryptoObject.getMac());
        }

        public static FingerprintManager.CryptoObject g(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.a() != null) {
                return new FingerprintManager.CryptoObject(eVar.a());
            }
            if (eVar.c() != null) {
                return new FingerprintManager.CryptoObject(eVar.c());
            }
            if (eVar.b() == null) {
                return null;
            }
            return new FingerprintManager.CryptoObject(eVar.b());
        }
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract void a(int i10, CharSequence charSequence);

        public abstract void b();

        public abstract void c(int i10, CharSequence charSequence);

        public abstract void d(d dVar);
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final e f4674a;

        public d(e eVar) {
            this.f4674a = eVar;
        }

        public e a() {
            return this.f4674a;
        }
    }

    private a(Context context) {
        this.f4672a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    private static FingerprintManager c(Context context) {
        return b.c(context);
    }

    static e f(FingerprintManager.CryptoObject cryptoObject) {
        return b.f(cryptoObject);
    }

    private static FingerprintManager.AuthenticationCallback g(c cVar) {
        return new C0052a(cVar);
    }

    private static FingerprintManager.CryptoObject h(e eVar) {
        return b.g(eVar);
    }

    public void a(e eVar, int i10, androidx.core.os.e eVar2, c cVar, Handler handler) {
        CancellationSignal cancellationSignal;
        FingerprintManager c10 = c(this.f4672a);
        if (c10 != null) {
            if (eVar2 != null) {
                cancellationSignal = (CancellationSignal) eVar2.b();
            } else {
                cancellationSignal = null;
            }
            b.a(c10, h(eVar), cancellationSignal, i10, g(cVar), handler);
        }
    }

    public boolean d() {
        FingerprintManager c10 = c(this.f4672a);
        if (c10 != null && b.d(c10)) {
            return true;
        }
        return false;
    }

    public boolean e() {
        FingerprintManager c10 = c(this.f4672a);
        if (c10 != null && b.e(c10)) {
            return true;
        }
        return false;
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final Signature f4675a;

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f4676b;

        /* renamed from: c  reason: collision with root package name */
        private final Mac f4677c;

        public e(Signature signature) {
            this.f4675a = signature;
            this.f4676b = null;
            this.f4677c = null;
        }

        public Cipher a() {
            return this.f4676b;
        }

        public Mac b() {
            return this.f4677c;
        }

        public Signature c() {
            return this.f4675a;
        }

        public e(Cipher cipher) {
            this.f4676b = cipher;
            this.f4675a = null;
            this.f4677c = null;
        }

        public e(Mac mac) {
            this.f4677c = mac;
            this.f4676b = null;
            this.f4675a = null;
        }
    }
}
