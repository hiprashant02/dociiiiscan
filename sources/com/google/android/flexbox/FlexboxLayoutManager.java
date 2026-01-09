package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.u;
import com.google.android.flexbox.d;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class FlexboxLayoutManager extends RecyclerView.o implements com.google.android.flexbox.a, RecyclerView.z.b {
    private static final Rect S = new Rect();
    private final com.google.android.flexbox.d A;
    private RecyclerView.v B;
    private RecyclerView.a0 C;
    private d D;
    private b E;
    private u F;
    private u G;
    private e H;
    private int I;
    private int J;
    private int K;
    private int L;
    private boolean M;
    private SparseArray<View> N;
    private final Context O;
    private View P;
    private int Q;
    private d.a R;

    /* renamed from: s  reason: collision with root package name */
    private int f16599s;

    /* renamed from: t  reason: collision with root package name */
    private int f16600t;

    /* renamed from: u  reason: collision with root package name */
    private int f16601u;

    /* renamed from: v  reason: collision with root package name */
    private int f16602v;

    /* renamed from: w  reason: collision with root package name */
    private int f16603w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f16604x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f16605y;

    /* renamed from: z  reason: collision with root package name */
    private List<com.google.android.flexbox.c> f16606z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        private int f16607a;

        /* renamed from: b  reason: collision with root package name */
        private int f16608b;

        /* renamed from: c  reason: collision with root package name */
        private int f16609c;

        /* renamed from: d  reason: collision with root package name */
        private int f16610d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f16611e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f16612f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f16613g;

        private b() {
            this.f16610d = 0;
        }

        static /* synthetic */ int l(b bVar, int i10) {
            int i11 = bVar.f16610d + i10;
            bVar.f16610d = i11;
            return i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r() {
            int m10;
            int v02;
            if (!FlexboxLayoutManager.this.l() && FlexboxLayoutManager.this.f16604x) {
                if (this.f16611e) {
                    v02 = FlexboxLayoutManager.this.F.i();
                } else {
                    v02 = FlexboxLayoutManager.this.v0() - FlexboxLayoutManager.this.F.m();
                }
                this.f16609c = v02;
                return;
            }
            if (this.f16611e) {
                m10 = FlexboxLayoutManager.this.F.i();
            } else {
                m10 = FlexboxLayoutManager.this.F.m();
            }
            this.f16609c = m10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            u uVar = FlexboxLayoutManager.this.f16600t == 0 ? FlexboxLayoutManager.this.G : FlexboxLayoutManager.this.F;
            if (!FlexboxLayoutManager.this.l() && FlexboxLayoutManager.this.f16604x) {
                if (this.f16611e) {
                    this.f16609c = uVar.g(view) + uVar.o();
                } else {
                    this.f16609c = uVar.d(view);
                }
            } else if (this.f16611e) {
                this.f16609c = uVar.d(view) + uVar.o();
            } else {
                this.f16609c = uVar.g(view);
            }
            this.f16607a = FlexboxLayoutManager.this.o0(view);
            int i10 = 0;
            this.f16613g = false;
            int[] iArr = FlexboxLayoutManager.this.A.f16656c;
            int i11 = this.f16607a;
            if (i11 == -1) {
                i11 = 0;
            }
            int i12 = iArr[i11];
            if (i12 != -1) {
                i10 = i12;
            }
            this.f16608b = i10;
            if (FlexboxLayoutManager.this.f16606z.size() > this.f16608b) {
                this.f16607a = ((com.google.android.flexbox.c) FlexboxLayoutManager.this.f16606z.get(this.f16608b)).f16650o;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            this.f16607a = -1;
            this.f16608b = -1;
            this.f16609c = Integer.MIN_VALUE;
            boolean z10 = false;
            this.f16612f = false;
            this.f16613g = false;
            if (FlexboxLayoutManager.this.l()) {
                if (FlexboxLayoutManager.this.f16600t == 0) {
                    if (FlexboxLayoutManager.this.f16599s == 1) {
                        z10 = true;
                    }
                    this.f16611e = z10;
                    return;
                }
                if (FlexboxLayoutManager.this.f16600t == 2) {
                    z10 = true;
                }
                this.f16611e = z10;
            } else if (FlexboxLayoutManager.this.f16600t == 0) {
                if (FlexboxLayoutManager.this.f16599s == 3) {
                    z10 = true;
                }
                this.f16611e = z10;
            } else {
                if (FlexboxLayoutManager.this.f16600t == 2) {
                    z10 = true;
                }
                this.f16611e = z10;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f16607a + ", mFlexLinePosition=" + this.f16608b + ", mCoordinate=" + this.f16609c + ", mPerpendicularCoordinate=" + this.f16610d + ", mLayoutFromEnd=" + this.f16611e + ", mValid=" + this.f16612f + ", mAssignedFromSavedState=" + this.f16613g + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private int f16624a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f16625b;

        /* renamed from: c  reason: collision with root package name */
        private int f16626c;

        /* renamed from: d  reason: collision with root package name */
        private int f16627d;

        /* renamed from: e  reason: collision with root package name */
        private int f16628e;

        /* renamed from: f  reason: collision with root package name */
        private int f16629f;

        /* renamed from: g  reason: collision with root package name */
        private int f16630g;

        /* renamed from: h  reason: collision with root package name */
        private int f16631h;

        /* renamed from: i  reason: collision with root package name */
        private int f16632i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f16633j;

        private d() {
            this.f16631h = 1;
            this.f16632i = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean D(RecyclerView.a0 a0Var, List<com.google.android.flexbox.c> list) {
            int i10;
            int i11 = this.f16627d;
            if (i11 >= 0 && i11 < a0Var.b() && (i10 = this.f16626c) >= 0 && i10 < list.size()) {
                return true;
            }
            return false;
        }

        static /* synthetic */ int c(d dVar, int i10) {
            int i11 = dVar.f16628e + i10;
            dVar.f16628e = i11;
            return i11;
        }

        static /* synthetic */ int d(d dVar, int i10) {
            int i11 = dVar.f16628e - i10;
            dVar.f16628e = i11;
            return i11;
        }

        static /* synthetic */ int i(d dVar, int i10) {
            int i11 = dVar.f16624a - i10;
            dVar.f16624a = i11;
            return i11;
        }

        static /* synthetic */ int l(d dVar) {
            int i10 = dVar.f16626c;
            dVar.f16626c = i10 + 1;
            return i10;
        }

        static /* synthetic */ int m(d dVar) {
            int i10 = dVar.f16626c;
            dVar.f16626c = i10 - 1;
            return i10;
        }

        static /* synthetic */ int n(d dVar, int i10) {
            int i11 = dVar.f16626c + i10;
            dVar.f16626c = i11;
            return i11;
        }

        static /* synthetic */ int q(d dVar, int i10) {
            int i11 = dVar.f16629f + i10;
            dVar.f16629f = i11;
            return i11;
        }

        static /* synthetic */ int u(d dVar, int i10) {
            int i11 = dVar.f16627d + i10;
            dVar.f16627d = i11;
            return i11;
        }

        static /* synthetic */ int v(d dVar, int i10) {
            int i11 = dVar.f16627d - i10;
            dVar.f16627d = i11;
            return i11;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f16624a + ", mFlexLinePosition=" + this.f16626c + ", mPosition=" + this.f16627d + ", mOffset=" + this.f16628e + ", mScrollingOffset=" + this.f16629f + ", mLastScrollDelta=" + this.f16630g + ", mItemDirection=" + this.f16631h + ", mLayoutDirection=" + this.f16632i + '}';
        }
    }

    public FlexboxLayoutManager(Context context, int i10) {
        this(context, i10, 1);
    }

    private int D2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        boolean z10;
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        j2();
        int i11 = 1;
        this.D.f16633j = true;
        if (!l() && this.f16604x) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 ? i10 <= 0 : i10 >= 0) {
            i11 = -1;
        }
        int abs = Math.abs(i10);
        Y2(i11, abs);
        int k22 = this.D.f16629f + k2(vVar, a0Var, this.D);
        if (k22 < 0) {
            return 0;
        }
        if (z10) {
            if (abs > k22) {
                i10 = (-i11) * k22;
            }
        } else if (abs > k22) {
            i10 = i11 * k22;
        }
        this.F.r(-i10);
        this.D.f16630g = i10;
        return i10;
    }

    private static boolean E0(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i10) {
                return false;
            }
            return true;
        } else if (size < i10) {
            return false;
        } else {
            return true;
        }
    }

    private int E2(int i10) {
        int height;
        int h02;
        int i11;
        boolean z10 = false;
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        j2();
        boolean l10 = l();
        View view = this.P;
        if (l10) {
            height = view.getWidth();
        } else {
            height = view.getHeight();
        }
        if (l10) {
            h02 = v0();
        } else {
            h02 = h0();
        }
        if (k0() == 1) {
            z10 = true;
        }
        if (z10) {
            int abs = Math.abs(i10);
            if (i10 < 0) {
                i11 = Math.min((h02 + this.E.f16610d) - height, abs);
            } else if (this.E.f16610d + i10 > 0) {
                i11 = this.E.f16610d;
            } else {
                return i10;
            }
        } else if (i10 > 0) {
            return Math.min((h02 - this.E.f16610d) - height, i10);
        } else {
            if (this.E.f16610d + i10 < 0) {
                i11 = this.E.f16610d;
            } else {
                return i10;
            }
        }
        return -i11;
    }

    private boolean G2(View view, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int v02 = v0() - getPaddingRight();
        int h02 = h0() - getPaddingBottom();
        int x22 = x2(view);
        int z22 = z2(view);
        int y22 = y2(view);
        int v22 = v2(view);
        if (paddingLeft <= x22 && v02 >= y22) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (x22 < v02 && y22 < paddingLeft) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (paddingTop <= z22 && h02 >= v22) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z22 < h02 && v22 < paddingTop) {
            z14 = false;
        } else {
            z14 = true;
        }
        if (z10) {
            if (z11 && z13) {
                return true;
            }
            return false;
        } else if (z12 && z14) {
            return true;
        } else {
            return false;
        }
    }

    private int H2(com.google.android.flexbox.c cVar, d dVar) {
        if (l()) {
            return I2(cVar, dVar);
        }
        return J2(cVar, dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int I2(com.google.android.flexbox.c r22, com.google.android.flexbox.FlexboxLayoutManager.d r23) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.I2(com.google.android.flexbox.c, com.google.android.flexbox.FlexboxLayoutManager$d):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int J2(com.google.android.flexbox.c r26, com.google.android.flexbox.FlexboxLayoutManager.d r27) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.J2(com.google.android.flexbox.c, com.google.android.flexbox.FlexboxLayoutManager$d):int");
    }

    private void K2(RecyclerView.v vVar, d dVar) {
        if (!dVar.f16633j) {
            return;
        }
        if (dVar.f16632i == -1) {
            M2(vVar, dVar);
        } else {
            N2(vVar, dVar);
        }
    }

    private void L2(RecyclerView.v vVar, int i10, int i11) {
        while (i11 >= i10) {
            w1(i11, vVar);
            i11--;
        }
    }

    private void M2(RecyclerView.v vVar, d dVar) {
        int U;
        int i10;
        View T;
        int i11;
        if (dVar.f16629f < 0 || (U = U()) == 0 || (T = T(U - 1)) == null || (i11 = this.A.f16656c[o0(T)]) == -1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f16606z.get(i11);
        int i12 = i10;
        while (true) {
            if (i12 < 0) {
                break;
            }
            View T2 = T(i12);
            if (T2 != null) {
                if (!c2(T2, dVar.f16629f)) {
                    break;
                } else if (cVar.f16650o != o0(T2)) {
                    continue;
                } else if (i11 <= 0) {
                    U = i12;
                    break;
                } else {
                    i11 += dVar.f16632i;
                    cVar = this.f16606z.get(i11);
                    U = i12;
                }
            }
            i12--;
        }
        L2(vVar, U, i10);
    }

    private void N2(RecyclerView.v vVar, d dVar) {
        int U;
        View T;
        if (dVar.f16629f < 0 || (U = U()) == 0 || (T = T(0)) == null) {
            return;
        }
        int i10 = this.A.f16656c[o0(T)];
        int i11 = -1;
        if (i10 == -1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f16606z.get(i10);
        int i12 = 0;
        while (true) {
            if (i12 >= U) {
                break;
            }
            View T2 = T(i12);
            if (T2 != null) {
                if (!d2(T2, dVar.f16629f)) {
                    break;
                } else if (cVar.f16651p != o0(T2)) {
                    continue;
                } else if (i10 >= this.f16606z.size() - 1) {
                    i11 = i12;
                    break;
                } else {
                    i10 += dVar.f16632i;
                    cVar = this.f16606z.get(i10);
                    i11 = i12;
                }
            }
            i12++;
        }
        L2(vVar, 0, i11);
    }

    private boolean O1(View view, int i10, int i11, RecyclerView.p pVar) {
        if (!view.isLayoutRequested() && D0() && E0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) pVar).width) && E0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) pVar).height)) {
            return false;
        }
        return true;
    }

    private void O2() {
        int w02;
        boolean z10;
        if (l()) {
            w02 = i0();
        } else {
            w02 = w0();
        }
        d dVar = this.D;
        if (w02 != 0 && w02 != Integer.MIN_VALUE) {
            z10 = false;
        } else {
            z10 = true;
        }
        dVar.f16625b = z10;
    }

    private void P2() {
        boolean z10;
        boolean z11;
        boolean z12;
        int k02 = k0();
        int i10 = this.f16599s;
        boolean z13 = false;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        this.f16604x = false;
                        this.f16605y = false;
                        return;
                    }
                    if (k02 == 1) {
                        z13 = true;
                    }
                    this.f16604x = z13;
                    if (this.f16600t == 2) {
                        this.f16604x = !z13;
                    }
                    this.f16605y = true;
                    return;
                }
                if (k02 == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                this.f16604x = z12;
                if (this.f16600t == 2) {
                    this.f16604x = !z12;
                }
                this.f16605y = false;
                return;
            }
            if (k02 != 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f16604x = z11;
            if (this.f16600t == 2) {
                z13 = true;
            }
            this.f16605y = z13;
            return;
        }
        if (k02 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f16604x = z10;
        if (this.f16600t == 2) {
            z13 = true;
        }
        this.f16605y = z13;
    }

    private boolean T2(RecyclerView.a0 a0Var, b bVar) {
        View l22;
        int m10;
        boolean z10 = false;
        if (U() == 0) {
            return false;
        }
        if (bVar.f16611e) {
            l22 = o2(a0Var.b());
        } else {
            l22 = l2(a0Var.b());
        }
        if (l22 != null) {
            bVar.s(l22);
            if (!a0Var.e() && U1()) {
                if (this.F.g(l22) >= this.F.i() || this.F.d(l22) < this.F.m()) {
                    z10 = true;
                }
                if (z10) {
                    if (bVar.f16611e) {
                        m10 = this.F.i();
                    } else {
                        m10 = this.F.m();
                    }
                    bVar.f16609c = m10;
                }
            }
            return true;
        }
        return false;
    }

    private boolean U2(RecyclerView.a0 a0Var, b bVar, e eVar) {
        int i10;
        View T;
        int g10;
        boolean z10 = false;
        if (!a0Var.e() && (i10 = this.I) != -1) {
            if (i10 >= 0 && i10 < a0Var.b()) {
                bVar.f16607a = this.I;
                bVar.f16608b = this.A.f16656c[bVar.f16607a];
                e eVar2 = this.H;
                if (eVar2 != null && eVar2.j(a0Var.b())) {
                    bVar.f16609c = this.F.m() + eVar.f16635b;
                    bVar.f16613g = true;
                    bVar.f16608b = -1;
                    return true;
                } else if (this.J == Integer.MIN_VALUE) {
                    View N = N(this.I);
                    if (N != null) {
                        if (this.F.e(N) > this.F.n()) {
                            bVar.r();
                            return true;
                        } else if (this.F.g(N) - this.F.m() < 0) {
                            bVar.f16609c = this.F.m();
                            bVar.f16611e = false;
                            return true;
                        } else if (this.F.i() - this.F.d(N) < 0) {
                            bVar.f16609c = this.F.i();
                            bVar.f16611e = true;
                            return true;
                        } else {
                            if (bVar.f16611e) {
                                g10 = this.F.d(N) + this.F.o();
                            } else {
                                g10 = this.F.g(N);
                            }
                            bVar.f16609c = g10;
                        }
                    } else {
                        if (U() > 0 && (T = T(0)) != null) {
                            if (this.I < o0(T)) {
                                z10 = true;
                            }
                            bVar.f16611e = z10;
                        }
                        bVar.r();
                    }
                    return true;
                } else {
                    if (l() || !this.f16604x) {
                        bVar.f16609c = this.F.m() + this.J;
                    } else {
                        bVar.f16609c = this.J - this.F.j();
                    }
                    return true;
                }
            }
            this.I = -1;
            this.J = Integer.MIN_VALUE;
        }
        return false;
    }

    private void V2(RecyclerView.a0 a0Var, b bVar) {
        if (!U2(a0Var, bVar, this.H) && !T2(a0Var, bVar)) {
            bVar.r();
            bVar.f16607a = 0;
            bVar.f16608b = 0;
        }
    }

    private void W2(int i10) {
        if (i10 >= q2()) {
            return;
        }
        int U = U();
        this.A.m(U);
        this.A.n(U);
        this.A.l(U);
        if (i10 >= this.A.f16656c.length) {
            return;
        }
        this.Q = i10;
        View w22 = w2();
        if (w22 == null) {
            return;
        }
        this.I = o0(w22);
        if (!l() && this.f16604x) {
            this.J = this.F.d(w22) + this.F.j();
        } else {
            this.J = this.F.g(w22) - this.F.m();
        }
    }

    private void X2(int i10) {
        int i11;
        int i12;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(v0(), w0());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(h0(), i0());
        int v02 = v0();
        int h02 = h0();
        boolean z10 = true;
        if (l()) {
            int i13 = this.K;
            if (i13 == Integer.MIN_VALUE || i13 == v02) {
                z10 = false;
            }
            i11 = this.D.f16625b ? this.O.getResources().getDisplayMetrics().heightPixels : this.D.f16624a;
        } else {
            int i14 = this.L;
            if (i14 == Integer.MIN_VALUE || i14 == h02) {
                z10 = false;
            }
            if (!this.D.f16625b) {
                i11 = this.D.f16624a;
            } else {
                i11 = this.O.getResources().getDisplayMetrics().widthPixels;
            }
        }
        int i15 = i11;
        this.K = v02;
        this.L = h02;
        int i16 = this.Q;
        if (i16 == -1 && (this.I != -1 || z10)) {
            if (this.E.f16611e) {
                return;
            }
            this.f16606z.clear();
            this.R.a();
            if (l()) {
                this.A.d(this.R, makeMeasureSpec, makeMeasureSpec2, i15, this.E.f16607a, this.f16606z);
            } else {
                this.A.f(this.R, makeMeasureSpec, makeMeasureSpec2, i15, this.E.f16607a, this.f16606z);
            }
            this.f16606z = this.R.f16659a;
            this.A.i(makeMeasureSpec, makeMeasureSpec2);
            this.A.O();
            b bVar = this.E;
            bVar.f16608b = this.A.f16656c[bVar.f16607a];
            this.D.f16626c = this.E.f16608b;
            return;
        }
        if (i16 == -1) {
            i12 = this.E.f16607a;
        } else {
            i12 = Math.min(i16, this.E.f16607a);
        }
        int i17 = i12;
        this.R.a();
        if (l()) {
            if (this.f16606z.size() > 0) {
                this.A.h(this.f16606z, i17);
                this.A.b(this.R, makeMeasureSpec, makeMeasureSpec2, i15, i17, this.E.f16607a, this.f16606z);
            } else {
                this.A.l(i10);
                this.A.c(this.R, makeMeasureSpec, makeMeasureSpec2, i15, 0, this.f16606z);
            }
        } else if (this.f16606z.size() > 0) {
            this.A.h(this.f16606z, i17);
            this.A.b(this.R, makeMeasureSpec2, makeMeasureSpec, i15, i17, this.E.f16607a, this.f16606z);
        } else {
            this.A.l(i10);
            this.A.e(this.R, makeMeasureSpec, makeMeasureSpec2, i15, 0, this.f16606z);
        }
        this.f16606z = this.R.f16659a;
        this.A.j(makeMeasureSpec, makeMeasureSpec2, i17);
        this.A.P(i17);
    }

    private void Y2(int i10, int i11) {
        boolean z10;
        int i12;
        this.D.f16632i = i10;
        boolean l10 = l();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(v0(), w0());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(h0(), i0());
        if (!l10 && this.f16604x) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 == 1) {
            View T = T(U() - 1);
            if (T == null) {
                return;
            }
            this.D.f16628e = this.F.d(T);
            int o02 = o0(T);
            View p22 = p2(T, this.f16606z.get(this.A.f16656c[o02]));
            this.D.f16631h = 1;
            d dVar = this.D;
            dVar.f16627d = o02 + dVar.f16631h;
            if (this.A.f16656c.length <= this.D.f16627d) {
                this.D.f16626c = -1;
            } else {
                d dVar2 = this.D;
                dVar2.f16626c = this.A.f16656c[dVar2.f16627d];
            }
            if (z10) {
                this.D.f16628e = this.F.g(p22);
                this.D.f16629f = (-this.F.g(p22)) + this.F.m();
                d dVar3 = this.D;
                dVar3.f16629f = Math.max(dVar3.f16629f, 0);
            } else {
                this.D.f16628e = this.F.d(p22);
                this.D.f16629f = this.F.d(p22) - this.F.i();
            }
            if ((this.D.f16626c == -1 || this.D.f16626c > this.f16606z.size() - 1) && this.D.f16627d <= getFlexItemCount()) {
                int i13 = i11 - this.D.f16629f;
                this.R.a();
                if (i13 > 0) {
                    if (l10) {
                        this.A.c(this.R, makeMeasureSpec, makeMeasureSpec2, i13, this.D.f16627d, this.f16606z);
                    } else {
                        this.A.e(this.R, makeMeasureSpec, makeMeasureSpec2, i13, this.D.f16627d, this.f16606z);
                    }
                    this.A.j(makeMeasureSpec, makeMeasureSpec2, this.D.f16627d);
                    this.A.P(this.D.f16627d);
                }
            }
        } else {
            View T2 = T(0);
            if (T2 == null) {
                return;
            }
            this.D.f16628e = this.F.g(T2);
            int o03 = o0(T2);
            View m22 = m2(T2, this.f16606z.get(this.A.f16656c[o03]));
            this.D.f16631h = 1;
            int i14 = this.A.f16656c[o03];
            if (i14 == -1) {
                i14 = 0;
            }
            if (i14 <= 0) {
                this.D.f16627d = -1;
            } else {
                this.D.f16627d = o03 - this.f16606z.get(i14 - 1).b();
            }
            d dVar4 = this.D;
            if (i14 > 0) {
                i12 = i14 - 1;
            } else {
                i12 = 0;
            }
            dVar4.f16626c = i12;
            if (z10) {
                this.D.f16628e = this.F.d(m22);
                this.D.f16629f = this.F.d(m22) - this.F.i();
                d dVar5 = this.D;
                dVar5.f16629f = Math.max(dVar5.f16629f, 0);
            } else {
                this.D.f16628e = this.F.g(m22);
                this.D.f16629f = (-this.F.g(m22)) + this.F.m();
            }
        }
        d dVar6 = this.D;
        dVar6.f16624a = i11 - dVar6.f16629f;
    }

    private void Z2(b bVar, boolean z10, boolean z11) {
        if (!z11) {
            this.D.f16625b = false;
        } else {
            O2();
        }
        if (!l() && this.f16604x) {
            this.D.f16624a = bVar.f16609c - getPaddingRight();
        } else {
            this.D.f16624a = this.F.i() - bVar.f16609c;
        }
        this.D.f16627d = bVar.f16607a;
        this.D.f16631h = 1;
        this.D.f16632i = 1;
        this.D.f16628e = bVar.f16609c;
        this.D.f16629f = Integer.MIN_VALUE;
        this.D.f16626c = bVar.f16608b;
        if (z10 && this.f16606z.size() > 1 && bVar.f16608b >= 0 && bVar.f16608b < this.f16606z.size() - 1) {
            d.l(this.D);
            d.u(this.D, this.f16606z.get(bVar.f16608b).b());
        }
    }

    private void a3(b bVar, boolean z10, boolean z11) {
        if (!z11) {
            this.D.f16625b = false;
        } else {
            O2();
        }
        if (!l() && this.f16604x) {
            this.D.f16624a = (this.P.getWidth() - bVar.f16609c) - this.F.m();
        } else {
            this.D.f16624a = bVar.f16609c - this.F.m();
        }
        this.D.f16627d = bVar.f16607a;
        this.D.f16631h = 1;
        this.D.f16632i = -1;
        this.D.f16628e = bVar.f16609c;
        this.D.f16629f = Integer.MIN_VALUE;
        this.D.f16626c = bVar.f16608b;
        if (z10 && bVar.f16608b > 0 && this.f16606z.size() > bVar.f16608b) {
            d.m(this.D);
            d.v(this.D, this.f16606z.get(bVar.f16608b).b());
        }
    }

    private boolean c2(View view, int i10) {
        if (!l() && this.f16604x) {
            if (this.F.d(view) <= i10) {
                return true;
            }
            return false;
        } else if (this.F.g(view) >= this.F.h() - i10) {
            return true;
        } else {
            return false;
        }
    }

    private boolean d2(View view, int i10) {
        if (!l() && this.f16604x) {
            if (this.F.h() - this.F.g(view) <= i10) {
                return true;
            }
            return false;
        } else if (this.F.d(view) <= i10) {
            return true;
        } else {
            return false;
        }
    }

    private void e2() {
        this.f16606z.clear();
        this.E.t();
        this.E.f16610d = 0;
    }

    private int f2(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        int b10 = a0Var.b();
        j2();
        View l22 = l2(b10);
        View o22 = o2(b10);
        if (a0Var.b() == 0 || l22 == null || o22 == null) {
            return 0;
        }
        return Math.min(this.F.n(), this.F.d(o22) - this.F.g(l22));
    }

    private int g2(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        int b10 = a0Var.b();
        View l22 = l2(b10);
        View o22 = o2(b10);
        if (a0Var.b() != 0 && l22 != null && o22 != null) {
            int o02 = o0(l22);
            int o03 = o0(o22);
            int abs = Math.abs(this.F.d(o22) - this.F.g(l22));
            int[] iArr = this.A.f16656c;
            int i10 = iArr[o02];
            if (i10 != 0 && i10 != -1) {
                return Math.round((i10 * (abs / ((iArr[o03] - i10) + 1))) + (this.F.m() - this.F.g(l22)));
            }
        }
        return 0;
    }

    private int h2(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        int b10 = a0Var.b();
        View l22 = l2(b10);
        View o22 = o2(b10);
        if (a0Var.b() == 0 || l22 == null || o22 == null) {
            return 0;
        }
        int n22 = n2();
        return (int) ((Math.abs(this.F.d(o22) - this.F.g(l22)) / ((q2() - n22) + 1)) * a0Var.b());
    }

    private void i2() {
        if (this.D == null) {
            this.D = new d();
        }
    }

    private void j2() {
        if (this.F != null) {
            return;
        }
        if (l()) {
            if (this.f16600t == 0) {
                this.F = u.a(this);
                this.G = u.c(this);
                return;
            }
            this.F = u.c(this);
            this.G = u.a(this);
        } else if (this.f16600t == 0) {
            this.F = u.c(this);
            this.G = u.a(this);
        } else {
            this.F = u.a(this);
            this.G = u.c(this);
        }
    }

    private int k2(RecyclerView.v vVar, RecyclerView.a0 a0Var, d dVar) {
        if (dVar.f16629f != Integer.MIN_VALUE) {
            if (dVar.f16624a < 0) {
                d.q(dVar, dVar.f16624a);
            }
            K2(vVar, dVar);
        }
        int i10 = dVar.f16624a;
        int i11 = dVar.f16624a;
        boolean l10 = l();
        int i12 = 0;
        while (true) {
            if ((i11 > 0 || this.D.f16625b) && dVar.D(a0Var, this.f16606z)) {
                com.google.android.flexbox.c cVar = this.f16606z.get(dVar.f16626c);
                dVar.f16627d = cVar.f16650o;
                i12 += H2(cVar, dVar);
                if (!l10 && this.f16604x) {
                    d.d(dVar, cVar.a() * dVar.f16632i);
                } else {
                    d.c(dVar, cVar.a() * dVar.f16632i);
                }
                i11 -= cVar.a();
            }
        }
        d.i(dVar, i12);
        if (dVar.f16629f != Integer.MIN_VALUE) {
            d.q(dVar, i12);
            if (dVar.f16624a < 0) {
                d.q(dVar, dVar.f16624a);
            }
            K2(vVar, dVar);
        }
        return i10 - dVar.f16624a;
    }

    private View l2(int i10) {
        View s22 = s2(0, U(), i10);
        if (s22 == null) {
            return null;
        }
        int i11 = this.A.f16656c[o0(s22)];
        if (i11 == -1) {
            return null;
        }
        return m2(s22, this.f16606z.get(i11));
    }

    private View m2(View view, com.google.android.flexbox.c cVar) {
        boolean l10 = l();
        int i10 = cVar.f16643h;
        for (int i11 = 1; i11 < i10; i11++) {
            View T = T(i11);
            if (T != null && T.getVisibility() != 8) {
                if (this.f16604x && !l10) {
                    if (this.F.d(view) >= this.F.d(T)) {
                    }
                    view = T;
                } else {
                    if (this.F.g(view) <= this.F.g(T)) {
                    }
                    view = T;
                }
            }
        }
        return view;
    }

    private View o2(int i10) {
        View s22 = s2(U() - 1, -1, i10);
        if (s22 == null) {
            return null;
        }
        return p2(s22, this.f16606z.get(this.A.f16656c[o0(s22)]));
    }

    private View p2(View view, com.google.android.flexbox.c cVar) {
        boolean l10 = l();
        int U = (U() - cVar.f16643h) - 1;
        for (int U2 = U() - 2; U2 > U; U2--) {
            View T = T(U2);
            if (T != null && T.getVisibility() != 8) {
                if (this.f16604x && !l10) {
                    if (this.F.g(view) <= this.F.g(T)) {
                    }
                    view = T;
                } else {
                    if (this.F.d(view) >= this.F.d(T)) {
                    }
                    view = T;
                }
            }
        }
        return view;
    }

    private View r2(int i10, int i11, boolean z10) {
        int i12;
        if (i11 > i10) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        while (i10 != i11) {
            View T = T(i10);
            if (G2(T, z10)) {
                return T;
            }
            i10 += i12;
        }
        return null;
    }

    private View s2(int i10, int i11, int i12) {
        int i13;
        int o02;
        j2();
        i2();
        int m10 = this.F.m();
        int i14 = this.F.i();
        if (i11 > i10) {
            i13 = 1;
        } else {
            i13 = -1;
        }
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View T = T(i10);
            if (T != null && (o02 = o0(T)) >= 0 && o02 < i12) {
                if (((RecyclerView.p) T.getLayoutParams()).f()) {
                    if (view2 == null) {
                        view2 = T;
                    }
                } else if (this.F.g(T) >= m10 && this.F.d(T) <= i14) {
                    return T;
                } else {
                    if (view == null) {
                        view = T;
                    }
                }
            }
            i10 += i13;
        }
        if (view == null) {
            return view2;
        }
        return view;
    }

    private int t2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        boolean z11;
        int i11;
        int i12;
        if (!l() && this.f16604x) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            int m10 = i10 - this.F.m();
            if (m10 <= 0) {
                return 0;
            }
            i11 = D2(m10, vVar, a0Var);
        } else {
            int i13 = this.F.i() - i10;
            if (i13 <= 0) {
                return 0;
            }
            i11 = -D2(-i13, vVar, a0Var);
        }
        int i14 = i10 + i11;
        if (z10 && (i12 = this.F.i() - i14) > 0) {
            this.F.r(i12);
            return i12 + i11;
        }
        return i11;
    }

    private int u2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int i11;
        int m10;
        if (!l() && this.f16604x) {
            int i12 = this.F.i() - i10;
            if (i12 <= 0) {
                return 0;
            }
            i11 = D2(-i12, vVar, a0Var);
        } else {
            int m11 = i10 - this.F.m();
            if (m11 <= 0) {
                return 0;
            }
            i11 = -D2(m11, vVar, a0Var);
        }
        int i13 = i10 + i11;
        if (z10 && (m10 = i13 - this.F.m()) > 0) {
            this.F.r(-m10);
            return i11 - m10;
        }
        return i11;
    }

    private int v2(View view) {
        return Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
    }

    private View w2() {
        return T(0);
    }

    private int x2(View view) {
        return b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
    }

    private int y2(View view) {
        return e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
    }

    private int z2(View view) {
        return f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
    }

    public View A2(int i10) {
        View view = this.N.get(i10);
        if (view != null) {
            return view;
        }
        return this.B.o(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int B(RecyclerView.a0 a0Var) {
        return f2(a0Var);
    }

    public List<com.google.android.flexbox.c> B2() {
        ArrayList arrayList = new ArrayList(this.f16606z.size());
        int size = this.f16606z.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.google.android.flexbox.c cVar = this.f16606z.get(i10);
            if (cVar.b() != 0) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C(RecyclerView.a0 a0Var) {
        return g2(a0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int C2(int i10) {
        return this.A.f16656c[i10];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int D(RecyclerView.a0 a0Var) {
        return h2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int E(RecyclerView.a0 a0Var) {
        return f2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int F(RecyclerView.a0 a0Var) {
        return g2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int F1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (l() && this.f16600t != 0) {
            int E2 = E2(i10);
            b.l(this.E, E2);
            this.G.r(-E2);
            return E2;
        }
        int D2 = D2(i10, vVar, a0Var);
        this.N.clear();
        return D2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean F2() {
        return this.f16604x;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int G(RecyclerView.a0 a0Var) {
        return h2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void G1(int i10) {
        this.I = i10;
        this.J = Integer.MIN_VALUE;
        e eVar = this.H;
        if (eVar != null) {
            eVar.l();
        }
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int H1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (!l() && (this.f16600t != 0 || l())) {
            int E2 = E2(i10);
            b.l(this.E, E2);
            this.G.r(-E2);
            return E2;
        }
        int D2 = D2(i10, vVar, a0Var);
        this.N.clear();
        return D2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        s1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p O() {
        return new c(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O0(RecyclerView recyclerView) {
        super.O0(recyclerView);
        this.P = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p P(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Q0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.Q0(recyclerView, vVar);
        if (this.M) {
            t1(vVar);
            vVar.c();
        }
    }

    public void Q2(int i10) {
        int i11 = this.f16602v;
        if (i11 != i10) {
            if (i11 == 4 || i10 == 4) {
                s1();
                e2();
            }
            this.f16602v = i10;
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void R1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        p pVar = new p(recyclerView.getContext());
        pVar.setTargetPosition(i10);
        S1(pVar);
    }

    public void R2(int i10) {
        if (this.f16599s != i10) {
            s1();
            this.f16599s = i10;
            this.F = null;
            this.G = null;
            e2();
            C1();
        }
    }

    public void S2(int i10) {
        if (i10 != 2) {
            int i11 = this.f16600t;
            if (i11 != i10) {
                if (i11 == 0 || i10 == 0) {
                    s1();
                    e2();
                }
                this.f16600t = i10;
                this.F = null;
                this.G = null;
                C1();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView recyclerView, int i10, int i11) {
        super.Z0(recyclerView, i10, i11);
        W2(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF b(int i10) {
        View T;
        int i11;
        if (U() == 0 || (T = T(0)) == null) {
            return null;
        }
        if (i10 < o0(T)) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        if (l()) {
            return new PointF(0.0f, i11);
        }
        return new PointF(i11, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView recyclerView, int i10, int i11, int i12) {
        super.b1(recyclerView, i10, i11, i12);
        W2(Math.min(i10, i11));
    }

    @Override // com.google.android.flexbox.a
    public void c(View view, int i10, int i11, com.google.android.flexbox.c cVar) {
        u(view, S);
        if (l()) {
            int l02 = l0(view) + q0(view);
            cVar.f16640e += l02;
            cVar.f16641f += l02;
            return;
        }
        int t02 = t0(view) + S(view);
        cVar.f16640e += t02;
        cVar.f16641f += t02;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView recyclerView, int i10, int i11) {
        super.c1(recyclerView, i10, i11);
        W2(i10);
    }

    @Override // com.google.android.flexbox.a
    public int d(int i10, int i11, int i12) {
        return RecyclerView.o.V(v0(), w0(), i11, i12, v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void d1(RecyclerView recyclerView, int i10, int i11) {
        super.d1(recyclerView, i10, i11);
        W2(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void e1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        super.e1(recyclerView, i10, i11, obj);
        W2(i10);
    }

    @Override // com.google.android.flexbox.a
    public int f(int i10, int i11, int i12) {
        return RecyclerView.o.V(h0(), i0(), i11, i12, w());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i10;
        int i11;
        this.B = vVar;
        this.C = a0Var;
        int b10 = a0Var.b();
        if (b10 == 0 && a0Var.e()) {
            return;
        }
        P2();
        j2();
        i2();
        this.A.m(b10);
        this.A.n(b10);
        this.A.l(b10);
        this.D.f16633j = false;
        e eVar = this.H;
        if (eVar != null && eVar.j(b10)) {
            this.I = this.H.f16634a;
        }
        if (!this.E.f16612f || this.I != -1 || this.H != null) {
            this.E.t();
            V2(a0Var, this.E);
            this.E.f16612f = true;
        }
        H(vVar);
        if (this.E.f16611e) {
            a3(this.E, false, true);
        } else {
            Z2(this.E, false, true);
        }
        X2(b10);
        k2(vVar, a0Var, this.D);
        if (this.E.f16611e) {
            i11 = this.D.f16628e;
            Z2(this.E, true, false);
            k2(vVar, a0Var, this.D);
            i10 = this.D.f16628e;
        } else {
            i10 = this.D.f16628e;
            a3(this.E, true, false);
            k2(vVar, a0Var, this.D);
            i11 = this.D.f16628e;
        }
        if (U() > 0) {
            if (this.E.f16611e) {
                u2(i11 + t2(i10, vVar, a0Var, true), vVar, a0Var, false);
            } else {
                t2(i10 + u2(i11, vVar, a0Var, true), vVar, a0Var, false);
            }
        }
    }

    @Override // com.google.android.flexbox.a
    public int g(View view) {
        int l02;
        int q02;
        if (l()) {
            l02 = t0(view);
            q02 = S(view);
        } else {
            l02 = l0(view);
            q02 = q0(view);
        }
        return l02 + q02;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g1(RecyclerView.a0 a0Var) {
        super.g1(a0Var);
        this.H = null;
        this.I = -1;
        this.J = Integer.MIN_VALUE;
        this.Q = -1;
        this.E.t();
        this.N.clear();
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f16602v;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f16599s;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return this.C.b();
    }

    @Override // com.google.android.flexbox.a
    public List<com.google.android.flexbox.c> getFlexLinesInternal() {
        return this.f16606z;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f16600t;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        if (this.f16606z.size() == 0) {
            return 0;
        }
        int size = this.f16606z.size();
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = Math.max(i10, this.f16606z.get(i11).f16640e);
        }
        return i10;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f16603w;
    }

    @Override // com.google.android.flexbox.a
    public View i(int i10) {
        return A2(i10);
    }

    @Override // com.google.android.flexbox.a
    public void j(int i10, View view) {
        this.N.put(i10, view);
    }

    @Override // com.google.android.flexbox.a
    public int k(View view, int i10, int i11) {
        int t02;
        int S2;
        if (l()) {
            t02 = l0(view);
            S2 = q0(view);
        } else {
            t02 = t0(view);
            S2 = S(view);
        }
        return t02 + S2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void k1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.H = (e) parcelable;
            C1();
        }
    }

    @Override // com.google.android.flexbox.a
    public boolean l() {
        int i10 = this.f16599s;
        if (i10 == 0 || i10 == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable l1() {
        if (this.H != null) {
            return new e(this.H);
        }
        e eVar = new e();
        if (U() <= 0) {
            eVar.l();
        } else {
            View w22 = w2();
            eVar.f16634a = o0(w22);
            eVar.f16635b = this.F.g(w22) - this.F.m();
        }
        return eVar;
    }

    public int n2() {
        View r22 = r2(0, U(), false);
        if (r22 == null) {
            return -1;
        }
        return o0(r22);
    }

    public int q2() {
        View r22 = r2(U() - 1, -1, false);
        if (r22 == null) {
            return -1;
        }
        return o0(r22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean v() {
        int i10;
        if (this.f16600t == 0) {
            return l();
        }
        if (l()) {
            int v02 = v0();
            View view = this.P;
            if (view != null) {
                i10 = view.getWidth();
            } else {
                i10 = 0;
            }
            if (v02 <= i10) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w() {
        int i10;
        if (this.f16600t == 0) {
            return !l();
        }
        if (l()) {
            return true;
        }
        int h02 = h0();
        View view = this.P;
        if (view != null) {
            i10 = view.getHeight();
        } else {
            i10 = 0;
        }
        if (h02 > i10) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean x(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean z0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private int f16634a;

        /* renamed from: b  reason: collision with root package name */
        private int f16635b;

        /* loaded from: classes2.dex */
        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean j(int i10) {
            int i11 = this.f16634a;
            if (i11 >= 0 && i11 < i10) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l() {
            this.f16634a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f16634a + ", mAnchorOffset=" + this.f16635b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f16634a);
            parcel.writeInt(this.f16635b);
        }

        e() {
        }

        private e(Parcel parcel) {
            this.f16634a = parcel.readInt();
            this.f16635b = parcel.readInt();
        }

        private e(e eVar) {
            this.f16634a = eVar.f16634a;
            this.f16635b = eVar.f16635b;
        }
    }

    public FlexboxLayoutManager(Context context, int i10, int i11) {
        this.f16603w = -1;
        this.f16606z = new ArrayList();
        this.A = new com.google.android.flexbox.d(this);
        this.E = new b();
        this.I = -1;
        this.J = Integer.MIN_VALUE;
        this.K = Integer.MIN_VALUE;
        this.L = Integer.MIN_VALUE;
        this.N = new SparseArray<>();
        this.Q = -1;
        this.R = new d.a();
        R2(i10);
        S2(i11);
        Q2(4);
        this.O = context;
    }

    /* loaded from: classes2.dex */
    public static class c extends RecyclerView.p implements com.google.android.flexbox.b {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        private float f16615e;

        /* renamed from: f  reason: collision with root package name */
        private float f16616f;

        /* renamed from: g  reason: collision with root package name */
        private int f16617g;

        /* renamed from: h  reason: collision with root package name */
        private float f16618h;

        /* renamed from: i  reason: collision with root package name */
        private int f16619i;

        /* renamed from: j  reason: collision with root package name */
        private int f16620j;

        /* renamed from: k  reason: collision with root package name */
        private int f16621k;

        /* renamed from: l  reason: collision with root package name */
        private int f16622l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f16623m;

        /* loaded from: classes2.dex */
        class a implements Parcelable.Creator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16615e = 0.0f;
            this.f16616f = 1.0f;
            this.f16617g = -1;
            this.f16618h = -1.0f;
            this.f16621k = 16777215;
            this.f16622l = 16777215;
        }

        @Override // com.google.android.flexbox.b
        public void B0(int i10) {
            this.f16619i = i10;
        }

        @Override // com.google.android.flexbox.b
        public int C0() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.b
        public int G0() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.b
        public float V() {
            return this.f16618h;
        }

        @Override // com.google.android.flexbox.b
        public boolean a0() {
            return this.f16623m;
        }

        @Override // com.google.android.flexbox.b
        public int b1() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.b
        public int f1() {
            return this.f16620j;
        }

        @Override // com.google.android.flexbox.b
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.b
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.b
        public int i0() {
            return this.f16621k;
        }

        @Override // com.google.android.flexbox.b
        public int k1() {
            return this.f16622l;
        }

        @Override // com.google.android.flexbox.b
        public int r() {
            return this.f16617g;
        }

        @Override // com.google.android.flexbox.b
        public float s() {
            return this.f16616f;
        }

        @Override // com.google.android.flexbox.b
        public int u() {
            return this.f16619i;
        }

        @Override // com.google.android.flexbox.b
        public int w() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.f16615e);
            parcel.writeFloat(this.f16616f);
            parcel.writeInt(this.f16617g);
            parcel.writeFloat(this.f16618h);
            parcel.writeInt(this.f16619i);
            parcel.writeInt(this.f16620j);
            parcel.writeInt(this.f16621k);
            parcel.writeInt(this.f16622l);
            parcel.writeByte(this.f16623m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.b
        public void x(int i10) {
            this.f16620j = i10;
        }

        @Override // com.google.android.flexbox.b
        public float y() {
            return this.f16615e;
        }

        public c(int i10, int i11) {
            super(i10, i11);
            this.f16615e = 0.0f;
            this.f16616f = 1.0f;
            this.f16617g = -1;
            this.f16618h = -1.0f;
            this.f16621k = 16777215;
            this.f16622l = 16777215;
        }

        protected c(Parcel parcel) {
            super(-2, -2);
            this.f16615e = 0.0f;
            this.f16616f = 1.0f;
            this.f16617g = -1;
            this.f16618h = -1.0f;
            this.f16621k = 16777215;
            this.f16622l = 16777215;
            this.f16615e = parcel.readFloat();
            this.f16616f = parcel.readFloat();
            this.f16617g = parcel.readInt();
            this.f16618h = parcel.readFloat();
            this.f16619i = parcel.readInt();
            this.f16620j = parcel.readInt();
            this.f16621k = parcel.readInt();
            this.f16622l = parcel.readInt();
            this.f16623m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f16603w = -1;
        this.f16606z = new ArrayList();
        this.A = new com.google.android.flexbox.d(this);
        this.E = new b();
        this.I = -1;
        this.J = Integer.MIN_VALUE;
        this.K = Integer.MIN_VALUE;
        this.L = Integer.MIN_VALUE;
        this.N = new SparseArray<>();
        this.Q = -1;
        this.R = new d.a();
        RecyclerView.o.d p02 = RecyclerView.o.p0(context, attributeSet, i10, i11);
        int i12 = p02.f6189a;
        if (i12 != 0) {
            if (i12 == 1) {
                if (p02.f6191c) {
                    R2(3);
                } else {
                    R2(2);
                }
            }
        } else if (p02.f6191c) {
            R2(1);
        } else {
            R2(0);
        }
        S2(1);
        Q2(4);
        this.O = context;
    }

    @Override // com.google.android.flexbox.a
    public void h(com.google.android.flexbox.c cVar) {
    }
}
