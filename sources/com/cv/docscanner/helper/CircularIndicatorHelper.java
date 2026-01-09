package com.cv.docscanner.helper;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.R$styleable;
/* loaded from: classes2.dex */
public class CircularIndicatorHelper extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f12120a;

    /* renamed from: b  reason: collision with root package name */
    private final int f12121b;

    /* renamed from: c  reason: collision with root package name */
    private final int f12122c;

    /* renamed from: d  reason: collision with root package name */
    private final int f12123d;

    /* renamed from: e  reason: collision with root package name */
    private final int f12124e;

    /* renamed from: f  reason: collision with root package name */
    private int f12125f;

    /* renamed from: g  reason: collision with root package name */
    private int f12126g;

    /* renamed from: h  reason: collision with root package name */
    private int f12127h;

    /* renamed from: i  reason: collision with root package name */
    private float f12128i;

    /* renamed from: j  reason: collision with root package name */
    private float f12129j;

    /* renamed from: k  reason: collision with root package name */
    private float f12130k;

    /* renamed from: l  reason: collision with root package name */
    private SparseArray<Float> f12131l;

    /* renamed from: m  reason: collision with root package name */
    private int f12132m;

    /* renamed from: n  reason: collision with root package name */
    private final Paint f12133n;

    /* renamed from: o  reason: collision with root package name */
    private final ArgbEvaluator f12134o;

    /* renamed from: p  reason: collision with root package name */
    private int f12135p;

    /* renamed from: q  reason: collision with root package name */
    private int f12136q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f12137r;

    /* renamed from: s  reason: collision with root package name */
    private Runnable f12138s;

    /* renamed from: t  reason: collision with root package name */
    private b<?> f12139t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f12140u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f12141a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f12142b;

        a(Object obj, b bVar) {
            this.f12141a = obj;
            this.f12142b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            CircularIndicatorHelper.this.f12132m = -1;
            CircularIndicatorHelper.this.c(this.f12141a, this.f12142b);
        }
    }

    /* loaded from: classes2.dex */
    public interface b<T> {
        void a(CircularIndicatorHelper circularIndicatorHelper, T t10);

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class c implements b<RecyclerView> {

        /* renamed from: a  reason: collision with root package name */
        private CircularIndicatorHelper f12144a;

        /* renamed from: b  reason: collision with root package name */
        private RecyclerView f12145b;

        /* renamed from: c  reason: collision with root package name */
        private LinearLayoutManager f12146c;

        /* renamed from: d  reason: collision with root package name */
        private RecyclerView.Adapter<?> f12147d;

        /* renamed from: e  reason: collision with root package name */
        private RecyclerView.t f12148e;

        /* renamed from: f  reason: collision with root package name */
        private RecyclerView.i f12149f;

        /* renamed from: i  reason: collision with root package name */
        private int f12152i;

        /* renamed from: j  reason: collision with root package name */
        private int f12153j;

        /* renamed from: h  reason: collision with root package name */
        private final int f12151h = 0;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f12150g = true;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class a extends RecyclerView.i {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CircularIndicatorHelper f12155a;

            a(CircularIndicatorHelper circularIndicatorHelper) {
                this.f12155a = circularIndicatorHelper;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void a() {
                this.f12155a.setDotCount(c.this.f12147d.getItemCount());
                c.this.q();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void b(int i10, int i11) {
                a();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void c(int i10, int i11, Object obj) {
                a();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void d(int i10, int i11) {
                a();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void e(int i10, int i11, int i12) {
                a();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void f(int i10, int i11) {
                a();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class b extends RecyclerView.t {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CircularIndicatorHelper f12157a;

            b(CircularIndicatorHelper circularIndicatorHelper) {
                this.f12157a = circularIndicatorHelper;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.t
            public void a(RecyclerView recyclerView, int i10) {
                int h10;
                if (i10 == 0 && c.this.p() && (h10 = c.this.h()) != -1) {
                    this.f12157a.setDotCount(c.this.f12147d.getItemCount());
                    if (h10 < c.this.f12147d.getItemCount()) {
                        this.f12157a.setCurrentPosition(h10);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.t
            public void b(RecyclerView recyclerView, int i10, int i11) {
                c.this.q();
            }
        }

        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int h() {
            RecyclerView.e0 X;
            for (int i10 = 0; i10 < this.f12145b.getChildCount(); i10++) {
                View childAt = this.f12145b.getChildAt(i10);
                float x10 = childAt.getX();
                int measuredWidth = childAt.getMeasuredWidth();
                float m10 = m();
                float n10 = n();
                if (this.f12146c.w2() == 1) {
                    x10 = childAt.getY();
                    measuredWidth = childAt.getMeasuredHeight();
                    m10 = o();
                    n10 = l();
                }
                if (x10 >= m10 && x10 + measuredWidth <= n10 && (X = this.f12145b.X(childAt)) != null && X.getAdapterPosition() != -1) {
                    return X.getAdapterPosition();
                }
            }
            return -1;
        }

        private View i() {
            int y10;
            int U = this.f12146c.U();
            View view = null;
            if (U == 0) {
                return null;
            }
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < U; i11++) {
                View T = this.f12146c.T(i11);
                if (this.f12146c.w2() == 0) {
                    y10 = (int) T.getX();
                    if (T.getMeasuredWidth() + y10 < i10) {
                        if (T.getMeasuredWidth() + y10 < m()) {
                        }
                        view = T;
                        i10 = y10;
                    }
                } else {
                    y10 = (int) T.getY();
                    if (T.getMeasuredHeight() + y10 < i10) {
                        if (T.getMeasuredHeight() + y10 < l()) {
                        }
                        view = T;
                        i10 = y10;
                    }
                }
            }
            return view;
        }

        private float j() {
            int i10;
            if (this.f12153j == 0) {
                for (int i11 = 0; i11 < this.f12145b.getChildCount(); i11++) {
                    View childAt = this.f12145b.getChildAt(i11);
                    if (childAt.getMeasuredHeight() != 0) {
                        i10 = childAt.getMeasuredHeight();
                        this.f12153j = i10;
                        break;
                    }
                }
            }
            i10 = this.f12153j;
            return i10;
        }

        private float k() {
            int i10;
            if (this.f12152i == 0) {
                for (int i11 = 0; i11 < this.f12145b.getChildCount(); i11++) {
                    View childAt = this.f12145b.getChildAt(i11);
                    if (childAt.getMeasuredWidth() != 0) {
                        i10 = childAt.getMeasuredWidth();
                        this.f12152i = i10;
                        break;
                    }
                }
            }
            i10 = this.f12152i;
            return i10;
        }

        private float l() {
            float f10;
            float j10;
            if (this.f12150g) {
                f10 = (this.f12145b.getMeasuredHeight() - j()) / 2.0f;
                j10 = j();
            } else {
                f10 = this.f12151h;
                j10 = j();
            }
            return f10 + j10;
        }

        private float m() {
            if (this.f12150g) {
                return (this.f12145b.getMeasuredWidth() - k()) / 2.0f;
            }
            return this.f12151h;
        }

        private float n() {
            float f10;
            float k10;
            if (this.f12150g) {
                f10 = (this.f12145b.getMeasuredWidth() - k()) / 2.0f;
                k10 = k();
            } else {
                f10 = this.f12151h;
                k10 = k();
            }
            return f10 + k10;
        }

        private float o() {
            if (this.f12150g) {
                return (this.f12145b.getMeasuredHeight() - j()) / 2.0f;
            }
            return this.f12151h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean p() {
            if (h() != -1) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q() {
            int i02;
            float l10;
            int measuredHeight;
            View i10 = i();
            if (i10 == null || (i02 = this.f12145b.i0(i10)) == -1) {
                return;
            }
            int itemCount = this.f12147d.getItemCount();
            if (i02 >= itemCount && itemCount != 0) {
                i02 %= itemCount;
            }
            if (this.f12146c.w2() == 0) {
                l10 = m() - i10.getX();
                measuredHeight = i10.getMeasuredWidth();
            } else {
                l10 = l() - i10.getY();
                measuredHeight = i10.getMeasuredHeight();
            }
            float f10 = l10 / measuredHeight;
            if (f10 >= 0.0f && f10 <= 1.0f && i02 < itemCount) {
                this.f12144a.j(i02, f10);
            }
        }

        @Override // com.cv.docscanner.helper.CircularIndicatorHelper.b
        public void b() {
            this.f12147d.unregisterAdapterDataObserver(this.f12149f);
            this.f12145b.k1(this.f12148e);
            this.f12152i = 0;
        }

        @Override // com.cv.docscanner.helper.CircularIndicatorHelper.b
        /* renamed from: g */
        public void a(CircularIndicatorHelper circularIndicatorHelper, RecyclerView recyclerView) {
            if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                if (recyclerView.getAdapter() != null) {
                    this.f12146c = (LinearLayoutManager) recyclerView.getLayoutManager();
                    this.f12145b = recyclerView;
                    this.f12147d = recyclerView.getAdapter();
                    this.f12144a = circularIndicatorHelper;
                    a aVar = new a(circularIndicatorHelper);
                    this.f12149f = aVar;
                    this.f12147d.registerAdapterDataObserver(aVar);
                    circularIndicatorHelper.setDotCount(this.f12147d.getItemCount());
                    q();
                    b bVar = new b(circularIndicatorHelper);
                    this.f12148e = bVar;
                    this.f12145b.l(bVar);
                    return;
                }
                throw new IllegalStateException("RecyclerView has not Adapter attached");
            }
            throw new IllegalStateException("Only LinearLayoutManager is supported");
        }
    }

    public CircularIndicatorHelper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.scrollingPagerIndicatorStyle);
    }

    private void b(float f10, int i10) {
        int i11 = this.f12132m;
        int i12 = this.f12125f;
        if (i11 <= i12) {
            this.f12128i = 0.0f;
        } else if (!this.f12137r && i11 > i12) {
            this.f12128i = (g(i10) + (this.f12124e * f10)) - (this.f12129j / 2.0f);
            int i13 = this.f12125f / 2;
            float g10 = g((getDotCount() - 1) - i13);
            if (this.f12128i + (this.f12129j / 2.0f) < g(i13)) {
                this.f12128i = g(i13) - (this.f12129j / 2.0f);
                return;
            }
            float f11 = this.f12128i;
            float f12 = this.f12129j;
            if (f11 + (f12 / 2.0f) > g10) {
                this.f12128i = g10 - (f12 / 2.0f);
            }
        } else {
            this.f12128i = (g(this.f12120a / 2) + (this.f12124e * f10)) - (this.f12129j / 2.0f);
        }
    }

    private int e(float f10) {
        return ((Integer) this.f12134o.evaluate(f10, Integer.valueOf(this.f12135p), Integer.valueOf(this.f12136q))).intValue();
    }

    private float g(int i10) {
        return this.f12130k + (i10 * this.f12124e);
    }

    private int getDotCount() {
        if (this.f12137r && this.f12132m > this.f12125f) {
            return this.f12120a;
        }
        return this.f12132m;
    }

    private float h(int i10) {
        Float f10 = this.f12131l.get(i10);
        if (f10 != null) {
            return f10.floatValue();
        }
        return 0.0f;
    }

    private void i(int i10) {
        float f10;
        if (this.f12132m == i10 && this.f12140u) {
            return;
        }
        this.f12132m = i10;
        this.f12140u = true;
        this.f12131l = new SparseArray<>();
        if (i10 < this.f12126g) {
            requestLayout();
            invalidate();
            return;
        }
        if (this.f12137r && this.f12132m > this.f12125f) {
            f10 = 0.0f;
        } else {
            f10 = this.f12123d / 2;
        }
        this.f12130k = f10;
        this.f12129j = ((this.f12125f - 1) * this.f12124e) + this.f12123d;
        requestLayout();
        invalidate();
    }

    private void l(int i10, float f10) {
        if (this.f12131l != null && getDotCount() != 0) {
            m(i10, 1.0f - Math.abs(f10));
        }
    }

    private void m(int i10, float f10) {
        if (f10 == 0.0f) {
            this.f12131l.remove(i10);
        } else {
            this.f12131l.put(i10, Float.valueOf(f10));
        }
    }

    private void n(int i10) {
        if (!this.f12137r || this.f12132m < this.f12125f) {
            this.f12131l.clear();
            this.f12131l.put(i10, Float.valueOf(1.0f));
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void c(T t10, b<T> bVar) {
        f();
        bVar.a(this, t10);
        this.f12139t = bVar;
        this.f12138s = new a(t10, bVar);
    }

    public void d(RecyclerView recyclerView) {
        c(recyclerView, new c());
    }

    public void f() {
        b<?> bVar = this.f12139t;
        if (bVar != null) {
            bVar.b();
            this.f12139t = null;
            this.f12138s = null;
        }
        this.f12140u = false;
    }

    public int getDotColor() {
        return this.f12135p;
    }

    public int getOrientation() {
        return this.f12127h;
    }

    public int getSelectedDotColor() {
        return this.f12136q;
    }

    public int getVisibleDotCount() {
        return this.f12125f;
    }

    public int getVisibleDotThreshold() {
        return this.f12126g;
    }

    public void j(int i10, float f10) {
        int i11;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            if (i10 >= 0 && (i10 == 0 || i10 < this.f12132m)) {
                if (!this.f12137r || ((i11 = this.f12132m) <= this.f12125f && i11 > 1)) {
                    this.f12131l.clear();
                    if (this.f12127h == 0) {
                        l(i10, f10);
                        int i12 = this.f12132m;
                        if (i10 < i12 - 1) {
                            l(i10 + 1, 1.0f - f10);
                        } else if (i12 > 1) {
                            l(0, 1.0f - f10);
                        }
                    } else {
                        l(i10 - 1, f10);
                        l(i10, 1.0f - f10);
                    }
                    invalidate();
                }
                if (this.f12127h == 0) {
                    b(f10, i10);
                } else {
                    b(f10, i10 - 1);
                }
                invalidate();
                return;
            }
            throw new IndexOutOfBoundsException("page must be [0, adapter.getItemCount())");
        }
        throw new IllegalArgumentException("Offset must be [0, 1]");
    }

    public void k() {
        Runnable runnable = this.f12138s;
        if (runnable != null) {
            runnable.run();
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i10;
        float h10;
        int i11;
        float f10;
        int i12;
        int dotCount = getDotCount();
        if (dotCount < this.f12126g) {
            return;
        }
        int i13 = this.f12124e;
        float f11 = (((i10 - this.f12122c) / 2) + i13) * 0.7f;
        float f12 = this.f12123d / 2;
        float f13 = i13 * 0.85714287f;
        float f14 = this.f12128i;
        int i14 = ((int) (f14 - this.f12130k)) / i13;
        int g10 = (((int) ((f14 + this.f12129j) - g(i14))) / this.f12124e) + i14;
        if (i14 == 0 && g10 + 1 > dotCount) {
            g10 = dotCount - 1;
        }
        while (i14 <= g10) {
            float g11 = g(i14);
            float f15 = this.f12128i;
            if (g11 >= f15) {
                float f16 = this.f12129j;
                if (g11 < f15 + f16) {
                    if (this.f12137r && this.f12132m > this.f12125f) {
                        float f17 = f15 + (f16 / 2.0f);
                        if (g11 >= f17 - f13 && g11 <= f17) {
                            h10 = ((g11 - f17) + f13) / f13;
                        } else if (g11 > f17 && g11 < f17 + f13) {
                            h10 = 1.0f - ((g11 - f17) / f13);
                        } else {
                            h10 = 0.0f;
                        }
                    } else {
                        h10 = h(i14);
                    }
                    float f18 = this.f12122c + ((this.f12123d - i11) * h10);
                    if (this.f12132m > this.f12125f) {
                        if (!this.f12137r && (i14 == 0 || i14 == dotCount - 1)) {
                            f10 = f12;
                        } else {
                            f10 = f11;
                        }
                        int width = getWidth();
                        if (this.f12127h == 1) {
                            width = getHeight();
                        }
                        float f19 = this.f12128i;
                        if (g11 - f19 < f10) {
                            float f20 = ((g11 - f19) * f18) / f10;
                            i12 = this.f12121b;
                            if (f20 > i12) {
                                if (f20 < f18) {
                                    f18 = f20;
                                }
                            }
                            f18 = i12;
                        } else {
                            float f21 = width;
                            if (g11 - f19 > f21 - f10) {
                                float f22 = ((((-g11) + f19) + f21) * f18) / f10;
                                i12 = this.f12121b;
                                if (f22 > i12) {
                                    if (f22 < f18) {
                                        f18 = f22;
                                    }
                                }
                                f18 = i12;
                            }
                        }
                    }
                    this.f12133n.setColor(e(h10));
                    if (this.f12127h == 0) {
                        canvas.drawCircle(g11 - this.f12128i, getMeasuredHeight() / 2, f18 / 2.0f, this.f12133n);
                    } else {
                        canvas.drawCircle(getMeasuredWidth() / 2, g11 - this.f12128i, f18 / 2.0f, this.f12133n);
                    }
                }
            }
            i14++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            int r0 = r4.f12127h
            r1 = 1073741824(0x40000000, float:2.0)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L40
            boolean r5 = r4.isInEditMode()
            if (r5 == 0) goto L19
            int r5 = r4.f12125f
            int r5 = r5 + (-1)
            int r0 = r4.f12124e
            int r5 = r5 * r0
            int r0 = r4.f12123d
        L17:
            int r5 = r5 + r0
            goto L2b
        L19:
            int r5 = r4.f12132m
            int r0 = r4.f12125f
            if (r5 < r0) goto L23
            float r5 = r4.f12129j
            int r5 = (int) r5
            goto L2b
        L23:
            int r5 = r5 + (-1)
            int r0 = r4.f12124e
            int r5 = r5 * r0
            int r0 = r4.f12123d
            goto L17
        L2b:
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            int r3 = r4.f12123d
            if (r0 == r2) goto L3b
            if (r0 == r1) goto L77
            r6 = r3
            goto L77
        L3b:
            int r6 = java.lang.Math.min(r3, r6)
            goto L77
        L40:
            boolean r6 = r4.isInEditMode()
            if (r6 == 0) goto L51
            int r6 = r4.f12125f
            int r6 = r6 + (-1)
            int r0 = r4.f12124e
            int r6 = r6 * r0
            int r0 = r4.f12123d
        L4f:
            int r6 = r6 + r0
            goto L63
        L51:
            int r6 = r4.f12132m
            int r0 = r4.f12125f
            if (r6 < r0) goto L5b
            float r6 = r4.f12129j
            int r6 = (int) r6
            goto L63
        L5b:
            int r6 = r6 + (-1)
            int r0 = r4.f12124e
            int r6 = r6 * r0
            int r0 = r4.f12123d
            goto L4f
        L63:
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r3 = r4.f12123d
            if (r0 == r2) goto L73
            if (r0 == r1) goto L77
            r5 = r3
            goto L77
        L73:
            int r5 = java.lang.Math.min(r3, r5)
        L77:
            r4.setMeasuredDimension(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.docscanner.helper.CircularIndicatorHelper.onMeasure(int, int):void");
    }

    public void setCurrentPosition(int i10) {
        if (i10 != 0 && (i10 < 0 || i10 >= this.f12132m)) {
            throw new IndexOutOfBoundsException("Position must be [0, adapter.getItemCount()]");
        }
        if (this.f12132m == 0) {
            return;
        }
        b(0.0f, i10);
        n(i10);
    }

    public void setDotColor(int i10) {
        this.f12135p = i10;
        invalidate();
    }

    public void setDotCount(int i10) {
        i(i10);
    }

    public void setLooped(boolean z10) {
        this.f12137r = z10;
        k();
        invalidate();
    }

    public void setOrientation(int i10) {
        this.f12127h = i10;
        if (this.f12138s != null) {
            k();
        } else {
            requestLayout();
        }
    }

    public void setSelectedDotColor(int i10) {
        this.f12136q = i10;
        invalidate();
    }

    public void setVisibleDotCount(int i10) {
        if (i10 % 2 != 0) {
            this.f12125f = i10;
            this.f12120a = i10 + 2;
            if (this.f12138s != null) {
                k();
                return;
            } else {
                requestLayout();
                return;
            }
        }
        throw new IllegalArgumentException("visibleDotCount must be odd");
    }

    public void setVisibleDotThreshold(int i10) {
        this.f12126g = i10;
        if (this.f12138s != null) {
            k();
        } else {
            requestLayout();
        }
    }

    public CircularIndicatorHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12134o = new ArgbEvaluator();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingPagerIndicator, i10, R.style.ScrollingPagerIndicator);
        int color = obtainStyledAttributes.getColor(0, 0);
        this.f12135p = color;
        this.f12136q = obtainStyledAttributes.getColor(2, color);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f12122c = dimensionPixelSize;
        this.f12123d = obtainStyledAttributes.getDimensionPixelSize(3, 0);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        this.f12121b = dimensionPixelSize2 <= dimensionPixelSize ? dimensionPixelSize2 : -1;
        this.f12124e = obtainStyledAttributes.getDimensionPixelSize(5, 0) + dimensionPixelSize;
        this.f12137r = obtainStyledAttributes.getBoolean(6, false);
        int i11 = obtainStyledAttributes.getInt(8, 0);
        setVisibleDotCount(i11);
        this.f12126g = obtainStyledAttributes.getInt(9, 2);
        this.f12127h = obtainStyledAttributes.getInt(7, 0);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f12133n = paint;
        paint.setAntiAlias(true);
        if (isInEditMode()) {
            setDotCount(i11);
            j(i11 / 2, 0.0f);
        }
    }
}
