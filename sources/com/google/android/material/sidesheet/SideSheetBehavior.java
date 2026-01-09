package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import b1.c;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import kb.g;
import kb.k;
/* loaded from: classes3.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: x */
    private static final int f17649x = R$string.side_sheet_accessibility_pane_title;

    /* renamed from: y */
    private static final int f17650y = R$style.Widget_Material3_SideSheet;

    /* renamed from: a */
    private com.google.android.material.sidesheet.c f17651a;

    /* renamed from: b */
    private float f17652b;

    /* renamed from: c */
    private g f17653c;

    /* renamed from: d */
    private ColorStateList f17654d;

    /* renamed from: e */
    private k f17655e;

    /* renamed from: f */
    private final SideSheetBehavior<V>.c f17656f;

    /* renamed from: g */
    private float f17657g;

    /* renamed from: h */
    private boolean f17658h;

    /* renamed from: i */
    private int f17659i;

    /* renamed from: j */
    private int f17660j;

    /* renamed from: k */
    private b1.c f17661k;

    /* renamed from: l */
    private boolean f17662l;

    /* renamed from: m */
    private float f17663m;

    /* renamed from: n */
    private int f17664n;

    /* renamed from: o */
    private int f17665o;

    /* renamed from: p */
    private int f17666p;

    /* renamed from: q */
    private WeakReference<V> f17667q;

    /* renamed from: r */
    private WeakReference<View> f17668r;

    /* renamed from: s */
    private int f17669s;

    /* renamed from: t */
    private VelocityTracker f17670t;

    /* renamed from: u */
    private int f17671u;

    /* renamed from: v */
    private final Set<f> f17672v;

    /* renamed from: w */
    private final c.AbstractC0113c f17673w;

    /* loaded from: classes3.dex */
    class a extends c.AbstractC0113c {
        a() {
            SideSheetBehavior.this = r1;
        }

        @Override // b1.c.AbstractC0113c
        public int a(View view, int i10, int i11) {
            return w0.a.b(i10, SideSheetBehavior.this.v(), SideSheetBehavior.this.f17665o);
        }

        @Override // b1.c.AbstractC0113c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // b1.c.AbstractC0113c
        public int d(View view) {
            return SideSheetBehavior.this.f17665o;
        }

        @Override // b1.c.AbstractC0113c
        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f17658h) {
                SideSheetBehavior.this.P(1);
            }
        }

        @Override // b1.c.AbstractC0113c
        public void k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View t10 = SideSheetBehavior.this.t();
            if (t10 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) t10.getLayoutParams()) != null) {
                SideSheetBehavior.this.f17651a.i(marginLayoutParams, view.getLeft(), view.getRight());
                t10.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.p(view, i10);
        }

        @Override // b1.c.AbstractC0113c
        public void l(View view, float f10, float f11) {
            int c10 = SideSheetBehavior.this.f17651a.c(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.T(view, c10, sideSheetBehavior.S());
        }

        @Override // b1.c.AbstractC0113c
        public boolean m(View view, int i10) {
            if (SideSheetBehavior.this.f17659i == 1 || SideSheetBehavior.this.f17667q == null || SideSheetBehavior.this.f17667q.get() != view) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public class c {

        /* renamed from: a */
        private int f17676a;

        /* renamed from: b */
        private boolean f17677b;

        /* renamed from: c */
        private final Runnable f17678c = new e(this);

        c() {
            SideSheetBehavior.this = r1;
        }

        public /* synthetic */ void c() {
            this.f17677b = false;
            if (SideSheetBehavior.this.f17661k != null && SideSheetBehavior.this.f17661k.m(true)) {
                b(this.f17676a);
            } else if (SideSheetBehavior.this.f17659i == 2) {
                SideSheetBehavior.this.P(this.f17676a);
            }
        }

        void b(int i10) {
            if (SideSheetBehavior.this.f17667q != null && SideSheetBehavior.this.f17667q.get() != null) {
                this.f17676a = i10;
                if (!this.f17677b) {
                    g1.h0((View) SideSheetBehavior.this.f17667q.get(), this.f17678c);
                    this.f17677b = true;
                }
            }
        }
    }

    public SideSheetBehavior() {
        this.f17656f = new c();
        this.f17658h = true;
        this.f17659i = 5;
        this.f17660j = 5;
        this.f17663m = 0.1f;
        this.f17669s = -1;
        this.f17672v = new LinkedHashSet();
        this.f17673w = new a();
    }

    private boolean D(MotionEvent motionEvent) {
        if (!Q() || l(this.f17671u, motionEvent.getX()) <= this.f17661k.z()) {
            return false;
        }
        return true;
    }

    private boolean E(V v10) {
        ViewParent parent = v10.getParent();
        if (parent != null && parent.isLayoutRequested() && g1.S(v10)) {
            return true;
        }
        return false;
    }

    public /* synthetic */ boolean F(int i10, View view, b0.a aVar) {
        O(i10);
        return true;
    }

    public /* synthetic */ void G(int i10) {
        V v10 = this.f17667q.get();
        if (v10 != null) {
            T(v10, i10, false);
        }
    }

    private void H(CoordinatorLayout coordinatorLayout) {
        int i10;
        View findViewById;
        if (this.f17668r == null && (i10 = this.f17669s) != -1 && (findViewById = coordinatorLayout.findViewById(i10)) != null) {
            this.f17668r = new WeakReference<>(findViewById);
        }
    }

    private void I(V v10, y.a aVar, int i10) {
        g1.l0(v10, aVar, null, n(i10));
    }

    private void J() {
        VelocityTracker velocityTracker = this.f17670t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f17670t = null;
        }
    }

    private void K(V v10, Runnable runnable) {
        if (E(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void N(int i10) {
        com.google.android.material.sidesheet.c cVar = this.f17651a;
        if (cVar != null && cVar.g() == i10) {
            return;
        }
        if (i10 == 0) {
            this.f17651a = new com.google.android.material.sidesheet.a(this);
            return;
        }
        throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0");
    }

    private boolean Q() {
        if (this.f17661k != null && (this.f17658h || this.f17659i == 1)) {
            return true;
        }
        return false;
    }

    private boolean R(V v10) {
        if ((v10.isShown() || g1.p(v10) != null) && this.f17658h) {
            return true;
        }
        return false;
    }

    public void T(View view, int i10, boolean z10) {
        if (this.f17651a.h(view, i10, z10)) {
            P(2);
            this.f17656f.b(i10);
            return;
        }
        P(i10);
    }

    private void U() {
        V v10;
        WeakReference<V> weakReference = this.f17667q;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        g1.j0(v10, MediaHttpUploader.MINIMUM_CHUNK_SIZE);
        g1.j0(v10, 1048576);
        if (this.f17659i != 5) {
            I(v10, y.a.f4835y, 5);
        }
        if (this.f17659i != 3) {
            I(v10, y.a.f4833w, 3);
        }
    }

    private void V(View view) {
        int i10;
        if (this.f17659i == 5) {
            i10 = 4;
        } else {
            i10 = 0;
        }
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    private int k(int i10, V v10) {
        int i11 = this.f17659i;
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                if (i11 == 5) {
                    return this.f17651a.e();
                }
                throw new IllegalStateException("Unexpected value: " + this.f17659i);
            }
            return 0;
        }
        return i10 - this.f17651a.f(v10);
    }

    private float l(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    private void m() {
        WeakReference<View> weakReference = this.f17668r;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f17668r = null;
    }

    private b0 n(int i10) {
        return new lb.a(this, i10);
    }

    private void o(Context context) {
        if (this.f17655e == null) {
            return;
        }
        g gVar = new g(this.f17655e);
        this.f17653c = gVar;
        gVar.Q(context);
        ColorStateList colorStateList = this.f17654d;
        if (colorStateList != null) {
            this.f17653c.b0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842801, typedValue, true);
        this.f17653c.setTint(typedValue.data);
    }

    public void p(View view, int i10) {
        if (!this.f17672v.isEmpty()) {
            float b10 = this.f17651a.b(i10);
            for (f fVar : this.f17672v) {
                fVar.b(view, b10);
            }
        }
    }

    private void q(View view) {
        if (g1.p(view) == null) {
            g1.s0(view, view.getResources().getString(f17649x));
        }
    }

    private int r(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode != 1073741824) {
            if (size != 0) {
                i12 = Math.min(size, i12);
            }
            return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
    }

    private int u() {
        return 0;
    }

    public int A() {
        return this.f17665o;
    }

    public int B() {
        return 500;
    }

    public b1.c C() {
        return this.f17661k;
    }

    public void L(int i10) {
        this.f17669s = i10;
        m();
        WeakReference<V> weakReference = this.f17667q;
        if (weakReference != null) {
            V v10 = weakReference.get();
            if (i10 != -1 && g1.T(v10)) {
                v10.requestLayout();
            }
        }
    }

    public void M(boolean z10) {
        this.f17658h = z10;
    }

    public void O(int i10) {
        String str;
        if (i10 != 1 && i10 != 2) {
            WeakReference<V> weakReference = this.f17667q;
            if (weakReference != null && weakReference.get() != null) {
                K(this.f17667q.get(), new lb.b(this, i10));
                return;
            } else {
                P(i10);
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("STATE_");
        if (i10 == 1) {
            str = "DRAGGING";
        } else {
            str = "SETTLING";
        }
        sb2.append(str);
        sb2.append(" should not be set externally.");
        throw new IllegalArgumentException(sb2.toString());
    }

    void P(int i10) {
        V v10;
        if (this.f17659i == i10) {
            return;
        }
        this.f17659i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f17660j = i10;
        }
        WeakReference<V> weakReference = this.f17667q;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        V(v10);
        for (f fVar : this.f17672v) {
            fVar.a(v10, i10);
        }
        U();
    }

    public boolean S() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onAttachedToLayoutParams(CoordinatorLayout.f fVar) {
        super.onAttachedToLayoutParams(fVar);
        this.f17667q = null;
        this.f17661k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.f17667q = null;
        this.f17661k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        b1.c cVar;
        if (!R(v10)) {
            this.f17662l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            J();
        }
        if (this.f17670t == null) {
            this.f17670t = VelocityTracker.obtain();
        }
        this.f17670t.addMovement(motionEvent);
        if (actionMasked != 0) {
            if ((actionMasked == 1 || actionMasked == 3) && this.f17662l) {
                this.f17662l = false;
                return false;
            }
        } else {
            this.f17671u = (int) motionEvent.getX();
        }
        if (!this.f17662l && (cVar = this.f17661k) != null && cVar.P(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        int i11;
        if (g1.y(coordinatorLayout) && !g1.y(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.f17667q == null) {
            this.f17667q = new WeakReference<>(v10);
            g gVar = this.f17653c;
            if (gVar != null) {
                g1.t0(v10, gVar);
                g gVar2 = this.f17653c;
                float f10 = this.f17657g;
                if (f10 == -1.0f) {
                    f10 = g1.w(v10);
                }
                gVar2.a0(f10);
            } else {
                ColorStateList colorStateList = this.f17654d;
                if (colorStateList != null) {
                    g1.u0(v10, colorStateList);
                }
            }
            V(v10);
            U();
            if (g1.z(v10) == 0) {
                g1.A0(v10, 1);
            }
            q(v10);
        }
        if (this.f17661k == null) {
            this.f17661k = b1.c.o(coordinatorLayout, this.f17673w);
        }
        int f11 = this.f17651a.f(v10);
        coordinatorLayout.I(v10, i10);
        this.f17665o = coordinatorLayout.getWidth();
        this.f17664n = v10.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        if (marginLayoutParams != null) {
            i11 = this.f17651a.a(marginLayoutParams);
        } else {
            i11 = 0;
        }
        this.f17666p = i11;
        g1.Z(v10, k(f11, v10));
        H(coordinatorLayout);
        for (f fVar : this.f17672v) {
            if (fVar instanceof f) {
                fVar.c(v10);
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(r(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), r(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        b bVar = (b) parcelable;
        if (bVar.a() != null) {
            super.onRestoreInstanceState(coordinatorLayout, v10, bVar.a());
        }
        int i10 = bVar.f17675c;
        i10 = (i10 == 1 || i10 == 2) ? 5 : 5;
        this.f17659i = i10;
        this.f17660j = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v10) {
        return new b(super.onSaveInstanceState(coordinatorLayout, v10), (SideSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f17659i == 1 && actionMasked == 0) {
            return true;
        }
        if (Q()) {
            this.f17661k.F(motionEvent);
        }
        if (actionMasked == 0) {
            J();
        }
        if (this.f17670t == null) {
            this.f17670t = VelocityTracker.obtain();
        }
        this.f17670t.addMovement(motionEvent);
        if (Q() && actionMasked == 2 && !this.f17662l && D(motionEvent)) {
            this.f17661k.b(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f17662l;
    }

    public int s() {
        return this.f17664n;
    }

    public View t() {
        WeakReference<View> weakReference = this.f17668r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int v() {
        return this.f17651a.d();
    }

    public float w() {
        return this.f17663m;
    }

    public float x() {
        return 0.5f;
    }

    public int y() {
        return this.f17666p;
    }

    public int z(int i10) {
        if (i10 != 3) {
            if (i10 == 5) {
                return this.f17651a.e();
            }
            throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
        }
        return v();
    }

    /* loaded from: classes3.dex */
    public static class b extends a1.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: c */
        final int f17675c;

        /* loaded from: classes3.dex */
        class a implements Parcelable.ClassLoaderCreator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f17675c = parcel.readInt();
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f17675c);
        }

        public b(Parcelable parcelable, SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f17675c = ((SideSheetBehavior) sideSheetBehavior).f17659i;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17656f = new c();
        this.f17658h = true;
        this.f17659i = 5;
        this.f17660j = 5;
        this.f17663m = 0.1f;
        this.f17669s = -1;
        this.f17672v = new LinkedHashSet();
        this.f17673w = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SideSheetBehavior_Layout);
        int i10 = R$styleable.SideSheetBehavior_Layout_backgroundTint;
        if (obtainStyledAttributes.hasValue(i10)) {
            this.f17654d = hb.c.a(context, obtainStyledAttributes, i10);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.SideSheetBehavior_Layout_shapeAppearance)) {
            this.f17655e = k.e(context, attributeSet, 0, f17650y).m();
        }
        int i11 = R$styleable.SideSheetBehavior_Layout_coplanarSiblingViewId;
        if (obtainStyledAttributes.hasValue(i11)) {
            L(obtainStyledAttributes.getResourceId(i11, -1));
        }
        o(context);
        this.f17657g = obtainStyledAttributes.getDimension(R$styleable.SideSheetBehavior_Layout_android_elevation, -1.0f);
        M(obtainStyledAttributes.getBoolean(R$styleable.SideSheetBehavior_Layout_behavior_draggable, true));
        obtainStyledAttributes.recycle();
        N(u());
        this.f17652b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
