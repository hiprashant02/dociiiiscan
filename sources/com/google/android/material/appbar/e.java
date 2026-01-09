package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HeaderBehavior.java */
/* loaded from: classes3.dex */
public abstract class e<V extends View> extends g<V> {

    /* renamed from: a  reason: collision with root package name */
    private Runnable f16740a;

    /* renamed from: b  reason: collision with root package name */
    OverScroller f16741b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f16742c;

    /* renamed from: d  reason: collision with root package name */
    private int f16743d;

    /* renamed from: e  reason: collision with root package name */
    private int f16744e;

    /* renamed from: f  reason: collision with root package name */
    private int f16745f;

    /* renamed from: g  reason: collision with root package name */
    private VelocityTracker f16746g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeaderBehavior.java */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final CoordinatorLayout f16747a;

        /* renamed from: b  reason: collision with root package name */
        private final V f16748b;

        a(CoordinatorLayout coordinatorLayout, V v10) {
            this.f16747a = coordinatorLayout;
            this.f16748b = v10;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f16748b != null && (overScroller = e.this.f16741b) != null) {
                if (overScroller.computeScrollOffset()) {
                    e eVar = e.this;
                    eVar.i(this.f16747a, this.f16748b, eVar.f16741b.getCurrY());
                    g1.h0(this.f16748b, this);
                    return;
                }
                e.this.g(this.f16747a, this.f16748b);
            }
        }
    }

    public e() {
        this.f16743d = -1;
        this.f16745f = -1;
    }

    private void b() {
        if (this.f16746g == null) {
            this.f16746g = VelocityTracker.obtain();
        }
    }

    boolean a(V v10) {
        return false;
    }

    final boolean c(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, float f10) {
        Runnable runnable = this.f16740a;
        if (runnable != null) {
            v10.removeCallbacks(runnable);
            this.f16740a = null;
        }
        if (this.f16741b == null) {
            this.f16741b = new OverScroller(v10.getContext());
        }
        this.f16741b.fling(0, getTopAndBottomOffset(), 0, Math.round(f10), 0, 0, i10, i11);
        if (this.f16741b.computeScrollOffset()) {
            a aVar = new a(coordinatorLayout, v10);
            this.f16740a = aVar;
            g1.h0(v10, aVar);
            return true;
        }
        g(coordinatorLayout, v10);
        return false;
    }

    int d(V v10) {
        return -v10.getHeight();
    }

    int e(V v10) {
        return v10.getHeight();
    }

    int f() {
        return getTopAndBottomOffset();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int h(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        return j(coordinatorLayout, v10, f() - i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        return j(coordinatorLayout, v10, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int j(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        int b10;
        int topAndBottomOffset = getTopAndBottomOffset();
        if (i11 != 0 && topAndBottomOffset >= i11 && topAndBottomOffset <= i12 && topAndBottomOffset != (b10 = w0.a.b(i10, i11, i12))) {
            setTopAndBottomOffset(b10);
            return topAndBottomOffset - b10;
        }
        return 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean z10;
        int findPointerIndex;
        if (this.f16745f < 0) {
            this.f16745f = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f16742c) {
            int i10 = this.f16743d;
            if (i10 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y10 - this.f16744e) > this.f16745f) {
                this.f16744e = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f16743d = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            if (a(v10) && coordinatorLayout.B(v10, x10, y11)) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f16742c = z10;
            if (z10) {
                this.f16744e = y11;
                this.f16743d = motionEvent.getPointerId(0);
                b();
                OverScroller overScroller = this.f16741b;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f16741b.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f16746g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r14.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L4e
            r4 = 2
            if (r0 == r4) goto L2d
            r12 = 3
            if (r0 == r12) goto L72
            r12 = 6
            if (r0 == r12) goto L13
            goto L4c
        L13:
            int r12 = r14.getActionIndex()
            if (r12 != 0) goto L1b
            r12 = r2
            goto L1c
        L1b:
            r12 = r3
        L1c:
            int r13 = r14.getPointerId(r12)
            r11.f16743d = r13
            float r12 = r14.getY(r12)
            r13 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 + r13
            int r12 = (int) r12
            r11.f16744e = r12
            goto L4c
        L2d:
            int r0 = r11.f16743d
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r1) goto L36
            return r3
        L36:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r1 = r11.f16744e
            int r7 = r1 - r0
            r11.f16744e = r0
            int r8 = r11.d(r13)
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.h(r5, r6, r7, r8, r9)
        L4c:
            r12 = r3
            goto L81
        L4e:
            android.view.VelocityTracker r0 = r11.f16746g
            if (r0 == 0) goto L72
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f16746g
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f16746g
            int r4 = r11.f16743d
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.e(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.c(r6, r7, r8, r9, r10)
            r12 = r2
            goto L73
        L72:
            r12 = r3
        L73:
            r11.f16742c = r3
            r11.f16743d = r1
            android.view.VelocityTracker r13 = r11.f16746g
            if (r13 == 0) goto L81
            r13.recycle()
            r13 = 0
            r11.f16746g = r13
        L81:
            android.view.VelocityTracker r13 = r11.f16746g
            if (r13 == 0) goto L88
            r13.addMovement(r14)
        L88:
            boolean r13 = r11.f16742c
            if (r13 != 0) goto L90
            if (r12 == 0) goto L8f
            goto L90
        L8f:
            r2 = r3
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.e.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16743d = -1;
        this.f16745f = -1;
    }

    void g(CoordinatorLayout coordinatorLayout, V v10) {
    }
}
