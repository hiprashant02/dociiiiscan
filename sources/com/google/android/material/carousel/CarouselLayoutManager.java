package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.util.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.google.android.material.R$dimen;
import com.google.android.material.carousel.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public class CarouselLayoutManager extends RecyclerView.o implements com.google.android.material.carousel.a {

    /* renamed from: s  reason: collision with root package name */
    private int f17003s;

    /* renamed from: t  reason: collision with root package name */
    private int f17004t;

    /* renamed from: u  reason: collision with root package name */
    private int f17005u;

    /* renamed from: x  reason: collision with root package name */
    private com.google.android.material.carousel.b f17008x;

    /* renamed from: y  reason: collision with root package name */
    private com.google.android.material.carousel.d f17009y;

    /* renamed from: z  reason: collision with root package name */
    private com.google.android.material.carousel.c f17010z;

    /* renamed from: v  reason: collision with root package name */
    private boolean f17006v = false;

    /* renamed from: w  reason: collision with root package name */
    private final c f17007w = new c();
    private int A = 0;

    /* loaded from: classes3.dex */
    class a extends p {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.p
        public int calculateDxToMakeVisible(View view, int i10) {
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return (int) (CarouselLayoutManager.this.f17003s - carouselLayoutManager.r2(carouselLayoutManager.f17009y.f(), CarouselLayoutManager.this.o0(view)));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.z
        public PointF computeScrollVectorForPosition(int i10) {
            if (CarouselLayoutManager.this.f17009y == null) {
                return null;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return new PointF(carouselLayoutManager.r2(carouselLayoutManager.f17009y.f(), i10) - CarouselLayoutManager.this.f17003s, 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        View f17012a;

        /* renamed from: b  reason: collision with root package name */
        float f17013b;

        /* renamed from: c  reason: collision with root package name */
        d f17014c;

        b(View view, float f10, d dVar) {
            this.f17012a = view;
            this.f17013b = f10;
            this.f17014c = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class c extends RecyclerView.n {

        /* renamed from: a  reason: collision with root package name */
        private final Paint f17015a;

        /* renamed from: b  reason: collision with root package name */
        private List<c.C0328c> f17016b;

        c() {
            Paint paint = new Paint();
            this.f17015a = paint;
            this.f17016b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        void f(List<c.C0328c> list) {
            this.f17016b = Collections.unmodifiableList(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            super.onDrawOver(canvas, recyclerView, a0Var);
            this.f17015a.setStrokeWidth(recyclerView.getResources().getDimension(R$dimen.m3_carousel_debug_keyline_width));
            for (c.C0328c c0328c : this.f17016b) {
                this.f17015a.setColor(androidx.core.graphics.a.c(-65281, -16776961, c0328c.f17032c));
                canvas.drawLine(c0328c.f17031b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).q2(), c0328c.f17031b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).n2(), this.f17015a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final c.C0328c f17017a;

        /* renamed from: b  reason: collision with root package name */
        final c.C0328c f17018b;

        d(c.C0328c c0328c, c.C0328c c0328c2) {
            boolean z10;
            if (c0328c.f17030a <= c0328c2.f17030a) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.a(z10);
            this.f17017a = c0328c;
            this.f17018b = c0328c2;
        }
    }

    public CarouselLayoutManager() {
        B2(new f());
    }

    private int A2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        int i22 = i2(i10, this.f17003s, this.f17004t, this.f17005u);
        this.f17003s += i22;
        D2();
        float d10 = this.f17010z.d() / 2.0f;
        int g22 = g2(o0(T(0)));
        Rect rect = new Rect();
        for (int i11 = 0; i11 < U(); i11++) {
            y2(T(i11), g22, d10, rect);
            g22 = b2(g22, (int) this.f17010z.d());
        }
        k2(vVar, a0Var);
        return i22;
    }

    private void C2(View view, float f10, d dVar) {
        if (view instanceof e) {
            c.C0328c c0328c = dVar.f17017a;
            float f11 = c0328c.f17032c;
            c.C0328c c0328c2 = dVar.f17018b;
            ((e) view).a(ta.a.b(f11, c0328c2.f17032c, c0328c.f17030a, c0328c2.f17030a, f10));
        }
    }

    private void D2() {
        com.google.android.material.carousel.c g10;
        int i10 = this.f17005u;
        int i11 = this.f17004t;
        if (i10 <= i11) {
            if (t2()) {
                g10 = this.f17009y.h();
            } else {
                g10 = this.f17009y.g();
            }
            this.f17010z = g10;
        } else {
            this.f17010z = this.f17009y.i(this.f17003s, i11, i10);
        }
        this.f17007w.f(this.f17010z.e());
    }

    private void E2() {
        if (this.f17006v && U() >= 1) {
            int i10 = 0;
            while (i10 < U() - 1) {
                int o02 = o0(T(i10));
                int i11 = i10 + 1;
                int o03 = o0(T(i11));
                if (o02 <= o03) {
                    i10 = i11;
                } else {
                    w2();
                    throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + o02 + "] and child at index [" + i11 + "] had adapter position [" + o03 + "].");
                }
            }
        }
    }

    private void a2(View view, int i10, float f10) {
        float d10 = this.f17010z.d() / 2.0f;
        p(view, i10);
        H0(view, (int) (f10 - d10), q2(), (int) (f10 + d10), n2());
    }

    private int b2(int i10, int i11) {
        if (t2()) {
            return i10 - i11;
        }
        return i10 + i11;
    }

    private int c2(int i10, int i11) {
        if (t2()) {
            return i10 + i11;
        }
        return i10 - i11;
    }

    private void d2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        int g22 = g2(i10);
        while (i10 < a0Var.b()) {
            b x22 = x2(vVar, g22, i10);
            if (!u2(x22.f17013b, x22.f17014c)) {
                g22 = b2(g22, (int) this.f17010z.d());
                if (!v2(x22.f17013b, x22.f17014c)) {
                    a2(x22.f17012a, -1, x22.f17013b);
                }
                i10++;
            } else {
                return;
            }
        }
    }

    private void e2(RecyclerView.v vVar, int i10) {
        int g22 = g2(i10);
        while (i10 >= 0) {
            b x22 = x2(vVar, g22, i10);
            if (!v2(x22.f17013b, x22.f17014c)) {
                g22 = c2(g22, (int) this.f17010z.d());
                if (!u2(x22.f17013b, x22.f17014c)) {
                    a2(x22.f17012a, 0, x22.f17013b);
                }
                i10--;
            } else {
                return;
            }
        }
    }

    private float f2(View view, float f10, d dVar) {
        c.C0328c c0328c = dVar.f17017a;
        float f11 = c0328c.f17031b;
        c.C0328c c0328c2 = dVar.f17018b;
        float b10 = ta.a.b(f11, c0328c2.f17031b, c0328c.f17030a, c0328c2.f17030a, f10);
        if (dVar.f17018b == this.f17010z.c() || dVar.f17017a == this.f17010z.h()) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            float d10 = (((ViewGroup.MarginLayoutParams) pVar).rightMargin + ((ViewGroup.MarginLayoutParams) pVar).leftMargin) / this.f17010z.d();
            c.C0328c c0328c3 = dVar.f17018b;
            return b10 + ((f10 - c0328c3.f17030a) * ((1.0f - c0328c3.f17032c) + d10));
        }
        return b10;
    }

    private int g2(int i10) {
        return b2(p2() - this.f17003s, (int) (this.f17010z.d() * i10));
    }

    private int h2(RecyclerView.a0 a0Var, com.google.android.material.carousel.d dVar) {
        com.google.android.material.carousel.c h10;
        c.C0328c f10;
        float f11;
        boolean t22 = t2();
        if (t22) {
            h10 = dVar.g();
        } else {
            h10 = dVar.h();
        }
        if (t22) {
            f10 = h10.a();
        } else {
            f10 = h10.f();
        }
        float b10 = ((a0Var.b() - 1) * h10.d()) + getPaddingEnd();
        if (t22) {
            f11 = -1.0f;
        } else {
            f11 = 1.0f;
        }
        float f12 = b10 * f11;
        float p22 = f10.f17030a - p2();
        float o22 = o2() - f10.f17030a;
        if (Math.abs(p22) > Math.abs(f12)) {
            return 0;
        }
        return (int) ((f12 - p22) + o22);
    }

    private static int i2(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        if (i14 > i13) {
            return i13 - i11;
        }
        return i10;
    }

    private int j2(com.google.android.material.carousel.d dVar) {
        com.google.android.material.carousel.c g10;
        c.C0328c a10;
        int i10;
        boolean t22 = t2();
        if (t22) {
            g10 = dVar.h();
        } else {
            g10 = dVar.g();
        }
        if (t22) {
            a10 = g10.f();
        } else {
            a10 = g10.a();
        }
        int paddingStart = getPaddingStart();
        if (t22) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        return (int) (((paddingStart * i10) + p2()) - c2((int) a10.f17030a, (int) (g10.d() / 2.0f)));
    }

    private void k2(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        z2(vVar);
        if (U() == 0) {
            e2(vVar, this.A - 1);
            d2(vVar, a0Var, this.A);
        } else {
            int o02 = o0(T(0));
            int o03 = o0(T(U() - 1));
            e2(vVar, o02 - 1);
            d2(vVar, a0Var, o03 + 1);
        }
        E2();
    }

    private float l2(View view) {
        Rect rect = new Rect();
        super.a0(view, rect);
        return rect.centerX();
    }

    private float m2(float f10, d dVar) {
        c.C0328c c0328c = dVar.f17017a;
        float f11 = c0328c.f17033d;
        c.C0328c c0328c2 = dVar.f17018b;
        return ta.a.b(f11, c0328c2.f17033d, c0328c.f17031b, c0328c2.f17031b, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n2() {
        return h0() - getPaddingBottom();
    }

    private int o2() {
        if (t2()) {
            return 0;
        }
        return v0();
    }

    private int p2() {
        if (t2()) {
            return v0();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int q2() {
        return getPaddingTop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int r2(com.google.android.material.carousel.c cVar, int i10) {
        if (t2()) {
            return (int) (((a() - cVar.f().f17030a) - (i10 * cVar.d())) - (cVar.d() / 2.0f));
        }
        return (int) (((i10 * cVar.d()) - cVar.a().f17030a) + (cVar.d() / 2.0f));
    }

    private static d s2(List<c.C0328c> list, float f10, boolean z10) {
        float f11;
        float f12 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f13 = -3.4028235E38f;
        float f14 = Float.MAX_VALUE;
        float f15 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            c.C0328c c0328c = list.get(i14);
            if (z10) {
                f11 = c0328c.f17031b;
            } else {
                f11 = c0328c.f17030a;
            }
            float abs = Math.abs(f11 - f10);
            if (f11 <= f10 && abs <= f12) {
                i10 = i14;
                f12 = abs;
            }
            if (f11 > f10 && abs <= f14) {
                i12 = i14;
                f14 = abs;
            }
            if (f11 <= f15) {
                i11 = i14;
                f15 = f11;
            }
            if (f11 > f13) {
                i13 = i14;
                f13 = f11;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new d(list.get(i10), list.get(i12));
    }

    private boolean t2() {
        if (k0() == 1) {
            return true;
        }
        return false;
    }

    private boolean u2(float f10, d dVar) {
        int c22 = c2((int) f10, (int) (m2(f10, dVar) / 2.0f));
        if (t2()) {
            if (c22 < 0) {
                return true;
            }
        } else if (c22 > a()) {
            return true;
        }
        return false;
    }

    private boolean v2(float f10, d dVar) {
        int b22 = b2((int) f10, (int) (m2(f10, dVar) / 2.0f));
        if (t2()) {
            if (b22 > a()) {
                return true;
            }
        } else if (b22 < 0) {
            return true;
        }
        return false;
    }

    private void w2() {
        if (this.f17006v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i10 = 0; i10 < U(); i10++) {
                View T = T(i10);
                float l22 = l2(T);
                Log.d("CarouselLayoutManager", "item position " + o0(T) + ", center:" + l22 + ", child index:" + i10);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    private b x2(RecyclerView.v vVar, float f10, int i10) {
        View o10 = vVar.o(i10);
        I0(o10, 0, 0);
        float b22 = b2((int) f10, (int) (this.f17010z.d() / 2.0f));
        d s22 = s2(this.f17010z.e(), b22, false);
        float f22 = f2(o10, b22, s22);
        C2(o10, b22, s22);
        return new b(o10, f22, s22);
    }

    private void y2(View view, float f10, float f11, Rect rect) {
        float b22 = b2((int) f10, (int) f11);
        d s22 = s2(this.f17010z.e(), b22, false);
        float f22 = f2(view, b22, s22);
        C2(view, b22, s22);
        super.a0(view, rect);
        view.offsetLeftAndRight((int) (f22 - (rect.left + f11)));
    }

    private void z2(RecyclerView.v vVar) {
        while (U() > 0) {
            View T = T(0);
            float l22 = l2(T);
            if (!v2(l22, s2(this.f17010z.e(), l22, true))) {
                break;
            }
            v1(T, vVar);
        }
        while (U() - 1 >= 0) {
            View T2 = T(U() - 1);
            float l23 = l2(T2);
            if (u2(l23, s2(this.f17010z.e(), l23, true))) {
                v1(T2, vVar);
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int B(RecyclerView.a0 a0Var) {
        return (int) this.f17009y.f().d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean B1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        com.google.android.material.carousel.d dVar = this.f17009y;
        if (dVar == null) {
            return false;
        }
        int r22 = r2(dVar.f(), o0(view)) - this.f17003s;
        if (z11 || r22 == 0) {
            return false;
        }
        recyclerView.scrollBy(r22, 0);
        return true;
    }

    public void B2(com.google.android.material.carousel.b bVar) {
        this.f17008x = bVar;
        this.f17009y = null;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C(RecyclerView.a0 a0Var) {
        return this.f17003s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int D(RecyclerView.a0 a0Var) {
        return this.f17005u - this.f17004t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int F1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (v()) {
            return A2(i10, vVar, a0Var);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void G1(int i10) {
        com.google.android.material.carousel.d dVar = this.f17009y;
        if (dVar == null) {
            return;
        }
        this.f17003s = r2(dVar.f(), i10);
        this.A = w0.a.b(i10, 0, Math.max(0, j0() - 1));
        D2();
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I0(View view, int i10, int i11) {
        float f10;
        if (view instanceof e) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            Rect rect = new Rect();
            u(view, rect);
            int i12 = i10 + rect.left + rect.right;
            int i13 = i11 + rect.top + rect.bottom;
            com.google.android.material.carousel.d dVar = this.f17009y;
            if (dVar != null) {
                f10 = dVar.f().d();
            } else {
                f10 = ((ViewGroup.MarginLayoutParams) pVar).width;
            }
            view.measure(RecyclerView.o.V(v0(), w0(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i12, (int) f10, v()), RecyclerView.o.V(h0(), i0(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) pVar).height, w()));
            return;
        }
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p O() {
        return new RecyclerView.p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void R1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i10);
        S1(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(AccessibilityEvent accessibilityEvent) {
        super.S0(accessibilityEvent);
        if (U() > 0) {
            accessibilityEvent.setFromIndex(o0(T(0)));
            accessibilityEvent.setToIndex(o0(T(U() - 1)));
        }
    }

    @Override // com.google.android.material.carousel.a
    public int a() {
        return v0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a0(View view, Rect rect) {
        super.a0(view, rect);
        float centerX = rect.centerX();
        float width = (rect.width() - m2(centerX, s2(this.f17010z.e(), centerX, true))) / 2.0f;
        rect.set((int) (rect.left + width), rect.top, (int) (rect.right - width), rect.bottom);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        boolean z10;
        int i10;
        if (a0Var.b() <= 0) {
            t1(vVar);
            this.A = 0;
            return;
        }
        boolean t22 = t2();
        if (this.f17009y == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            View o10 = vVar.o(0);
            I0(o10, 0, 0);
            com.google.android.material.carousel.c b10 = this.f17008x.b(this, o10);
            if (t22) {
                b10 = com.google.android.material.carousel.c.j(b10);
            }
            this.f17009y = com.google.android.material.carousel.d.e(this, b10);
        }
        int j22 = j2(this.f17009y);
        int h22 = h2(a0Var, this.f17009y);
        if (t22) {
            i10 = h22;
        } else {
            i10 = j22;
        }
        this.f17004t = i10;
        if (t22) {
            h22 = j22;
        }
        this.f17005u = h22;
        if (z10) {
            this.f17003s = j22;
        } else {
            int i11 = this.f17003s;
            this.f17003s = i11 + i2(0, i11, i10, h22);
        }
        this.A = w0.a.b(this.A, 0, a0Var.b());
        D2();
        H(vVar);
        k2(vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g1(RecyclerView.a0 a0Var) {
        super.g1(a0Var);
        if (U() == 0) {
            this.A = 0;
        } else {
            this.A = o0(T(0));
        }
        E2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean v() {
        return true;
    }
}
