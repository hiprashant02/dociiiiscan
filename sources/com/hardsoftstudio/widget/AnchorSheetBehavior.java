package com.hardsoftstudio.widget;

import android.content.Context;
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
import androidx.core.view.g1;
import b1.c;
import java.lang.ref.WeakReference;
/* loaded from: classes2.dex */
public class AnchorSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    private float f20535a;

    /* renamed from: b  reason: collision with root package name */
    private float f20536b;

    /* renamed from: c  reason: collision with root package name */
    private int f20537c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f20538d;

    /* renamed from: e  reason: collision with root package name */
    private int f20539e;

    /* renamed from: f  reason: collision with root package name */
    private int f20540f;

    /* renamed from: g  reason: collision with root package name */
    private int f20541g;

    /* renamed from: h  reason: collision with root package name */
    private int f20542h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f20543i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f20544j;

    /* renamed from: k  reason: collision with root package name */
    private int f20545k;

    /* renamed from: l  reason: collision with root package name */
    private b1.c f20546l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f20547m;

    /* renamed from: n  reason: collision with root package name */
    private int f20548n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f20549o;

    /* renamed from: p  reason: collision with root package name */
    private int f20550p;

    /* renamed from: q  reason: collision with root package name */
    private WeakReference<V> f20551q;

    /* renamed from: r  reason: collision with root package name */
    private WeakReference<View> f20552r;

    /* renamed from: s  reason: collision with root package name */
    private c f20553s;

    /* renamed from: t  reason: collision with root package name */
    private VelocityTracker f20554t;

    /* renamed from: u  reason: collision with root package name */
    private int f20555u;

    /* renamed from: v  reason: collision with root package name */
    private int f20556v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f20557w;

    /* renamed from: x  reason: collision with root package name */
    private final c.AbstractC0113c f20558x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f20559a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f20560b;

        a(View view, int i10) {
            this.f20559a = view;
            this.f20560b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AnchorSheetBehavior.this.y(this.f20559a, this.f20560b);
        }
    }

    /* loaded from: classes2.dex */
    class b extends c.AbstractC0113c {
        b() {
        }

        @Override // b1.c.AbstractC0113c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // b1.c.AbstractC0113c
        public int b(View view, int i10, int i11) {
            return w0.a.b(i10, AnchorSheetBehavior.this.f20540f, AnchorSheetBehavior.this.f20543i ? AnchorSheetBehavior.this.f20550p : AnchorSheetBehavior.this.f20541g);
        }

        @Override // b1.c.AbstractC0113c
        public int e(View view) {
            int i10;
            int i11;
            if (AnchorSheetBehavior.this.f20543i) {
                i10 = AnchorSheetBehavior.this.f20550p;
                i11 = AnchorSheetBehavior.this.f20540f;
            } else {
                i10 = AnchorSheetBehavior.this.f20541g;
                i11 = AnchorSheetBehavior.this.f20540f;
            }
            return i10 - i11;
        }

        @Override // b1.c.AbstractC0113c
        public void j(int i10) {
            if (i10 == 1) {
                AnchorSheetBehavior.this.w(1);
            }
        }

        @Override // b1.c.AbstractC0113c
        public void k(View view, int i10, int i11, int i12, int i13) {
            AnchorSheetBehavior.this.m(i11);
        }

        @Override // b1.c.AbstractC0113c
        public void l(View view, float f10, float f11) {
            int i10;
            int i11 = 3;
            if (f11 < 0.0f) {
                int top = view.getTop();
                if (Math.abs(top - AnchorSheetBehavior.this.f20540f) < Math.abs(top - AnchorSheetBehavior.this.f20542h)) {
                    i10 = AnchorSheetBehavior.this.f20540f;
                } else {
                    i10 = AnchorSheetBehavior.this.f20542h;
                    i11 = 6;
                }
            } else if (AnchorSheetBehavior.this.f20543i && AnchorSheetBehavior.this.x(view, f11)) {
                i10 = AnchorSheetBehavior.this.f20550p;
                i11 = 5;
            } else {
                if (f11 != 0.0f) {
                    i10 = AnchorSheetBehavior.this.f20541g;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - AnchorSheetBehavior.this.f20540f) < Math.abs(top2 - AnchorSheetBehavior.this.f20542h)) {
                        i10 = AnchorSheetBehavior.this.f20540f;
                    } else if (Math.abs(top2 - AnchorSheetBehavior.this.f20542h) < Math.abs(top2 - AnchorSheetBehavior.this.f20541g)) {
                        i10 = AnchorSheetBehavior.this.f20542h;
                        i11 = 6;
                    } else {
                        i10 = AnchorSheetBehavior.this.f20541g;
                    }
                }
                i11 = 4;
            }
            if (AnchorSheetBehavior.this.f20546l.O(view.getLeft(), i10)) {
                AnchorSheetBehavior.this.w(2);
                g1.h0(view, new e(view, i11));
                return;
            }
            AnchorSheetBehavior.this.w(i11);
        }

        @Override // b1.c.AbstractC0113c
        public boolean m(View view, int i10) {
            View view2;
            if (AnchorSheetBehavior.this.f20545k == 1 || AnchorSheetBehavior.this.f20557w) {
                return false;
            }
            if ((AnchorSheetBehavior.this.f20545k == 3 && AnchorSheetBehavior.this.f20555u == i10 && (view2 = (View) AnchorSheetBehavior.this.f20552r.get()) != null && view2.canScrollVertically(-1)) || AnchorSheetBehavior.this.f20551q == null || AnchorSheetBehavior.this.f20551q.get() != view) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class c {
        public abstract void a(View view, float f10);

        public abstract void b(View view, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final View f20564a;

        /* renamed from: b  reason: collision with root package name */
        private final int f20565b;

        e(View view, int i10) {
            this.f20564a = view;
            this.f20565b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AnchorSheetBehavior.this.f20546l == null || !AnchorSheetBehavior.this.f20546l.m(true)) {
                AnchorSheetBehavior.this.w(this.f20565b);
            } else {
                g1.h0(this.f20564a, this);
            }
        }
    }

    public AnchorSheetBehavior() {
        this.f20535a = 0.5f;
        this.f20545k = 4;
        this.f20558x = new b();
    }

    public static <V extends View> AnchorSheetBehavior<V> o(V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.f) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.f) layoutParams).f();
            if (f10 instanceof AnchorSheetBehavior) {
                return (AnchorSheetBehavior) f10;
            }
            throw new IllegalArgumentException("The view is not associated with AnchorSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    private float p() {
        this.f20554t.computeCurrentVelocity(1000, this.f20536b);
        return this.f20554t.getYVelocity(this.f20555u);
    }

    private void q() {
        this.f20555u = -1;
        VelocityTracker velocityTracker = this.f20554t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f20554t = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(int i10) {
        c cVar;
        if (this.f20545k == i10) {
            return;
        }
        this.f20545k = i10;
        V v10 = this.f20551q.get();
        if (v10 != null && (cVar = this.f20553s) != null) {
            cVar.b(v10, i10);
        }
    }

    void m(int i10) {
        c cVar;
        V v10 = this.f20551q.get();
        if (v10 != null && (cVar = this.f20553s) != null) {
            int i11 = this.f20541g;
            if (i10 > i11) {
                cVar.a(v10, (i11 - i10) / (this.f20550p - i11));
            } else {
                cVar.a(v10, (i11 - i10) / (i11 - this.f20540f));
            }
        }
    }

    View n(View view) {
        if (g1.U(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View n10 = n(viewGroup.getChildAt(i10));
                if (n10 != null) {
                    return n10;
                }
            }
            return null;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        View view;
        boolean z10;
        if (!v10.isShown()) {
            this.f20547m = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            q();
        }
        if (this.f20554t == null) {
            this.f20554t = VelocityTracker.obtain();
        }
        this.f20554t.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.f20557w = false;
                this.f20555u = -1;
                if (this.f20547m) {
                    this.f20547m = false;
                    return false;
                }
            }
        } else {
            int x10 = (int) motionEvent.getX();
            this.f20556v = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.f20552r;
            if (weakReference != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            if (view != null && coordinatorLayout.B(view, x10, this.f20556v)) {
                this.f20555u = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.f20557w = true;
            }
            if (this.f20555u == -1 && !coordinatorLayout.B(v10, x10, this.f20556v)) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f20547m = z10;
        }
        if (!this.f20547m && this.f20546l.P(motionEvent)) {
            return true;
        }
        View view2 = this.f20552r.get();
        if (actionMasked != 2 || view2 == null || this.f20547m || this.f20545k == 1 || coordinatorLayout.B(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || Math.abs(this.f20556v - motionEvent.getY()) <= this.f20546l.z()) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        int i11;
        if (g1.y(coordinatorLayout) && !g1.y(v10)) {
            v10.setFitsSystemWindows(true);
        }
        int top = v10.getTop();
        coordinatorLayout.I(v10, i10);
        this.f20550p = coordinatorLayout.getHeight();
        if (this.f20538d) {
            if (this.f20539e == 0) {
                this.f20539e = coordinatorLayout.getResources().getDimensionPixelSize(com.google.android.material.R$dimen.design_bottom_sheet_peek_height_min);
            }
            i11 = Math.max(this.f20539e, this.f20550p - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            i11 = this.f20537c;
        }
        int max = Math.max(0, this.f20550p - v10.getHeight());
        this.f20540f = max;
        this.f20541g = Math.max(this.f20550p - i11, max);
        int max2 = (int) Math.max(this.f20550p * this.f20535a, this.f20540f);
        this.f20542h = max2;
        int i12 = this.f20545k;
        if (i12 == 3) {
            g1.a0(v10, this.f20540f);
        } else if (i12 == 6) {
            g1.a0(v10, max2);
        } else if ((this.f20543i && i12 == 5) || i12 == 7) {
            g1.a0(v10, this.f20550p);
        } else if (i12 == 4) {
            g1.a0(v10, this.f20541g);
        } else if (i12 == 1 || i12 == 2) {
            g1.a0(v10, top - v10.getTop());
        }
        if (this.f20546l == null) {
            this.f20546l = b1.c.o(coordinatorLayout, this.f20558x);
        }
        this.f20551q = new WeakReference<>(v10);
        this.f20552r = new WeakReference<>(n(v10));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v10, View view, float f10, float f11) {
        if (view == this.f20552r.get() && (this.f20545k != 3 || super.onNestedPreFling(coordinatorLayout, v10, view, f10, f11))) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr, int i12) {
        if (view != this.f20552r.get()) {
            return;
        }
        int top = v10.getTop();
        int i13 = top - i11;
        if (i11 > 0) {
            int i14 = this.f20540f;
            if (i13 < i14) {
                int i15 = top - i14;
                iArr[1] = i15;
                g1.a0(v10, -i15);
                w(3);
            } else {
                iArr[1] = i11;
                g1.a0(v10, -i11);
                w(1);
            }
        } else if (i11 < 0 && !view.canScrollVertically(-1)) {
            int i16 = this.f20541g;
            if (i13 > i16 && !this.f20543i) {
                int i17 = top - i16;
                iArr[1] = i17;
                g1.a0(v10, -i17);
                w(4);
            } else {
                iArr[1] = i11;
                g1.a0(v10, -i11);
                w(1);
            }
        }
        m(v10.getTop());
        this.f20548n = i11;
        this.f20549o = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v10, dVar.a());
        int i10 = dVar.f20563c;
        if (i10 != 1 && i10 != 2) {
            this.f20545k = i10;
        } else {
            this.f20545k = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v10) {
        return new d(super.onSaveInstanceState(coordinatorLayout, v10), this.f20545k);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        this.f20548n = 0;
        this.f20549o = false;
        if ((i10 & 2) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r4, V r5, android.view.View r6, int r7) {
        /*
            r3 = this;
            int r4 = r5.getTop()
            int r7 = r3.f20540f
            r0 = 3
            if (r4 != r7) goto Ld
            r3.w(r0)
            return
        Ld:
            java.lang.ref.WeakReference<android.view.View> r4 = r3.f20552r
            if (r4 == 0) goto Lc1
            java.lang.Object r4 = r4.get()
            if (r6 != r4) goto Lc1
            boolean r4 = r3.f20549o
            if (r4 != 0) goto L1d
            goto Lc1
        L1d:
            int r4 = r3.f20548n
            r6 = 6
            if (r4 <= 0) goto L3f
            int r4 = r5.getTop()
            int r7 = r3.f20540f
            int r7 = r4 - r7
            int r7 = java.lang.Math.abs(r7)
            int r1 = r3.f20542h
            int r4 = r4 - r1
            int r4 = java.lang.Math.abs(r4)
            if (r7 >= r4) goto L3a
            int r4 = r3.f20540f
            goto L3d
        L3a:
            int r4 = r3.f20542h
        L3c:
            r0 = r6
        L3d:
            r6 = r0
            goto La2
        L3f:
            boolean r4 = r3.f20543i
            if (r4 == 0) goto L51
            float r4 = r3.p()
            boolean r4 = r3.x(r5, r4)
            if (r4 == 0) goto L51
            int r4 = r3.f20550p
            r6 = 5
            goto La2
        L51:
            int r4 = r3.f20548n
            r7 = 4
            if (r4 != 0) goto L87
            int r4 = r5.getTop()
            int r1 = r3.f20542h
            int r1 = r4 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.f20540f
            int r2 = r4 - r2
            int r2 = java.lang.Math.abs(r2)
            if (r1 >= r2) goto L6f
            int r4 = r3.f20542h
            goto L3c
        L6f:
            int r6 = r3.f20540f
            int r6 = r4 - r6
            int r6 = java.lang.Math.abs(r6)
            int r1 = r3.f20541g
            int r4 = r4 - r1
            int r4 = java.lang.Math.abs(r4)
            if (r6 >= r4) goto L83
            int r4 = r3.f20540f
            goto L3d
        L83:
            int r4 = r3.f20541g
            r0 = r7
            goto L3d
        L87:
            int r4 = r5.getTop()
            int r0 = r3.f20542h
            int r0 = r4 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r3.f20541g
            int r4 = r4 - r1
            int r4 = java.lang.Math.abs(r4)
            if (r0 >= r4) goto L9f
            int r4 = r3.f20542h
            goto La2
        L9f:
            int r4 = r3.f20541g
            r6 = r7
        La2:
            b1.c r7 = r3.f20546l
            int r0 = r5.getLeft()
            boolean r4 = r7.Q(r5, r0, r4)
            if (r4 == 0) goto Lbb
            r4 = 2
            r3.w(r4)
            com.hardsoftstudio.widget.AnchorSheetBehavior$e r4 = new com.hardsoftstudio.widget.AnchorSheetBehavior$e
            r4.<init>(r5, r6)
            androidx.core.view.g1.h0(r5, r4)
            goto Lbe
        Lbb:
            r3.w(r6)
        Lbe:
            r4 = 0
            r3.f20549o = r4
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hardsoftstudio.widget.AnchorSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (v10.isShown() && this.f20546l != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (this.f20545k == 1 && actionMasked == 0) {
                return true;
            }
            this.f20546l.F(motionEvent);
            if (actionMasked == 0) {
                q();
            }
            if (this.f20554t == null) {
                this.f20554t = VelocityTracker.obtain();
            }
            this.f20554t.addMovement(motionEvent);
            if (actionMasked == 2 && !this.f20547m && Math.abs(this.f20556v - motionEvent.getY()) > this.f20546l.z()) {
                this.f20546l.b(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            return !this.f20547m;
        }
        return false;
    }

    public void r(c cVar) {
        this.f20553s = cVar;
    }

    public void s(boolean z10) {
        this.f20543i = z10;
    }

    public final void t(int i10) {
        WeakReference<V> weakReference;
        V v10;
        boolean z10 = true;
        if (i10 == -1) {
            if (!this.f20538d) {
                this.f20538d = true;
            }
            z10 = false;
        } else {
            if (this.f20538d || this.f20537c != i10) {
                this.f20538d = false;
                this.f20537c = Math.max(0, i10);
                this.f20541g = this.f20550p - i10;
            }
            z10 = false;
        }
        if (z10 && this.f20545k == 4 && (weakReference = this.f20551q) != null && (v10 = weakReference.get()) != null) {
            v10.requestLayout();
        }
    }

    public void u(boolean z10) {
        this.f20544j = z10;
    }

    public final void v(int i10) {
        if (i10 == this.f20545k) {
            return;
        }
        WeakReference<V> weakReference = this.f20551q;
        if (weakReference == null) {
            if (i10 == 4 || i10 == 3 || i10 == 6 || ((this.f20543i && i10 == 5) || i10 == 7)) {
                this.f20545k = i10;
                return;
            }
            return;
        }
        V v10 = weakReference.get();
        if (v10 == null) {
            return;
        }
        ViewParent parent = v10.getParent();
        if (parent != null && parent.isLayoutRequested() && g1.S(v10)) {
            v10.post(new a(v10, i10));
        } else {
            y(v10, i10);
        }
    }

    boolean x(View view, float f10) {
        if (this.f20544j) {
            return true;
        }
        if (view.getTop() >= this.f20541g && Math.abs((view.getTop() + (f10 * 0.1f)) - this.f20541g) / this.f20537c > 0.5f) {
            return true;
        }
        return false;
    }

    void y(View view, int i10) {
        int i11;
        if (i10 == 6) {
            i11 = this.f20542h;
        } else if (i10 == 4) {
            i11 = this.f20541g;
        } else if (i10 == 3) {
            i11 = this.f20540f;
        } else if ((this.f20543i && i10 == 5) || i10 == 7) {
            i11 = this.f20550p;
        } else {
            throw new IllegalArgumentException("Illegal state argument: " + i10);
        }
        if (this.f20546l.Q(view, view.getLeft(), i11)) {
            w(2);
            g1.h0(view, new e(view, i10));
            return;
        }
        w(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class d extends a1.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        final int f20563c;

        /* loaded from: classes2.dex */
        static class a implements Parcelable.ClassLoaderCreator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f20563c = parcel.readInt();
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f20563c);
        }

        public d(Parcelable parcelable, int i10) {
            super(parcelable);
            this.f20563c = i10;
        }
    }

    public AnchorSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i10;
        this.f20535a = 0.5f;
        this.f20545k = 4;
        this.f20558x = new b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.R$styleable.BottomSheetBehavior_Layout);
        int i11 = com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i11);
        if (peekValue != null && (i10 = peekValue.data) == -1) {
            t(i10);
        } else {
            t(obtainStyledAttributes.getDimensionPixelSize(i11, -1));
        }
        s(obtainStyledAttributes.getBoolean(com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        u(obtainStyledAttributes.getBoolean(com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        obtainStyledAttributes.recycle();
        this.f20536b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
