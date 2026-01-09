package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a1;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import androidx.core.view.t3;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.u;
import com.google.android.material.internal.w;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.d;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a  reason: collision with root package name */
    private final int f17683a;

    /* renamed from: b  reason: collision with root package name */
    private final int f17684b;

    /* renamed from: c  reason: collision with root package name */
    private final int f17685c;

    /* renamed from: d  reason: collision with root package name */
    private final TimeInterpolator f17686d;

    /* renamed from: e  reason: collision with root package name */
    private final TimeInterpolator f17687e;

    /* renamed from: f  reason: collision with root package name */
    private final TimeInterpolator f17688f;

    /* renamed from: g  reason: collision with root package name */
    private final ViewGroup f17689g;

    /* renamed from: h  reason: collision with root package name */
    private final Context f17690h;

    /* renamed from: i  reason: collision with root package name */
    protected final s f17691i;

    /* renamed from: j  reason: collision with root package name */
    private final com.google.android.material.snackbar.a f17692j;

    /* renamed from: k  reason: collision with root package name */
    private int f17693k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f17694l;

    /* renamed from: o  reason: collision with root package name */
    private int f17697o;

    /* renamed from: p  reason: collision with root package name */
    private int f17698p;

    /* renamed from: q  reason: collision with root package name */
    private int f17699q;

    /* renamed from: r  reason: collision with root package name */
    private int f17700r;

    /* renamed from: s  reason: collision with root package name */
    private int f17701s;

    /* renamed from: t  reason: collision with root package name */
    private int f17702t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f17703u;

    /* renamed from: v  reason: collision with root package name */
    private List<q<B>> f17704v;

    /* renamed from: w  reason: collision with root package name */
    private Behavior f17705w;

    /* renamed from: x  reason: collision with root package name */
    private final AccessibilityManager f17706x;

    /* renamed from: z  reason: collision with root package name */
    private static final TimeInterpolator f17682z = ta.a.f52952b;
    private static final TimeInterpolator A = ta.a.f52951a;
    private static final TimeInterpolator B = ta.a.f52954d;
    private static final boolean D = false;
    private static final int[] E = {R$attr.snackbarStyle};
    private static final String F = BaseTransientBottomBar.class.getSimpleName();
    static final Handler C = new Handler(Looper.getMainLooper(), new h());

    /* renamed from: m  reason: collision with root package name */
    private boolean f17695m = false;

    /* renamed from: n  reason: collision with root package name */
    private final Runnable f17696n = new i();

    /* renamed from: y  reason: collision with root package name */
    d.b f17707y = new l();

    /* loaded from: classes3.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: l  reason: collision with root package name */
        private final r f17708l = new r(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void m(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f17708l.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean b(View view) {
            return this.f17708l.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f17708l.b(coordinatorLayout, view, motionEvent);
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f17709a;

        a(int i10) {
            this.f17709a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.R(this.f17709a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f17691i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f17691i.setScaleX(floatValue);
            BaseTransientBottomBar.this.f17691i.setScaleY(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.S();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f17692j.a(BaseTransientBottomBar.this.f17685c - BaseTransientBottomBar.this.f17683a, BaseTransientBottomBar.this.f17683a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private int f17714a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f17715b;

        e(int i10) {
            this.f17715b = i10;
            this.f17714a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.D) {
                g1.a0(BaseTransientBottomBar.this.f17691i, intValue - this.f17714a);
            } else {
                BaseTransientBottomBar.this.f17691i.setTranslationY(intValue);
            }
            this.f17714a = intValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f17717a;

        f(int i10) {
            this.f17717a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.R(this.f17717a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f17692j.b(0, BaseTransientBottomBar.this.f17684b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private int f17719a = 0;

        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.D) {
                g1.a0(BaseTransientBottomBar.this.f17691i, intValue - this.f17719a);
            } else {
                BaseTransientBottomBar.this.f17691i.setTranslationY(intValue);
            }
            this.f17719a = intValue;
        }
    }

    /* loaded from: classes3.dex */
    class h implements Handler.Callback {
        h() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 0) {
                if (i10 != 1) {
                    return false;
                }
                ((BaseTransientBottomBar) message.obj).K(message.arg1);
                return true;
            }
            ((BaseTransientBottomBar) message.obj).Z();
            return true;
        }
    }

    /* loaded from: classes3.dex */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f17691i != null && baseTransientBottomBar.f17690h != null) {
                int height = (w.a(BaseTransientBottomBar.this.f17690h).height() - BaseTransientBottomBar.this.I()) + ((int) BaseTransientBottomBar.this.f17691i.getTranslationY());
                if (height >= BaseTransientBottomBar.this.f17701s) {
                    BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                    baseTransientBottomBar2.f17702t = baseTransientBottomBar2.f17701s;
                    return;
                }
                ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f17691i.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    Log.w(BaseTransientBottomBar.F, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                    return;
                }
                BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
                baseTransientBottomBar3.f17702t = baseTransientBottomBar3.f17701s;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f17701s - height;
                BaseTransientBottomBar.this.f17691i.requestLayout();
            }
        }
    }

    /* loaded from: classes3.dex */
    class j implements a1 {
        j() {
        }

        @Override // androidx.core.view.a1
        public t3 a(View view, t3 t3Var) {
            BaseTransientBottomBar.this.f17697o = t3Var.i();
            BaseTransientBottomBar.this.f17698p = t3Var.j();
            BaseTransientBottomBar.this.f17699q = t3Var.k();
            BaseTransientBottomBar.this.f0();
            return t3Var;
        }
    }

    /* loaded from: classes3.dex */
    class k extends androidx.core.view.a {
        k() {
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            yVar.a(1048576);
            yVar.g0(true);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 == 1048576) {
                BaseTransientBottomBar.this.y();
                return true;
            }
            return super.j(view, i10, bundle);
        }
    }

    /* loaded from: classes3.dex */
    class l implements d.b {
        l() {
        }

        @Override // com.google.android.material.snackbar.d.b
        public void a() {
            Handler handler = BaseTransientBottomBar.C;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.d.b
        public void b(int i10) {
            Handler handler = BaseTransientBottomBar.C;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.R(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class n implements SwipeDismissBehavior.c {
        n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.z(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i10) {
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2) {
                    com.google.android.material.snackbar.d.c().k(BaseTransientBottomBar.this.f17707y);
                    return;
                }
                return;
            }
            com.google.android.material.snackbar.d.c().l(BaseTransientBottomBar.this.f17707y);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s sVar = BaseTransientBottomBar.this.f17691i;
            if (sVar == null) {
                return;
            }
            if (sVar.getParent() != null) {
                BaseTransientBottomBar.this.f17691i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f17691i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.b0();
            } else {
                BaseTransientBottomBar.this.d0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class p extends AnimatorListenerAdapter {
        p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.S();
        }
    }

    /* loaded from: classes3.dex */
    public static class r {

        /* renamed from: a  reason: collision with root package name */
        private d.b f17729a;

        public r(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.i(0.1f);
            swipeDismissBehavior.g(0.6f);
            swipeDismissBehavior.j(0);
        }

        public boolean a(View view) {
            return view instanceof s;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    com.google.android.material.snackbar.d.c().l(this.f17729a);
                }
            } else if (coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                com.google.android.material.snackbar.d.c().k(this.f17729a);
            }
        }

        public void c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f17729a = baseTransientBottomBar.f17707y;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public static class s extends FrameLayout {

        /* renamed from: l  reason: collision with root package name */
        private static final View.OnTouchListener f17730l = new a();

        /* renamed from: a  reason: collision with root package name */
        private BaseTransientBottomBar<?> f17731a;

        /* renamed from: b  reason: collision with root package name */
        kb.k f17732b;

        /* renamed from: c  reason: collision with root package name */
        private int f17733c;

        /* renamed from: d  reason: collision with root package name */
        private final float f17734d;

        /* renamed from: e  reason: collision with root package name */
        private final float f17735e;

        /* renamed from: f  reason: collision with root package name */
        private final int f17736f;

        /* renamed from: g  reason: collision with root package name */
        private final int f17737g;

        /* renamed from: h  reason: collision with root package name */
        private ColorStateList f17738h;

        /* renamed from: i  reason: collision with root package name */
        private PorterDuff.Mode f17739i;

        /* renamed from: j  reason: collision with root package name */
        private Rect f17740j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f17741k;

        /* loaded from: classes3.dex */
        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public s(Context context, AttributeSet attributeSet) {
            super(nb.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.SnackbarLayout);
            int i10 = R$styleable.SnackbarLayout_elevation;
            if (obtainStyledAttributes.hasValue(i10)) {
                g1.x0(this, obtainStyledAttributes.getDimensionPixelSize(i10, 0));
            }
            this.f17733c = obtainStyledAttributes.getInt(R$styleable.SnackbarLayout_animationMode, 0);
            if (obtainStyledAttributes.hasValue(R$styleable.SnackbarLayout_shapeAppearance) || obtainStyledAttributes.hasValue(R$styleable.SnackbarLayout_shapeAppearanceOverlay)) {
                this.f17732b = kb.k.e(context2, attributeSet, 0, 0).m();
            }
            this.f17734d = obtainStyledAttributes.getFloat(R$styleable.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(hb.c.a(context2, obtainStyledAttributes, R$styleable.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(u.f(obtainStyledAttributes.getInt(R$styleable.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f17735e = obtainStyledAttributes.getFloat(R$styleable.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.f17736f = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_android_maxWidth, -1);
            this.f17737g = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_maxActionInlineWidth, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f17730l);
            setFocusable(true);
            if (getBackground() == null) {
                g1.t0(this, d());
            }
        }

        private Drawable d() {
            int j10 = ab.a.j(this, R$attr.colorSurface, R$attr.colorOnSurface, getBackgroundOverlayColorAlpha());
            kb.k kVar = this.f17732b;
            Drawable x10 = kVar != null ? BaseTransientBottomBar.x(j10, kVar) : BaseTransientBottomBar.w(j10, getResources());
            if (this.f17738h != null) {
                Drawable r10 = androidx.core.graphics.drawable.a.r(x10);
                androidx.core.graphics.drawable.a.o(r10, this.f17738h);
                return r10;
            }
            return androidx.core.graphics.drawable.a.r(x10);
        }

        private void e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f17740j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f17731a = baseTransientBottomBar;
        }

        void c(ViewGroup viewGroup) {
            this.f17741k = true;
            viewGroup.addView(this);
            this.f17741k = false;
        }

        float getActionTextColorAlpha() {
            return this.f17735e;
        }

        int getAnimationMode() {
            return this.f17733c;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f17734d;
        }

        int getMaxInlineActionWidth() {
            return this.f17737g;
        }

        int getMaxWidth() {
            return this.f17736f;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f17731a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.O();
            }
            g1.m0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f17731a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.P();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f17731a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.Q();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f17736f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f17736f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.f17733c = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f17738h != null) {
                drawable = androidx.core.graphics.drawable.a.r(drawable.mutate());
                androidx.core.graphics.drawable.a.o(drawable, this.f17738h);
                androidx.core.graphics.drawable.a.p(drawable, this.f17739i);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f17738h = colorStateList;
            if (getBackground() != null) {
                Drawable r10 = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.o(r10, colorStateList);
                androidx.core.graphics.drawable.a.p(r10, this.f17739i);
                if (r10 != getBackground()) {
                    super.setBackgroundDrawable(r10);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f17739i = mode;
            if (getBackground() != null) {
                Drawable r10 = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.p(r10, mode);
                if (r10 != getBackground()) {
                    super.setBackgroundDrawable(r10);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (!this.f17741k && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                e((ViewGroup.MarginLayoutParams) layoutParams);
                BaseTransientBottomBar<?> baseTransientBottomBar = this.f17731a;
                if (baseTransientBottomBar != null) {
                    baseTransientBottomBar.f0();
                }
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            View.OnTouchListener onTouchListener;
            if (onClickListener != null) {
                onTouchListener = null;
            } else {
                onTouchListener = f17730l;
            }
            setOnTouchListener(onTouchListener);
            super.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        if (viewGroup != null) {
            if (view != null) {
                if (aVar != null) {
                    this.f17689g = viewGroup;
                    this.f17692j = aVar;
                    this.f17690h = context;
                    com.google.android.material.internal.s.a(context);
                    s sVar = (s) LayoutInflater.from(context).inflate(G(), viewGroup, false);
                    this.f17691i = sVar;
                    sVar.setBaseTransientBottomBar(this);
                    if (view instanceof SnackbarContentLayout) {
                        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
                        snackbarContentLayout.c(sVar.getActionTextColorAlpha());
                        snackbarContentLayout.setMaxInlineActionWidth(sVar.getMaxInlineActionWidth());
                    }
                    sVar.addView(view);
                    g1.r0(sVar, 1);
                    g1.A0(sVar, 1);
                    g1.y0(sVar, true);
                    g1.D0(sVar, new j());
                    g1.p0(sVar, new k());
                    this.f17706x = (AccessibilityManager) context.getSystemService("accessibility");
                    int i10 = R$attr.motionDurationLong2;
                    this.f17685c = gb.a.f(context, i10, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
                    this.f17683a = gb.a.f(context, i10, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);
                    this.f17684b = gb.a.f(context, R$attr.motionDurationMedium1, 75);
                    int i11 = R$attr.motionEasingEmphasizedInterpolator;
                    this.f17686d = gb.a.g(context, i11, A);
                    this.f17688f = gb.a.g(context, i11, B);
                    this.f17687e = gb.a.g(context, i11, f17682z);
                    return;
                }
                throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
            }
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
    }

    private ValueAnimator A(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f17686d);
        ofFloat.addUpdateListener(new b());
        return ofFloat;
    }

    private ValueAnimator F(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f17688f);
        ofFloat.addUpdateListener(new c());
        return ofFloat;
    }

    private int H() {
        int height = this.f17691i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f17691i.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int I() {
        int[] iArr = new int[2];
        this.f17691i.getLocationOnScreen(iArr);
        return iArr[1] + this.f17691i.getHeight();
    }

    private boolean N() {
        ViewGroup.LayoutParams layoutParams = this.f17691i.getLayoutParams();
        if ((layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior)) {
            return true;
        }
        return false;
    }

    private void T() {
        this.f17700r = v();
        f0();
    }

    private void V(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f17705w;
        if (swipeDismissBehavior == null) {
            swipeDismissBehavior = E();
        }
        if (swipeDismissBehavior instanceof Behavior) {
            ((Behavior) swipeDismissBehavior).m(this);
        }
        swipeDismissBehavior.h(new n());
        fVar.o(swipeDismissBehavior);
        if (B() == null) {
            fVar.f4388g = 80;
        }
    }

    private boolean X() {
        if (this.f17701s > 0 && !this.f17694l && N()) {
            return true;
        }
        return false;
    }

    private void a0() {
        if (W()) {
            t();
            return;
        }
        if (this.f17691i.getParent() != null) {
            this.f17691i.setVisibility(0);
        }
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        ValueAnimator A2 = A(0.0f, 1.0f);
        ValueAnimator F2 = F(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(A2, F2);
        animatorSet.setDuration(this.f17683a);
        animatorSet.addListener(new p());
        animatorSet.start();
    }

    private void c0(int i10) {
        ValueAnimator A2 = A(1.0f, 0.0f);
        A2.setDuration(this.f17684b);
        A2.addListener(new a(i10));
        A2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        int H = H();
        if (D) {
            g1.a0(this.f17691i, H);
        } else {
            this.f17691i.setTranslationY(H);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(H, 0);
        valueAnimator.setInterpolator(this.f17687e);
        valueAnimator.setDuration(this.f17685c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e(H));
        valueAnimator.start();
    }

    private void e0(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, H());
        valueAnimator.setInterpolator(this.f17687e);
        valueAnimator.setDuration(this.f17685c);
        valueAnimator.addListener(new f(i10));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0() {
        int i10;
        boolean z10;
        ViewGroup.LayoutParams layoutParams = this.f17691i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(F, "Unable to update margins because layout params are not MarginLayoutParams");
        } else if (this.f17691i.f17740j == null) {
            Log.w(F, "Unable to update margins because original view margins are not set");
        } else if (this.f17691i.getParent() == null) {
        } else {
            if (B() != null) {
                i10 = this.f17700r;
            } else {
                i10 = this.f17697o;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i11 = this.f17691i.f17740j.bottom + i10;
            int i12 = this.f17691i.f17740j.left + this.f17698p;
            int i13 = this.f17691i.f17740j.right + this.f17699q;
            int i14 = this.f17691i.f17740j.top;
            if (marginLayoutParams.bottomMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13 && marginLayoutParams.topMargin == i14) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                marginLayoutParams.bottomMargin = i11;
                marginLayoutParams.leftMargin = i12;
                marginLayoutParams.rightMargin = i13;
                marginLayoutParams.topMargin = i14;
                this.f17691i.requestLayout();
            }
            if ((z10 || this.f17702t != this.f17701s) && Build.VERSION.SDK_INT >= 29 && X()) {
                this.f17691i.removeCallbacks(this.f17696n);
                this.f17691i.post(this.f17696n);
            }
        }
    }

    private void u(int i10) {
        if (this.f17691i.getAnimationMode() == 1) {
            c0(i10);
        } else {
            e0(i10);
        }
    }

    private int v() {
        if (B() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        B().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f17689g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f17689g.getHeight()) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable w(int i10, Resources resources) {
        float dimension = resources.getDimension(R$dimen.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static kb.g x(int i10, kb.k kVar) {
        kb.g gVar = new kb.g(kVar);
        gVar.b0(ColorStateList.valueOf(i10));
        return gVar;
    }

    public View B() {
        return null;
    }

    public Context C() {
        return this.f17690h;
    }

    public int D() {
        return this.f17693k;
    }

    protected SwipeDismissBehavior<? extends View> E() {
        return new Behavior();
    }

    protected int G() {
        if (J()) {
            return R$layout.mtrl_layout_snackbar;
        }
        return R$layout.design_layout_snackbar;
    }

    protected boolean J() {
        TypedArray obtainStyledAttributes = this.f17690h.obtainStyledAttributes(E);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        if (resourceId == -1) {
            return false;
        }
        return true;
    }

    final void K(int i10) {
        if (W() && this.f17691i.getVisibility() == 0) {
            u(i10);
        } else {
            R(i10);
        }
    }

    public boolean L() {
        return com.google.android.material.snackbar.d.c().e(this.f17707y);
    }

    public boolean M() {
        return com.google.android.material.snackbar.d.c().f(this.f17707y);
    }

    void O() {
        WindowInsets rootWindowInsets;
        Insets mandatorySystemGestureInsets;
        int i10;
        if (Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = this.f17691i.getRootWindowInsets()) != null) {
            mandatorySystemGestureInsets = rootWindowInsets.getMandatorySystemGestureInsets();
            i10 = mandatorySystemGestureInsets.bottom;
            this.f17701s = i10;
            f0();
        }
    }

    void P() {
        if (M()) {
            C.post(new m());
        }
    }

    void Q() {
        if (this.f17703u) {
            a0();
            this.f17703u = false;
        }
    }

    void R(int i10) {
        com.google.android.material.snackbar.d.c().i(this.f17707y);
        List<q<B>> list = this.f17704v;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f17704v.get(size).a(this, i10);
            }
        }
        ViewParent parent = this.f17691i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f17691i);
        }
    }

    void S() {
        com.google.android.material.snackbar.d.c().j(this.f17707y);
        List<q<B>> list = this.f17704v;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f17704v.get(size).b(this);
            }
        }
    }

    public B U(int i10) {
        this.f17693k = i10;
        return this;
    }

    boolean W() {
        AccessibilityManager accessibilityManager = this.f17706x;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        if (enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty()) {
            return true;
        }
        return false;
    }

    public void Y() {
        com.google.android.material.snackbar.d.c().n(D(), this.f17707y);
    }

    final void Z() {
        if (this.f17691i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f17691i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                V((CoordinatorLayout.f) layoutParams);
            }
            this.f17691i.c(this.f17689g);
            T();
            this.f17691i.setVisibility(4);
        }
        if (g1.T(this.f17691i)) {
            a0();
        } else {
            this.f17703u = true;
        }
    }

    public B s(q<B> qVar) {
        if (qVar == null) {
            return this;
        }
        if (this.f17704v == null) {
            this.f17704v = new ArrayList();
        }
        this.f17704v.add(qVar);
        return this;
    }

    void t() {
        this.f17691i.post(new o());
    }

    public void y() {
        z(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void z(int i10) {
        com.google.android.material.snackbar.d.c().b(this.f17707y, i10);
    }

    /* loaded from: classes3.dex */
    public static abstract class q<B> {
        public void b(B b10) {
        }

        public void a(B b10, int i10) {
        }
    }
}
