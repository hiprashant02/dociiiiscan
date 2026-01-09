package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.R$id;
import androidx.core.view.t3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
/* compiled from: WindowInsetsAnimationCompat.java */
/* loaded from: classes.dex */
public final class f3 {

    /* renamed from: a  reason: collision with root package name */
    private e f4877a;

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        WindowInsets f4880a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4881b;

        public b(int i10) {
            this.f4881b = i10;
        }

        public final int a() {
            return this.f4881b;
        }

        public abstract void b(f3 f3Var);

        public abstract void c(f3 f3Var);

        public abstract t3 d(t3 t3Var, List<f3> list);

        public abstract a e(f3 f3Var, a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static class c extends e {

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: WindowInsetsAnimationCompat.java */
        /* loaded from: classes.dex */
        public static class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a  reason: collision with root package name */
            final b f4882a;

            /* renamed from: b  reason: collision with root package name */
            private t3 f4883b;

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* renamed from: androidx.core.view.f3$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0063a implements ValueAnimator.AnimatorUpdateListener {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ f3 f4884a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ t3 f4885b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ t3 f4886c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ int f4887d;

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ View f4888e;

                C0063a(f3 f3Var, t3 t3Var, t3 t3Var2, int i10, View view) {
                    this.f4884a = f3Var;
                    this.f4885b = t3Var;
                    this.f4886c = t3Var2;
                    this.f4887d = i10;
                    this.f4888e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f4884a.e(valueAnimator.getAnimatedFraction());
                    c.j(this.f4888e, c.n(this.f4885b, this.f4886c, this.f4884a.b(), this.f4887d), Collections.singletonList(this.f4884a));
                }
            }

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* loaded from: classes.dex */
            class b extends AnimatorListenerAdapter {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ f3 f4890a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ View f4891b;

                b(f3 f3Var, View view) {
                    this.f4890a = f3Var;
                    this.f4891b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f4890a.e(1.0f);
                    c.h(this.f4891b, this.f4890a);
                }
            }

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* renamed from: androidx.core.view.f3$c$a$c  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class RunnableC0064c implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ View f4893a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ f3 f4894b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ a f4895c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ ValueAnimator f4896d;

                RunnableC0064c(View view, f3 f3Var, a aVar, ValueAnimator valueAnimator) {
                    this.f4893a = view;
                    this.f4894b = f3Var;
                    this.f4895c = aVar;
                    this.f4896d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.k(this.f4893a, this.f4894b, this.f4895c);
                    this.f4896d.start();
                }
            }

            a(View view, b bVar) {
                t3 t3Var;
                this.f4882a = bVar;
                t3 I = g1.I(view);
                if (I != null) {
                    t3Var = new t3.b(I).a();
                } else {
                    t3Var = null;
                }
                this.f4883b = t3Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f4883b = t3.x(windowInsets, view);
                    return c.l(view, windowInsets);
                }
                t3 x10 = t3.x(windowInsets, view);
                if (this.f4883b == null) {
                    this.f4883b = g1.I(view);
                }
                if (this.f4883b == null) {
                    this.f4883b = x10;
                    return c.l(view, windowInsets);
                }
                b m10 = c.m(view);
                if (m10 != null && Objects.equals(m10.f4880a, windowInsets)) {
                    return c.l(view, windowInsets);
                }
                int e10 = c.e(x10, this.f4883b);
                if (e10 == 0) {
                    return c.l(view, windowInsets);
                }
                t3 t3Var = this.f4883b;
                f3 f3Var = new f3(e10, new DecelerateInterpolator(), 160L);
                f3Var.e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(f3Var.a());
                a f10 = c.f(x10, t3Var, e10);
                c.i(view, f3Var, windowInsets, false);
                duration.addUpdateListener(new C0063a(f3Var, x10, t3Var, e10, view));
                duration.addListener(new b(f3Var, view));
                d1.a(view, new RunnableC0064c(view, f3Var, f10, duration));
                this.f4883b = x10;
                return c.l(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        static int e(t3 t3Var, t3 t3Var2) {
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if (!t3Var.f(i11).equals(t3Var2.f(i11))) {
                    i10 |= i11;
                }
            }
            return i10;
        }

        static a f(t3 t3Var, t3 t3Var2, int i10) {
            androidx.core.graphics.c f10 = t3Var.f(i10);
            androidx.core.graphics.c f11 = t3Var2.f(i10);
            return new a(androidx.core.graphics.c.b(Math.min(f10.f4631a, f11.f4631a), Math.min(f10.f4632b, f11.f4632b), Math.min(f10.f4633c, f11.f4633c), Math.min(f10.f4634d, f11.f4634d)), androidx.core.graphics.c.b(Math.max(f10.f4631a, f11.f4631a), Math.max(f10.f4632b, f11.f4632b), Math.max(f10.f4633c, f11.f4633c), Math.max(f10.f4634d, f11.f4634d)));
        }

        private static View.OnApplyWindowInsetsListener g(View view, b bVar) {
            return new a(view, bVar);
        }

        static void h(View view, f3 f3Var) {
            b m10 = m(view);
            if (m10 != null) {
                m10.b(f3Var);
                if (m10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    h(viewGroup.getChildAt(i10), f3Var);
                }
            }
        }

        static void i(View view, f3 f3Var, WindowInsets windowInsets, boolean z10) {
            b m10 = m(view);
            if (m10 != null) {
                m10.f4880a = windowInsets;
                if (!z10) {
                    m10.c(f3Var);
                    if (m10.a() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    i(viewGroup.getChildAt(i10), f3Var, windowInsets, z10);
                }
            }
        }

        static void j(View view, t3 t3Var, List<f3> list) {
            b m10 = m(view);
            if (m10 != null) {
                t3Var = m10.d(t3Var, list);
                if (m10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    j(viewGroup.getChildAt(i10), t3Var, list);
                }
            }
        }

        static void k(View view, f3 f3Var, a aVar) {
            b m10 = m(view);
            if (m10 != null) {
                m10.e(f3Var, aVar);
                if (m10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    k(viewGroup.getChildAt(i10), f3Var, aVar);
                }
            }
        }

        static WindowInsets l(View view, WindowInsets windowInsets) {
            if (view.getTag(R$id.tag_on_apply_window_listener) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }

        static b m(View view) {
            Object tag = view.getTag(R$id.tag_window_insets_animation_callback);
            if (tag instanceof a) {
                return ((a) tag).f4882a;
            }
            return null;
        }

        static t3 n(t3 t3Var, t3 t3Var2, float f10, int i10) {
            t3.b bVar = new t3.b(t3Var);
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    bVar.b(i11, t3Var.f(i11));
                } else {
                    androidx.core.graphics.c f11 = t3Var.f(i11);
                    androidx.core.graphics.c f12 = t3Var2.f(i11);
                    float f13 = 1.0f - f10;
                    bVar.b(i11, t3.n(f11, (int) (((f11.f4631a - f12.f4631a) * f13) + 0.5d), (int) (((f11.f4632b - f12.f4632b) * f13) + 0.5d), (int) (((f11.f4633c - f12.f4633c) * f13) + 0.5d), (int) (((f11.f4634d - f12.f4634d) * f13) + 0.5d)));
                }
            }
            return bVar.a();
        }

        static void o(View view, b bVar) {
            Object tag = view.getTag(R$id.tag_on_apply_window_listener);
            if (bVar == null) {
                view.setTag(R$id.tag_window_insets_animation_callback, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener g10 = g(view, bVar);
            view.setTag(R$id.tag_window_insets_animation_callback, g10);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(g10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final int f4903a;

        /* renamed from: b  reason: collision with root package name */
        private float f4904b;

        /* renamed from: c  reason: collision with root package name */
        private final Interpolator f4905c;

        /* renamed from: d  reason: collision with root package name */
        private final long f4906d;

        e(int i10, Interpolator interpolator, long j10) {
            this.f4903a = i10;
            this.f4905c = interpolator;
            this.f4906d = j10;
        }

        public long a() {
            return this.f4906d;
        }

        public float b() {
            Interpolator interpolator = this.f4905c;
            if (interpolator != null) {
                return interpolator.getInterpolation(this.f4904b);
            }
            return this.f4904b;
        }

        public int c() {
            return this.f4903a;
        }

        public void d(float f10) {
            this.f4904b = f10;
        }
    }

    public f3(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f4877a = new d(i10, interpolator, j10);
        } else {
            this.f4877a = new c(i10, interpolator, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.h(view, bVar);
        } else {
            c.o(view, bVar);
        }
    }

    static f3 f(WindowInsetsAnimation windowInsetsAnimation) {
        return new f3(windowInsetsAnimation);
    }

    public long a() {
        return this.f4877a.a();
    }

    public float b() {
        return this.f4877a.b();
    }

    public int c() {
        return this.f4877a.c();
    }

    public void e(float f10) {
        this.f4877a.d(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: e  reason: collision with root package name */
        private final WindowInsetsAnimation f4898e;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: WindowInsetsAnimationCompat.java */
        /* loaded from: classes.dex */
        public static class a extends WindowInsetsAnimation.Callback {

            /* renamed from: a  reason: collision with root package name */
            private final b f4899a;

            /* renamed from: b  reason: collision with root package name */
            private List<f3> f4900b;

            /* renamed from: c  reason: collision with root package name */
            private ArrayList<f3> f4901c;

            /* renamed from: d  reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, f3> f4902d;

            a(b bVar) {
                super(bVar.a());
                this.f4902d = new HashMap<>();
                this.f4899a = bVar;
            }

            private f3 a(WindowInsetsAnimation windowInsetsAnimation) {
                f3 f3Var = this.f4902d.get(windowInsetsAnimation);
                if (f3Var == null) {
                    f3 f10 = f3.f(windowInsetsAnimation);
                    this.f4902d.put(windowInsetsAnimation, f10);
                    return f10;
                }
                return f3Var;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f4899a.b(a(windowInsetsAnimation));
                this.f4902d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f4899a.c(a(windowInsetsAnimation));
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                float fraction;
                ArrayList<f3> arrayList = this.f4901c;
                if (arrayList == null) {
                    ArrayList<f3> arrayList2 = new ArrayList<>(list.size());
                    this.f4901c = arrayList2;
                    this.f4900b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation a10 = r3.a(list.get(size));
                    f3 a11 = a(a10);
                    fraction = a10.getFraction();
                    a11.e(fraction);
                    this.f4901c.add(a11);
                }
                return this.f4899a.d(t3.w(windowInsets), this.f4900b).v();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f4899a.e(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f4898e = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds e(a aVar) {
            p3.a();
            return o3.a(aVar.a().e(), aVar.b().e());
        }

        public static androidx.core.graphics.c f(WindowInsetsAnimation.Bounds bounds) {
            Insets upperBound;
            upperBound = bounds.getUpperBound();
            return androidx.core.graphics.c.d(upperBound);
        }

        public static androidx.core.graphics.c g(WindowInsetsAnimation.Bounds bounds) {
            Insets lowerBound;
            lowerBound = bounds.getLowerBound();
            return androidx.core.graphics.c.d(lowerBound);
        }

        public static void h(View view, b bVar) {
            a aVar;
            if (bVar != null) {
                aVar = new a(bVar);
            } else {
                aVar = null;
            }
            view.setWindowInsetsAnimationCallback(aVar);
        }

        @Override // androidx.core.view.f3.e
        public long a() {
            long durationMillis;
            durationMillis = this.f4898e.getDurationMillis();
            return durationMillis;
        }

        @Override // androidx.core.view.f3.e
        public float b() {
            float interpolatedFraction;
            interpolatedFraction = this.f4898e.getInterpolatedFraction();
            return interpolatedFraction;
        }

        @Override // androidx.core.view.f3.e
        public int c() {
            int typeMask;
            typeMask = this.f4898e.getTypeMask();
            return typeMask;
        }

        @Override // androidx.core.view.f3.e
        public void d(float f10) {
            this.f4898e.setFraction(f10);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        d(int i10, Interpolator interpolator, long j10) {
            this(m3.a(i10, interpolator, j10));
            n3.a();
        }
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.core.graphics.c f4878a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.graphics.c f4879b;

        public a(androidx.core.graphics.c cVar, androidx.core.graphics.c cVar2) {
            this.f4878a = cVar;
            this.f4879b = cVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public androidx.core.graphics.c a() {
            return this.f4878a;
        }

        public androidx.core.graphics.c b() {
            return this.f4879b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f4878a + " upper=" + this.f4879b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f4878a = d.g(bounds);
            this.f4879b = d.f(bounds);
        }
    }

    private f3(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f4877a = new d(windowInsetsAnimation);
        }
    }
}
