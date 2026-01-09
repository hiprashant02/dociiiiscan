package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.v1;
import androidx.core.view.a0;
import androidx.core.view.accessibility.y;
import androidx.core.view.e1;
import androidx.core.view.g1;
import androidx.core.widget.n;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R$attr;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.internal.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
@ViewPager.e
/* loaded from: classes3.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: a0  reason: collision with root package name */
    private static final int f17763a0 = R$style.Widget_Design_TabLayout;

    /* renamed from: b0  reason: collision with root package name */
    private static final androidx.core.util.f<g> f17764b0 = new androidx.core.util.h(16);
    int A;
    int B;
    int C;
    int D;
    boolean E;
    boolean F;
    int G;
    int H;
    boolean I;
    private com.google.android.material.tabs.c J;
    private final TimeInterpolator K;
    private c L;
    private final ArrayList<c> M;
    private c N;
    private ValueAnimator O;
    ViewPager P;
    private androidx.viewpager.widget.a Q;
    private DataSetObserver R;
    private h S;
    private b T;
    private boolean U;
    private int V;
    private final androidx.core.util.f<i> W;

    /* renamed from: a  reason: collision with root package name */
    int f17765a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<g> f17766b;

    /* renamed from: c  reason: collision with root package name */
    private g f17767c;

    /* renamed from: d  reason: collision with root package name */
    final f f17768d;

    /* renamed from: e  reason: collision with root package name */
    int f17769e;

    /* renamed from: f  reason: collision with root package name */
    int f17770f;

    /* renamed from: g  reason: collision with root package name */
    int f17771g;

    /* renamed from: h  reason: collision with root package name */
    int f17772h;

    /* renamed from: i  reason: collision with root package name */
    private final int f17773i;

    /* renamed from: j  reason: collision with root package name */
    private final int f17774j;

    /* renamed from: k  reason: collision with root package name */
    private int f17775k;

    /* renamed from: l  reason: collision with root package name */
    ColorStateList f17776l;

    /* renamed from: m  reason: collision with root package name */
    ColorStateList f17777m;

    /* renamed from: n  reason: collision with root package name */
    ColorStateList f17778n;

    /* renamed from: o  reason: collision with root package name */
    Drawable f17779o;

    /* renamed from: p  reason: collision with root package name */
    private int f17780p;

    /* renamed from: q  reason: collision with root package name */
    PorterDuff.Mode f17781q;

    /* renamed from: r  reason: collision with root package name */
    float f17782r;

    /* renamed from: s  reason: collision with root package name */
    float f17783s;

    /* renamed from: t  reason: collision with root package name */
    float f17784t;

    /* renamed from: u  reason: collision with root package name */
    final int f17785u;

    /* renamed from: v  reason: collision with root package name */
    int f17786v;

    /* renamed from: w  reason: collision with root package name */
    private final int f17787w;

    /* renamed from: x  reason: collision with root package name */
    private final int f17788x;

    /* renamed from: y  reason: collision with root package name */
    private final int f17789y;

    /* renamed from: z  reason: collision with root package name */
    private int f17790z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class b implements ViewPager.i {

        /* renamed from: a  reason: collision with root package name */
        private boolean f17792a;

        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.P == viewPager) {
                tabLayout.M(aVar2, this.f17792a);
            }
        }

        void b(boolean z10) {
            this.f17792a = z10;
        }
    }

    @Deprecated
    /* loaded from: classes3.dex */
    public interface c<T extends g> {
        void onTabReselected(T t10);

        void onTabSelected(T t10);

        void onTabUnselected(T t10);
    }

    /* loaded from: classes3.dex */
    public interface d extends c<g> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.F();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.F();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class f extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        ValueAnimator f17795a;

        /* renamed from: b  reason: collision with root package name */
        private int f17796b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f17798a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ View f17799b;

            a(View view, View view2) {
                this.f17798a = view;
                this.f17799b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.this.j(this.f17798a, this.f17799b, valueAnimator.getAnimatedFraction());
            }
        }

        f(Context context) {
            super(context);
            this.f17796b = -1;
            setWillNotDraw(false);
        }

        private void e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f17765a == -1) {
                tabLayout.f17765a = tabLayout.getSelectedTabPosition();
            }
            f(TabLayout.this.f17765a);
        }

        private void f(int i10) {
            if (TabLayout.this.V != 0 && (TabLayout.this.getTabSelectedIndicator().getBounds().left != -1 || TabLayout.this.getTabSelectedIndicator().getBounds().right != -1)) {
                return;
            }
            View childAt = getChildAt(i10);
            com.google.android.material.tabs.c cVar = TabLayout.this.J;
            TabLayout tabLayout = TabLayout.this;
            cVar.c(tabLayout, childAt, tabLayout.f17779o);
            TabLayout.this.f17765a = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            f(TabLayout.this.getSelectedTabPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(View view, View view2, float f10) {
            boolean z10;
            if (view != null && view.getWidth() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                com.google.android.material.tabs.c cVar = TabLayout.this.J;
                TabLayout tabLayout = TabLayout.this;
                cVar.d(tabLayout, view, view2, f10, tabLayout.f17779o);
            } else {
                Drawable drawable = TabLayout.this.f17779o;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f17779o.getBounds().bottom);
            }
            g1.g0(this);
        }

        private void k(boolean z10, int i10, int i11) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f17765a == i10) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i10);
            if (childAt2 == null) {
                g();
                return;
            }
            TabLayout.this.f17765a = i10;
            a aVar = new a(childAt, childAt2);
            if (z10) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f17795a = valueAnimator;
                valueAnimator.setInterpolator(TabLayout.this.K);
                valueAnimator.setDuration(i11);
                valueAnimator.setFloatValues(0.0f, 1.0f);
                valueAnimator.addUpdateListener(aVar);
                valueAnimator.start();
                return;
            }
            this.f17795a.removeAllUpdateListeners();
            this.f17795a.addUpdateListener(aVar);
        }

        void c(int i10, int i11) {
            ValueAnimator valueAnimator = this.f17795a;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f17765a != i10) {
                this.f17795a.cancel();
            }
            k(true, i10, i11);
        }

        boolean d() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height;
            int height2 = TabLayout.this.f17779o.getBounds().height();
            if (height2 < 0) {
                height2 = TabLayout.this.f17779o.getIntrinsicHeight();
            }
            int i10 = TabLayout.this.C;
            if (i10 != 0) {
                if (i10 != 1) {
                    height = 0;
                    if (i10 != 2) {
                        if (i10 != 3) {
                            height2 = 0;
                        } else {
                            height2 = getHeight();
                        }
                    }
                } else {
                    height = (getHeight() - height2) / 2;
                    height2 = (getHeight() + height2) / 2;
                }
            } else {
                height = getHeight() - height2;
                height2 = getHeight();
            }
            if (TabLayout.this.f17779o.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f17779o.getBounds();
                TabLayout.this.f17779o.setBounds(bounds.left, height, bounds.right, height2);
                TabLayout.this.f17779o.draw(canvas);
            }
            super.draw(canvas);
        }

        void h(int i10, float f10) {
            TabLayout.this.f17765a = Math.round(i10 + f10);
            ValueAnimator valueAnimator = this.f17795a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f17795a.cancel();
            }
            j(getChildAt(i10), getChildAt(i10 + 1), f10);
        }

        void i(int i10) {
            Rect bounds = TabLayout.this.f17779o.getBounds();
            TabLayout.this.f17779o.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f17795a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                k(false, TabLayout.this.getSelectedTabPosition(), -1);
            } else {
                e();
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.A == 1 || tabLayout.D == 2) {
                int childCount = getChildCount();
                int i12 = 0;
                for (int i13 = 0; i13 < childCount; i13++) {
                    View childAt = getChildAt(i13);
                    if (childAt.getVisibility() == 0) {
                        i12 = Math.max(i12, childAt.getMeasuredWidth());
                    }
                }
                if (i12 <= 0) {
                    return;
                }
                if (i12 * childCount <= getMeasuredWidth() - (((int) u.b(getContext(), 16)) * 2)) {
                    boolean z11 = false;
                    for (int i14 = 0; i14 < childCount; i14++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i14).getLayoutParams();
                        if (layoutParams.width != i12 || layoutParams.weight != 0.0f) {
                            layoutParams.width = i12;
                            layoutParams.weight = 0.0f;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.A = 0;
                    tabLayout2.U(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i10) {
            super.onRtlPropertiesChanged(i10);
        }
    }

    /* loaded from: classes3.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        private Object f17801a;

        /* renamed from: b  reason: collision with root package name */
        private Drawable f17802b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f17803c;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f17804d;

        /* renamed from: f  reason: collision with root package name */
        private View f17806f;

        /* renamed from: h  reason: collision with root package name */
        public TabLayout f17808h;

        /* renamed from: i  reason: collision with root package name */
        public i f17809i;

        /* renamed from: e  reason: collision with root package name */
        private int f17805e = -1;

        /* renamed from: g  reason: collision with root package name */
        private int f17807g = 1;

        /* renamed from: j  reason: collision with root package name */
        private int f17810j = -1;

        public View e() {
            return this.f17806f;
        }

        public Drawable f() {
            return this.f17802b;
        }

        public int g() {
            return this.f17805e;
        }

        public int h() {
            return this.f17807g;
        }

        public CharSequence i() {
            return this.f17803c;
        }

        public boolean j() {
            TabLayout tabLayout = this.f17808h;
            if (tabLayout != null) {
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                if (selectedTabPosition != -1 && selectedTabPosition == this.f17805e) {
                    return true;
                }
                return false;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void k() {
            this.f17808h = null;
            this.f17809i = null;
            this.f17801a = null;
            this.f17802b = null;
            this.f17810j = -1;
            this.f17803c = null;
            this.f17804d = null;
            this.f17805e = -1;
            this.f17806f = null;
        }

        public void l() {
            TabLayout tabLayout = this.f17808h;
            if (tabLayout != null) {
                tabLayout.K(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public g m(CharSequence charSequence) {
            this.f17804d = charSequence;
            t();
            return this;
        }

        public g n(int i10) {
            return o(LayoutInflater.from(this.f17809i.getContext()).inflate(i10, (ViewGroup) this.f17809i, false));
        }

        public g o(View view) {
            this.f17806f = view;
            t();
            return this;
        }

        public g p(Drawable drawable) {
            this.f17802b = drawable;
            TabLayout tabLayout = this.f17808h;
            if (tabLayout.A == 1 || tabLayout.D == 2) {
                tabLayout.U(true);
            }
            t();
            if (ua.c.f53580a && this.f17809i.l() && this.f17809i.f17818e.isVisible()) {
                this.f17809i.invalidate();
            }
            return this;
        }

        void q(int i10) {
            this.f17805e = i10;
        }

        public g r(int i10) {
            TabLayout tabLayout = this.f17808h;
            if (tabLayout != null) {
                return s(tabLayout.getResources().getText(i10));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public g s(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f17804d) && !TextUtils.isEmpty(charSequence)) {
                this.f17809i.setContentDescription(charSequence);
            }
            this.f17803c = charSequence;
            t();
            return this;
        }

        void t() {
            i iVar = this.f17809i;
            if (iVar != null) {
                iVar.t();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class h implements ViewPager.j {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<TabLayout> f17811a;

        /* renamed from: b  reason: collision with root package name */
        private int f17812b;

        /* renamed from: c  reason: collision with root package name */
        private int f17813c;

        public h(TabLayout tabLayout) {
            this.f17811a = new WeakReference<>(tabLayout);
        }

        void a() {
            this.f17813c = 0;
            this.f17812b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
            this.f17812b = this.f17813c;
            this.f17813c = i10;
            TabLayout tabLayout = this.f17811a.get();
            if (tabLayout != null) {
                tabLayout.V(this.f17813c);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
            boolean z10;
            boolean z11;
            TabLayout tabLayout = this.f17811a.get();
            if (tabLayout != null) {
                int i12 = this.f17813c;
                if (i12 == 2 && this.f17812b != 1) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (i12 == 2 && this.f17812b == 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                tabLayout.P(i10, f10, z10, z11, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            boolean z10;
            TabLayout tabLayout = this.f17811a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i10 && i10 < tabLayout.getTabCount()) {
                int i11 = this.f17813c;
                if (i11 != 0 && (i11 != 2 || this.f17812b != 0)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                tabLayout.L(tabLayout.B(i10), z10);
            }
        }
    }

    /* loaded from: classes3.dex */
    public final class i extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        private g f17814a;

        /* renamed from: b  reason: collision with root package name */
        private TextView f17815b;

        /* renamed from: c  reason: collision with root package name */
        private ImageView f17816c;

        /* renamed from: d  reason: collision with root package name */
        private View f17817d;

        /* renamed from: e  reason: collision with root package name */
        private ua.a f17818e;

        /* renamed from: f  reason: collision with root package name */
        private View f17819f;

        /* renamed from: g  reason: collision with root package name */
        private TextView f17820g;

        /* renamed from: h  reason: collision with root package name */
        private ImageView f17821h;

        /* renamed from: i  reason: collision with root package name */
        private Drawable f17822i;

        /* renamed from: j  reason: collision with root package name */
        private int f17823j;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public class a implements View.OnLayoutChangeListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f17825a;

            a(View view) {
                this.f17825a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                if (this.f17825a.getVisibility() == 0) {
                    i.this.s(this.f17825a);
                }
            }
        }

        public i(Context context) {
            super(context);
            this.f17823j = 2;
            u(context);
            g1.E0(this, TabLayout.this.f17769e, TabLayout.this.f17770f, TabLayout.this.f17771g, TabLayout.this.f17772h);
            setGravity(17);
            setOrientation(!TabLayout.this.E ? 1 : 0);
            setClickable(true);
            g1.F0(this, e1.b(getContext(), 1002));
        }

        private void f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new a(view));
        }

        private float g(Layout layout, int i10, float f10) {
            return layout.getLineWidth(i10) * (f10 / layout.getPaint().getTextSize());
        }

        private ua.a getBadge() {
            return this.f17818e;
        }

        private ua.a getOrCreateBadge() {
            if (this.f17818e == null) {
                this.f17818e = ua.a.c(getContext());
            }
            r();
            ua.a aVar = this.f17818e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        private void h(boolean z10) {
            setClipChildren(z10);
            setClipToPadding(z10);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z10);
                viewGroup.setClipToPadding(z10);
            }
        }

        private FrameLayout i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Canvas canvas) {
            Drawable drawable = this.f17822i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f17822i.draw(canvas);
            }
        }

        private FrameLayout k(View view) {
            if ((view != this.f17816c && view != this.f17815b) || !ua.c.f53580a) {
                return null;
            }
            return (FrameLayout) view.getParent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean l() {
            if (this.f17818e != null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void m() {
            FrameLayout frameLayout;
            if (ua.c.f53580a) {
                frameLayout = i();
                addView(frameLayout, 0);
            } else {
                frameLayout = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_icon, (ViewGroup) frameLayout, false);
            this.f17816c = imageView;
            frameLayout.addView(imageView, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void n() {
            FrameLayout frameLayout;
            if (ua.c.f53580a) {
                frameLayout = i();
                addView(frameLayout);
            } else {
                frameLayout = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_text, (ViewGroup) frameLayout, false);
            this.f17815b = textView;
            frameLayout.addView(textView);
        }

        private void p(View view) {
            if (l() && view != null) {
                h(false);
                ua.c.a(this.f17818e, view, k(view));
                this.f17817d = view;
            }
        }

        private void q() {
            if (!l()) {
                return;
            }
            h(true);
            View view = this.f17817d;
            if (view != null) {
                ua.c.d(this.f17818e, view);
                this.f17817d = null;
            }
        }

        private void r() {
            g gVar;
            g gVar2;
            if (!l()) {
                return;
            }
            if (this.f17819f != null) {
                q();
            } else if (this.f17816c != null && (gVar2 = this.f17814a) != null && gVar2.f() != null) {
                View view = this.f17817d;
                ImageView imageView = this.f17816c;
                if (view != imageView) {
                    q();
                    p(this.f17816c);
                    return;
                }
                s(imageView);
            } else if (this.f17815b != null && (gVar = this.f17814a) != null && gVar.h() == 1) {
                View view2 = this.f17817d;
                TextView textView = this.f17815b;
                if (view2 != textView) {
                    q();
                    p(this.f17815b);
                    return;
                }
                s(textView);
            } else {
                q();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            if (l() && view == this.f17817d) {
                ua.c.e(this.f17818e, view, k(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.drawable.RippleDrawable] */
        public void u(Context context) {
            int i10 = TabLayout.this.f17785u;
            GradientDrawable gradientDrawable = null;
            if (i10 != 0) {
                Drawable b10 = g.a.b(context, i10);
                this.f17822i = b10;
                if (b10 != null && b10.isStateful()) {
                    this.f17822i.setState(getDrawableState());
                }
            } else {
                this.f17822i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            if (TabLayout.this.f17778n != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList a10 = ib.b.a(TabLayout.this.f17778n);
                boolean z10 = TabLayout.this.I;
                if (z10) {
                    gradientDrawable2 = null;
                }
                if (!z10) {
                    gradientDrawable = gradientDrawable3;
                }
                gradientDrawable2 = new RippleDrawable(a10, gradientDrawable2, gradientDrawable);
            }
            g1.t0(this, gradientDrawable2);
            TabLayout.this.invalidate();
        }

        private void x(TextView textView, ImageView imageView, boolean z10) {
            Drawable drawable;
            CharSequence charSequence;
            int i10;
            CharSequence charSequence2;
            int i11;
            g gVar = this.f17814a;
            CharSequence charSequence3 = null;
            if (gVar != null && gVar.f() != null) {
                drawable = androidx.core.graphics.drawable.a.r(this.f17814a.f()).mutate();
            } else {
                drawable = null;
            }
            if (drawable != null) {
                androidx.core.graphics.drawable.a.o(drawable, TabLayout.this.f17777m);
                PorterDuff.Mode mode = TabLayout.this.f17781q;
                if (mode != null) {
                    androidx.core.graphics.drawable.a.p(drawable, mode);
                }
            }
            g gVar2 = this.f17814a;
            if (gVar2 != null) {
                charSequence = gVar2.i();
            } else {
                charSequence = null;
            }
            if (imageView != null) {
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z11 = true;
            boolean z12 = !TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (!z12 || this.f17814a.f17807g != 1) {
                    z11 = false;
                }
                if (z12) {
                    charSequence2 = charSequence;
                } else {
                    charSequence2 = null;
                }
                textView.setText(charSequence2);
                if (z11) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                textView.setVisibility(i11);
                if (z12) {
                    setVisibility(0);
                }
            } else {
                z11 = false;
            }
            if (z10 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                if (z11 && imageView.getVisibility() == 0) {
                    i10 = (int) u.b(getContext(), 8);
                } else {
                    i10 = 0;
                }
                if (TabLayout.this.E) {
                    if (i10 != a0.a(marginLayoutParams)) {
                        a0.c(marginLayoutParams, i10);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (i10 != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = i10;
                    a0.c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.f17814a;
            if (gVar3 != null) {
                charSequence3 = gVar3.f17804d;
            }
            if (!z12) {
                charSequence = charSequence3;
            }
            v1.a(this, charSequence);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f17822i;
            boolean z10 = false;
            if (drawable != null && drawable.isStateful()) {
                z10 = false | this.f17822i.setState(drawableState);
            }
            if (z10) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int getContentHeight() {
            View[] viewArr = {this.f17815b, this.f17816c, this.f17819f};
            int i10 = 0;
            int i11 = 0;
            boolean z10 = false;
            for (int i12 = 0; i12 < 3; i12++) {
                View view = viewArr[i12];
                if (view != null && view.getVisibility() == 0) {
                    if (z10) {
                        i11 = Math.min(i11, view.getTop());
                    } else {
                        i11 = view.getTop();
                    }
                    if (z10) {
                        i10 = Math.max(i10, view.getBottom());
                    } else {
                        i10 = view.getBottom();
                    }
                    z10 = true;
                }
            }
            return i10 - i11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int getContentWidth() {
            View[] viewArr = {this.f17815b, this.f17816c, this.f17819f};
            int i10 = 0;
            int i11 = 0;
            boolean z10 = false;
            for (int i12 = 0; i12 < 3; i12++) {
                View view = viewArr[i12];
                if (view != null && view.getVisibility() == 0) {
                    if (z10) {
                        i11 = Math.min(i11, view.getLeft());
                    } else {
                        i11 = view.getLeft();
                    }
                    if (z10) {
                        i10 = Math.max(i10, view.getRight());
                    } else {
                        i10 = view.getRight();
                    }
                    z10 = true;
                }
            }
            return i10 - i11;
        }

        public g getTab() {
            return this.f17814a;
        }

        void o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            ua.a aVar = this.f17818e;
            if (aVar != null && aVar.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                accessibilityNodeInfo.setContentDescription(((Object) contentDescription) + ", " + ((Object) this.f17818e.g()));
            }
            y F0 = y.F0(accessibilityNodeInfo);
            F0.e0(y.c.a(0, 1, this.f17814a.g(), 1, false, isSelected()));
            if (isSelected()) {
                F0.c0(false);
                F0.T(y.a.f4819i);
            }
            F0.t0(getResources().getString(R$string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f17786v, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f17815b != null) {
                float f10 = TabLayout.this.f17782r;
                int i12 = this.f17823j;
                ImageView imageView = this.f17816c;
                boolean z10 = true;
                if (imageView != null && imageView.getVisibility() == 0) {
                    i12 = 1;
                } else {
                    TextView textView = this.f17815b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = TabLayout.this.f17784t;
                    }
                }
                float textSize = this.f17815b.getTextSize();
                int lineCount = this.f17815b.getLineCount();
                int d10 = n.d(this.f17815b);
                int i13 = (f10 > textSize ? 1 : (f10 == textSize ? 0 : -1));
                if (i13 != 0 || (d10 >= 0 && i12 != d10)) {
                    if (TabLayout.this.D == 1 && i13 > 0 && lineCount == 1 && ((layout = this.f17815b.getLayout()) == null || g(layout, 0, f10) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z10 = false;
                    }
                    if (z10) {
                        this.f17815b.setTextSize(0, f10);
                        this.f17815b.setMaxLines(i12);
                        super.onMeasure(i10, i11);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f17814a != null) {
                if (!performClick) {
                    playSoundEffect(0);
                }
                this.f17814a.l();
                return true;
            }
            return performClick;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            if (isSelected() != z10) {
            }
            super.setSelected(z10);
            TextView textView = this.f17815b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f17816c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f17819f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        void setTab(g gVar) {
            if (gVar != this.f17814a) {
                this.f17814a = gVar;
                t();
            }
        }

        final void t() {
            boolean z10;
            w();
            g gVar = this.f17814a;
            if (gVar != null && gVar.j()) {
                z10 = true;
            } else {
                z10 = false;
            }
            setSelected(z10);
        }

        final void v() {
            setOrientation(!TabLayout.this.E ? 1 : 0);
            TextView textView = this.f17820g;
            if (textView == null && this.f17821h == null) {
                x(this.f17815b, this.f17816c, true);
            } else {
                x(textView, this.f17821h, false);
            }
        }

        final void w() {
            View view;
            ViewParent parent;
            g gVar = this.f17814a;
            if (gVar != null) {
                view = gVar.e();
            } else {
                view = null;
            }
            if (view != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(view);
                    }
                    View view2 = this.f17819f;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f17819f);
                    }
                    addView(view);
                }
                this.f17819f = view;
                TextView textView = this.f17815b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f17816c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f17816c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(16908308);
                this.f17820g = textView2;
                if (textView2 != null) {
                    this.f17823j = n.d(textView2);
                }
                this.f17821h = (ImageView) view.findViewById(16908294);
            } else {
                View view3 = this.f17819f;
                if (view3 != null) {
                    removeView(view3);
                    this.f17819f = null;
                }
                this.f17820g = null;
                this.f17821h = null;
            }
            if (this.f17819f == null) {
                if (this.f17816c == null) {
                    m();
                }
                if (this.f17815b == null) {
                    n();
                    this.f17823j = n.d(this.f17815b);
                }
                n.o(this.f17815b, TabLayout.this.f17773i);
                if (isSelected() && TabLayout.this.f17775k != -1) {
                    n.o(this.f17815b, TabLayout.this.f17775k);
                } else {
                    n.o(this.f17815b, TabLayout.this.f17774j);
                }
                ColorStateList colorStateList = TabLayout.this.f17776l;
                if (colorStateList != null) {
                    this.f17815b.setTextColor(colorStateList);
                }
                x(this.f17815b, this.f17816c, true);
                r();
                f(this.f17816c);
                f(this.f17815b);
            } else {
                TextView textView3 = this.f17820g;
                if (textView3 != null || this.f17821h != null) {
                    x(textView3, this.f17821h, false);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f17804d)) {
                setContentDescription(gVar.f17804d);
            }
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.tabStyle);
    }

    private void A() {
        if (this.O == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.O = valueAnimator;
            valueAnimator.setInterpolator(this.K);
            this.O.setDuration(this.B);
            this.O.addUpdateListener(new a());
        }
    }

    private boolean C() {
        if (getTabMode() != 0 && getTabMode() != 2) {
            return false;
        }
        return true;
    }

    private void J(int i10) {
        i iVar = (i) this.f17768d.getChildAt(i10);
        this.f17768d.removeViewAt(i10);
        if (iVar != null) {
            iVar.o();
            this.W.a(iVar);
        }
        requestLayout();
    }

    private void R(ViewPager viewPager, boolean z10, boolean z11) {
        ViewPager viewPager2 = this.P;
        if (viewPager2 != null) {
            h hVar = this.S;
            if (hVar != null) {
                viewPager2.I(hVar);
            }
            b bVar = this.T;
            if (bVar != null) {
                this.P.H(bVar);
            }
        }
        c cVar = this.N;
        if (cVar != null) {
            I(cVar);
            this.N = null;
        }
        if (viewPager != null) {
            this.P = viewPager;
            if (this.S == null) {
                this.S = new h(this);
            }
            this.S.a();
            viewPager.c(this.S);
            j jVar = new j(viewPager);
            this.N = jVar;
            g(jVar);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                M(adapter, z10);
            }
            if (this.T == null) {
                this.T = new b();
            }
            this.T.b(z10);
            viewPager.b(this.T);
            N(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.P = null;
            M(null, false);
        }
        this.U = z11;
    }

    private void S() {
        int size = this.f17766b.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f17766b.get(i10).t();
        }
    }

    private void T(LinearLayout.LayoutParams layoutParams) {
        if (this.D == 1 && this.A == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    private int getDefaultHeight() {
        int size = this.f17766b.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                g gVar = this.f17766b.get(i10);
                if (gVar != null && gVar.f() != null && !TextUtils.isEmpty(gVar.i())) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        if (z10 && !this.E) {
            return 72;
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i10 = this.f17787w;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.D;
        if (i11 != 0 && i11 != 2) {
            return 0;
        }
        return this.f17789y;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f17768d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void l(TabItem tabItem) {
        g E = E();
        CharSequence charSequence = tabItem.f17760a;
        if (charSequence != null) {
            E.s(charSequence);
        }
        Drawable drawable = tabItem.f17761b;
        if (drawable != null) {
            E.p(drawable);
        }
        int i10 = tabItem.f17762c;
        if (i10 != 0) {
            E.n(i10);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            E.m(tabItem.getContentDescription());
        }
        i(E);
    }

    private void m(g gVar) {
        i iVar = gVar.f17809i;
        iVar.setSelected(false);
        iVar.setActivated(false);
        this.f17768d.addView(iVar, gVar.g(), u());
    }

    private void n(View view) {
        if (view instanceof TabItem) {
            l((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void o(int i10) {
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() != null && g1.T(this) && !this.f17768d.d()) {
            int scrollX = getScrollX();
            int r10 = r(i10, 0.0f);
            if (scrollX != r10) {
                A();
                this.O.setIntValues(scrollX, r10);
                this.O.start();
            }
            this.f17768d.c(i10, this.B);
            return;
        }
        N(i10, 0.0f, true);
    }

    private void p(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
            } else {
                this.f17768d.setGravity(1);
                return;
            }
        } else {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        }
        this.f17768d.setGravity(8388611);
    }

    private void q() {
        int max;
        int i10 = this.D;
        if (i10 != 0 && i10 != 2) {
            max = 0;
        } else {
            max = Math.max(0, this.f17790z - this.f17769e);
        }
        g1.E0(this.f17768d, max, 0, 0, 0);
        int i11 = this.D;
        if (i11 != 0) {
            if (i11 == 1 || i11 == 2) {
                if (this.A == 2) {
                    Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
                }
                this.f17768d.setGravity(1);
            }
        } else {
            p(this.A);
        }
        U(true);
    }

    private int r(int i10, float f10) {
        View childAt;
        View view;
        int i11 = this.D;
        int i12 = 0;
        if ((i11 != 0 && i11 != 2) || (childAt = this.f17768d.getChildAt(i10)) == null) {
            return 0;
        }
        int i13 = i10 + 1;
        if (i13 < this.f17768d.getChildCount()) {
            view = this.f17768d.getChildAt(i13);
        } else {
            view = null;
        }
        int width = childAt.getWidth();
        if (view != null) {
            i12 = view.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i14 = (int) ((width + i12) * 0.5f * f10);
        if (g1.B(this) == 0) {
            return left + i14;
        }
        return left - i14;
    }

    private void s(g gVar, int i10) {
        gVar.q(i10);
        this.f17766b.add(i10, gVar);
        int size = this.f17766b.size();
        int i11 = -1;
        for (int i12 = i10 + 1; i12 < size; i12++) {
            if (this.f17766b.get(i12).g() == this.f17765a) {
                i11 = i12;
            }
            this.f17766b.get(i12).q(i12);
        }
        this.f17765a = i11;
    }

    private void setSelectedTabView(int i10) {
        boolean z10;
        boolean z11;
        int childCount = this.f17768d.getChildCount();
        if (i10 < childCount) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f17768d.getChildAt(i11);
                boolean z12 = true;
                if ((i11 == i10 && !childAt.isSelected()) || (i11 != i10 && childAt.isSelected())) {
                    if (i11 == i10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    childAt.setSelected(z11);
                    if (i11 != i10) {
                        z12 = false;
                    }
                    childAt.setActivated(z12);
                    if (childAt instanceof i) {
                        ((i) childAt).w();
                    }
                } else {
                    if (i11 == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    childAt.setSelected(z10);
                    if (i11 != i10) {
                        z12 = false;
                    }
                    childAt.setActivated(z12);
                }
            }
        }
    }

    private static ColorStateList t(int i10, int i11) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i11, i10});
    }

    private LinearLayout.LayoutParams u() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        T(layoutParams);
        return layoutParams;
    }

    private i w(g gVar) {
        i iVar;
        androidx.core.util.f<i> fVar = this.W;
        if (fVar != null) {
            iVar = fVar.b();
        } else {
            iVar = null;
        }
        if (iVar == null) {
            iVar = new i(getContext());
        }
        iVar.setTab(gVar);
        iVar.setFocusable(true);
        iVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(gVar.f17804d)) {
            iVar.setContentDescription(gVar.f17803c);
        } else {
            iVar.setContentDescription(gVar.f17804d);
        }
        return iVar;
    }

    private void x(g gVar) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            this.M.get(size).onTabReselected(gVar);
        }
    }

    private void y(g gVar) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            this.M.get(size).onTabSelected(gVar);
        }
    }

    private void z(g gVar) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            this.M.get(size).onTabUnselected(gVar);
        }
    }

    public g B(int i10) {
        if (i10 >= 0 && i10 < getTabCount()) {
            return this.f17766b.get(i10);
        }
        return null;
    }

    public boolean D() {
        return this.F;
    }

    public g E() {
        g v10 = v();
        v10.f17808h = this;
        v10.f17809i = w(v10);
        if (v10.f17810j != -1) {
            v10.f17809i.setId(v10.f17810j);
        }
        return v10;
    }

    void F() {
        int currentItem;
        H();
        androidx.viewpager.widget.a aVar = this.Q;
        if (aVar != null) {
            int count = aVar.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                k(E().s(this.Q.getPageTitle(i10)), false);
            }
            ViewPager viewPager = this.P;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                K(B(currentItem));
            }
        }
    }

    protected boolean G(g gVar) {
        return f17764b0.a(gVar);
    }

    public void H() {
        for (int childCount = this.f17768d.getChildCount() - 1; childCount >= 0; childCount--) {
            J(childCount);
        }
        Iterator<g> it2 = this.f17766b.iterator();
        while (it2.hasNext()) {
            g next = it2.next();
            it2.remove();
            next.k();
            G(next);
        }
        this.f17767c = null;
    }

    @Deprecated
    public void I(c cVar) {
        this.M.remove(cVar);
    }

    public void K(g gVar) {
        L(gVar, true);
    }

    public void L(g gVar, boolean z10) {
        int i10;
        g gVar2 = this.f17767c;
        if (gVar2 == gVar) {
            if (gVar2 != null) {
                x(gVar);
                o(gVar.g());
                return;
            }
            return;
        }
        if (gVar != null) {
            i10 = gVar.g();
        } else {
            i10 = -1;
        }
        if (z10) {
            if ((gVar2 == null || gVar2.g() == -1) && i10 != -1) {
                N(i10, 0.0f, true);
            } else {
                o(i10);
            }
            if (i10 != -1) {
                setSelectedTabView(i10);
            }
        }
        this.f17767c = gVar;
        if (gVar2 != null && gVar2.f17808h != null) {
            z(gVar2);
        }
        if (gVar != null) {
            y(gVar);
        }
    }

    void M(androidx.viewpager.widget.a aVar, boolean z10) {
        DataSetObserver dataSetObserver;
        androidx.viewpager.widget.a aVar2 = this.Q;
        if (aVar2 != null && (dataSetObserver = this.R) != null) {
            aVar2.unregisterDataSetObserver(dataSetObserver);
        }
        this.Q = aVar;
        if (z10 && aVar != null) {
            if (this.R == null) {
                this.R = new e();
            }
            aVar.registerDataSetObserver(this.R);
        }
        F();
    }

    public void N(int i10, float f10, boolean z10) {
        O(i10, f10, z10, true);
    }

    public void O(int i10, float f10, boolean z10, boolean z11) {
        P(i10, f10, z10, z11, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        int round = Math.round(i10 + f10);
        if (round >= 0 && round < this.f17768d.getChildCount()) {
            if (z11) {
                this.f17768d.h(i10, f10);
            }
            ValueAnimator valueAnimator = this.O;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.O.cancel();
            }
            int r10 = r(i10, f10);
            int scrollX = getScrollX();
            if ((i10 < getSelectedTabPosition() && r10 >= scrollX) || ((i10 > getSelectedTabPosition() && r10 <= scrollX) || i10 == getSelectedTabPosition())) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (g1.B(this) == 1) {
                if ((i10 < getSelectedTabPosition() && r10 <= scrollX) || ((i10 > getSelectedTabPosition() && r10 >= scrollX) || i10 == getSelectedTabPosition())) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            if (z13 || this.V == 1 || z12) {
                if (i10 < 0) {
                    r10 = 0;
                }
                scrollTo(r10, 0);
            }
            if (z10) {
                setSelectedTabView(round);
            }
        }
    }

    public void Q(ViewPager viewPager, boolean z10) {
        R(viewPager, z10, false);
    }

    void U(boolean z10) {
        for (int i10 = 0; i10 < this.f17768d.getChildCount(); i10++) {
            View childAt = this.f17768d.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            T((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z10) {
                childAt.requestLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(int i10) {
        this.V = i10;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        n(view);
    }

    @Deprecated
    public void g(c cVar) {
        if (!this.M.contains(cVar)) {
            this.M.add(cVar);
        }
    }

    public int getSelectedTabPosition() {
        g gVar = this.f17767c;
        if (gVar != null) {
            return gVar.g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f17766b.size();
    }

    public int getTabGravity() {
        return this.A;
    }

    public ColorStateList getTabIconTint() {
        return this.f17777m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.H;
    }

    public int getTabIndicatorGravity() {
        return this.C;
    }

    int getTabMaxWidth() {
        return this.f17786v;
    }

    public int getTabMode() {
        return this.D;
    }

    public ColorStateList getTabRippleColor() {
        return this.f17778n;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f17779o;
    }

    public ColorStateList getTabTextColors() {
        return this.f17776l;
    }

    public void h(d dVar) {
        g(dVar);
    }

    public void i(g gVar) {
        k(gVar, this.f17766b.isEmpty());
    }

    public void j(g gVar, int i10, boolean z10) {
        if (gVar.f17808h == this) {
            s(gVar, i10);
            m(gVar);
            if (z10) {
                gVar.l();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public void k(g gVar, boolean z10) {
        j(gVar, this.f17766b.size(), z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb.h.e(this);
        if (this.P == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                R((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.U) {
            setupWithViewPager(null);
            this.U = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i10 = 0; i10 < this.f17768d.getChildCount(); i10++) {
            View childAt = this.f17768d.getChildAt(i10);
            if (childAt instanceof i) {
                ((i) childAt).j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        y.F0(accessibilityNodeInfo).d0(y.b.a(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (C() && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
        if (r0 != 2) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
        if (r7.getMeasuredWidth() != getMeasuredWidth()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
        if (r7.getMeasuredWidth() < getMeasuredWidth()) goto L25;
     */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = com.google.android.material.internal.u.b(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 0
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r4)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f17788x
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.u.b(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f17786v = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Lad
            android.view.View r7 = r6.getChildAt(r4)
            int r0 = r6.D
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto L8d
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L8d
        L80:
            r4 = r5
            goto L8d
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto L8d
            goto L80
        L8d:
            if (r4 == 0) goto Lad
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r0, r1)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r7.measure(r0, r8)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 8 && !C()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        kb.h.d(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.E != z10) {
            this.E = z10;
            for (int i10 = 0; i10 < this.f17768d.getChildCount(); i10++) {
                View childAt = this.f17768d.getChildAt(i10);
                if (childAt instanceof i) {
                    ((i) childAt).v();
                }
            }
            q();
        }
    }

    public void setInlineLabelResource(int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        A();
        this.O.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable mutate = androidx.core.graphics.drawable.a.r(drawable).mutate();
        this.f17779o = mutate;
        cb.b.g(mutate, this.f17780p);
        int i10 = this.G;
        if (i10 == -1) {
            i10 = this.f17779o.getIntrinsicHeight();
        }
        this.f17768d.i(i10);
    }

    public void setSelectedTabIndicatorColor(int i10) {
        this.f17780p = i10;
        cb.b.g(this.f17779o, i10);
        U(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.C != i10) {
            this.C = i10;
            g1.g0(this.f17768d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.G = i10;
        this.f17768d.i(i10);
    }

    public void setTabGravity(int i10) {
        if (this.A != i10) {
            this.A = i10;
            q();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f17777m != colorStateList) {
            this.f17777m = colorStateList;
            S();
        }
    }

    public void setTabIconTintResource(int i10) {
        setTabIconTint(g.a.a(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        this.H = i10;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    this.J = new com.google.android.material.tabs.b();
                    return;
                }
                throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
            }
            this.J = new com.google.android.material.tabs.a();
            return;
        }
        this.J = new com.google.android.material.tabs.c();
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.F = z10;
        this.f17768d.g();
        g1.g0(this.f17768d);
    }

    public void setTabMode(int i10) {
        if (i10 != this.D) {
            this.D = i10;
            q();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f17778n != colorStateList) {
            this.f17778n = colorStateList;
            for (int i10 = 0; i10 < this.f17768d.getChildCount(); i10++) {
                View childAt = this.f17768d.getChildAt(i10);
                if (childAt instanceof i) {
                    ((i) childAt).u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i10) {
        setTabRippleColor(g.a.a(getContext(), i10));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f17776l != colorStateList) {
            this.f17776l = colorStateList;
            S();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.a aVar) {
        M(aVar, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.I != z10) {
            this.I = z10;
            for (int i10 = 0; i10 < this.f17768d.getChildCount(); i10++) {
                View childAt = this.f17768d.getChildAt(i10);
                if (childAt instanceof i) {
                    ((i) childAt).u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        Q(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() > 0) {
            return true;
        }
        return false;
    }

    protected g v() {
        g b10 = f17764b0.b();
        if (b10 == null) {
            return new g();
        }
        return b10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TabLayout(android.content.Context r12, android.util.AttributeSet r13, int r14) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10) {
        n(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.L;
        if (cVar2 != null) {
            I(cVar2);
        }
        this.L = cVar;
        if (cVar != null) {
            g(cVar);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        n(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        n(view);
    }

    public void setSelectedTabIndicator(int i10) {
        if (i10 != 0) {
            setSelectedTabIndicator(g.a.b(getContext(), i10));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    /* loaded from: classes3.dex */
    public static class j implements d {

        /* renamed from: a  reason: collision with root package name */
        private final ViewPager f17827a;

        public j(ViewPager viewPager) {
            this.f17827a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabSelected(g gVar) {
            this.f17827a.setCurrentItem(gVar.g());
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabReselected(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabUnselected(g gVar) {
        }
    }
}
