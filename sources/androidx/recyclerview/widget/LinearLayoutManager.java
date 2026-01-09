package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements l.i, RecyclerView.z.b {
    int A;
    int B;
    private boolean C;
    d D;
    final a E;
    private final b F;
    private int G;
    private int[] H;

    /* renamed from: s  reason: collision with root package name */
    int f6049s;

    /* renamed from: t  reason: collision with root package name */
    private c f6050t;

    /* renamed from: u  reason: collision with root package name */
    u f6051u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f6052v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f6053w;

    /* renamed from: x  reason: collision with root package name */
    boolean f6054x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f6055y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f6056z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        u f6057a;

        /* renamed from: b  reason: collision with root package name */
        int f6058b;

        /* renamed from: c  reason: collision with root package name */
        int f6059c;

        /* renamed from: d  reason: collision with root package name */
        boolean f6060d;

        /* renamed from: e  reason: collision with root package name */
        boolean f6061e;

        a() {
            e();
        }

        void a() {
            int m10;
            if (this.f6060d) {
                m10 = this.f6057a.i();
            } else {
                m10 = this.f6057a.m();
            }
            this.f6059c = m10;
        }

        public void b(View view, int i10) {
            if (this.f6060d) {
                this.f6059c = this.f6057a.d(view) + this.f6057a.o();
            } else {
                this.f6059c = this.f6057a.g(view);
            }
            this.f6058b = i10;
        }

        public void c(View view, int i10) {
            int o10 = this.f6057a.o();
            if (o10 >= 0) {
                b(view, i10);
                return;
            }
            this.f6058b = i10;
            if (this.f6060d) {
                int i11 = (this.f6057a.i() - o10) - this.f6057a.d(view);
                this.f6059c = this.f6057a.i() - i11;
                if (i11 > 0) {
                    int e10 = this.f6059c - this.f6057a.e(view);
                    int m10 = this.f6057a.m();
                    int min = e10 - (m10 + Math.min(this.f6057a.g(view) - m10, 0));
                    if (min < 0) {
                        this.f6059c += Math.min(i11, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g10 = this.f6057a.g(view);
            int m11 = g10 - this.f6057a.m();
            this.f6059c = g10;
            if (m11 > 0) {
                int i12 = (this.f6057a.i() - Math.min(0, (this.f6057a.i() - o10) - this.f6057a.d(view))) - (g10 + this.f6057a.e(view));
                if (i12 < 0) {
                    this.f6059c -= Math.min(m11, -i12);
                }
            }
        }

        boolean d(View view, RecyclerView.a0 a0Var) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            if (!pVar.f() && pVar.a() >= 0 && pVar.a() < a0Var.b()) {
                return true;
            }
            return false;
        }

        void e() {
            this.f6058b = -1;
            this.f6059c = Integer.MIN_VALUE;
            this.f6060d = false;
            this.f6061e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f6058b + ", mCoordinate=" + this.f6059c + ", mLayoutFromEnd=" + this.f6060d + ", mValid=" + this.f6061e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f6062a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f6063b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f6064c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f6065d;

        protected b() {
        }

        void a() {
            this.f6062a = 0;
            this.f6063b = false;
            this.f6064c = false;
            this.f6065d = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: b  reason: collision with root package name */
        int f6067b;

        /* renamed from: c  reason: collision with root package name */
        int f6068c;

        /* renamed from: d  reason: collision with root package name */
        int f6069d;

        /* renamed from: e  reason: collision with root package name */
        int f6070e;

        /* renamed from: f  reason: collision with root package name */
        int f6071f;

        /* renamed from: g  reason: collision with root package name */
        int f6072g;

        /* renamed from: k  reason: collision with root package name */
        int f6076k;

        /* renamed from: m  reason: collision with root package name */
        boolean f6078m;

        /* renamed from: a  reason: collision with root package name */
        boolean f6066a = true;

        /* renamed from: h  reason: collision with root package name */
        int f6073h = 0;

        /* renamed from: i  reason: collision with root package name */
        int f6074i = 0;

        /* renamed from: j  reason: collision with root package name */
        boolean f6075j = false;

        /* renamed from: l  reason: collision with root package name */
        List<RecyclerView.e0> f6077l = null;

        c() {
        }

        private View e() {
            int size = this.f6077l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f6077l.get(i10).itemView;
                RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                if (!pVar.f() && this.f6069d == pVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View f10 = f(view);
            if (f10 == null) {
                this.f6069d = -1;
            } else {
                this.f6069d = ((RecyclerView.p) f10.getLayoutParams()).a();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean c(RecyclerView.a0 a0Var) {
            int i10 = this.f6069d;
            if (i10 >= 0 && i10 < a0Var.b()) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public View d(RecyclerView.v vVar) {
            if (this.f6077l != null) {
                return e();
            }
            View o10 = vVar.o(this.f6069d);
            this.f6069d += this.f6070e;
            return o10;
        }

        public View f(View view) {
            int a10;
            int size = this.f6077l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f6077l.get(i11).itemView;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.f() && (a10 = (pVar.a() - this.f6069d) * this.f6070e) >= 0 && a10 < i10) {
                    view2 = view3;
                    if (a10 == 0) {
                        break;
                    }
                    i10 = a10;
                }
            }
            return view2;
        }
    }

    /* loaded from: classes.dex */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f6079a;

        /* renamed from: b  reason: collision with root package name */
        int f6080b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6081c;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        boolean a() {
            if (this.f6079a >= 0) {
                return true;
            }
            return false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void e() {
            this.f6079a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f6079a);
            parcel.writeInt(this.f6080b);
            parcel.writeInt(this.f6081c ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f6079a = parcel.readInt();
            this.f6080b = parcel.readInt();
            this.f6081c = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f6079a = dVar.f6079a;
            this.f6080b = dVar.f6080b;
            this.f6081c = dVar.f6081c;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private void B2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, int i11) {
        boolean z10;
        if (a0Var.g() && U() != 0 && !a0Var.e() && U1()) {
            List<RecyclerView.e0> k10 = vVar.k();
            int size = k10.size();
            int o02 = o0(T(0));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < size; i14++) {
                RecyclerView.e0 e0Var = k10.get(i14);
                if (!e0Var.isRemoved()) {
                    boolean z11 = true;
                    if (e0Var.getLayoutPosition() < o02) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 != this.f6054x) {
                        z11 = true;
                    }
                    if (z11) {
                        i12 += this.f6051u.e(e0Var.itemView);
                    } else {
                        i13 += this.f6051u.e(e0Var.itemView);
                    }
                }
            }
            this.f6050t.f6077l = k10;
            if (i12 > 0) {
                U2(o0(u2()), i10);
                c cVar = this.f6050t;
                cVar.f6073h = i12;
                cVar.f6068c = 0;
                cVar.a();
                d2(vVar, this.f6050t, a0Var, false);
            }
            if (i13 > 0) {
                S2(o0(t2()), i11);
                c cVar2 = this.f6050t;
                cVar2.f6073h = i13;
                cVar2.f6068c = 0;
                cVar2.a();
                d2(vVar, this.f6050t, a0Var, false);
            }
            this.f6050t.f6077l = null;
        }
    }

    private void D2(RecyclerView.v vVar, c cVar) {
        if (cVar.f6066a && !cVar.f6078m) {
            int i10 = cVar.f6072g;
            int i11 = cVar.f6074i;
            if (cVar.f6071f == -1) {
                F2(vVar, i10, i11);
            } else {
                G2(vVar, i10, i11);
            }
        }
    }

    private void E2(RecyclerView.v vVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 > i10) {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                w1(i12, vVar);
            }
            return;
        }
        while (i10 > i11) {
            w1(i10, vVar);
            i10--;
        }
    }

    private void F2(RecyclerView.v vVar, int i10, int i11) {
        int U = U();
        if (i10 < 0) {
            return;
        }
        int h10 = (this.f6051u.h() - i10) + i11;
        if (this.f6054x) {
            for (int i12 = 0; i12 < U; i12++) {
                View T = T(i12);
                if (this.f6051u.g(T) < h10 || this.f6051u.q(T) < h10) {
                    E2(vVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = U - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View T2 = T(i14);
            if (this.f6051u.g(T2) < h10 || this.f6051u.q(T2) < h10) {
                E2(vVar, i13, i14);
                return;
            }
        }
    }

    private void G2(RecyclerView.v vVar, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int U = U();
        if (this.f6054x) {
            int i13 = U - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                View T = T(i14);
                if (this.f6051u.d(T) > i12 || this.f6051u.p(T) > i12) {
                    E2(vVar, i13, i14);
                    return;
                }
            }
            return;
        }
        for (int i15 = 0; i15 < U; i15++) {
            View T2 = T(i15);
            if (this.f6051u.d(T2) > i12 || this.f6051u.p(T2) > i12) {
                E2(vVar, 0, i15);
                return;
            }
        }
    }

    private void I2() {
        if (this.f6049s != 1 && y2()) {
            this.f6054x = !this.f6053w;
        } else {
            this.f6054x = this.f6053w;
        }
    }

    private boolean O2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        View q22;
        boolean z10;
        boolean z11 = false;
        if (U() == 0) {
            return false;
        }
        View g02 = g0();
        if (g02 != null && aVar.d(g02, a0Var)) {
            aVar.c(g02, o0(g02));
            return true;
        }
        boolean z12 = this.f6052v;
        boolean z13 = this.f6055y;
        if (z12 != z13 || (q22 = q2(vVar, a0Var, aVar.f6060d, z13)) == null) {
            return false;
        }
        aVar.b(q22, o0(q22));
        if (!a0Var.e() && U1()) {
            int g10 = this.f6051u.g(q22);
            int d10 = this.f6051u.d(q22);
            int m10 = this.f6051u.m();
            int i10 = this.f6051u.i();
            if (d10 <= m10 && g10 < m10) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (g10 >= i10 && d10 > i10) {
                z11 = true;
            }
            if (z10 || z11) {
                if (aVar.f6060d) {
                    m10 = i10;
                }
                aVar.f6059c = m10;
            }
        }
        return true;
    }

    private boolean P2(RecyclerView.a0 a0Var, a aVar) {
        int i10;
        boolean z10;
        int g10;
        boolean z11 = false;
        if (!a0Var.e() && (i10 = this.A) != -1) {
            if (i10 >= 0 && i10 < a0Var.b()) {
                aVar.f6058b = this.A;
                d dVar = this.D;
                if (dVar != null && dVar.a()) {
                    boolean z12 = this.D.f6081c;
                    aVar.f6060d = z12;
                    if (z12) {
                        aVar.f6059c = this.f6051u.i() - this.D.f6080b;
                    } else {
                        aVar.f6059c = this.f6051u.m() + this.D.f6080b;
                    }
                    return true;
                } else if (this.B == Integer.MIN_VALUE) {
                    View N = N(this.A);
                    if (N != null) {
                        if (this.f6051u.e(N) > this.f6051u.n()) {
                            aVar.a();
                            return true;
                        } else if (this.f6051u.g(N) - this.f6051u.m() < 0) {
                            aVar.f6059c = this.f6051u.m();
                            aVar.f6060d = false;
                            return true;
                        } else if (this.f6051u.i() - this.f6051u.d(N) < 0) {
                            aVar.f6059c = this.f6051u.i();
                            aVar.f6060d = true;
                            return true;
                        } else {
                            if (aVar.f6060d) {
                                g10 = this.f6051u.d(N) + this.f6051u.o();
                            } else {
                                g10 = this.f6051u.g(N);
                            }
                            aVar.f6059c = g10;
                        }
                    } else {
                        if (U() > 0) {
                            if (this.A < o0(T(0))) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 == this.f6054x) {
                                z11 = true;
                            }
                            aVar.f6060d = z11;
                        }
                        aVar.a();
                    }
                    return true;
                } else {
                    boolean z13 = this.f6054x;
                    aVar.f6060d = z13;
                    if (z13) {
                        aVar.f6059c = this.f6051u.i() - this.B;
                    } else {
                        aVar.f6059c = this.f6051u.m() + this.B;
                    }
                    return true;
                }
            }
            this.A = -1;
            this.B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void Q2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        int i10;
        if (P2(a0Var, aVar) || O2(vVar, a0Var, aVar)) {
            return;
        }
        aVar.a();
        if (this.f6055y) {
            i10 = a0Var.b() - 1;
        } else {
            i10 = 0;
        }
        aVar.f6058b = i10;
    }

    private void R2(int i10, int i11, boolean z10, RecyclerView.a0 a0Var) {
        int i12;
        int m10;
        this.f6050t.f6078m = H2();
        this.f6050t.f6071f = i10;
        int[] iArr = this.H;
        boolean z11 = false;
        iArr[0] = 0;
        int i13 = 1;
        iArr[1] = 0;
        V1(a0Var, iArr);
        int max = Math.max(0, this.H[0]);
        int max2 = Math.max(0, this.H[1]);
        if (i10 == 1) {
            z11 = true;
        }
        c cVar = this.f6050t;
        if (z11) {
            i12 = max2;
        } else {
            i12 = max;
        }
        cVar.f6073h = i12;
        if (!z11) {
            max = max2;
        }
        cVar.f6074i = max;
        if (z11) {
            cVar.f6073h = i12 + this.f6051u.j();
            View t22 = t2();
            c cVar2 = this.f6050t;
            if (this.f6054x) {
                i13 = -1;
            }
            cVar2.f6070e = i13;
            int o02 = o0(t22);
            c cVar3 = this.f6050t;
            cVar2.f6069d = o02 + cVar3.f6070e;
            cVar3.f6067b = this.f6051u.d(t22);
            m10 = this.f6051u.d(t22) - this.f6051u.i();
        } else {
            View u22 = u2();
            this.f6050t.f6073h += this.f6051u.m();
            c cVar4 = this.f6050t;
            if (!this.f6054x) {
                i13 = -1;
            }
            cVar4.f6070e = i13;
            int o03 = o0(u22);
            c cVar5 = this.f6050t;
            cVar4.f6069d = o03 + cVar5.f6070e;
            cVar5.f6067b = this.f6051u.g(u22);
            m10 = (-this.f6051u.g(u22)) + this.f6051u.m();
        }
        c cVar6 = this.f6050t;
        cVar6.f6068c = i11;
        if (z10) {
            cVar6.f6068c = i11 - m10;
        }
        cVar6.f6072g = m10;
    }

    private void S2(int i10, int i11) {
        int i12;
        this.f6050t.f6068c = this.f6051u.i() - i11;
        c cVar = this.f6050t;
        if (this.f6054x) {
            i12 = -1;
        } else {
            i12 = 1;
        }
        cVar.f6070e = i12;
        cVar.f6069d = i10;
        cVar.f6071f = 1;
        cVar.f6067b = i11;
        cVar.f6072g = Integer.MIN_VALUE;
    }

    private void T2(a aVar) {
        S2(aVar.f6058b, aVar.f6059c);
    }

    private void U2(int i10, int i11) {
        int i12;
        this.f6050t.f6068c = i11 - this.f6051u.m();
        c cVar = this.f6050t;
        cVar.f6069d = i10;
        if (this.f6054x) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        cVar.f6070e = i12;
        cVar.f6071f = -1;
        cVar.f6067b = i11;
        cVar.f6072g = Integer.MIN_VALUE;
    }

    private void V2(a aVar) {
        U2(aVar.f6058b, aVar.f6059c);
    }

    private int X1(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return x.a(a0Var, this.f6051u, h2(!this.f6056z, true), g2(!this.f6056z, true), this, this.f6056z);
    }

    private int Y1(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return x.b(a0Var, this.f6051u, h2(!this.f6056z, true), g2(!this.f6056z, true), this, this.f6056z, this.f6054x);
    }

    private int Z1(RecyclerView.a0 a0Var) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return x.c(a0Var, this.f6051u, h2(!this.f6056z, true), g2(!this.f6056z, true), this, this.f6056z);
    }

    private View f2() {
        return m2(0, U());
    }

    private View k2() {
        return m2(U() - 1, -1);
    }

    private View o2() {
        if (this.f6054x) {
            return f2();
        }
        return k2();
    }

    private View p2() {
        if (this.f6054x) {
            return k2();
        }
        return f2();
    }

    private int r2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int i11;
        int i12 = this.f6051u.i() - i10;
        if (i12 > 0) {
            int i13 = -J2(-i12, vVar, a0Var);
            int i14 = i10 + i13;
            if (z10 && (i11 = this.f6051u.i() - i14) > 0) {
                this.f6051u.r(i11);
                return i11 + i13;
            }
            return i13;
        }
        return 0;
    }

    private int s2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int m10;
        int m11 = i10 - this.f6051u.m();
        if (m11 > 0) {
            int i11 = -J2(m11, vVar, a0Var);
            int i12 = i10 + i11;
            if (z10 && (m10 = i12 - this.f6051u.m()) > 0) {
                this.f6051u.r(-m10);
                return i11 - m10;
            }
            return i11;
        }
        return 0;
    }

    private View t2() {
        int U;
        if (this.f6054x) {
            U = 0;
        } else {
            U = U() - 1;
        }
        return T(U);
    }

    private View u2() {
        int i10;
        if (this.f6054x) {
            i10 = U() - 1;
        } else {
            i10 = 0;
        }
        return T(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void A(int i10, RecyclerView.o.c cVar) {
        boolean z10;
        int i11;
        d dVar = this.D;
        int i12 = -1;
        if (dVar != null && dVar.a()) {
            d dVar2 = this.D;
            z10 = dVar2.f6081c;
            i11 = dVar2.f6079a;
        } else {
            I2();
            z10 = this.f6054x;
            i11 = this.A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        }
        if (!z10) {
            i12 = 1;
        }
        for (int i13 = 0; i13 < this.G && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    void A2(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int f10;
        boolean z11;
        View d10 = cVar.d(vVar);
        if (d10 == null) {
            bVar.f6063b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) d10.getLayoutParams();
        if (cVar.f6077l == null) {
            boolean z12 = this.f6054x;
            if (cVar.f6071f == -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z12 == z11) {
                o(d10);
            } else {
                p(d10, 0);
            }
        } else {
            boolean z13 = this.f6054x;
            if (cVar.f6071f == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z13 == z10) {
                m(d10);
            } else {
                n(d10, 0);
            }
        }
        I0(d10, 0, 0);
        bVar.f6062a = this.f6051u.e(d10);
        if (this.f6049s == 1) {
            if (y2()) {
                f10 = v0() - getPaddingRight();
                i13 = f10 - this.f6051u.f(d10);
            } else {
                i13 = getPaddingLeft();
                f10 = this.f6051u.f(d10) + i13;
            }
            if (cVar.f6071f == -1) {
                int i14 = cVar.f6067b;
                i12 = i14;
                i11 = f10;
                i10 = i14 - bVar.f6062a;
            } else {
                int i15 = cVar.f6067b;
                i10 = i15;
                i11 = f10;
                i12 = bVar.f6062a + i15;
            }
        } else {
            int paddingTop = getPaddingTop();
            int f11 = this.f6051u.f(d10) + paddingTop;
            if (cVar.f6071f == -1) {
                int i16 = cVar.f6067b;
                i11 = i16;
                i10 = paddingTop;
                i12 = f11;
                i13 = i16 - bVar.f6062a;
            } else {
                int i17 = cVar.f6067b;
                i10 = paddingTop;
                i11 = bVar.f6062a + i17;
                i12 = f11;
                i13 = i17;
            }
        }
        H0(d10, i13, i10, i11, i12);
        if (pVar.f() || pVar.e()) {
            bVar.f6064c = true;
        }
        bVar.f6065d = d10.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int B(RecyclerView.a0 a0Var) {
        return X1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C(RecyclerView.a0 a0Var) {
        return Y1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int D(RecyclerView.a0 a0Var) {
        return Z1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int E(RecyclerView.a0 a0Var) {
        return X1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int F(RecyclerView.a0 a0Var) {
        return Y1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int F1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f6049s == 1) {
            return 0;
        }
        return J2(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int G(RecyclerView.a0 a0Var) {
        return Z1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void G1(int i10) {
        this.A = i10;
        this.B = Integer.MIN_VALUE;
        d dVar = this.D;
        if (dVar != null) {
            dVar.e();
        }
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int H1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f6049s == 0) {
            return 0;
        }
        return J2(i10, vVar, a0Var);
    }

    boolean H2() {
        if (this.f6051u.k() == 0 && this.f6051u.h() == 0) {
            return true;
        }
        return false;
    }

    int J2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i11;
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        c2();
        this.f6050t.f6066a = true;
        if (i10 > 0) {
            i11 = 1;
        } else {
            i11 = -1;
        }
        int abs = Math.abs(i10);
        R2(i11, abs, true, a0Var);
        c cVar = this.f6050t;
        int d22 = cVar.f6072g + d2(vVar, cVar, a0Var, false);
        if (d22 < 0) {
            return 0;
        }
        if (abs > d22) {
            i10 = i11 * d22;
        }
        this.f6051u.r(-i10);
        this.f6050t.f6076k = i10;
        return i10;
    }

    public void K2(int i10, int i11) {
        this.A = i10;
        this.B = i11;
        d dVar = this.D;
        if (dVar != null) {
            dVar.e();
        }
        C1();
    }

    public void L2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        r(null);
        if (i10 != this.f6049s || this.f6051u == null) {
            u b10 = u.b(this, i10);
            this.f6051u = b10;
            this.E.f6057a = b10;
            this.f6049s = i10;
            C1();
        }
    }

    public void M2(boolean z10) {
        r(null);
        if (z10 == this.f6053w) {
            return;
        }
        this.f6053w = z10;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View N(int i10) {
        int U = U();
        if (U == 0) {
            return null;
        }
        int o02 = i10 - o0(T(0));
        if (o02 >= 0 && o02 < U) {
            View T = T(o02);
            if (o0(T) == i10) {
                return T;
            }
        }
        return super.N(i10);
    }

    public void N2(boolean z10) {
        r(null);
        if (this.f6055y == z10) {
            return;
        }
        this.f6055y = z10;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p O() {
        return new RecyclerView.p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    boolean P1() {
        if (i0() != 1073741824 && w0() != 1073741824 && x0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Q0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.Q0(recyclerView, vVar);
        if (this.C) {
            t1(vVar);
            vVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View R0(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int a22;
        View o22;
        View t22;
        I2();
        if (U() == 0 || (a22 = a2(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        c2();
        R2(a22, (int) (this.f6051u.n() * 0.33333334f), false, a0Var);
        c cVar = this.f6050t;
        cVar.f6072g = Integer.MIN_VALUE;
        cVar.f6066a = false;
        d2(vVar, cVar, a0Var, true);
        if (a22 == -1) {
            o22 = p2();
        } else {
            o22 = o2();
        }
        if (a22 == -1) {
            t22 = u2();
        } else {
            t22 = t2();
        }
        if (t22.hasFocusable()) {
            if (o22 == null) {
                return null;
            }
            return t22;
        }
        return o22;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void R1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        p pVar = new p(recyclerView.getContext());
        pVar.setTargetPosition(i10);
        S1(pVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(AccessibilityEvent accessibilityEvent) {
        super.S0(accessibilityEvent);
        if (U() > 0) {
            accessibilityEvent.setFromIndex(i2());
            accessibilityEvent.setToIndex(l2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean U1() {
        if (this.D == null && this.f6052v == this.f6055y) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void V1(RecyclerView.a0 a0Var, int[] iArr) {
        int i10;
        int v22 = v2(a0Var);
        if (this.f6050t.f6071f == -1) {
            i10 = 0;
        } else {
            i10 = v22;
            v22 = 0;
        }
        iArr[0] = v22;
        iArr[1] = i10;
    }

    void W1(RecyclerView.a0 a0Var, c cVar, RecyclerView.o.c cVar2) {
        int i10 = cVar.f6069d;
        if (i10 >= 0 && i10 < a0Var.b()) {
            cVar2.a(i10, Math.max(0, cVar.f6072g));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a2(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 == 130 && this.f6049s == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        } else if (this.f6049s == 0) {
                            return 1;
                        } else {
                            return Integer.MIN_VALUE;
                        }
                    } else if (this.f6049s == 1) {
                        return -1;
                    } else {
                        return Integer.MIN_VALUE;
                    }
                } else if (this.f6049s == 0) {
                    return -1;
                } else {
                    return Integer.MIN_VALUE;
                }
            } else if (this.f6049s != 1 && y2()) {
                return -1;
            } else {
                return 1;
            }
        } else if (this.f6049s == 1 || !y2()) {
            return -1;
        } else {
            return 1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF b(int i10) {
        if (U() == 0) {
            return null;
        }
        boolean z10 = false;
        int i11 = 1;
        if (i10 < o0(T(0))) {
            z10 = true;
        }
        if (z10 != this.f6054x) {
            i11 = -1;
        }
        if (this.f6049s == 0) {
            return new PointF(i11, 0.0f);
        }
        return new PointF(0.0f, i11);
    }

    c b2() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c2() {
        if (this.f6050t == null) {
            this.f6050t = b2();
        }
    }

    int d2(RecyclerView.v vVar, c cVar, RecyclerView.a0 a0Var, boolean z10) {
        int i10 = cVar.f6068c;
        int i11 = cVar.f6072g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f6072g = i11 + i10;
            }
            D2(vVar, cVar);
        }
        int i12 = cVar.f6068c + cVar.f6073h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.f6078m && i12 <= 0) || !cVar.c(a0Var)) {
                break;
            }
            bVar.a();
            A2(vVar, a0Var, cVar, bVar);
            if (!bVar.f6063b) {
                cVar.f6067b += bVar.f6062a * cVar.f6071f;
                if (!bVar.f6064c || cVar.f6077l != null || !a0Var.e()) {
                    int i13 = cVar.f6068c;
                    int i14 = bVar.f6062a;
                    cVar.f6068c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f6072g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f6062a;
                    cVar.f6072g = i16;
                    int i17 = cVar.f6068c;
                    if (i17 < 0) {
                        cVar.f6072g = i16 + i17;
                    }
                    D2(vVar, cVar);
                }
                if (z10 && bVar.f6065d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f6068c;
    }

    @Override // androidx.recyclerview.widget.l.i
    public void e(View view, View view2, int i10, int i11) {
        boolean z10;
        r("Cannot drop a view during a scroll or layout calculation");
        c2();
        I2();
        int o02 = o0(view);
        int o03 = o0(view2);
        if (o02 < o03) {
            z10 = true;
        } else {
            z10 = true;
        }
        if (this.f6054x) {
            if (z10) {
                K2(o03, this.f6051u.i() - (this.f6051u.g(view2) + this.f6051u.e(view)));
            } else {
                K2(o03, this.f6051u.i() - this.f6051u.d(view2));
            }
        } else if (z10) {
            K2(o03, this.f6051u.g(view2));
        } else {
            K2(o03, this.f6051u.d(view2) - this.f6051u.e(view));
        }
    }

    public int e2() {
        View n22 = n2(0, U(), true, false);
        if (n22 == null) {
            return -1;
        }
        return o0(n22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int r22;
        int i15;
        View N;
        int g10;
        int i16;
        int i17 = -1;
        if ((this.D != null || this.A != -1) && a0Var.b() == 0) {
            t1(vVar);
            return;
        }
        d dVar = this.D;
        if (dVar != null && dVar.a()) {
            this.A = this.D.f6079a;
        }
        c2();
        this.f6050t.f6066a = false;
        I2();
        View g02 = g0();
        a aVar = this.E;
        if (aVar.f6061e && this.A == -1 && this.D == null) {
            if (g02 != null && (this.f6051u.g(g02) >= this.f6051u.i() || this.f6051u.d(g02) <= this.f6051u.m())) {
                this.E.c(g02, o0(g02));
            }
        } else {
            aVar.e();
            a aVar2 = this.E;
            aVar2.f6060d = this.f6054x ^ this.f6055y;
            Q2(vVar, a0Var, aVar2);
            this.E.f6061e = true;
        }
        c cVar = this.f6050t;
        if (cVar.f6076k >= 0) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        cVar.f6071f = i10;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        V1(a0Var, iArr);
        int max = Math.max(0, this.H[0]) + this.f6051u.m();
        int max2 = Math.max(0, this.H[1]) + this.f6051u.j();
        if (a0Var.e() && (i15 = this.A) != -1 && this.B != Integer.MIN_VALUE && (N = N(i15)) != null) {
            if (this.f6054x) {
                i16 = this.f6051u.i() - this.f6051u.d(N);
                g10 = this.B;
            } else {
                g10 = this.f6051u.g(N) - this.f6051u.m();
                i16 = this.B;
            }
            int i18 = i16 - g10;
            if (i18 > 0) {
                max += i18;
            } else {
                max2 -= i18;
            }
        }
        a aVar3 = this.E;
        if (!aVar3.f6060d ? !this.f6054x : this.f6054x) {
            i17 = 1;
        }
        C2(vVar, a0Var, aVar3, i17);
        H(vVar);
        this.f6050t.f6078m = H2();
        this.f6050t.f6075j = a0Var.e();
        this.f6050t.f6074i = 0;
        a aVar4 = this.E;
        if (aVar4.f6060d) {
            V2(aVar4);
            c cVar2 = this.f6050t;
            cVar2.f6073h = max;
            d2(vVar, cVar2, a0Var, false);
            c cVar3 = this.f6050t;
            i12 = cVar3.f6067b;
            int i19 = cVar3.f6069d;
            int i20 = cVar3.f6068c;
            if (i20 > 0) {
                max2 += i20;
            }
            T2(this.E);
            c cVar4 = this.f6050t;
            cVar4.f6073h = max2;
            cVar4.f6069d += cVar4.f6070e;
            d2(vVar, cVar4, a0Var, false);
            c cVar5 = this.f6050t;
            i11 = cVar5.f6067b;
            int i21 = cVar5.f6068c;
            if (i21 > 0) {
                U2(i19, i12);
                c cVar6 = this.f6050t;
                cVar6.f6073h = i21;
                d2(vVar, cVar6, a0Var, false);
                i12 = this.f6050t.f6067b;
            }
        } else {
            T2(aVar4);
            c cVar7 = this.f6050t;
            cVar7.f6073h = max2;
            d2(vVar, cVar7, a0Var, false);
            c cVar8 = this.f6050t;
            i11 = cVar8.f6067b;
            int i22 = cVar8.f6069d;
            int i23 = cVar8.f6068c;
            if (i23 > 0) {
                max += i23;
            }
            V2(this.E);
            c cVar9 = this.f6050t;
            cVar9.f6073h = max;
            cVar9.f6069d += cVar9.f6070e;
            d2(vVar, cVar9, a0Var, false);
            c cVar10 = this.f6050t;
            i12 = cVar10.f6067b;
            int i24 = cVar10.f6068c;
            if (i24 > 0) {
                S2(i22, i11);
                c cVar11 = this.f6050t;
                cVar11.f6073h = i24;
                d2(vVar, cVar11, a0Var, false);
                i11 = this.f6050t.f6067b;
            }
        }
        if (U() > 0) {
            if (this.f6054x ^ this.f6055y) {
                int r23 = r2(i11, vVar, a0Var, true);
                i13 = i12 + r23;
                i14 = i11 + r23;
                r22 = s2(i13, vVar, a0Var, false);
            } else {
                int s22 = s2(i12, vVar, a0Var, true);
                i13 = i12 + s22;
                i14 = i11 + s22;
                r22 = r2(i14, vVar, a0Var, false);
            }
            i12 = i13 + r22;
            i11 = i14 + r22;
        }
        B2(vVar, a0Var, i12, i11);
        if (!a0Var.e()) {
            this.f6051u.s();
        } else {
            this.E.e();
        }
        this.f6052v = this.f6055y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g1(RecyclerView.a0 a0Var) {
        super.g1(a0Var);
        this.D = null;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.E.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View g2(boolean z10, boolean z11) {
        if (this.f6054x) {
            return n2(0, U(), z10, z11);
        }
        return n2(U() - 1, -1, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View h2(boolean z10, boolean z11) {
        if (this.f6054x) {
            return n2(U() - 1, -1, z10, z11);
        }
        return n2(0, U(), z10, z11);
    }

    public int i2() {
        View n22 = n2(0, U(), false, true);
        if (n22 == null) {
            return -1;
        }
        return o0(n22);
    }

    public int j2() {
        View n22 = n2(U() - 1, -1, true, false);
        if (n22 == null) {
            return -1;
        }
        return o0(n22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void k1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.D = dVar;
            if (this.A != -1) {
                dVar.e();
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable l1() {
        if (this.D != null) {
            return new d(this.D);
        }
        d dVar = new d();
        if (U() > 0) {
            c2();
            boolean z10 = this.f6052v ^ this.f6054x;
            dVar.f6081c = z10;
            if (z10) {
                View t22 = t2();
                dVar.f6080b = this.f6051u.i() - this.f6051u.d(t22);
                dVar.f6079a = o0(t22);
            } else {
                View u22 = u2();
                dVar.f6079a = o0(u22);
                dVar.f6080b = this.f6051u.g(u22) - this.f6051u.m();
            }
        } else {
            dVar.e();
        }
        return dVar;
    }

    public int l2() {
        View n22 = n2(U() - 1, -1, false, true);
        if (n22 == null) {
            return -1;
        }
        return o0(n22);
    }

    View m2(int i10, int i11) {
        char c10;
        int i12;
        int i13;
        c2();
        if (i11 > i10) {
            c10 = 1;
        } else if (i11 < i10) {
            c10 = 65535;
        } else {
            c10 = 0;
        }
        if (c10 == 0) {
            return T(i10);
        }
        if (this.f6051u.g(T(i10)) < this.f6051u.m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        if (this.f6049s == 0) {
            return this.f6173e.a(i10, i11, i12, i13);
        }
        return this.f6174f.a(i10, i11, i12, i13);
    }

    View n2(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        c2();
        int i13 = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        if (z10) {
            i12 = 24579;
        } else {
            i12 = 320;
        }
        if (!z11) {
            i13 = 0;
        }
        if (this.f6049s == 0) {
            return this.f6173e.a(i10, i11, i12, i13);
        }
        return this.f6174f.a(i10, i11, i12, i13);
    }

    View q2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10, boolean z11) {
        int i10;
        int i11;
        int i12;
        boolean z12;
        boolean z13;
        c2();
        int U = U();
        if (z11) {
            i11 = U() - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = U;
            i11 = 0;
            i12 = 1;
        }
        int b10 = a0Var.b();
        int m10 = this.f6051u.m();
        int i13 = this.f6051u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i11 != i10) {
            View T = T(i11);
            int o02 = o0(T);
            int g10 = this.f6051u.g(T);
            int d10 = this.f6051u.d(T);
            if (o02 >= 0 && o02 < b10) {
                if (((RecyclerView.p) T.getLayoutParams()).f()) {
                    if (view3 == null) {
                        view3 = T;
                    }
                } else {
                    if (d10 <= m10 && g10 < m10) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (g10 >= i13 && d10 > i13) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z12 && !z13) {
                        return T;
                    }
                    if (z10) {
                        if (!z13) {
                            if (view != null) {
                            }
                            view = T;
                        }
                        view2 = T;
                    } else {
                        if (!z12) {
                            if (view != null) {
                            }
                            view = T;
                        }
                        view2 = T;
                    }
                }
            }
            i11 += i12;
        }
        if (view == null) {
            if (view2 != null) {
                return view2;
            }
            return view3;
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void r(String str) {
        if (this.D == null) {
            super.r(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean v() {
        if (this.f6049s == 0) {
            return true;
        }
        return false;
    }

    @Deprecated
    protected int v2(RecyclerView.a0 a0Var) {
        if (a0Var.d()) {
            return this.f6051u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w() {
        if (this.f6049s == 1) {
            return true;
        }
        return false;
    }

    public int w2() {
        return this.f6049s;
    }

    public boolean x2() {
        return this.f6053w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean y2() {
        if (k0() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void z(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        int i12;
        if (this.f6049s != 0) {
            i10 = i11;
        }
        if (U() != 0 && i10 != 0) {
            c2();
            if (i10 > 0) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            R2(i12, Math.abs(i10), true, a0Var);
            W1(a0Var, this.f6050t, cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean z0() {
        return true;
    }

    public boolean z2() {
        return this.f6056z;
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.f6049s = 1;
        this.f6053w = false;
        this.f6054x = false;
        this.f6055y = false;
        this.f6056z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        L2(i10);
        M2(z10);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f6049s = 1;
        this.f6053w = false;
        this.f6054x = false;
        this.f6055y = false;
        this.f6056z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.o.d p02 = RecyclerView.o.p0(context, attributeSet, i10, i11);
        L2(p02.f6189a);
        M2(p02.f6191c);
        N2(p02.f6192d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar, int i10) {
    }
}
