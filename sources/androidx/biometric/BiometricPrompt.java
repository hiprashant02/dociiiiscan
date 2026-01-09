package androidx.biometric;

import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
/* loaded from: classes.dex */
public class BiometricPrompt {

    /* renamed from: a  reason: collision with root package name */
    private androidx.fragment.app.w f1848a;

    /* loaded from: classes.dex */
    private static class ResetCallbackObserver implements androidx.lifecycle.k {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<w> f1849a;

        @androidx.lifecycle.v(Lifecycle.Event.ON_DESTROY)
        public void resetCallback() {
            if (this.f1849a.get() != null) {
                this.f1849a.get().J();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final c f1850a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1851b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(c cVar, int i10) {
            this.f1850a = cVar;
            this.f1851b = i10;
        }

        public int a() {
            return this.f1851b;
        }

        public c b() {
            return this.f1850a;
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f1856a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f1857b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f1858c;

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f1859d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f1860e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f1861f;

        /* renamed from: g  reason: collision with root package name */
        private final int f1862g;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private CharSequence f1863a = null;

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f1864b = null;

            /* renamed from: c  reason: collision with root package name */
            private CharSequence f1865c = null;

            /* renamed from: d  reason: collision with root package name */
            private CharSequence f1866d = null;

            /* renamed from: e  reason: collision with root package name */
            private boolean f1867e = true;

            /* renamed from: f  reason: collision with root package name */
            private boolean f1868f = false;

            /* renamed from: g  reason: collision with root package name */
            private int f1869g = 0;

            public d a() {
                boolean z10;
                if (!TextUtils.isEmpty(this.f1863a)) {
                    if (androidx.biometric.d.e(this.f1869g)) {
                        int i10 = this.f1869g;
                        if (i10 != 0) {
                            z10 = androidx.biometric.d.c(i10);
                        } else {
                            z10 = this.f1868f;
                        }
                        if (TextUtils.isEmpty(this.f1866d) && !z10) {
                            throw new IllegalArgumentException("Negative text must be set and non-empty.");
                        }
                        if (!TextUtils.isEmpty(this.f1866d) && z10) {
                            throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
                        }
                        return new d(this.f1863a, this.f1864b, this.f1865c, this.f1866d, this.f1867e, this.f1868f, this.f1869g);
                    }
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.d.a(this.f1869g));
                }
                throw new IllegalArgumentException("Title must be set and non-empty.");
            }

            public a b(CharSequence charSequence) {
                this.f1866d = charSequence;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f1864b = charSequence;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f1863a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.f1856a = charSequence;
            this.f1857b = charSequence2;
            this.f1858c = charSequence3;
            this.f1859d = charSequence4;
            this.f1860e = z10;
            this.f1861f = z11;
            this.f1862g = i10;
        }

        public int a() {
            return this.f1862g;
        }

        public CharSequence b() {
            return this.f1858c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f1859d;
            if (charSequence == null) {
                return "";
            }
            return charSequence;
        }

        public CharSequence d() {
            return this.f1857b;
        }

        public CharSequence e() {
            return this.f1856a;
        }

        public boolean f() {
            return this.f1860e;
        }

        @Deprecated
        public boolean g() {
            return this.f1861f;
        }
    }

    public BiometricPrompt(androidx.fragment.app.j jVar, Executor executor, a aVar) {
        if (jVar != null) {
            if (executor != null) {
                if (aVar != null) {
                    f(jVar.getSupportFragmentManager(), e(jVar), executor, aVar);
                    return;
                }
                throw new IllegalArgumentException("AuthenticationCallback must not be null.");
            }
            throw new IllegalArgumentException("Executor must not be null.");
        }
        throw new IllegalArgumentException("FragmentActivity must not be null.");
    }

    private void b(d dVar, c cVar) {
        androidx.fragment.app.w wVar = this.f1848a;
        if (wVar == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (wVar.R0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            d(this.f1848a).q(dVar, cVar);
        }
    }

    private static f c(androidx.fragment.app.w wVar) {
        return (f) wVar.k0("androidx.biometric.BiometricFragment");
    }

    private static f d(androidx.fragment.app.w wVar) {
        f c10 = c(wVar);
        if (c10 == null) {
            f G = f.G();
            wVar.q().e(G, "androidx.biometric.BiometricFragment").j();
            wVar.g0();
            return G;
        }
        return c10;
    }

    private static w e(androidx.fragment.app.j jVar) {
        if (jVar != null) {
            return (w) new androidx.lifecycle.j0(jVar).a(w.class);
        }
        return null;
    }

    private void f(androidx.fragment.app.w wVar, w wVar2, Executor executor, a aVar) {
        this.f1848a = wVar;
        if (wVar2 != null) {
            if (executor != null) {
                wVar2.R(executor);
            }
            wVar2.Q(aVar);
        }
    }

    public void a(d dVar) {
        if (dVar != null) {
            b(dVar, null);
            return;
        }
        throw new IllegalArgumentException("PromptInfo cannot be null.");
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final Signature f1852a;

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f1853b;

        /* renamed from: c  reason: collision with root package name */
        private final Mac f1854c;

        /* renamed from: d  reason: collision with root package name */
        private final IdentityCredential f1855d;

        public c(Signature signature) {
            this.f1852a = signature;
            this.f1853b = null;
            this.f1854c = null;
            this.f1855d = null;
        }

        public Cipher a() {
            return this.f1853b;
        }

        public IdentityCredential b() {
            return this.f1855d;
        }

        public Mac c() {
            return this.f1854c;
        }

        public Signature d() {
            return this.f1852a;
        }

        public c(Cipher cipher) {
            this.f1852a = null;
            this.f1853b = cipher;
            this.f1854c = null;
            this.f1855d = null;
        }

        public c(Mac mac) {
            this.f1852a = null;
            this.f1853b = null;
            this.f1854c = mac;
            this.f1855d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f1852a = null;
            this.f1853b = null;
            this.f1854c = null;
            this.f1855d = identityCredential;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class a {
        public void b() {
        }

        public void c(b bVar) {
        }

        public void a(int i10, CharSequence charSequence) {
        }
    }
}
