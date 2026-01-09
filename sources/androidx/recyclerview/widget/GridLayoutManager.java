package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.core.view.accessibility.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    boolean I;
    int J;
    int[] K;
    View[] L;
    final SparseIntArray M;
    final SparseIntArray N;
    c O;
    final Rect P;
    private boolean Q;

    /* loaded from: classes.dex */
    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final SparseIntArray f6045a = new SparseIntArray();

        /* renamed from: b  reason: collision with root package name */
        final SparseIntArray f6046b = new SparseIntArray();

        /* renamed from: c  reason: collision with root package name */
        private boolean f6047c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f6048d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 >= 0 && i13 < sparseIntArray.size()) {
                return sparseIntArray.keyAt(i13);
            }
            return -1;
        }

        int b(int i10, int i11) {
            if (!this.f6048d) {
                return d(i10, i11);
            }
            int i12 = this.f6046b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int d10 = d(i10, i11);
            this.f6046b.put(i10, d10);
            return d10;
        }

        int c(int i10, int i11) {
            if (!this.f6047c) {
                return e(i10, i11);
            }
            int i12 = this.f6045a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int e10 = e(i10, i11);
            this.f6045a.put(i10, e10);
            return e10;
        }

        public int d(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int a10;
            if (this.f6048d && (a10 = a(this.f6046b, i10)) != -1) {
                i12 = this.f6046b.get(a10);
                i13 = a10 + 1;
                i14 = c(a10, i11) + f(a10);
                if (i14 == i11) {
                    i12++;
                    i14 = 0;
                }
            } else {
                i12 = 0;
                i13 = 0;
                i14 = 0;
            }
            int f10 = f(i10);
            while (i13 < i10) {
                int f11 = f(i13);
                i14 += f11;
                if (i14 == i11) {
                    i12++;
                    i14 = 0;
                } else if (i14 > i11) {
                    i12++;
                    i14 = f11;
                }
                i13++;
            }
            if (i14 + f10 > i11) {
                return i12 + 1;
            }
            return i12;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int e(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.f(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.f6047c
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.f6045a
                int r2 = a(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.f6045a
                int r3 = r3.get(r2)
                int r4 = r5.f(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = r1
                r3 = r2
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.f(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = r1
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.e(int, int):int");
        }

        public abstract int f(int i10);

        public void g() {
            this.f6046b.clear();
        }

        public void h() {
            this.f6045a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        n3(RecyclerView.o.p0(context, attributeSet, i10, i11).f6190b);
    }

    private void W2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.L[i11];
            b bVar = (b) view.getLayoutParams();
            int j32 = j3(vVar, a0Var, o0(view));
            bVar.f6044f = j32;
            bVar.f6043e = i14;
            i14 += j32;
            i11 += i13;
        }
    }

    private void X2() {
        int U = U();
        for (int i10 = 0; i10 < U; i10++) {
            b bVar = (b) T(i10).getLayoutParams();
            int a10 = bVar.a();
            this.M.put(a10, bVar.i());
            this.N.put(a10, bVar.h());
        }
    }

    private void Y2(int i10) {
        this.K = Z2(this.K, this.J, i10);
    }

    static int[] Z2(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 > 0 && i10 - i13 < i15) {
                i12 = i14 + 1;
                i13 -= i10;
            } else {
                i12 = i14;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void a3() {
        this.M.clear();
        this.N.clear();
    }

    private int b3(RecyclerView.a0 a0Var) {
        int max;
        if (U() != 0 && a0Var.b() != 0) {
            c2();
            boolean z22 = z2();
            View h22 = h2(!z22, true);
            View g22 = g2(!z22, true);
            if (h22 != null && g22 != null) {
                int b10 = this.O.b(o0(h22), this.J);
                int b11 = this.O.b(o0(g22), this.J);
                int min = Math.min(b10, b11);
                int max2 = Math.max(b10, b11);
                int b12 = this.O.b(a0Var.b() - 1, this.J) + 1;
                if (this.f6054x) {
                    max = Math.max(0, (b12 - max2) - 1);
                } else {
                    max = Math.max(0, min);
                }
                if (!z22) {
                    return max;
                }
                return Math.round((max * (Math.abs(this.f6051u.d(g22) - this.f6051u.g(h22)) / ((this.O.b(o0(g22), this.J) - this.O.b(o0(h22), this.J)) + 1))) + (this.f6051u.m() - this.f6051u.g(h22)));
            }
        }
        return 0;
    }

    private int c3(RecyclerView.a0 a0Var) {
        if (U() != 0 && a0Var.b() != 0) {
            c2();
            View h22 = h2(!z2(), true);
            View g22 = g2(!z2(), true);
            if (h22 != null && g22 != null) {
                if (!z2()) {
                    return this.O.b(a0Var.b() - 1, this.J) + 1;
                }
                int d10 = this.f6051u.d(g22) - this.f6051u.g(h22);
                int b10 = this.O.b(o0(h22), this.J);
                return (int) ((d10 / ((this.O.b(o0(g22), this.J) - b10) + 1)) * (this.O.b(a0Var.b() - 1, this.J) + 1));
            }
        }
        return 0;
    }

    private void d3(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        boolean z10;
        if (i10 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i32 = i3(vVar, a0Var, aVar.f6058b);
        if (z10) {
            while (i32 > 0) {
                int i11 = aVar.f6058b;
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    aVar.f6058b = i12;
                    i32 = i3(vVar, a0Var, i12);
                } else {
                    return;
                }
            }
            return;
        }
        int b10 = a0Var.b() - 1;
        int i13 = aVar.f6058b;
        while (i13 < b10) {
            int i14 = i13 + 1;
            int i33 = i3(vVar, a0Var, i14);
            if (i33 <= i32) {
                break;
            }
            i13 = i14;
            i32 = i33;
        }
        aVar.f6058b = i13;
    }

    private void e3() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    private int h3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.e()) {
            return this.O.b(i10, this.J);
        }
        int f10 = vVar.f(i10);
        if (f10 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
            return 0;
        }
        return this.O.b(f10, this.J);
    }

    private int i3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.e()) {
            return this.O.c(i10, this.J);
        }
        int i11 = this.N.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int f10 = vVar.f(i10);
        if (f10 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
            return 0;
        }
        return this.O.c(f10, this.J);
    }

    private int j3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.e()) {
            return this.O.f(i10);
        }
        int i11 = this.M.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int f10 = vVar.f(i10);
        if (f10 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
            return 1;
        }
        return this.O.f(f10);
    }

    private void k3(float f10, int i10) {
        Y2(Math.max(Math.round(f10 * this.J), i10));
    }

    private void l3(View view, int i10, boolean z10) {
        int i11;
        int i12;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f6194b;
        int i13 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i14 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int f32 = f3(bVar.f6043e, bVar.f6044f);
        if (this.f6049s == 1) {
            i12 = RecyclerView.o.V(f32, i10, i14, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            i11 = RecyclerView.o.V(this.f6051u.n(), i0(), i13, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int V = RecyclerView.o.V(f32, i10, i13, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int V2 = RecyclerView.o.V(this.f6051u.n(), w0(), i14, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            i11 = V;
            i12 = V2;
        }
        m3(view, i12, i11, z10);
    }

    private void m3(View view, int i10, int i11, boolean z10) {
        boolean O1;
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z10) {
            O1 = Q1(view, i10, i11, pVar);
        } else {
            O1 = O1(view, i10, i11, pVar);
        }
        if (O1) {
            view.measure(i10, i11);
        }
    }

    private void p3() {
        int h02;
        int paddingTop;
        if (w2() == 1) {
            h02 = v0() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            h02 = h0() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        Y2(h02 - paddingTop);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x009f, code lost:
        r21.f6063b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void A2(androidx.recyclerview.widget.RecyclerView.v r18, androidx.recyclerview.widget.RecyclerView.a0 r19, androidx.recyclerview.widget.LinearLayoutManager.c r20, androidx.recyclerview.widget.LinearLayoutManager.b r21) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.A2(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int C(RecyclerView.a0 a0Var) {
        if (this.Q) {
            return b3(a0Var);
        }
        return super.C(a0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void C2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        super.C2(vVar, a0Var, aVar, i10);
        p3();
        if (a0Var.b() > 0 && !a0Var.e()) {
            d3(vVar, a0Var, aVar, i10);
        }
        e3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int D(RecyclerView.a0 a0Var) {
        if (this.Q) {
            return c3(a0Var);
        }
        return super.D(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int F(RecyclerView.a0 a0Var) {
        if (this.Q) {
            return b3(a0Var);
        }
        return super.F(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int F1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        p3();
        e3();
        return super.F1(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int G(RecyclerView.a0 a0Var) {
        if (this.Q) {
            return c3(a0Var);
        }
        return super.G(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int H1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        p3();
        e3();
        return super.H1(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L1(Rect rect, int i10, int i11) {
        int y10;
        int y11;
        if (this.K == null) {
            super.L1(rect, i10, i11);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f6049s == 1) {
            y11 = RecyclerView.o.y(i11, rect.height() + paddingTop, m0());
            int[] iArr = this.K;
            y10 = RecyclerView.o.y(i10, iArr[iArr.length - 1] + paddingLeft, n0());
        } else {
            y10 = RecyclerView.o.y(i10, rect.width() + paddingLeft, n0());
            int[] iArr2 = this.K;
            y11 = RecyclerView.o.y(i11, iArr2[iArr2.length - 1] + paddingTop, m0());
        }
        K1(y10, y11);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void N2(boolean z10) {
        if (!z10) {
            super.N2(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p O() {
        if (this.f6049s == 0) {
            return new b(-2, -1);
        }
        return new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p P(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p Q(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new b(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
        if (r13 == r7) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f6, code lost:
        if (r13 == r11) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View R0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.v r26, androidx.recyclerview.widget.RecyclerView.a0 r27) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.R0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean U1() {
        if (this.D == null && !this.I) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView.v vVar, RecyclerView.a0 a0Var, androidx.core.view.accessibility.y yVar) {
        super.V0(vVar, a0Var, yVar);
        yVar.b0(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void W1(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int i10 = this.J;
        for (int i11 = 0; i11 < this.J && cVar.c(a0Var) && i10 > 0; i11++) {
            int i12 = cVar.f6069d;
            cVar2.a(i12, Math.max(0, cVar.f6072g));
            i10 -= this.O.f(i12);
            cVar.f6069d += cVar.f6070e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, androidx.core.view.accessibility.y yVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.W0(view, yVar);
            return;
        }
        b bVar = (b) layoutParams;
        int h32 = h3(vVar, a0Var, bVar.a());
        if (this.f6049s == 0) {
            yVar.e0(y.c.a(bVar.h(), bVar.i(), h32, 1, false, false));
        } else {
            yVar.e0(y.c.a(h32, 1, bVar.h(), bVar.i(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int Y(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f6049s == 1) {
            return this.J;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return h3(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView recyclerView, int i10, int i11) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView recyclerView, int i10, int i11) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void e1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void f1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.e()) {
            X2();
        }
        super.f1(vVar, a0Var);
        a3();
    }

    int f3(int i10, int i11) {
        if (this.f6049s == 1 && y2()) {
            int[] iArr = this.K;
            int i12 = this.J;
            return iArr[i12 - i10] - iArr[(i12 - i10) - i11];
        }
        int[] iArr2 = this.K;
        return iArr2[i11 + i10] - iArr2[i10];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void g1(RecyclerView.a0 a0Var) {
        super.g1(a0Var);
        this.I = false;
    }

    public int g3() {
        return this.J;
    }

    public void n3(int i10) {
        if (i10 == this.J) {
            return;
        }
        this.I = true;
        if (i10 >= 1) {
            this.J = i10;
            this.O.h();
            C1();
            return;
        }
        throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
    }

    public void o3(c cVar) {
        this.O = cVar;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View q2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10, boolean z11) {
        int i10;
        int i11;
        int U = U();
        int i12 = 1;
        if (z11) {
            i11 = U() - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = U;
            i11 = 0;
        }
        int b10 = a0Var.b();
        c2();
        int m10 = this.f6051u.m();
        int i13 = this.f6051u.i();
        View view = null;
        View view2 = null;
        while (i11 != i10) {
            View T = T(i11);
            int o02 = o0(T);
            if (o02 >= 0 && o02 < b10 && i3(vVar, a0Var, o02) == 0) {
                if (((RecyclerView.p) T.getLayoutParams()).f()) {
                    if (view2 == null) {
                        view2 = T;
                    }
                } else if (this.f6051u.g(T) < i13 && this.f6051u.d(T) >= m10) {
                    return T;
                } else {
                    if (view == null) {
                        view = T;
                    }
                }
            }
            i11 += i12;
        }
        if (view == null) {
            return view2;
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f6049s == 0) {
            return this.J;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return h3(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean x(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.p {

        /* renamed from: e  reason: collision with root package name */
        int f6043e;

        /* renamed from: f  reason: collision with root package name */
        int f6044f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6043e = -1;
            this.f6044f = 0;
        }

        public int h() {
            return this.f6043e;
        }

        public int i() {
            return this.f6044f;
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f6043e = -1;
            this.f6044f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6043e = -1;
            this.f6044f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6043e = -1;
            this.f6044f = 0;
        }
    }

    public GridLayoutManager(Context context, int i10) {
        super(context);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        n3(i10);
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        n3(i10);
    }
}
