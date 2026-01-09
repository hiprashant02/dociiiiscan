package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public class f extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    Handler f1878a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    w f1879b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f1880a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CharSequence f1881b;

        a(int i10, CharSequence charSequence) {
            this.f1880a = i10;
            this.f1881b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f1879b.n().a(this.f1880a, this.f1881b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f1879b.n().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class c implements androidx.lifecycle.u<BiometricPrompt.b> {
        c() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(BiometricPrompt.b bVar) {
            if (bVar != null) {
                f.this.K(bVar);
                f.this.f1879b.N(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class d implements androidx.lifecycle.u<androidx.biometric.e> {
        d() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(androidx.biometric.e eVar) {
            if (eVar != null) {
                f.this.H(eVar.b(), eVar.c());
                f.this.f1879b.K(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class e implements androidx.lifecycle.u<CharSequence> {
        e() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(CharSequence charSequence) {
            if (charSequence != null) {
                f.this.J(charSequence);
                f.this.f1879b.K(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* renamed from: androidx.biometric.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0024f implements androidx.lifecycle.u<Boolean> {
        C0024f() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                f.this.I();
                f.this.f1879b.L(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class g implements androidx.lifecycle.u<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                if (f.this.D()) {
                    f.this.M();
                } else {
                    f.this.L();
                }
                f.this.f1879b.b0(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class h implements androidx.lifecycle.u<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                f.this.t(1);
                f.this.dismiss();
                f.this.f1879b.V(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f1879b.W(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f1891a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CharSequence f1892b;

        j(int i10, CharSequence charSequence) {
            this.f1891a = i10;
            this.f1892b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.N(this.f1891a, this.f1892b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiometricPrompt.b f1894a;

        k(BiometricPrompt.b bVar) {
            this.f1894a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f1879b.n().c(this.f1894a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class l {
        static Intent a(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class m {
        static void a(android.hardware.biometrics.BiometricPrompt biometricPrompt, BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        static void b(android.hardware.biometrics.BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        static android.hardware.biometrics.BiometricPrompt c(BiometricPrompt.Builder builder) {
            android.hardware.biometrics.BiometricPrompt build;
            build = builder.build();
            return build;
        }

        static BiometricPrompt.Builder d(Context context) {
            androidx.biometric.h.a();
            return androidx.biometric.g.a(context);
        }

        static void e(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void f(BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void h(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class n {
        static void a(BiometricPrompt.Builder builder, boolean z10) {
            builder.setConfirmationRequired(z10);
        }

        static void b(BiometricPrompt.Builder builder, boolean z10) {
            builder.setDeviceCredentialAllowed(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class o {
        static void a(BiometricPrompt.Builder builder, int i10) {
            builder.setAllowedAuthenticators(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class p implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f1896a = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1896a.post(runnable);
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    private static class q implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<f> f1897a;

        q(f fVar) {
            this.f1897a = new WeakReference<>(fVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1897a.get() != null) {
                this.f1897a.get().V();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    public static class r implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<w> f1898a;

        r(w wVar) {
            this.f1898a = new WeakReference<>(wVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1898a.get() != null) {
                this.f1898a.get().U(false);
            }
        }
    }

    /* compiled from: BiometricFragment.java */
    /* loaded from: classes.dex */
    private static class s implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<w> f1899a;

        s(w wVar) {
            this.f1899a = new WeakReference<>(wVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1899a.get() != null) {
                this.f1899a.get().a0(false);
            }
        }
    }

    private boolean B() {
        androidx.fragment.app.j activity = getActivity();
        if (activity != null && this.f1879b.p() != null && i0.g(activity, Build.MANUFACTURER, Build.MODEL)) {
            return true;
        }
        return false;
    }

    private boolean C() {
        if (Build.VERSION.SDK_INT == 28 && !m0.a(getContext())) {
            return true;
        }
        return false;
    }

    private boolean E() {
        if (Build.VERSION.SDK_INT >= 28 && !B() && !C()) {
            return false;
        }
        return true;
    }

    private void F() {
        androidx.fragment.app.j activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a10 = l0.a(activity);
        if (a10 == null) {
            N(12, getString(R$string.generic_error_no_keyguard));
            return;
        }
        CharSequence y10 = this.f1879b.y();
        CharSequence x10 = this.f1879b.x();
        CharSequence q10 = this.f1879b.q();
        if (x10 == null) {
            x10 = q10;
        }
        Intent a11 = l.a(a10, y10, x10);
        if (a11 == null) {
            N(14, getString(R$string.generic_error_no_device_credential));
            return;
        }
        this.f1879b.S(true);
        if (E()) {
            w();
        }
        a11.setFlags(134742016);
        startActivityForResult(a11, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f G() {
        return new f();
    }

    private void O(int i10, CharSequence charSequence) {
        if (this.f1879b.C()) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!this.f1879b.A()) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.f1879b.O(false);
            this.f1879b.o().execute(new a(i10, charSequence));
        }
    }

    private void P() {
        if (!this.f1879b.A()) {
            Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
        } else {
            this.f1879b.o().execute(new b());
        }
    }

    private void Q(BiometricPrompt.b bVar) {
        R(bVar);
        dismiss();
    }

    private void R(BiometricPrompt.b bVar) {
        if (!this.f1879b.A()) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
            return;
        }
        this.f1879b.O(false);
        this.f1879b.o().execute(new k(bVar));
    }

    private void S() {
        BiometricPrompt.Builder d10 = m.d(requireContext().getApplicationContext());
        CharSequence y10 = this.f1879b.y();
        CharSequence x10 = this.f1879b.x();
        CharSequence q10 = this.f1879b.q();
        if (y10 != null) {
            m.h(d10, y10);
        }
        if (x10 != null) {
            m.g(d10, x10);
        }
        if (q10 != null) {
            m.e(d10, q10);
        }
        CharSequence w10 = this.f1879b.w();
        if (!TextUtils.isEmpty(w10)) {
            m.f(d10, w10, this.f1879b.o(), this.f1879b.v());
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            n.a(d10, this.f1879b.B());
        }
        int g10 = this.f1879b.g();
        if (i10 >= 30) {
            o.a(d10, g10);
        } else if (i10 >= 29) {
            n.b(d10, androidx.biometric.d.c(g10));
        }
        r(m.c(d10), getContext());
    }

    private void T() {
        Context applicationContext = requireContext().getApplicationContext();
        androidx.core.hardware.fingerprint.a b10 = androidx.core.hardware.fingerprint.a.b(applicationContext);
        int u10 = u(b10);
        if (u10 != 0) {
            N(u10, j0.a(applicationContext, u10));
        } else if (isAdded()) {
            this.f1879b.W(true);
            if (!i0.f(applicationContext, Build.MODEL)) {
                this.f1878a.postDelayed(new i(), 500L);
                k0.t().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f1879b.P(0);
            s(b10, applicationContext);
        }
    }

    private void U(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(R$string.default_error_msg);
        }
        this.f1879b.Z(2);
        this.f1879b.X(charSequence);
    }

    private static int u(androidx.core.hardware.fingerprint.a aVar) {
        if (!aVar.e()) {
            return 12;
        }
        if (!aVar.d()) {
            return 11;
        }
        return 0;
    }

    private void v() {
        if (getActivity() == null) {
            return;
        }
        w wVar = (w) new androidx.lifecycle.j0(getActivity()).a(w.class);
        this.f1879b = wVar;
        wVar.k().i(this, new c());
        this.f1879b.i().i(this, new d());
        this.f1879b.j().i(this, new e());
        this.f1879b.z().i(this, new C0024f());
        this.f1879b.H().i(this, new g());
        this.f1879b.E().i(this, new h());
    }

    private void w() {
        this.f1879b.e0(false);
        if (isAdded()) {
            androidx.fragment.app.w parentFragmentManager = getParentFragmentManager();
            k0 k0Var = (k0) parentFragmentManager.k0("androidx.biometric.FingerprintDialogFragment");
            if (k0Var != null) {
                if (k0Var.isAdded()) {
                    k0Var.dismissAllowingStateLoss();
                } else {
                    parentFragmentManager.q().r(k0Var).j();
                }
            }
        }
    }

    private int x() {
        Context context = getContext();
        if (context != null && i0.f(context, Build.MODEL)) {
            return 0;
        }
        return 2000;
    }

    private void y(int i10) {
        if (i10 == -1) {
            Q(new BiometricPrompt.b(null, 1));
        } else {
            N(10, getString(R$string.generic_error_user_canceled));
        }
    }

    private boolean z() {
        androidx.fragment.app.j activity = getActivity();
        if (activity != null && activity.isChangingConfigurations()) {
            return true;
        }
        return false;
    }

    boolean D() {
        if (Build.VERSION.SDK_INT <= 28 && androidx.biometric.d.c(this.f1879b.g())) {
            return true;
        }
        return false;
    }

    void H(int i10, CharSequence charSequence) {
        if (!j0.b(i10)) {
            i10 = 8;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && j0.c(i10) && context != null && l0.b(context) && androidx.biometric.d.c(this.f1879b.g())) {
            F();
        } else if (E()) {
            if (charSequence == null) {
                charSequence = j0.a(getContext(), i10);
            }
            if (i10 == 5) {
                int l10 = this.f1879b.l();
                if (l10 == 0 || l10 == 3) {
                    O(i10, charSequence);
                }
                dismiss();
                return;
            }
            if (this.f1879b.F()) {
                N(i10, charSequence);
            } else {
                U(charSequence);
                this.f1878a.postDelayed(new j(i10, charSequence), x());
            }
            this.f1879b.W(true);
        } else {
            if (charSequence == null) {
                charSequence = getString(R$string.default_error_msg) + TokenAuthenticationScheme.SCHEME_DELIMITER + i10;
            }
            N(i10, charSequence);
        }
    }

    void I() {
        if (E()) {
            U(getString(R$string.fingerprint_not_recognized));
        }
        P();
    }

    void J(CharSequence charSequence) {
        if (E()) {
            U(charSequence);
        }
    }

    void K(BiometricPrompt.b bVar) {
        Q(bVar);
    }

    void L() {
        CharSequence w10 = this.f1879b.w();
        if (w10 == null) {
            w10 = getString(R$string.default_error_msg);
        }
        N(13, w10);
        t(2);
    }

    void M() {
        F();
    }

    void N(int i10, CharSequence charSequence) {
        O(i10, charSequence);
        dismiss();
    }

    void V() {
        if (!this.f1879b.I()) {
            if (getContext() == null) {
                Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
                return;
            }
            this.f1879b.e0(true);
            this.f1879b.O(true);
            if (E()) {
                T();
            } else {
                S();
            }
        }
    }

    void dismiss() {
        this.f1879b.e0(false);
        w();
        if (!this.f1879b.C() && isAdded()) {
            getParentFragmentManager().q().r(this).j();
        }
        Context context = getContext();
        if (context != null && i0.e(context, Build.MODEL)) {
            this.f1879b.U(true);
            this.f1878a.postDelayed(new r(this.f1879b), 600L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.f1879b.S(false);
            y(i11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && androidx.biometric.d.c(this.f1879b.g())) {
            this.f1879b.a0(true);
            this.f1878a.postDelayed(new s(this.f1879b), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT < 29 && !this.f1879b.C() && !z()) {
            t(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        androidx.fragment.app.j activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        this.f1879b.d0(dVar);
        int b10 = androidx.biometric.d.b(dVar, cVar);
        if (Build.VERSION.SDK_INT < 30 && b10 == 15 && cVar == null) {
            this.f1879b.T(y.a());
        } else {
            this.f1879b.T(cVar);
        }
        if (D()) {
            this.f1879b.c0(getString(R$string.confirm_device_credential_password));
        } else {
            this.f1879b.c0(null);
        }
        if (D() && u.g(activity).a(LoaderCallbackInterface.INIT_FAILED) != 0) {
            this.f1879b.O(true);
            F();
        } else if (this.f1879b.D()) {
            this.f1878a.postDelayed(new q(this), 600L);
        } else {
            V();
        }
    }

    void r(android.hardware.biometrics.BiometricPrompt biometricPrompt, Context context) {
        String str;
        BiometricPrompt.CryptoObject d10 = y.d(this.f1879b.p());
        CancellationSignal b10 = this.f1879b.m().b();
        p pVar = new p();
        BiometricPrompt.AuthenticationCallback a10 = this.f1879b.h().a();
        try {
            if (d10 == null) {
                m.b(biometricPrompt, b10, pVar, a10);
            } else {
                m.a(biometricPrompt, d10, b10, pVar, a10);
            }
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e10);
            if (context != null) {
                str = context.getString(R$string.default_error_msg);
            } else {
                str = "";
            }
            N(1, str);
        }
    }

    void s(androidx.core.hardware.fingerprint.a aVar, Context context) {
        try {
            aVar.a(y.e(this.f1879b.p()), 0, this.f1879b.m().c(), this.f1879b.h().b(), null);
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e10);
            N(1, j0.a(context, 1));
        }
    }

    void t(int i10) {
        if (i10 != 3 && this.f1879b.G()) {
            return;
        }
        if (E()) {
            this.f1879b.P(i10);
            if (i10 == 1) {
                O(10, j0.a(getContext(), 10));
            }
        }
        this.f1879b.m().a();
    }
}
