package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.w4;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
/* compiled from: WindowInsetsControllerCompat.java */
/* loaded from: classes.dex */
public final class w4 {

    /* renamed from: a  reason: collision with root package name */
    private final e f4983a;

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    private static class a extends e {

        /* renamed from: a  reason: collision with root package name */
        protected final Window f4984a;

        /* renamed from: b  reason: collision with root package name */
        private final View f4985b;

        a(Window window, View view) {
            this.f4984a = window;
            this.f4985b = view;
        }

        private void h(int i10) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 8) {
                        ((InputMethodManager) this.f4984a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f4984a.getDecorView().getWindowToken(), 0);
                        return;
                    }
                    return;
                }
                j(2);
                return;
            }
            j(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void i(View view) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }

        private void l(int i10) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 8) {
                        final View view = this.f4985b;
                        if (!view.isInEditMode() && !view.onCheckIsTextEditor()) {
                            view = this.f4984a.getCurrentFocus();
                        } else {
                            view.requestFocus();
                        }
                        if (view == null) {
                            view = this.f4984a.findViewById(16908290);
                        }
                        if (view != null && view.hasWindowFocus()) {
                            view.post(new Runnable() { // from class: androidx.core.view.v4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    w4.a.i(view);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                m(2);
                return;
            }
            m(4);
            n(1024);
        }

        @Override // androidx.core.view.w4.e
        void a(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    h(i11);
                }
            }
        }

        @Override // androidx.core.view.w4.e
        void e(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        m(2048);
                        j(4096);
                        return;
                    }
                    return;
                }
                m(4096);
                j(2048);
                return;
            }
            m(6144);
        }

        @Override // androidx.core.view.w4.e
        void f(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    l(i11);
                }
            }
        }

        protected void j(int i10) {
            View decorView = this.f4984a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void k(int i10) {
            this.f4984a.addFlags(i10);
        }

        protected void m(int i10) {
            View decorView = this.f4984a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void n(int i10) {
            this.f4984a.clearFlags(i10);
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    private static class b extends a {
        b(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.w4.e
        public boolean b() {
            if ((this.f4984a.getDecorView().getSystemUiVisibility() & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.core.view.w4.e
        public void d(boolean z10) {
            if (z10) {
                n(67108864);
                k(Integer.MIN_VALUE);
                j(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                return;
            }
            m(UserMetadata.MAX_INTERNAL_KEY_SIZE);
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    private static class c extends b {
        c(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.w4.e
        public void c(boolean z10) {
            if (z10) {
                n(134217728);
                k(Integer.MIN_VALUE);
                j(16);
                return;
            }
            m(16);
        }
    }

    public w4(Window window, View view) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f4983a = new d(window, this);
        } else if (i10 >= 26) {
            this.f4983a = new c(window, view);
        } else {
            this.f4983a = new b(window, view);
        }
    }

    public void a(int i10) {
        this.f4983a.a(i10);
    }

    public boolean b() {
        return this.f4983a.b();
    }

    public void c(boolean z10) {
        this.f4983a.c(z10);
    }

    public void d(boolean z10) {
        this.f4983a.d(z10);
    }

    public void e(int i10) {
        this.f4983a.e(i10);
    }

    public void f(int i10) {
        this.f4983a.f(i10);
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    private static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final w4 f4986a;

        /* renamed from: b  reason: collision with root package name */
        final WindowInsetsController f4987b;

        /* renamed from: c  reason: collision with root package name */
        private final androidx.collection.h<Object, WindowInsetsController.OnControllableInsetsChangedListener> f4988c;

        /* renamed from: d  reason: collision with root package name */
        protected Window f4989d;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        d(android.view.Window r2, androidx.core.view.w4 r3) {
            /*
                r1 = this;
                android.view.WindowInsetsController r0 = androidx.core.view.b5.a(r2)
                r1.<init>(r0, r3)
                r1.f4989d = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.w4.d.<init>(android.view.Window, androidx.core.view.w4):void");
        }

        @Override // androidx.core.view.w4.e
        void a(int i10) {
            this.f4987b.hide(i10);
        }

        @Override // androidx.core.view.w4.e
        public boolean b() {
            int systemBarsAppearance;
            systemBarsAppearance = this.f4987b.getSystemBarsAppearance();
            if ((systemBarsAppearance & 8) != 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.core.view.w4.e
        public void c(boolean z10) {
            if (z10) {
                if (this.f4989d != null) {
                    g(16);
                }
                this.f4987b.setSystemBarsAppearance(16, 16);
                return;
            }
            if (this.f4989d != null) {
                h(16);
            }
            this.f4987b.setSystemBarsAppearance(0, 16);
        }

        @Override // androidx.core.view.w4.e
        public void d(boolean z10) {
            if (z10) {
                if (this.f4989d != null) {
                    g(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                }
                this.f4987b.setSystemBarsAppearance(8, 8);
                return;
            }
            if (this.f4989d != null) {
                h(UserMetadata.MAX_INTERNAL_KEY_SIZE);
            }
            this.f4987b.setSystemBarsAppearance(0, 8);
        }

        @Override // androidx.core.view.w4.e
        void e(int i10) {
            this.f4987b.setSystemBarsBehavior(i10);
        }

        @Override // androidx.core.view.w4.e
        void f(int i10) {
            Window window = this.f4989d;
            if (window != null && (i10 & 8) != 0 && Build.VERSION.SDK_INT < 32) {
                ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
            }
            this.f4987b.show(i10);
        }

        protected void g(int i10) {
            View decorView = this.f4989d.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void h(int i10) {
            View decorView = this.f4989d.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, w4 w4Var) {
            this.f4988c = new androidx.collection.h<>();
            this.f4987b = windowInsetsController;
            this.f4986a = w4Var;
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* loaded from: classes.dex */
    private static class e {
        e() {
        }

        void a(int i10) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        public void d(boolean z10) {
            throw null;
        }

        void e(int i10) {
            throw null;
        }

        void f(int i10) {
            throw null;
        }

        public void c(boolean z10) {
        }
    }
}
