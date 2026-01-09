package com.google.android.material.navigation;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.v1;
import androidx.core.view.accessibility.y;
import androidx.core.view.e1;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$string;
/* compiled from: NavigationBarItemView.java */
/* loaded from: classes3.dex */
public abstract class a extends FrameLayout implements n.a {
    private static final int[] E = {16842912};
    private static final d F = new d(null);
    private static final d G = new e(null);
    private int A;
    private boolean B;
    private int C;
    private ua.a D;

    /* renamed from: a  reason: collision with root package name */
    private boolean f17540a;

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f17541b;

    /* renamed from: c  reason: collision with root package name */
    Drawable f17542c;

    /* renamed from: d  reason: collision with root package name */
    private int f17543d;

    /* renamed from: e  reason: collision with root package name */
    private int f17544e;

    /* renamed from: f  reason: collision with root package name */
    private float f17545f;

    /* renamed from: g  reason: collision with root package name */
    private float f17546g;

    /* renamed from: h  reason: collision with root package name */
    private float f17547h;

    /* renamed from: i  reason: collision with root package name */
    private int f17548i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f17549j;

    /* renamed from: k  reason: collision with root package name */
    private final FrameLayout f17550k;

    /* renamed from: l  reason: collision with root package name */
    private final View f17551l;

    /* renamed from: m  reason: collision with root package name */
    private final ImageView f17552m;

    /* renamed from: n  reason: collision with root package name */
    private final ViewGroup f17553n;

    /* renamed from: o  reason: collision with root package name */
    private final TextView f17554o;

    /* renamed from: p  reason: collision with root package name */
    private final TextView f17555p;

    /* renamed from: q  reason: collision with root package name */
    private int f17556q;

    /* renamed from: r  reason: collision with root package name */
    private i f17557r;

    /* renamed from: s  reason: collision with root package name */
    private ColorStateList f17558s;

    /* renamed from: t  reason: collision with root package name */
    private Drawable f17559t;

    /* renamed from: u  reason: collision with root package name */
    private Drawable f17560u;

    /* renamed from: v  reason: collision with root package name */
    private ValueAnimator f17561v;

    /* renamed from: w  reason: collision with root package name */
    private d f17562w;

    /* renamed from: x  reason: collision with root package name */
    private float f17563x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f17564y;

    /* renamed from: z  reason: collision with root package name */
    private int f17565z;

    /* compiled from: NavigationBarItemView.java */
    /* renamed from: com.google.android.material.navigation.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    class View$OnLayoutChangeListenerC0334a implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC0334a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (a.this.f17552m.getVisibility() == 0) {
                a aVar = a.this;
                aVar.w(aVar.f17552m);
            }
        }
    }

    /* compiled from: NavigationBarItemView.java */
    /* loaded from: classes3.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f17567a;

        b(int i10) {
            this.f17567a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.x(this.f17567a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NavigationBarItemView.java */
    /* loaded from: classes3.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f17569a;

        c(float f10) {
            this.f17569a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.q(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f17569a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NavigationBarItemView.java */
    /* loaded from: classes3.dex */
    public static class d {
        private d() {
        }

        /* synthetic */ d(View$OnLayoutChangeListenerC0334a view$OnLayoutChangeListenerC0334a) {
            this();
        }

        protected float a(float f10, float f11) {
            float f12;
            float f13;
            int i10 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
            if (i10 == 0) {
                f12 = 0.8f;
            } else {
                f12 = 0.0f;
            }
            if (i10 == 0) {
                f13 = 1.0f;
            } else {
                f13 = 0.2f;
            }
            return ta.a.b(0.0f, 1.0f, f12, f13, f10);
        }

        protected float b(float f10, float f11) {
            return ta.a.a(0.4f, 1.0f, f10);
        }

        protected float c(float f10, float f11) {
            return 1.0f;
        }

        public void d(float f10, float f11, View view) {
            view.setScaleX(b(f10, f11));
            view.setScaleY(c(f10, f11));
            view.setAlpha(a(f10, f11));
        }
    }

    /* compiled from: NavigationBarItemView.java */
    /* loaded from: classes3.dex */
    private static class e extends d {
        private e() {
            super(null);
        }

        @Override // com.google.android.material.navigation.a.d
        protected float c(float f10, float f11) {
            return b(f10, f11);
        }

        /* synthetic */ e(View$OnLayoutChangeListenerC0334a view$OnLayoutChangeListenerC0334a) {
            this();
        }
    }

    public a(Context context) {
        super(context);
        this.f17540a = false;
        this.f17556q = -1;
        this.f17562w = F;
        this.f17563x = 0.0f;
        this.f17564y = false;
        this.f17565z = 0;
        this.A = 0;
        this.B = false;
        this.C = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f17550k = (FrameLayout) findViewById(R$id.navigation_bar_item_icon_container);
        this.f17551l = findViewById(R$id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(R$id.navigation_bar_item_icon_view);
        this.f17552m = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.navigation_bar_item_labels_group);
        this.f17553n = viewGroup;
        TextView textView = (TextView) findViewById(R$id.navigation_bar_item_small_label_view);
        this.f17554o = textView;
        TextView textView2 = (TextView) findViewById(R$id.navigation_bar_item_large_label_view);
        this.f17555p = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f17543d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f17544e = viewGroup.getPaddingBottom();
        g1.A0(textView, 2);
        g1.A0(textView2, 2);
        setFocusable(true);
        g(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC0334a());
        }
    }

    private void g(float f10, float f11) {
        this.f17545f = f10 - f11;
        this.f17546g = (f11 * 1.0f) / f10;
        this.f17547h = (f10 * 1.0f) / f11;
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f17550k;
        if (frameLayout == null) {
            return this.f17552m;
        }
        return frameLayout;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < indexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof a) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        int i10;
        ua.a aVar = this.D;
        if (aVar != null) {
            i10 = aVar.getMinimumHeight() / 2;
        } else {
            i10 = 0;
        }
        return Math.max(i10, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + this.f17552m.getMeasuredWidth() + i10;
    }

    private int getSuggestedIconWidth() {
        int minimumWidth;
        ua.a aVar = this.D;
        if (aVar == null) {
            minimumWidth = 0;
        } else {
            minimumWidth = aVar.getMinimumWidth() - this.D.i();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f17552m.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    private static Drawable i(ColorStateList colorStateList) {
        return new RippleDrawable(ib.b.a(colorStateList), null, null);
    }

    private FrameLayout j(View view) {
        ImageView imageView = this.f17552m;
        if (view != imageView || !ua.c.f53580a) {
            return null;
        }
        return (FrameLayout) imageView.getParent();
    }

    private boolean k() {
        if (this.D != null) {
            return true;
        }
        return false;
    }

    private boolean l() {
        if (this.B && this.f17548i == 2) {
            return true;
        }
        return false;
    }

    private void m(float f10) {
        if (this.f17564y && this.f17540a && g1.S(this)) {
            ValueAnimator valueAnimator = this.f17561v;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f17561v = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f17563x, f10);
            this.f17561v = ofFloat;
            ofFloat.addUpdateListener(new c(f10));
            this.f17561v.setInterpolator(gb.a.g(getContext(), R$attr.motionEasingEmphasizedInterpolator, ta.a.f52952b));
            this.f17561v.setDuration(gb.a.f(getContext(), R$attr.motionDurationLong2, getResources().getInteger(R$integer.material_motion_duration_long_1)));
            this.f17561v.start();
            return;
        }
        q(f10, f10);
    }

    private void n() {
        i iVar = this.f17557r;
        if (iVar != null) {
            setChecked(iVar.isChecked());
        }
    }

    private void o() {
        Drawable drawable = this.f17542c;
        RippleDrawable rippleDrawable = null;
        boolean z10 = true;
        if (this.f17541b != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f17564y && getActiveIndicatorDrawable() != null && this.f17550k != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(ib.b.d(this.f17541b), null, activeIndicatorDrawable);
                z10 = false;
            } else if (drawable == null) {
                drawable = i(this.f17541b);
            }
        }
        FrameLayout frameLayout = this.f17550k;
        if (frameLayout != null) {
            g1.t0(frameLayout, rippleDrawable);
        }
        g1.t0(this, drawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(float f10, float f11) {
        View view = this.f17551l;
        if (view != null) {
            this.f17562w.d(f10, f11, view);
        }
        this.f17563x = f10;
    }

    private static void r(TextView textView, int i10) {
        androidx.core.widget.n.o(textView, i10);
        int h10 = hb.c.h(textView.getContext(), i10, 0);
        if (h10 != 0) {
            textView.setTextSize(0, h10);
        }
    }

    private static void s(View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    private static void t(View view, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i10;
        layoutParams.gravity = i11;
        view.setLayoutParams(layoutParams);
    }

    private void u(View view) {
        if (k() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            ua.c.a(this.D, view, j(view));
        }
    }

    private void v(View view) {
        if (!k()) {
            return;
        }
        if (view != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ua.c.d(this.D, view);
        }
        this.D = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(View view) {
        if (!k()) {
            return;
        }
        ua.c.e(this.D, view, j(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i10) {
        int i11;
        if (this.f17551l == null) {
            return;
        }
        int min = Math.min(this.f17565z, i10 - (this.C * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f17551l.getLayoutParams();
        if (l()) {
            i11 = min;
        } else {
            i11 = this.A;
        }
        layoutParams.height = i11;
        layoutParams.width = min;
        this.f17551l.setLayoutParams(layoutParams);
    }

    private void y() {
        if (l()) {
            this.f17562w = G;
        } else {
            this.f17562w = F;
        }
    }

    private static void z(View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(i iVar, int i10) {
        CharSequence title;
        int i11;
        this.f17557r = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitle());
        setId(iVar.getItemId());
        if (!TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(iVar.getContentDescription());
        }
        if (!TextUtils.isEmpty(iVar.getTooltipText())) {
            title = iVar.getTooltipText();
        } else {
            title = iVar.getTitle();
        }
        v1.a(this, title);
        if (iVar.isVisible()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        setVisibility(i11);
        this.f17540a = true;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f17550k;
        if (frameLayout != null && this.f17564y) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f17551l;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public ua.a getBadge() {
        return this.D;
    }

    protected int getItemBackgroundResId() {
        return R$drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f17557r;
    }

    protected int getItemDefaultMarginResId() {
        return R$dimen.mtrl_navigation_bar_item_default_margin;
    }

    protected abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f17556q;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f17553n.getLayoutParams();
        return getSuggestedIconHeight() + layoutParams.topMargin + this.f17553n.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f17553n.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f17553n.getMeasuredWidth() + layoutParams.rightMargin);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        p();
        this.f17557r = null;
        this.f17563x = 0.0f;
        this.f17540a = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        i iVar = this.f17557r;
        if (iVar != null && iVar.isCheckable() && this.f17557r.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, E);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ua.a aVar = this.D;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.f17557r.getTitle();
            if (!TextUtils.isEmpty(this.f17557r.getContentDescription())) {
                title = this.f17557r.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.D.g()));
        }
        y F0 = y.F0(accessibilityNodeInfo);
        F0.e0(y.c.a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            F0.c0(false);
            F0.T(y.a.f4819i);
        }
        F0.t0(getResources().getString(R$string.item_view_role_description));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new b(i10));
    }

    void p() {
        v(this.f17552m);
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f17551l;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        o();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        int i10;
        this.f17564y = z10;
        o();
        View view = this.f17551l;
        if (view != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            view.setVisibility(i10);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i10) {
        this.A = i10;
        x(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(int i10) {
        this.C = i10;
        x(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.B = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.f17565z = i10;
        x(getWidth());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBadge(ua.a aVar) {
        if (this.D == aVar) {
            return;
        }
        if (k() && this.f17552m != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            v(this.f17552m);
        }
        this.D = aVar;
        ImageView imageView = this.f17552m;
        if (imageView != null) {
            u(imageView);
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    public void setChecked(boolean z10) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        float f10;
        this.f17555p.setPivotX(textView.getWidth() / 2);
        this.f17555p.setPivotY(textView2.getBaseline());
        this.f17554o.setPivotX(textView3.getWidth() / 2);
        this.f17554o.setPivotY(textView4.getBaseline());
        if (z10) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        m(f10);
        int i10 = this.f17548i;
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        t(getIconOrContainer(), this.f17543d, 17);
                        this.f17555p.setVisibility(8);
                        this.f17554o.setVisibility(8);
                    }
                } else {
                    z(this.f17553n, this.f17544e);
                    if (z10) {
                        t(getIconOrContainer(), (int) (this.f17543d + this.f17545f), 49);
                        s(this.f17555p, 1.0f, 1.0f, 0);
                        TextView textView5 = this.f17554o;
                        float f11 = this.f17546g;
                        s(textView5, f11, f11, 4);
                    } else {
                        t(getIconOrContainer(), this.f17543d, 49);
                        TextView textView6 = this.f17555p;
                        float f12 = this.f17547h;
                        s(textView6, f12, f12, 4);
                        s(this.f17554o, 1.0f, 1.0f, 0);
                    }
                }
            } else {
                if (z10) {
                    t(getIconOrContainer(), this.f17543d, 49);
                    z(this.f17553n, this.f17544e);
                    this.f17555p.setVisibility(0);
                } else {
                    t(getIconOrContainer(), this.f17543d, 17);
                    z(this.f17553n, 0);
                    this.f17555p.setVisibility(4);
                }
                this.f17554o.setVisibility(4);
            }
        } else if (this.f17549j) {
            if (z10) {
                t(getIconOrContainer(), this.f17543d, 49);
                z(this.f17553n, this.f17544e);
                this.f17555p.setVisibility(0);
            } else {
                t(getIconOrContainer(), this.f17543d, 17);
                z(this.f17553n, 0);
                this.f17555p.setVisibility(4);
            }
            this.f17554o.setVisibility(4);
        } else {
            z(this.f17553n, this.f17544e);
            if (z10) {
                t(getIconOrContainer(), (int) (this.f17543d + this.f17545f), 49);
                s(this.f17555p, 1.0f, 1.0f, 0);
                TextView textView7 = this.f17554o;
                float f13 = this.f17546g;
                s(textView7, f13, f13, 4);
            } else {
                t(getIconOrContainer(), this.f17543d, 49);
                TextView textView8 = this.f17555p;
                float f14 = this.f17547h;
                s(textView8, f14, f14, 4);
                s(this.f17554o, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f17554o.setEnabled(z10);
        this.f17555p.setEnabled(z10);
        this.f17552m.setEnabled(z10);
        if (z10) {
            g1.F0(this, e1.b(getContext(), 1002));
        } else {
            g1.F0(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f17559t) {
            return;
        }
        this.f17559t = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            this.f17560u = drawable;
            ColorStateList colorStateList = this.f17558s;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            }
        }
        this.f17552m.setImageDrawable(drawable);
    }

    public void setIconSize(int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f17552m.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        this.f17552m.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f17558s = colorStateList;
        if (this.f17557r != null && (drawable = this.f17560u) != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            this.f17560u.invalidateSelf();
        }
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : androidx.core.content.b.getDrawable(getContext(), i10));
    }

    public void setItemPaddingBottom(int i10) {
        if (this.f17544e != i10) {
            this.f17544e = i10;
            n();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.f17543d != i10) {
            this.f17543d = i10;
            n();
        }
    }

    public void setItemPosition(int i10) {
        this.f17556q = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f17541b = colorStateList;
        o();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f17548i != i10) {
            this.f17548i = i10;
            y();
            x(getWidth());
            n();
        }
    }

    public void setShifting(boolean z10) {
        if (this.f17549j != z10) {
            this.f17549j = z10;
            n();
        }
    }

    public void setTextAppearanceActive(int i10) {
        r(this.f17555p, i10);
        g(this.f17554o.getTextSize(), this.f17555p.getTextSize());
        TextView textView = this.f17555p;
        textView.setTypeface(textView.getTypeface(), 1);
    }

    public void setTextAppearanceInactive(int i10) {
        r(this.f17554o, i10);
        g(this.f17554o.getTextSize(), this.f17555p.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f17554o.setTextColor(colorStateList);
            this.f17555p.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f17554o.setText(charSequence);
        this.f17555p.setText(charSequence);
        i iVar = this.f17557r;
        if (iVar == null || TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        i iVar2 = this.f17557r;
        if (iVar2 != null && !TextUtils.isEmpty(iVar2.getTooltipText())) {
            charSequence = this.f17557r.getTooltipText();
        }
        v1.a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f17542c = drawable;
        o();
    }
}
