package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
/* compiled from: ConstraintWidgetContainer.java */
/* loaded from: classes.dex */
public class d extends t0.c {
    private int O0;
    int S0;
    int T0;
    int U0;
    int V0;
    androidx.constraintlayout.core.widgets.analyzer.b M0 = new androidx.constraintlayout.core.widgets.analyzer.b(this);
    public androidx.constraintlayout.core.widgets.analyzer.e N0 = new androidx.constraintlayout.core.widgets.analyzer.e(this);
    protected b.InterfaceC0041b P0 = null;
    private boolean Q0 = false;
    protected androidx.constraintlayout.core.d R0 = new androidx.constraintlayout.core.d();
    public int W0 = 0;
    public int X0 = 0;
    c[] Y0 = new c[4];
    c[] Z0 = new c[4];

    /* renamed from: a1  reason: collision with root package name */
    public boolean f3961a1 = false;

    /* renamed from: b1  reason: collision with root package name */
    public boolean f3962b1 = false;

    /* renamed from: c1  reason: collision with root package name */
    public boolean f3963c1 = false;

    /* renamed from: d1  reason: collision with root package name */
    public int f3964d1 = 0;

    /* renamed from: e1  reason: collision with root package name */
    public int f3965e1 = 0;

    /* renamed from: f1  reason: collision with root package name */
    private int f3966f1 = 257;

    /* renamed from: g1  reason: collision with root package name */
    public boolean f3967g1 = false;

    /* renamed from: h1  reason: collision with root package name */
    private boolean f3968h1 = false;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f3969i1 = false;

    /* renamed from: j1  reason: collision with root package name */
    int f3970j1 = 0;

    /* renamed from: k1  reason: collision with root package name */
    private WeakReference<ConstraintAnchor> f3971k1 = null;

    /* renamed from: l1  reason: collision with root package name */
    private WeakReference<ConstraintAnchor> f3972l1 = null;

    /* renamed from: m1  reason: collision with root package name */
    private WeakReference<ConstraintAnchor> f3973m1 = null;

    /* renamed from: n1  reason: collision with root package name */
    private WeakReference<ConstraintAnchor> f3974n1 = null;

    /* renamed from: o1  reason: collision with root package name */
    HashSet<ConstraintWidget> f3975o1 = new HashSet<>();

    /* renamed from: p1  reason: collision with root package name */
    public b.a f3976p1 = new b.a();

    private void A1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.R0.h(solverVariable, this.R0.q(constraintAnchor), 0, 5);
    }

    private void B1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.R0.h(this.R0.q(constraintAnchor), solverVariable, 0, 5);
    }

    private void C1(ConstraintWidget constraintWidget) {
        int i10 = this.X0 + 1;
        c[] cVarArr = this.Y0;
        if (i10 >= cVarArr.length) {
            this.Y0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Y0[this.X0] = new c(constraintWidget, 1, P1());
        this.X0++;
    }

    public static boolean S1(int i10, ConstraintWidget constraintWidget, b.InterfaceC0041b interfaceC0041b, b.a aVar, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int i13;
        if (interfaceC0041b == null) {
            return false;
        }
        if (constraintWidget.V() != 8 && !(constraintWidget instanceof f) && !(constraintWidget instanceof a)) {
            aVar.f3886a = constraintWidget.A();
            aVar.f3887b = constraintWidget.T();
            aVar.f3888c = constraintWidget.W();
            aVar.f3889d = constraintWidget.x();
            aVar.f3894i = false;
            aVar.f3895j = i11;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f3886a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (aVar.f3887b == dimensionBehaviour2) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 && constraintWidget.f3810d0 > 0.0f) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z11 && constraintWidget.f3810d0 > 0.0f) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z10 && constraintWidget.a0(0) && constraintWidget.f3847w == 0 && !z12) {
                aVar.f3886a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (z11 && constraintWidget.f3849x == 0) {
                    aVar.f3886a = ConstraintWidget.DimensionBehaviour.FIXED;
                }
                z10 = false;
            }
            if (z11 && constraintWidget.a0(1) && constraintWidget.f3849x == 0 && !z13) {
                aVar.f3887b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (z10 && constraintWidget.f3847w == 0) {
                    aVar.f3887b = ConstraintWidget.DimensionBehaviour.FIXED;
                }
                z11 = false;
            }
            if (constraintWidget.n0()) {
                aVar.f3886a = ConstraintWidget.DimensionBehaviour.FIXED;
                z10 = false;
            }
            if (constraintWidget.o0()) {
                aVar.f3887b = ConstraintWidget.DimensionBehaviour.FIXED;
                z11 = false;
            }
            if (z12) {
                if (constraintWidget.f3851y[0] == 4) {
                    aVar.f3886a = ConstraintWidget.DimensionBehaviour.FIXED;
                } else if (!z11) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f3887b;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    if (dimensionBehaviour3 == dimensionBehaviour4) {
                        i13 = aVar.f3889d;
                    } else {
                        aVar.f3886a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        interfaceC0041b.b(constraintWidget, aVar);
                        i13 = aVar.f3891f;
                    }
                    aVar.f3886a = dimensionBehaviour4;
                    aVar.f3888c = (int) (constraintWidget.v() * i13);
                }
            }
            if (z13) {
                if (constraintWidget.f3851y[1] == 4) {
                    aVar.f3887b = ConstraintWidget.DimensionBehaviour.FIXED;
                } else if (!z10) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = aVar.f3886a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                    if (dimensionBehaviour5 == dimensionBehaviour6) {
                        i12 = aVar.f3888c;
                    } else {
                        aVar.f3887b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        interfaceC0041b.b(constraintWidget, aVar);
                        i12 = aVar.f3890e;
                    }
                    aVar.f3887b = dimensionBehaviour6;
                    if (constraintWidget.w() == -1) {
                        aVar.f3889d = (int) (i12 / constraintWidget.v());
                    } else {
                        aVar.f3889d = (int) (constraintWidget.v() * i12);
                    }
                }
            }
            interfaceC0041b.b(constraintWidget, aVar);
            constraintWidget.k1(aVar.f3890e);
            constraintWidget.L0(aVar.f3891f);
            constraintWidget.K0(aVar.f3893h);
            constraintWidget.A0(aVar.f3892g);
            aVar.f3895j = b.a.f3883k;
            return aVar.f3894i;
        }
        aVar.f3890e = 0;
        aVar.f3891f = 0;
        return false;
    }

    private void U1() {
        this.W0 = 0;
        this.X0 = 0;
    }

    private void x1(ConstraintWidget constraintWidget) {
        int i10 = this.W0 + 1;
        c[] cVarArr = this.Z0;
        if (i10 >= cVarArr.length) {
            this.Z0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Z0[this.W0] = new c(constraintWidget, 0, P1());
        this.W0++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D1(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f3973m1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > this.f3973m1.get().e()) {
            this.f3973m1 = new WeakReference<>(constraintAnchor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E1(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f3971k1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > this.f3971k1.get().e()) {
            this.f3971k1 = new WeakReference<>(constraintAnchor);
        }
    }

    public boolean F1(boolean z10) {
        return this.N0.f(z10);
    }

    public boolean G1(boolean z10) {
        return this.N0.g(z10);
    }

    public boolean H1(boolean z10, int i10) {
        return this.N0.h(z10, i10);
    }

    public b.InterfaceC0041b I1() {
        return this.P0;
    }

    public int J1() {
        return this.f3966f1;
    }

    public androidx.constraintlayout.core.d K1() {
        return this.R0;
    }

    public boolean L1() {
        return false;
    }

    public void M1() {
        this.N0.j();
    }

    public void N1() {
        this.N0.k();
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void O(StringBuilder sb2) {
        sb2.append(this.f3831o + ":{\n");
        sb2.append("  actualWidth:" + this.f3806b0);
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f3808c0);
        sb2.append("\n");
        Iterator<ConstraintWidget> it2 = r1().iterator();
        while (it2.hasNext()) {
            it2.next().O(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    public boolean O1() {
        return this.f3969i1;
    }

    public boolean P1() {
        return this.Q0;
    }

    public boolean Q1() {
        return this.f3968h1;
    }

    public long R1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.S0 = i17;
        this.T0 = i18;
        return this.M0.d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public boolean T1(int i10) {
        if ((this.f3966f1 & i10) == i10) {
            return true;
        }
        return false;
    }

    public void V1(b.InterfaceC0041b interfaceC0041b) {
        this.P0 = interfaceC0041b;
        this.N0.n(interfaceC0041b);
    }

    public void W1(int i10) {
        this.f3966f1 = i10;
        androidx.constraintlayout.core.d.f3738r = T1(512);
    }

    public void X1(int i10) {
        this.O0 = i10;
    }

    public void Y1(boolean z10) {
        this.Q0 = z10;
    }

    public boolean Z1(androidx.constraintlayout.core.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean T1 = T1(64);
        q1(dVar, T1);
        int size = this.L0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.L0.get(i10);
            constraintWidget.q1(dVar, T1);
            if (constraintWidget.c0()) {
                z10 = true;
            }
        }
        return z10;
    }

    public void a2() {
        this.M0.e(this);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void p1(boolean z10, boolean z11) {
        super.p1(z10, z11);
        int size = this.L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.L0.get(i10).p1(z10, z11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0312  */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // t0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s1() {
        /*
            Method dump skipped, instructions count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.d.s1():void");
    }

    @Override // t0.c, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void t0() {
        this.R0.D();
        this.S0 = 0;
        this.U0 = 0;
        this.T0 = 0;
        this.V0 = 0;
        this.f3967g1 = false;
        super.t0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v1(ConstraintWidget constraintWidget, int i10) {
        if (i10 == 0) {
            x1(constraintWidget);
        } else if (i10 == 1) {
            C1(constraintWidget);
        }
    }

    public boolean w1(androidx.constraintlayout.core.d dVar) {
        int i10;
        boolean T1 = T1(64);
        g(dVar, T1);
        int size = this.L0.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget = this.L0.get(i11);
            constraintWidget.S0(0, false);
            constraintWidget.S0(1, false);
            if (constraintWidget instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                ConstraintWidget constraintWidget2 = this.L0.get(i12);
                if (constraintWidget2 instanceof a) {
                    ((a) constraintWidget2).y1();
                }
            }
        }
        this.f3975o1.clear();
        for (int i13 = 0; i13 < size; i13++) {
            ConstraintWidget constraintWidget3 = this.L0.get(i13);
            if (constraintWidget3.f()) {
                if (constraintWidget3 instanceof h) {
                    this.f3975o1.add(constraintWidget3);
                } else {
                    constraintWidget3.g(dVar, T1);
                }
            }
        }
        while (this.f3975o1.size() > 0) {
            int size2 = this.f3975o1.size();
            Iterator<ConstraintWidget> it2 = this.f3975o1.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                h hVar = (h) it2.next();
                if (hVar.v1(this.f3975o1)) {
                    hVar.g(dVar, T1);
                    this.f3975o1.remove(hVar);
                    break;
                }
            }
            if (size2 == this.f3975o1.size()) {
                Iterator<ConstraintWidget> it3 = this.f3975o1.iterator();
                while (it3.hasNext()) {
                    it3.next().g(dVar, T1);
                }
                this.f3975o1.clear();
            }
        }
        if (androidx.constraintlayout.core.d.f3738r) {
            HashSet<ConstraintWidget> hashSet = new HashSet<>();
            for (int i14 = 0; i14 < size; i14++) {
                ConstraintWidget constraintWidget4 = this.L0.get(i14);
                if (!constraintWidget4.f()) {
                    hashSet.add(constraintWidget4);
                }
            }
            if (A() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            e(this, dVar, hashSet, i10, false);
            Iterator<ConstraintWidget> it4 = hashSet.iterator();
            while (it4.hasNext()) {
                ConstraintWidget next = it4.next();
                g.a(this, dVar, next);
                next.g(dVar, T1);
            }
        } else {
            for (int i15 = 0; i15 < size; i15++) {
                ConstraintWidget constraintWidget5 = this.L0.get(i15);
                if (constraintWidget5 instanceof d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.Z;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget5.P0(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget5.g1(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget5.g(dVar, T1);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget5.P0(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget5.g1(dimensionBehaviour2);
                    }
                } else {
                    g.a(this, dVar, constraintWidget5);
                    if (!constraintWidget5.f()) {
                        constraintWidget5.g(dVar, T1);
                    }
                }
            }
        }
        if (this.W0 > 0) {
            b.b(this, dVar, null, 0);
        }
        if (this.X0 > 0) {
            b.b(this, dVar, null, 1);
        }
        return true;
    }

    public void y1(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f3974n1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > this.f3974n1.get().e()) {
            this.f3974n1 = new WeakReference<>(constraintAnchor);
        }
    }

    public void z1(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f3972l1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > this.f3972l1.get().e()) {
            this.f3972l1 = new WeakReference<>(constraintAnchor);
        }
    }
}
