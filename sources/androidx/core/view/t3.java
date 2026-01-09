package androidx.core.view;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
/* compiled from: WindowInsetsCompat.java */
/* loaded from: classes.dex */
public class t3 {

    /* renamed from: b  reason: collision with root package name */
    public static final t3 f4928b;

    /* renamed from: a  reason: collision with root package name */
    private final l f4929a;

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Field f4930a;

        /* renamed from: b  reason: collision with root package name */
        private static Field f4931b;

        /* renamed from: c  reason: collision with root package name */
        private static Field f4932c;

        /* renamed from: d  reason: collision with root package name */
        private static boolean f4933d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f4930a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f4931b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f4932c = declaredField3;
                declaredField3.setAccessible(true);
                f4933d = true;
            } catch (ReflectiveOperationException e10) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }

        public static t3 a(View view) {
            if (f4933d && view.isAttachedToWindow()) {
                try {
                    Object obj = f4930a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f4931b.get(obj);
                        Rect rect2 = (Rect) f4932c.get(obj);
                        if (rect != null && rect2 != null) {
                            t3 a10 = new b().c(androidx.core.graphics.c.c(rect)).d(androidx.core.graphics.c.c(rect2)).a();
                            a10.t(a10);
                            a10.d(view.getRootView());
                            return a10;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                }
            }
            return null;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    private static class e extends d {
        e() {
        }

        @Override // androidx.core.view.t3.f
        void c(int i10, androidx.core.graphics.c cVar) {
            this.f4941c.setInsets(n.a(i10), cVar.e());
        }

        e(t3 t3Var) {
            super(t3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private final t3 f4942a;

        /* renamed from: b  reason: collision with root package name */
        androidx.core.graphics.c[] f4943b;

        f() {
            this(new t3((t3) null));
        }

        protected final void a() {
            androidx.core.graphics.c[] cVarArr = this.f4943b;
            if (cVarArr != null) {
                androidx.core.graphics.c cVar = cVarArr[m.c(1)];
                androidx.core.graphics.c cVar2 = this.f4943b[m.c(2)];
                if (cVar2 == null) {
                    cVar2 = this.f4942a.f(2);
                }
                if (cVar == null) {
                    cVar = this.f4942a.f(1);
                }
                g(androidx.core.graphics.c.a(cVar, cVar2));
                androidx.core.graphics.c cVar3 = this.f4943b[m.c(16)];
                if (cVar3 != null) {
                    f(cVar3);
                }
                androidx.core.graphics.c cVar4 = this.f4943b[m.c(32)];
                if (cVar4 != null) {
                    d(cVar4);
                }
                androidx.core.graphics.c cVar5 = this.f4943b[m.c(64)];
                if (cVar5 != null) {
                    h(cVar5);
                }
            }
        }

        t3 b() {
            throw null;
        }

        void c(int i10, androidx.core.graphics.c cVar) {
            if (this.f4943b == null) {
                this.f4943b = new androidx.core.graphics.c[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f4943b[m.c(i11)] = cVar;
                }
            }
        }

        void e(androidx.core.graphics.c cVar) {
            throw null;
        }

        void g(androidx.core.graphics.c cVar) {
            throw null;
        }

        f(t3 t3Var) {
            this.f4942a = t3Var;
        }

        void d(androidx.core.graphics.c cVar) {
        }

        void f(androidx.core.graphics.c cVar) {
        }

        void h(androidx.core.graphics.c cVar) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    private static class i extends h {
        i(t3 t3Var, WindowInsets windowInsets) {
            super(t3Var, windowInsets);
        }

        @Override // androidx.core.view.t3.l
        t3 a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.f4949c.consumeDisplayCutout();
            return t3.w(consumeDisplayCutout);
        }

        @Override // androidx.core.view.t3.g, androidx.core.view.t3.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Objects.equals(this.f4949c, iVar.f4949c) && Objects.equals(this.f4953g, iVar.f4953g)) {
                return true;
            }
            return false;
        }

        @Override // androidx.core.view.t3.l
        v f() {
            DisplayCutout displayCutout;
            displayCutout = this.f4949c.getDisplayCutout();
            return v.e(displayCutout);
        }

        @Override // androidx.core.view.t3.l
        public int hashCode() {
            return this.f4949c.hashCode();
        }

        i(t3 t3Var, i iVar) {
            super(t3Var, iVar);
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    private static class k extends j {

        /* renamed from: q  reason: collision with root package name */
        static final t3 f4958q;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f4958q = t3.w(windowInsets);
        }

        k(t3 t3Var, WindowInsets windowInsets) {
            super(t3Var, windowInsets);
        }

        @Override // androidx.core.view.t3.g, androidx.core.view.t3.l
        public androidx.core.graphics.c g(int i10) {
            Insets insets;
            insets = this.f4949c.getInsets(n.a(i10));
            return androidx.core.graphics.c.d(insets);
        }

        @Override // androidx.core.view.t3.g, androidx.core.view.t3.l
        public boolean p(int i10) {
            boolean isVisible;
            isVisible = this.f4949c.isVisible(n.a(i10));
            return isVisible;
        }

        k(t3 t3Var, k kVar) {
            super(t3Var, kVar);
        }

        @Override // androidx.core.view.t3.g, androidx.core.view.t3.l
        final void d(View view) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static final class m {
        public static int a() {
            return 128;
        }

        public static int b() {
            return 8;
        }

        static int c(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return 1;
                }
                if (i10 == 4) {
                    return 2;
                }
                if (i10 != 8) {
                    if (i10 == 16) {
                        return 4;
                    }
                    if (i10 != 32) {
                        if (i10 != 64) {
                            if (i10 != 128) {
                                if (i10 == 256) {
                                    return 8;
                                }
                                throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
                            }
                            return 7;
                        }
                        return 6;
                    }
                    return 5;
                }
                return 3;
            }
            return 0;
        }

        public static int d() {
            return 32;
        }

        public static int e() {
            return 2;
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 7;
        }

        public static int h() {
            return 16;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    private static final class n {
        static int a(int i10) {
            int statusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= statusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f4928b = k.f4958q;
        } else {
            f4928b = l.f4959b;
        }
    }

    private t3(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f4929a = new k(this, windowInsets);
        } else if (i10 >= 29) {
            this.f4929a = new j(this, windowInsets);
        } else if (i10 >= 28) {
            this.f4929a = new i(this, windowInsets);
        } else {
            this.f4929a = new h(this, windowInsets);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.graphics.c n(androidx.core.graphics.c cVar, int i10, int i11, int i12, int i13) {
        int max = Math.max(0, cVar.f4631a - i10);
        int max2 = Math.max(0, cVar.f4632b - i11);
        int max3 = Math.max(0, cVar.f4633c - i12);
        int max4 = Math.max(0, cVar.f4634d - i13);
        if (max == i10 && max2 == i11 && max3 == i12 && max4 == i13) {
            return cVar;
        }
        return androidx.core.graphics.c.b(max, max2, max3, max4);
    }

    public static t3 w(WindowInsets windowInsets) {
        return x(windowInsets, null);
    }

    public static t3 x(WindowInsets windowInsets, View view) {
        t3 t3Var = new t3((WindowInsets) androidx.core.util.i.g(windowInsets));
        if (view != null && g1.S(view)) {
            t3Var.t(g1.I(view));
            t3Var.d(view.getRootView());
        }
        return t3Var;
    }

    @Deprecated
    public t3 a() {
        return this.f4929a.a();
    }

    @Deprecated
    public t3 b() {
        return this.f4929a.b();
    }

    @Deprecated
    public t3 c() {
        return this.f4929a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(View view) {
        this.f4929a.d(view);
    }

    public v e() {
        return this.f4929a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3)) {
            return false;
        }
        return androidx.core.util.c.a(this.f4929a, ((t3) obj).f4929a);
    }

    public androidx.core.graphics.c f(int i10) {
        return this.f4929a.g(i10);
    }

    @Deprecated
    public androidx.core.graphics.c g() {
        return this.f4929a.i();
    }

    @Deprecated
    public androidx.core.graphics.c h() {
        return this.f4929a.j();
    }

    public int hashCode() {
        l lVar = this.f4929a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f4929a.k().f4634d;
    }

    @Deprecated
    public int j() {
        return this.f4929a.k().f4631a;
    }

    @Deprecated
    public int k() {
        return this.f4929a.k().f4633c;
    }

    @Deprecated
    public int l() {
        return this.f4929a.k().f4632b;
    }

    public t3 m(int i10, int i11, int i12, int i13) {
        return this.f4929a.m(i10, i11, i12, i13);
    }

    public boolean o() {
        return this.f4929a.n();
    }

    public boolean p(int i10) {
        return this.f4929a.p(i10);
    }

    @Deprecated
    public t3 q(int i10, int i11, int i12, int i13) {
        return new b(this).d(androidx.core.graphics.c.b(i10, i11, i12, i13)).a();
    }

    void r(androidx.core.graphics.c[] cVarArr) {
        this.f4929a.q(cVarArr);
    }

    void s(androidx.core.graphics.c cVar) {
        this.f4929a.r(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(t3 t3Var) {
        this.f4929a.s(t3Var);
    }

    void u(androidx.core.graphics.c cVar) {
        this.f4929a.t(cVar);
    }

    public WindowInsets v() {
        l lVar = this.f4929a;
        if (lVar instanceof g) {
            return ((g) lVar).f4949c;
        }
        return null;
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    private static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private static Field f4935e = null;

        /* renamed from: f  reason: collision with root package name */
        private static boolean f4936f = false;

        /* renamed from: g  reason: collision with root package name */
        private static Constructor<WindowInsets> f4937g = null;

        /* renamed from: h  reason: collision with root package name */
        private static boolean f4938h = false;

        /* renamed from: c  reason: collision with root package name */
        private WindowInsets f4939c;

        /* renamed from: d  reason: collision with root package name */
        private androidx.core.graphics.c f4940d;

        c() {
            this.f4939c = i();
        }

        private static WindowInsets i() {
            if (!f4936f) {
                try {
                    f4935e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f4936f = true;
            }
            Field field = f4935e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f4938h) {
                try {
                    f4937g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f4938h = true;
            }
            Constructor<WindowInsets> constructor = f4937g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // androidx.core.view.t3.f
        t3 b() {
            a();
            t3 w10 = t3.w(this.f4939c);
            w10.r(this.f4943b);
            w10.u(this.f4940d);
            return w10;
        }

        @Override // androidx.core.view.t3.f
        void e(androidx.core.graphics.c cVar) {
            this.f4940d = cVar;
        }

        @Override // androidx.core.view.t3.f
        void g(androidx.core.graphics.c cVar) {
            WindowInsets windowInsets = this.f4939c;
            if (windowInsets != null) {
                this.f4939c = windowInsets.replaceSystemWindowInsets(cVar.f4631a, cVar.f4632b, cVar.f4633c, cVar.f4634d);
            }
        }

        c(t3 t3Var) {
            super(t3Var);
            this.f4939c = t3Var.v();
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    private static class d extends f {

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets.Builder f4941c;

        d() {
            c4.a();
            this.f4941c = a4.a();
        }

        @Override // androidx.core.view.t3.f
        t3 b() {
            WindowInsets build;
            a();
            build = this.f4941c.build();
            t3 w10 = t3.w(build);
            w10.r(this.f4943b);
            return w10;
        }

        @Override // androidx.core.view.t3.f
        void d(androidx.core.graphics.c cVar) {
            this.f4941c.setMandatorySystemGestureInsets(cVar.e());
        }

        @Override // androidx.core.view.t3.f
        void e(androidx.core.graphics.c cVar) {
            this.f4941c.setStableInsets(cVar.e());
        }

        @Override // androidx.core.view.t3.f
        void f(androidx.core.graphics.c cVar) {
            this.f4941c.setSystemGestureInsets(cVar.e());
        }

        @Override // androidx.core.view.t3.f
        void g(androidx.core.graphics.c cVar) {
            this.f4941c.setSystemWindowInsets(cVar.e());
        }

        @Override // androidx.core.view.t3.f
        void h(androidx.core.graphics.c cVar) {
            this.f4941c.setTappableElementInsets(cVar.e());
        }

        d(t3 t3Var) {
            super(t3Var);
            WindowInsets.Builder a10;
            WindowInsets v10 = t3Var.v();
            if (v10 != null) {
                c4.a();
                a10 = b4.a(v10);
            } else {
                c4.a();
                a10 = a4.a();
            }
            this.f4941c = a10;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    private static class h extends g {

        /* renamed from: m  reason: collision with root package name */
        private androidx.core.graphics.c f4954m;

        h(t3 t3Var, WindowInsets windowInsets) {
            super(t3Var, windowInsets);
            this.f4954m = null;
        }

        @Override // androidx.core.view.t3.l
        t3 b() {
            return t3.w(this.f4949c.consumeStableInsets());
        }

        @Override // androidx.core.view.t3.l
        t3 c() {
            return t3.w(this.f4949c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.t3.l
        final androidx.core.graphics.c i() {
            if (this.f4954m == null) {
                this.f4954m = androidx.core.graphics.c.b(this.f4949c.getStableInsetLeft(), this.f4949c.getStableInsetTop(), this.f4949c.getStableInsetRight(), this.f4949c.getStableInsetBottom());
            }
            return this.f4954m;
        }

        @Override // androidx.core.view.t3.l
        boolean n() {
            return this.f4949c.isConsumed();
        }

        @Override // androidx.core.view.t3.l
        public void t(androidx.core.graphics.c cVar) {
            this.f4954m = cVar;
        }

        h(t3 t3Var, h hVar) {
            super(t3Var, hVar);
            this.f4954m = null;
            this.f4954m = hVar.f4954m;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class g extends l {

        /* renamed from: h  reason: collision with root package name */
        private static boolean f4944h = false;

        /* renamed from: i  reason: collision with root package name */
        private static Method f4945i;

        /* renamed from: j  reason: collision with root package name */
        private static Class<?> f4946j;

        /* renamed from: k  reason: collision with root package name */
        private static Field f4947k;

        /* renamed from: l  reason: collision with root package name */
        private static Field f4948l;

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets f4949c;

        /* renamed from: d  reason: collision with root package name */
        private androidx.core.graphics.c[] f4950d;

        /* renamed from: e  reason: collision with root package name */
        private androidx.core.graphics.c f4951e;

        /* renamed from: f  reason: collision with root package name */
        private t3 f4952f;

        /* renamed from: g  reason: collision with root package name */
        androidx.core.graphics.c f4953g;

        g(t3 t3Var, WindowInsets windowInsets) {
            super(t3Var);
            this.f4951e = null;
            this.f4949c = windowInsets;
        }

        private androidx.core.graphics.c u(int i10, boolean z10) {
            androidx.core.graphics.c cVar = androidx.core.graphics.c.f4630e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    cVar = androidx.core.graphics.c.a(cVar, v(i11, z10));
                }
            }
            return cVar;
        }

        private androidx.core.graphics.c w() {
            t3 t3Var = this.f4952f;
            if (t3Var != null) {
                return t3Var.g();
            }
            return androidx.core.graphics.c.f4630e;
        }

        private androidx.core.graphics.c x(View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!f4944h) {
                    z();
                }
                Method method = f4945i;
                if (method != null && f4946j != null && f4947k != null) {
                    try {
                        Object invoke = method.invoke(view, new Object[0]);
                        if (invoke == null) {
                            Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                            return null;
                        }
                        Rect rect = (Rect) f4947k.get(f4948l.get(invoke));
                        if (rect == null) {
                            return null;
                        }
                        return androidx.core.graphics.c.c(rect);
                    } catch (ReflectiveOperationException e10) {
                        Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                    }
                }
                return null;
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        private static void z() {
            try {
                f4945i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f4946j = cls;
                f4947k = cls.getDeclaredField("mVisibleInsets");
                f4948l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f4947k.setAccessible(true);
                f4948l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f4944h = true;
        }

        @Override // androidx.core.view.t3.l
        void d(View view) {
            androidx.core.graphics.c x10 = x(view);
            if (x10 == null) {
                x10 = androidx.core.graphics.c.f4630e;
            }
            r(x10);
        }

        @Override // androidx.core.view.t3.l
        void e(t3 t3Var) {
            t3Var.t(this.f4952f);
            t3Var.s(this.f4953g);
        }

        @Override // androidx.core.view.t3.l
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.f4953g, ((g) obj).f4953g);
        }

        @Override // androidx.core.view.t3.l
        public androidx.core.graphics.c g(int i10) {
            return u(i10, false);
        }

        @Override // androidx.core.view.t3.l
        final androidx.core.graphics.c k() {
            if (this.f4951e == null) {
                this.f4951e = androidx.core.graphics.c.b(this.f4949c.getSystemWindowInsetLeft(), this.f4949c.getSystemWindowInsetTop(), this.f4949c.getSystemWindowInsetRight(), this.f4949c.getSystemWindowInsetBottom());
            }
            return this.f4951e;
        }

        @Override // androidx.core.view.t3.l
        t3 m(int i10, int i11, int i12, int i13) {
            b bVar = new b(t3.w(this.f4949c));
            bVar.d(t3.n(k(), i10, i11, i12, i13));
            bVar.c(t3.n(i(), i10, i11, i12, i13));
            return bVar.a();
        }

        @Override // androidx.core.view.t3.l
        boolean o() {
            return this.f4949c.isRound();
        }

        @Override // androidx.core.view.t3.l
        boolean p(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0 && !y(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.t3.l
        public void q(androidx.core.graphics.c[] cVarArr) {
            this.f4950d = cVarArr;
        }

        @Override // androidx.core.view.t3.l
        void r(androidx.core.graphics.c cVar) {
            this.f4953g = cVar;
        }

        @Override // androidx.core.view.t3.l
        void s(t3 t3Var) {
            this.f4952f = t3Var;
        }

        protected androidx.core.graphics.c v(int i10, boolean z10) {
            int i11;
            v f10;
            if (i10 != 1) {
                androidx.core.graphics.c cVar = null;
                if (i10 != 2) {
                    if (i10 != 8) {
                        if (i10 != 16) {
                            if (i10 != 32) {
                                if (i10 != 64) {
                                    if (i10 != 128) {
                                        return androidx.core.graphics.c.f4630e;
                                    }
                                    t3 t3Var = this.f4952f;
                                    if (t3Var != null) {
                                        f10 = t3Var.e();
                                    } else {
                                        f10 = f();
                                    }
                                    if (f10 != null) {
                                        return androidx.core.graphics.c.b(f10.b(), f10.d(), f10.c(), f10.a());
                                    }
                                    return androidx.core.graphics.c.f4630e;
                                }
                                return l();
                            }
                            return h();
                        }
                        return j();
                    }
                    androidx.core.graphics.c[] cVarArr = this.f4950d;
                    if (cVarArr != null) {
                        cVar = cVarArr[m.c(8)];
                    }
                    if (cVar != null) {
                        return cVar;
                    }
                    androidx.core.graphics.c k10 = k();
                    androidx.core.graphics.c w10 = w();
                    int i12 = k10.f4634d;
                    if (i12 > w10.f4634d) {
                        return androidx.core.graphics.c.b(0, 0, 0, i12);
                    }
                    androidx.core.graphics.c cVar2 = this.f4953g;
                    if (cVar2 != null && !cVar2.equals(androidx.core.graphics.c.f4630e) && (i11 = this.f4953g.f4634d) > w10.f4634d) {
                        return androidx.core.graphics.c.b(0, 0, 0, i11);
                    }
                    return androidx.core.graphics.c.f4630e;
                } else if (z10) {
                    androidx.core.graphics.c w11 = w();
                    androidx.core.graphics.c i13 = i();
                    return androidx.core.graphics.c.b(Math.max(w11.f4631a, i13.f4631a), 0, Math.max(w11.f4633c, i13.f4633c), Math.max(w11.f4634d, i13.f4634d));
                } else {
                    androidx.core.graphics.c k11 = k();
                    t3 t3Var2 = this.f4952f;
                    if (t3Var2 != null) {
                        cVar = t3Var2.g();
                    }
                    int i14 = k11.f4634d;
                    if (cVar != null) {
                        i14 = Math.min(i14, cVar.f4634d);
                    }
                    return androidx.core.graphics.c.b(k11.f4631a, 0, k11.f4633c, i14);
                }
            } else if (z10) {
                return androidx.core.graphics.c.b(0, Math.max(w().f4632b, k().f4632b), 0, 0);
            } else {
                return androidx.core.graphics.c.b(0, k().f4632b, 0, 0);
            }
        }

        protected boolean y(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !v(i10, false).equals(androidx.core.graphics.c.f4630e);
        }

        g(t3 t3Var, g gVar) {
            this(t3Var, new WindowInsets(gVar.f4949c));
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    private static class j extends i {

        /* renamed from: n  reason: collision with root package name */
        private androidx.core.graphics.c f4955n;

        /* renamed from: o  reason: collision with root package name */
        private androidx.core.graphics.c f4956o;

        /* renamed from: p  reason: collision with root package name */
        private androidx.core.graphics.c f4957p;

        j(t3 t3Var, WindowInsets windowInsets) {
            super(t3Var, windowInsets);
            this.f4955n = null;
            this.f4956o = null;
            this.f4957p = null;
        }

        @Override // androidx.core.view.t3.l
        androidx.core.graphics.c h() {
            Insets mandatorySystemGestureInsets;
            if (this.f4956o == null) {
                mandatorySystemGestureInsets = this.f4949c.getMandatorySystemGestureInsets();
                this.f4956o = androidx.core.graphics.c.d(mandatorySystemGestureInsets);
            }
            return this.f4956o;
        }

        @Override // androidx.core.view.t3.l
        androidx.core.graphics.c j() {
            Insets systemGestureInsets;
            if (this.f4955n == null) {
                systemGestureInsets = this.f4949c.getSystemGestureInsets();
                this.f4955n = androidx.core.graphics.c.d(systemGestureInsets);
            }
            return this.f4955n;
        }

        @Override // androidx.core.view.t3.l
        androidx.core.graphics.c l() {
            Insets tappableElementInsets;
            if (this.f4957p == null) {
                tappableElementInsets = this.f4949c.getTappableElementInsets();
                this.f4957p = androidx.core.graphics.c.d(tappableElementInsets);
            }
            return this.f4957p;
        }

        @Override // androidx.core.view.t3.g, androidx.core.view.t3.l
        t3 m(int i10, int i11, int i12, int i13) {
            WindowInsets inset;
            inset = this.f4949c.inset(i10, i11, i12, i13);
            return t3.w(inset);
        }

        j(t3 t3Var, j jVar) {
            super(t3Var, jVar);
            this.f4955n = null;
            this.f4956o = null;
            this.f4957p = null;
        }

        @Override // androidx.core.view.t3.h, androidx.core.view.t3.l
        public void t(androidx.core.graphics.c cVar) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final f f4934a;

        public b() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f4934a = new e();
            } else if (i10 >= 29) {
                this.f4934a = new d();
            } else {
                this.f4934a = new c();
            }
        }

        public t3 a() {
            return this.f4934a.b();
        }

        public b b(int i10, androidx.core.graphics.c cVar) {
            this.f4934a.c(i10, cVar);
            return this;
        }

        @Deprecated
        public b c(androidx.core.graphics.c cVar) {
            this.f4934a.e(cVar);
            return this;
        }

        @Deprecated
        public b d(androidx.core.graphics.c cVar) {
            this.f4934a.g(cVar);
            return this;
        }

        public b(t3 t3Var) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f4934a = new e(t3Var);
            } else if (i10 >= 29) {
                this.f4934a = new d(t3Var);
            } else {
                this.f4934a = new c(t3Var);
            }
        }
    }

    public t3(t3 t3Var) {
        if (t3Var != null) {
            l lVar = t3Var.f4929a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && (lVar instanceof k)) {
                this.f4929a = new k(this, (k) lVar);
            } else if (i10 >= 29 && (lVar instanceof j)) {
                this.f4929a = new j(this, (j) lVar);
            } else if (i10 >= 28 && (lVar instanceof i)) {
                this.f4929a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.f4929a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.f4929a = new g(this, (g) lVar);
            } else {
                this.f4929a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.f4929a = new l(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsCompat.java */
    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: b  reason: collision with root package name */
        static final t3 f4959b = new b().a().a().b().c();

        /* renamed from: a  reason: collision with root package name */
        final t3 f4960a;

        l(t3 t3Var) {
            this.f4960a = t3Var;
        }

        t3 a() {
            return this.f4960a;
        }

        t3 b() {
            return this.f4960a;
        }

        t3 c() {
            return this.f4960a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            if (o() == lVar.o() && n() == lVar.n() && androidx.core.util.c.a(k(), lVar.k()) && androidx.core.util.c.a(i(), lVar.i()) && androidx.core.util.c.a(f(), lVar.f())) {
                return true;
            }
            return false;
        }

        v f() {
            return null;
        }

        androidx.core.graphics.c g(int i10) {
            return androidx.core.graphics.c.f4630e;
        }

        androidx.core.graphics.c h() {
            return k();
        }

        public int hashCode() {
            return androidx.core.util.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        androidx.core.graphics.c i() {
            return androidx.core.graphics.c.f4630e;
        }

        androidx.core.graphics.c j() {
            return k();
        }

        androidx.core.graphics.c k() {
            return androidx.core.graphics.c.f4630e;
        }

        androidx.core.graphics.c l() {
            return k();
        }

        t3 m(int i10, int i11, int i12, int i13) {
            return f4959b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        boolean p(int i10) {
            return true;
        }

        void d(View view) {
        }

        void e(t3 t3Var) {
        }

        public void q(androidx.core.graphics.c[] cVarArr) {
        }

        void r(androidx.core.graphics.c cVar) {
        }

        void s(t3 t3Var) {
        }

        public void t(androidx.core.graphics.c cVar) {
        }
    }
}
