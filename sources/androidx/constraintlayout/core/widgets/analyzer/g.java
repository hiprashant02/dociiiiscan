package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: Direct.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static b.a f3908a = new b.a();

    /* renamed from: b  reason: collision with root package name */
    private static int f3909b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static int f3910c = 0;

    private static boolean a(int i10, ConstraintWidget constraintWidget) {
        androidx.constraintlayout.core.widgets.d dVar;
        boolean z10;
        boolean z11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour A = constraintWidget.A();
        ConstraintWidget.DimensionBehaviour T = constraintWidget.T();
        if (constraintWidget.K() != null) {
            dVar = (androidx.constraintlayout.core.widgets.d) constraintWidget.K();
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.A();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (dVar != null) {
            dVar.T();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (A != dimensionBehaviour5 && !constraintWidget.n0() && A != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && ((A != (dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) || constraintWidget.f3847w != 0 || constraintWidget.f3810d0 != 0.0f || !constraintWidget.a0(0)) && (A != dimensionBehaviour2 || constraintWidget.f3847w != 1 || !constraintWidget.d0(0, constraintWidget.W())))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (T != dimensionBehaviour5 && !constraintWidget.o0() && T != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && ((T != (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) || constraintWidget.f3849x != 0 || constraintWidget.f3810d0 != 0.0f || !constraintWidget.a0(1)) && (T != dimensionBehaviour || constraintWidget.f3849x != 1 || !constraintWidget.d0(1, constraintWidget.x())))) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (constraintWidget.f3810d0 > 0.0f && (z10 || z11)) {
            return true;
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }

    private static void b(int i10, ConstraintWidget constraintWidget, b.InterfaceC0041b interfaceC0041b, boolean z10) {
        boolean z11;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        boolean z12;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.g0()) {
            return;
        }
        boolean z13 = true;
        f3909b++;
        if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.d) && constraintWidget.m0()) {
            int i11 = i10 + 1;
            if (a(i11, constraintWidget)) {
                androidx.constraintlayout.core.widgets.d.S1(i11, constraintWidget, interfaceC0041b, new b.a(), b.a.f3883k);
            }
        }
        ConstraintAnchor o10 = constraintWidget.o(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor o11 = constraintWidget.o(ConstraintAnchor.Type.RIGHT);
        int e10 = o10.e();
        int e11 = o11.e();
        if (o10.d() != null && o10.n()) {
            Iterator<ConstraintAnchor> it2 = o10.d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor next = it2.next();
                ConstraintWidget constraintWidget2 = next.f3796d;
                int i12 = i10 + 1;
                boolean a10 = a(i12, constraintWidget2);
                if (constraintWidget2.m0() && a10) {
                    androidx.constraintlayout.core.widgets.d.S1(i12, constraintWidget2, interfaceC0041b, new b.a(), b.a.f3883k);
                }
                if ((next == constraintWidget2.O && (constraintAnchor4 = constraintWidget2.Q.f3798f) != null && constraintAnchor4.n()) || (next == constraintWidget2.Q && (constraintAnchor3 = constraintWidget2.O.f3798f) != null && constraintAnchor3.n())) {
                    z12 = z13;
                } else {
                    z12 = false;
                }
                ConstraintWidget.DimensionBehaviour A = constraintWidget2.A();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (A == dimensionBehaviour && !a10) {
                    if (constraintWidget2.A() == dimensionBehaviour && constraintWidget2.A >= 0 && constraintWidget2.f3853z >= 0 && ((constraintWidget2.V() == 8 || (constraintWidget2.f3847w == 0 && constraintWidget2.v() == 0.0f)) && !constraintWidget2.i0() && !constraintWidget2.l0() && z12 && !constraintWidget2.i0())) {
                        e(i12, constraintWidget, interfaceC0041b, constraintWidget2, z10);
                    }
                } else if (!constraintWidget2.m0()) {
                    ConstraintAnchor constraintAnchor5 = constraintWidget2.O;
                    if (next == constraintAnchor5 && constraintWidget2.Q.f3798f == null) {
                        int f10 = constraintAnchor5.f() + e10;
                        constraintWidget2.F0(f10, constraintWidget2.W() + f10);
                        b(i12, constraintWidget2, interfaceC0041b, z10);
                    } else {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.Q;
                        if (next == constraintAnchor6 && constraintAnchor5.f3798f == null) {
                            int f11 = e10 - constraintAnchor6.f();
                            constraintWidget2.F0(f11 - constraintWidget2.W(), f11);
                            b(i12, constraintWidget2, interfaceC0041b, z10);
                        } else if (z12 && !constraintWidget2.i0()) {
                            d(i12, interfaceC0041b, constraintWidget2, z10);
                        }
                    }
                }
                z13 = true;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
            return;
        }
        if (o11.d() != null && o11.n()) {
            Iterator<ConstraintAnchor> it3 = o11.d().iterator();
            while (it3.hasNext()) {
                ConstraintAnchor next2 = it3.next();
                ConstraintWidget constraintWidget3 = next2.f3796d;
                int i13 = i10 + 1;
                boolean a11 = a(i13, constraintWidget3);
                if (constraintWidget3.m0() && a11) {
                    androidx.constraintlayout.core.widgets.d.S1(i13, constraintWidget3, interfaceC0041b, new b.a(), b.a.f3883k);
                }
                if ((next2 == constraintWidget3.O && (constraintAnchor2 = constraintWidget3.Q.f3798f) != null && constraintAnchor2.n()) || (next2 == constraintWidget3.Q && (constraintAnchor = constraintWidget3.O.f3798f) != null && constraintAnchor.n())) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                ConstraintWidget.DimensionBehaviour A2 = constraintWidget3.A();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (A2 == dimensionBehaviour2 && !a11) {
                    if (constraintWidget3.A() == dimensionBehaviour2 && constraintWidget3.A >= 0 && constraintWidget3.f3853z >= 0 && (constraintWidget3.V() == 8 || (constraintWidget3.f3847w == 0 && constraintWidget3.v() == 0.0f))) {
                        if (!constraintWidget3.i0() && !constraintWidget3.l0() && z11 && !constraintWidget3.i0()) {
                            e(i13, constraintWidget, interfaceC0041b, constraintWidget3, z10);
                        }
                    }
                } else if (!constraintWidget3.m0()) {
                    ConstraintAnchor constraintAnchor7 = constraintWidget3.O;
                    if (next2 == constraintAnchor7 && constraintWidget3.Q.f3798f == null) {
                        int f12 = constraintAnchor7.f() + e11;
                        constraintWidget3.F0(f12, constraintWidget3.W() + f12);
                        b(i13, constraintWidget3, interfaceC0041b, z10);
                    } else {
                        ConstraintAnchor constraintAnchor8 = constraintWidget3.Q;
                        if (next2 == constraintAnchor8 && constraintAnchor7.f3798f == null) {
                            int f13 = e11 - constraintAnchor8.f();
                            constraintWidget3.F0(f13 - constraintWidget3.W(), f13);
                            b(i13, constraintWidget3, interfaceC0041b, z10);
                        } else if (z11 && !constraintWidget3.i0()) {
                            d(i13, interfaceC0041b, constraintWidget3, z10);
                        }
                    }
                }
            }
        }
        constraintWidget.q0();
    }

    private static void c(int i10, androidx.constraintlayout.core.widgets.a aVar, b.InterfaceC0041b interfaceC0041b, int i11, boolean z10) {
        if (aVar.t1()) {
            if (i11 == 0) {
                b(i10 + 1, aVar, interfaceC0041b, z10);
            } else {
                i(i10 + 1, aVar, interfaceC0041b);
            }
        }
    }

    private static void d(int i10, b.InterfaceC0041b interfaceC0041b, ConstraintWidget constraintWidget, boolean z10) {
        float f10;
        float y10 = constraintWidget.y();
        int e10 = constraintWidget.O.f3798f.e();
        int e11 = constraintWidget.Q.f3798f.e();
        int f11 = constraintWidget.O.f() + e10;
        int f12 = e11 - constraintWidget.Q.f();
        if (e10 == e11) {
            y10 = 0.5f;
        } else {
            e10 = f11;
            e11 = f12;
        }
        int W = constraintWidget.W();
        int i11 = (e11 - e10) - W;
        if (e10 > e11) {
            i11 = (e10 - e11) - W;
        }
        if (i11 > 0) {
            f10 = (y10 * i11) + 0.5f;
        } else {
            f10 = y10 * i11;
        }
        int i12 = ((int) f10) + e10;
        int i13 = i12 + W;
        if (e10 > e11) {
            i13 = i12 - W;
        }
        constraintWidget.F0(i12, i13);
        b(i10 + 1, constraintWidget, interfaceC0041b, z10);
    }

    private static void e(int i10, ConstraintWidget constraintWidget, b.InterfaceC0041b interfaceC0041b, ConstraintWidget constraintWidget2, boolean z10) {
        int W;
        float y10 = constraintWidget2.y();
        int e10 = constraintWidget2.O.f3798f.e() + constraintWidget2.O.f();
        int e11 = constraintWidget2.Q.f3798f.e() - constraintWidget2.Q.f();
        if (e11 >= e10) {
            int W2 = constraintWidget2.W();
            if (constraintWidget2.V() != 8) {
                int i11 = constraintWidget2.f3847w;
                if (i11 == 2) {
                    if (constraintWidget instanceof androidx.constraintlayout.core.widgets.d) {
                        W = constraintWidget.W();
                    } else {
                        W = constraintWidget.K().W();
                    }
                    W2 = (int) (constraintWidget2.y() * 0.5f * W);
                } else if (i11 == 0) {
                    W2 = e11 - e10;
                }
                W2 = Math.max(constraintWidget2.f3853z, W2);
                int i12 = constraintWidget2.A;
                if (i12 > 0) {
                    W2 = Math.min(i12, W2);
                }
            }
            int i13 = e10 + ((int) ((y10 * ((e11 - e10) - W2)) + 0.5f));
            constraintWidget2.F0(i13, W2 + i13);
            b(i10 + 1, constraintWidget2, interfaceC0041b, z10);
        }
    }

    private static void f(int i10, b.InterfaceC0041b interfaceC0041b, ConstraintWidget constraintWidget) {
        float f10;
        float R = constraintWidget.R();
        int e10 = constraintWidget.P.f3798f.e();
        int e11 = constraintWidget.R.f3798f.e();
        int f11 = constraintWidget.P.f() + e10;
        int f12 = e11 - constraintWidget.R.f();
        if (e10 == e11) {
            R = 0.5f;
        } else {
            e10 = f11;
            e11 = f12;
        }
        int x10 = constraintWidget.x();
        int i11 = (e11 - e10) - x10;
        if (e10 > e11) {
            i11 = (e10 - e11) - x10;
        }
        if (i11 > 0) {
            f10 = (R * i11) + 0.5f;
        } else {
            f10 = R * i11;
        }
        int i12 = (int) f10;
        int i13 = e10 + i12;
        int i14 = i13 + x10;
        if (e10 > e11) {
            i13 = e10 - i12;
            i14 = i13 - x10;
        }
        constraintWidget.I0(i13, i14);
        i(i10 + 1, constraintWidget, interfaceC0041b);
    }

    private static void g(int i10, ConstraintWidget constraintWidget, b.InterfaceC0041b interfaceC0041b, ConstraintWidget constraintWidget2) {
        int x10;
        float R = constraintWidget2.R();
        int e10 = constraintWidget2.P.f3798f.e() + constraintWidget2.P.f();
        int e11 = constraintWidget2.R.f3798f.e() - constraintWidget2.R.f();
        if (e11 >= e10) {
            int x11 = constraintWidget2.x();
            if (constraintWidget2.V() != 8) {
                int i11 = constraintWidget2.f3849x;
                if (i11 == 2) {
                    if (constraintWidget instanceof androidx.constraintlayout.core.widgets.d) {
                        x10 = constraintWidget.x();
                    } else {
                        x10 = constraintWidget.K().x();
                    }
                    x11 = (int) (R * 0.5f * x10);
                } else if (i11 == 0) {
                    x11 = e11 - e10;
                }
                x11 = Math.max(constraintWidget2.C, x11);
                int i12 = constraintWidget2.D;
                if (i12 > 0) {
                    x11 = Math.min(i12, x11);
                }
            }
            int i13 = e10 + ((int) ((R * ((e11 - e10) - x11)) + 0.5f));
            constraintWidget2.I0(i13, x11 + i13);
            i(i10 + 1, constraintWidget2, interfaceC0041b);
        }
    }

    public static void h(androidx.constraintlayout.core.widgets.d dVar, b.InterfaceC0041b interfaceC0041b) {
        ConstraintWidget.DimensionBehaviour A = dVar.A();
        ConstraintWidget.DimensionBehaviour T = dVar.T();
        f3909b = 0;
        f3910c = 0;
        dVar.v0();
        ArrayList<ConstraintWidget> r12 = dVar.r1();
        int size = r12.size();
        for (int i10 = 0; i10 < size; i10++) {
            r12.get(i10).v0();
        }
        boolean P1 = dVar.P1();
        if (A == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.F0(0, dVar.W());
        } else {
            dVar.G0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget = r12.get(i11);
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
                if (fVar.s1() == 1) {
                    if (fVar.t1() != -1) {
                        fVar.w1(fVar.t1());
                    } else if (fVar.u1() != -1 && dVar.n0()) {
                        fVar.w1(dVar.W() - fVar.u1());
                    } else if (dVar.n0()) {
                        fVar.w1((int) ((fVar.v1() * dVar.W()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((constraintWidget instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) constraintWidget).x1() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                ConstraintWidget constraintWidget2 = r12.get(i12);
                if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.f) {
                    androidx.constraintlayout.core.widgets.f fVar2 = (androidx.constraintlayout.core.widgets.f) constraintWidget2;
                    if (fVar2.s1() == 1) {
                        b(0, fVar2, interfaceC0041b, P1);
                    }
                }
            }
        }
        b(0, dVar, interfaceC0041b, P1);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                ConstraintWidget constraintWidget3 = r12.get(i13);
                if (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) constraintWidget3;
                    if (aVar.x1() == 0) {
                        c(0, aVar, interfaceC0041b, 0, P1);
                    }
                }
            }
        }
        if (T == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.I0(0, dVar.x());
        } else {
            dVar.H0(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            ConstraintWidget constraintWidget4 = r12.get(i14);
            if (constraintWidget4 instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar3 = (androidx.constraintlayout.core.widgets.f) constraintWidget4;
                if (fVar3.s1() == 0) {
                    if (fVar3.t1() != -1) {
                        fVar3.w1(fVar3.t1());
                    } else if (fVar3.u1() != -1 && dVar.o0()) {
                        fVar3.w1(dVar.x() - fVar3.u1());
                    } else if (dVar.o0()) {
                        fVar3.w1((int) ((fVar3.v1() * dVar.x()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) constraintWidget4).x1() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                ConstraintWidget constraintWidget5 = r12.get(i15);
                if (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.f) {
                    androidx.constraintlayout.core.widgets.f fVar4 = (androidx.constraintlayout.core.widgets.f) constraintWidget5;
                    if (fVar4.s1() == 0) {
                        i(1, fVar4, interfaceC0041b);
                    }
                }
            }
        }
        i(0, dVar, interfaceC0041b);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                ConstraintWidget constraintWidget6 = r12.get(i16);
                if (constraintWidget6 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) constraintWidget6;
                    if (aVar2.x1() == 1) {
                        c(0, aVar2, interfaceC0041b, 1, P1);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            ConstraintWidget constraintWidget7 = r12.get(i17);
            if (constraintWidget7.m0() && a(0, constraintWidget7)) {
                androidx.constraintlayout.core.widgets.d.S1(0, constraintWidget7, interfaceC0041b, f3908a, b.a.f3883k);
                if (constraintWidget7 instanceof androidx.constraintlayout.core.widgets.f) {
                    if (((androidx.constraintlayout.core.widgets.f) constraintWidget7).s1() == 0) {
                        i(0, constraintWidget7, interfaceC0041b);
                    } else {
                        b(0, constraintWidget7, interfaceC0041b, P1);
                    }
                } else {
                    b(0, constraintWidget7, interfaceC0041b, P1);
                    i(0, constraintWidget7, interfaceC0041b);
                }
            }
        }
    }

    private static void i(int i10, ConstraintWidget constraintWidget, b.InterfaceC0041b interfaceC0041b) {
        boolean z10;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        boolean z11;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.p0()) {
            return;
        }
        f3910c++;
        if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.d) && constraintWidget.m0()) {
            int i11 = i10 + 1;
            if (a(i11, constraintWidget)) {
                androidx.constraintlayout.core.widgets.d.S1(i11, constraintWidget, interfaceC0041b, new b.a(), b.a.f3883k);
            }
        }
        ConstraintAnchor o10 = constraintWidget.o(ConstraintAnchor.Type.TOP);
        ConstraintAnchor o11 = constraintWidget.o(ConstraintAnchor.Type.BOTTOM);
        int e10 = o10.e();
        int e11 = o11.e();
        if (o10.d() != null && o10.n()) {
            Iterator<ConstraintAnchor> it2 = o10.d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor next = it2.next();
                ConstraintWidget constraintWidget2 = next.f3796d;
                int i12 = i10 + 1;
                boolean a10 = a(i12, constraintWidget2);
                if (constraintWidget2.m0() && a10) {
                    androidx.constraintlayout.core.widgets.d.S1(i12, constraintWidget2, interfaceC0041b, new b.a(), b.a.f3883k);
                }
                if ((next == constraintWidget2.P && (constraintAnchor4 = constraintWidget2.R.f3798f) != null && constraintAnchor4.n()) || (next == constraintWidget2.R && (constraintAnchor3 = constraintWidget2.P.f3798f) != null && constraintAnchor3.n())) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                ConstraintWidget.DimensionBehaviour T = constraintWidget2.T();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (T == dimensionBehaviour && !a10) {
                    if (constraintWidget2.T() == dimensionBehaviour && constraintWidget2.D >= 0 && constraintWidget2.C >= 0 && (constraintWidget2.V() == 8 || (constraintWidget2.f3849x == 0 && constraintWidget2.v() == 0.0f))) {
                        if (!constraintWidget2.k0() && !constraintWidget2.l0() && z11 && !constraintWidget2.k0()) {
                            g(i12, constraintWidget, interfaceC0041b, constraintWidget2);
                        }
                    }
                } else if (!constraintWidget2.m0()) {
                    ConstraintAnchor constraintAnchor5 = constraintWidget2.P;
                    if (next == constraintAnchor5 && constraintWidget2.R.f3798f == null) {
                        int f10 = constraintAnchor5.f() + e10;
                        constraintWidget2.I0(f10, constraintWidget2.x() + f10);
                        i(i12, constraintWidget2, interfaceC0041b);
                    } else {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.R;
                        if (next == constraintAnchor6 && constraintAnchor5.f3798f == null) {
                            int f11 = e10 - constraintAnchor6.f();
                            constraintWidget2.I0(f11 - constraintWidget2.x(), f11);
                            i(i12, constraintWidget2, interfaceC0041b);
                        } else if (z11 && !constraintWidget2.k0()) {
                            f(i12, interfaceC0041b, constraintWidget2);
                        }
                    }
                }
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
            return;
        }
        if (o11.d() != null && o11.n()) {
            Iterator<ConstraintAnchor> it3 = o11.d().iterator();
            while (it3.hasNext()) {
                ConstraintAnchor next2 = it3.next();
                ConstraintWidget constraintWidget3 = next2.f3796d;
                int i13 = i10 + 1;
                boolean a11 = a(i13, constraintWidget3);
                if (constraintWidget3.m0() && a11) {
                    androidx.constraintlayout.core.widgets.d.S1(i13, constraintWidget3, interfaceC0041b, new b.a(), b.a.f3883k);
                }
                if ((next2 == constraintWidget3.P && (constraintAnchor2 = constraintWidget3.R.f3798f) != null && constraintAnchor2.n()) || (next2 == constraintWidget3.R && (constraintAnchor = constraintWidget3.P.f3798f) != null && constraintAnchor.n())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ConstraintWidget.DimensionBehaviour T2 = constraintWidget3.T();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (T2 == dimensionBehaviour2 && !a11) {
                    if (constraintWidget3.T() == dimensionBehaviour2 && constraintWidget3.D >= 0 && constraintWidget3.C >= 0 && (constraintWidget3.V() == 8 || (constraintWidget3.f3849x == 0 && constraintWidget3.v() == 0.0f))) {
                        if (!constraintWidget3.k0() && !constraintWidget3.l0() && z10 && !constraintWidget3.k0()) {
                            g(i13, constraintWidget, interfaceC0041b, constraintWidget3);
                        }
                    }
                } else if (!constraintWidget3.m0()) {
                    ConstraintAnchor constraintAnchor7 = constraintWidget3.P;
                    if (next2 == constraintAnchor7 && constraintWidget3.R.f3798f == null) {
                        int f12 = constraintAnchor7.f() + e11;
                        constraintWidget3.I0(f12, constraintWidget3.x() + f12);
                        i(i13, constraintWidget3, interfaceC0041b);
                    } else {
                        ConstraintAnchor constraintAnchor8 = constraintWidget3.R;
                        if (next2 == constraintAnchor8 && constraintAnchor7.f3798f == null) {
                            int f13 = e11 - constraintAnchor8.f();
                            constraintWidget3.I0(f13 - constraintWidget3.x(), f13);
                            i(i13, constraintWidget3, interfaceC0041b);
                        } else if (z10 && !constraintWidget3.k0()) {
                            f(i13, interfaceC0041b, constraintWidget3);
                        }
                    }
                }
            }
        }
        ConstraintAnchor o12 = constraintWidget.o(ConstraintAnchor.Type.BASELINE);
        if (o12.d() != null && o12.n()) {
            int e12 = o12.e();
            Iterator<ConstraintAnchor> it4 = o12.d().iterator();
            while (it4.hasNext()) {
                ConstraintAnchor next3 = it4.next();
                ConstraintWidget constraintWidget4 = next3.f3796d;
                int i14 = i10 + 1;
                boolean a12 = a(i14, constraintWidget4);
                if (constraintWidget4.m0() && a12) {
                    androidx.constraintlayout.core.widgets.d.S1(i14, constraintWidget4, interfaceC0041b, new b.a(), b.a.f3883k);
                }
                if (constraintWidget4.T() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a12) {
                    if (!constraintWidget4.m0() && next3 == constraintWidget4.S) {
                        constraintWidget4.E0(next3.f() + e12);
                        i(i14, constraintWidget4, interfaceC0041b);
                    }
                }
            }
        }
        constraintWidget.r0();
    }
}
