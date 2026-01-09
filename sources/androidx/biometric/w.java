package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.a;
import androidx.lifecycle.LiveData;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
/* compiled from: BiometricViewModel.java */
/* loaded from: classes.dex */
public class w extends androidx.lifecycle.i0 {
    private androidx.lifecycle.t<CharSequence> A;

    /* renamed from: d  reason: collision with root package name */
    private Executor f1915d;

    /* renamed from: e  reason: collision with root package name */
    private BiometricPrompt.a f1916e;

    /* renamed from: f  reason: collision with root package name */
    private BiometricPrompt.d f1917f;

    /* renamed from: g  reason: collision with root package name */
    private BiometricPrompt.c f1918g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.biometric.a f1919h;

    /* renamed from: i  reason: collision with root package name */
    private x f1920i;

    /* renamed from: j  reason: collision with root package name */
    private DialogInterface.OnClickListener f1921j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f1922k;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1924m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1925n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f1926o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f1927p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1928q;

    /* renamed from: r  reason: collision with root package name */
    private androidx.lifecycle.t<BiometricPrompt.b> f1929r;

    /* renamed from: s  reason: collision with root package name */
    private androidx.lifecycle.t<e> f1930s;

    /* renamed from: t  reason: collision with root package name */
    private androidx.lifecycle.t<CharSequence> f1931t;

    /* renamed from: u  reason: collision with root package name */
    private androidx.lifecycle.t<Boolean> f1932u;

    /* renamed from: v  reason: collision with root package name */
    private androidx.lifecycle.t<Boolean> f1933v;

    /* renamed from: x  reason: collision with root package name */
    private androidx.lifecycle.t<Boolean> f1935x;

    /* renamed from: z  reason: collision with root package name */
    private androidx.lifecycle.t<Integer> f1937z;

    /* renamed from: l  reason: collision with root package name */
    private int f1923l = 0;

    /* renamed from: w  reason: collision with root package name */
    private boolean f1934w = true;

    /* renamed from: y  reason: collision with root package name */
    private int f1936y = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BiometricViewModel.java */
    /* loaded from: classes.dex */
    public class a extends BiometricPrompt.a {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricViewModel.java */
    /* loaded from: classes.dex */
    public static final class b extends a.d {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<w> f1939a;

        b(w wVar) {
            this.f1939a = new WeakReference<>(wVar);
        }

        @Override // androidx.biometric.a.d
        void a(int i10, CharSequence charSequence) {
            if (this.f1939a.get() != null && !this.f1939a.get().C() && this.f1939a.get().A()) {
                this.f1939a.get().K(new e(i10, charSequence));
            }
        }

        @Override // androidx.biometric.a.d
        void b() {
            if (this.f1939a.get() != null && this.f1939a.get().A()) {
                this.f1939a.get().L(true);
            }
        }

        @Override // androidx.biometric.a.d
        void c(CharSequence charSequence) {
            if (this.f1939a.get() != null) {
                this.f1939a.get().M(charSequence);
            }
        }

        @Override // androidx.biometric.a.d
        void d(BiometricPrompt.b bVar) {
            if (this.f1939a.get() != null && this.f1939a.get().A()) {
                if (bVar.a() == -1) {
                    bVar = new BiometricPrompt.b(bVar.b(), this.f1939a.get().u());
                }
                this.f1939a.get().N(bVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricViewModel.java */
    /* loaded from: classes.dex */
    public static class c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f1940a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1940a.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BiometricViewModel.java */
    /* loaded from: classes.dex */
    public static class d implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<w> f1941a;

        d(w wVar) {
            this.f1941a = new WeakReference<>(wVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f1941a.get() != null) {
                this.f1941a.get().b0(true);
            }
        }
    }

    private static <T> void f0(androidx.lifecycle.t<T> tVar, T t10) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            tVar.o(t10);
        } else {
            tVar.m(t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f1925n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B() {
        BiometricPrompt.d dVar = this.f1917f;
        if (dVar != null && !dVar.f()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C() {
        return this.f1926o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D() {
        return this.f1927p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Boolean> E() {
        if (this.f1935x == null) {
            this.f1935x = new androidx.lifecycle.t<>();
        }
        return this.f1935x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean F() {
        return this.f1934w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean G() {
        return this.f1928q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Boolean> H() {
        if (this.f1933v == null) {
            this.f1933v = new androidx.lifecycle.t<>();
        }
        return this.f1933v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean I() {
        return this.f1924m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J() {
        this.f1916e = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(e eVar) {
        if (this.f1930s == null) {
            this.f1930s = new androidx.lifecycle.t<>();
        }
        f0(this.f1930s, eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(boolean z10) {
        if (this.f1932u == null) {
            this.f1932u = new androidx.lifecycle.t<>();
        }
        f0(this.f1932u, Boolean.valueOf(z10));
    }

    void M(CharSequence charSequence) {
        if (this.f1931t == null) {
            this.f1931t = new androidx.lifecycle.t<>();
        }
        f0(this.f1931t, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(BiometricPrompt.b bVar) {
        if (this.f1929r == null) {
            this.f1929r = new androidx.lifecycle.t<>();
        }
        f0(this.f1929r, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O(boolean z10) {
        this.f1925n = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(int i10) {
        this.f1923l = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(BiometricPrompt.a aVar) {
        this.f1916e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(Executor executor) {
        this.f1915d = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S(boolean z10) {
        this.f1926o = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(BiometricPrompt.c cVar) {
        this.f1918g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(boolean z10) {
        this.f1927p = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(boolean z10) {
        if (this.f1935x == null) {
            this.f1935x = new androidx.lifecycle.t<>();
        }
        f0(this.f1935x, Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(boolean z10) {
        this.f1934w = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(CharSequence charSequence) {
        if (this.A == null) {
            this.A = new androidx.lifecycle.t<>();
        }
        f0(this.A, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(int i10) {
        this.f1936y = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(int i10) {
        if (this.f1937z == null) {
            this.f1937z = new androidx.lifecycle.t<>();
        }
        f0(this.f1937z, Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(boolean z10) {
        this.f1928q = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b0(boolean z10) {
        if (this.f1933v == null) {
            this.f1933v = new androidx.lifecycle.t<>();
        }
        f0(this.f1933v, Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(CharSequence charSequence) {
        this.f1922k = charSequence;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(BiometricPrompt.d dVar) {
        this.f1917f = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e0(boolean z10) {
        this.f1924m = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        BiometricPrompt.d dVar = this.f1917f;
        if (dVar != null) {
            return androidx.biometric.d.b(dVar, this.f1918g);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.biometric.a h() {
        if (this.f1919h == null) {
            this.f1919h = new androidx.biometric.a(new b(this));
        }
        return this.f1919h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.t<e> i() {
        if (this.f1930s == null) {
            this.f1930s = new androidx.lifecycle.t<>();
        }
        return this.f1930s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<CharSequence> j() {
        if (this.f1931t == null) {
            this.f1931t = new androidx.lifecycle.t<>();
        }
        return this.f1931t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<BiometricPrompt.b> k() {
        if (this.f1929r == null) {
            this.f1929r = new androidx.lifecycle.t<>();
        }
        return this.f1929r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l() {
        return this.f1923l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x m() {
        if (this.f1920i == null) {
            this.f1920i = new x();
        }
        return this.f1920i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BiometricPrompt.a n() {
        if (this.f1916e == null) {
            this.f1916e = new a();
        }
        return this.f1916e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Executor o() {
        Executor executor = this.f1915d;
        if (executor == null) {
            return new c();
        }
        return executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BiometricPrompt.c p() {
        return this.f1918g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence q() {
        BiometricPrompt.d dVar = this.f1917f;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<CharSequence> r() {
        if (this.A == null) {
            this.A = new androidx.lifecycle.t<>();
        }
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int s() {
        return this.f1936y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Integer> t() {
        if (this.f1937z == null) {
            this.f1937z = new androidx.lifecycle.t<>();
        }
        return this.f1937z;
    }

    int u() {
        int g10 = g();
        if (androidx.biometric.d.d(g10) && !androidx.biometric.d.c(g10)) {
            return 2;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface.OnClickListener v() {
        if (this.f1921j == null) {
            this.f1921j = new d(this);
        }
        return this.f1921j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence w() {
        CharSequence charSequence = this.f1922k;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f1917f;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence x() {
        BiometricPrompt.d dVar = this.f1917f;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence y() {
        BiometricPrompt.d dVar = this.f1917f;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Boolean> z() {
        if (this.f1932u == null) {
            this.f1932u = new androidx.lifecycle.t<>();
        }
        return this.f1932u;
    }
}
