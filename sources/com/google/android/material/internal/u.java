package com.google.android.material.internal;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.a1;
import androidx.core.view.g1;
import androidx.core.view.t3;
/* compiled from: ViewUtils.java */
/* loaded from: classes3.dex */
public class u {

    /* compiled from: ViewUtils.java */
    /* loaded from: classes3.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f17532a;

        a(View view) {
            this.f17532a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.f17532a.getContext().getSystemService("input_method")).showSoftInput(this.f17532a, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewUtils.java */
    /* loaded from: classes3.dex */
    public class b implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f17533a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f17534b;

        b(d dVar, e eVar) {
            this.f17533a = dVar;
            this.f17534b = eVar;
        }

        @Override // androidx.core.view.a1
        public t3 a(View view, t3 t3Var) {
            return this.f17533a.a(view, t3Var, new e(this.f17534b));
        }
    }

    /* compiled from: ViewUtils.java */
    /* loaded from: classes3.dex */
    public interface d {
        t3 a(View view, t3 t3Var, e eVar);
    }

    public static void a(View view, d dVar) {
        g1.D0(view, new b(dVar, new e(g1.G(view), view.getPaddingTop(), g1.F(view), view.getPaddingBottom())));
        g(view);
    }

    public static float b(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Integer c(View view) {
        if (view.getBackground() instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) view.getBackground()).getColor());
        }
        return null;
    }

    public static float d(View view) {
        float f10 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f10 += g1.w((View) parent);
        }
        return f10;
    }

    public static boolean e(View view) {
        if (g1.B(view) == 1) {
            return true;
        }
        return false;
    }

    public static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 != 3) {
            if (i10 != 5) {
                if (i10 != 9) {
                    switch (i10) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    public static void g(View view) {
        if (g1.S(view)) {
            g1.m0(view);
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void h(View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    /* compiled from: ViewUtils.java */
    /* loaded from: classes3.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public int f17535a;

        /* renamed from: b  reason: collision with root package name */
        public int f17536b;

        /* renamed from: c  reason: collision with root package name */
        public int f17537c;

        /* renamed from: d  reason: collision with root package name */
        public int f17538d;

        public e(int i10, int i11, int i12, int i13) {
            this.f17535a = i10;
            this.f17536b = i11;
            this.f17537c = i12;
            this.f17538d = i13;
        }

        public void a(View view) {
            g1.E0(view, this.f17535a, this.f17536b, this.f17537c, this.f17538d);
        }

        public e(e eVar) {
            this.f17535a = eVar.f17535a;
            this.f17536b = eVar.f17536b;
            this.f17537c = eVar.f17537c;
            this.f17538d = eVar.f17538d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewUtils.java */
    /* loaded from: classes3.dex */
    public class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            g1.m0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
