package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
/* compiled from: DependencyGraph.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.d f3898a;

    /* renamed from: d  reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.d f3901d;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3899b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f3900c = true;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<WidgetRun> f3902e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<l> f3903f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private b.InterfaceC0041b f3904g = null;

    /* renamed from: h  reason: collision with root package name */
    private b.a f3905h = new b.a();

    /* renamed from: i  reason: collision with root package name */
    ArrayList<l> f3906i = new ArrayList<>();

    public e(androidx.constraintlayout.core.widgets.d dVar) {
        this.f3898a = dVar;
        this.f3901d = dVar;
    }

    private void a(DependencyNode dependencyNode, int i10, int i11, DependencyNode dependencyNode2, ArrayList<l> arrayList, l lVar) {
        WidgetRun widgetRun = dependencyNode.f3860d;
        if (widgetRun.f3871c == null) {
            androidx.constraintlayout.core.widgets.d dVar = this.f3898a;
            if (widgetRun != dVar.f3811e && widgetRun != dVar.f3813f) {
                if (lVar == null) {
                    lVar = new l(widgetRun, i11);
                    arrayList.add(lVar);
                }
                widgetRun.f3871c = lVar;
                lVar.a(widgetRun);
                for (d dVar2 : widgetRun.f3876h.f3867k) {
                    if (dVar2 instanceof DependencyNode) {
                        a((DependencyNode) dVar2, i10, 0, dependencyNode2, arrayList, lVar);
                    }
                }
                for (d dVar3 : widgetRun.f3877i.f3867k) {
                    if (dVar3 instanceof DependencyNode) {
                        a((DependencyNode) dVar3, i10, 1, dependencyNode2, arrayList, lVar);
                    }
                }
                if (i10 == 1 && (widgetRun instanceof m)) {
                    for (d dVar4 : ((m) widgetRun).f3921k.f3867k) {
                        if (dVar4 instanceof DependencyNode) {
                            a((DependencyNode) dVar4, i10, 2, dependencyNode2, arrayList, lVar);
                        }
                    }
                }
                for (DependencyNode dependencyNode3 : widgetRun.f3876h.f3868l) {
                    if (dependencyNode3 == dependencyNode2) {
                        lVar.f3915b = true;
                    }
                    a(dependencyNode3, i10, 0, dependencyNode2, arrayList, lVar);
                }
                for (DependencyNode dependencyNode4 : widgetRun.f3877i.f3868l) {
                    if (dependencyNode4 == dependencyNode2) {
                        lVar.f3915b = true;
                    }
                    a(dependencyNode4, i10, 1, dependencyNode2, arrayList, lVar);
                }
                if (i10 == 1 && (widgetRun instanceof m)) {
                    for (DependencyNode dependencyNode5 : ((m) widgetRun).f3921k.f3868l) {
                        a(dependencyNode5, i10, 2, dependencyNode2, arrayList, lVar);
                    }
                }
            }
        }
    }

    private boolean b(androidx.constraintlayout.core.widgets.d dVar) {
        int i10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int i11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        Iterator<ConstraintWidget> it2 = dVar.L0.iterator();
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = next.Z;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[1];
            if (next.V() == 8) {
                next.f3803a = true;
            } else {
                if (next.B < 1.0f && dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f3847w = 2;
                }
                if (next.E < 1.0f && dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f3849x = 2;
                }
                if (next.v() > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour5 == dimensionBehaviour7 && (dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f3847w = 3;
                    } else if (dimensionBehaviour6 == dimensionBehaviour7 && (dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f3849x = 3;
                    } else if (dimensionBehaviour5 == dimensionBehaviour7 && dimensionBehaviour6 == dimensionBehaviour7) {
                        if (next.f3847w == 0) {
                            next.f3847w = 3;
                        }
                        if (next.f3849x == 0) {
                            next.f3849x = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour5 == dimensionBehaviour8 && next.f3847w == 1 && (next.O.f3798f == null || next.Q.f3798f == null)) {
                    dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = dimensionBehaviour5;
                if (dimensionBehaviour6 == dimensionBehaviour8 && next.f3849x == 1 && (next.P.f3798f == null || next.R.f3798f == null)) {
                    dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = dimensionBehaviour6;
                k kVar = next.f3811e;
                kVar.f3872d = dimensionBehaviour9;
                int i12 = next.f3847w;
                kVar.f3869a = i12;
                m mVar = next.f3813f;
                mVar.f3872d = dimensionBehaviour10;
                int i13 = next.f3849x;
                mVar.f3869a = i13;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if ((dimensionBehaviour9 != dimensionBehaviour11 && dimensionBehaviour9 != ConstraintWidget.DimensionBehaviour.FIXED && dimensionBehaviour9 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour10 != dimensionBehaviour11 && dimensionBehaviour10 != ConstraintWidget.DimensionBehaviour.FIXED && dimensionBehaviour10 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    if (dimensionBehaviour9 == dimensionBehaviour8 && (dimensionBehaviour10 == (dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i12 == 3) {
                            if (dimensionBehaviour10 == dimensionBehaviour4) {
                                l(next, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                            }
                            int x10 = next.x();
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.FIXED;
                            l(next, dimensionBehaviour12, (int) ((x10 * next.f3810d0) + 0.5f), dimensionBehaviour12, x10);
                            next.f3811e.f3873e.d(next.W());
                            next.f3813f.f3873e.d(next.x());
                            next.f3803a = true;
                        } else if (i12 == 1) {
                            l(next, dimensionBehaviour4, 0, dimensionBehaviour10, 0);
                            next.f3811e.f3873e.f3907m = next.W();
                        } else if (i12 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = dVar.Z[0];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour13 == dimensionBehaviour14 || dimensionBehaviour13 == dimensionBehaviour11) {
                                l(next, dimensionBehaviour14, (int) ((next.B * dVar.W()) + 0.5f), dimensionBehaviour10, next.x());
                                next.f3811e.f3873e.d(next.W());
                                next.f3813f.f3873e.d(next.x());
                                next.f3803a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr = next.W;
                            if (constraintAnchorArr[0].f3798f == null || constraintAnchorArr[1].f3798f == null) {
                                l(next, dimensionBehaviour4, 0, dimensionBehaviour10, 0);
                                next.f3811e.f3873e.d(next.W());
                                next.f3813f.f3873e.d(next.x());
                                next.f3803a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour10 == dimensionBehaviour8 && (dimensionBehaviour9 == (dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i13 == 3) {
                            if (dimensionBehaviour9 == dimensionBehaviour3) {
                                l(next, dimensionBehaviour3, 0, dimensionBehaviour3, 0);
                            }
                            int W = next.W();
                            float f10 = next.f3810d0;
                            if (next.w() == -1) {
                                f10 = 1.0f / f10;
                            }
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = ConstraintWidget.DimensionBehaviour.FIXED;
                            l(next, dimensionBehaviour15, W, dimensionBehaviour15, (int) ((W * f10) + 0.5f));
                            next.f3811e.f3873e.d(next.W());
                            next.f3813f.f3873e.d(next.x());
                            next.f3803a = true;
                        } else if (i13 == 1) {
                            l(next, dimensionBehaviour9, 0, dimensionBehaviour3, 0);
                            next.f3813f.f3873e.f3907m = next.x();
                        } else if (i13 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = dVar.Z[1];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour16 == dimensionBehaviour17 || dimensionBehaviour16 == dimensionBehaviour11) {
                                l(next, dimensionBehaviour9, next.W(), dimensionBehaviour17, (int) ((next.E * dVar.x()) + 0.5f));
                                next.f3811e.f3873e.d(next.W());
                                next.f3813f.f3873e.d(next.x());
                                next.f3803a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr2 = next.W;
                            if (constraintAnchorArr2[2].f3798f == null || constraintAnchorArr2[3].f3798f == null) {
                                l(next, dimensionBehaviour3, 0, dimensionBehaviour10, 0);
                                next.f3811e.f3873e.d(next.W());
                                next.f3813f.f3873e.d(next.x());
                                next.f3803a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour9 == dimensionBehaviour8 && dimensionBehaviour10 == dimensionBehaviour8) {
                        if (i12 != 1 && i13 != 1) {
                            if (i13 == 2 && i12 == 2) {
                                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = dVar.Z;
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = dimensionBehaviourArr2[0];
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = ConstraintWidget.DimensionBehaviour.FIXED;
                                if (dimensionBehaviour18 == dimensionBehaviour19 && dimensionBehaviourArr2[1] == dimensionBehaviour19) {
                                    l(next, dimensionBehaviour19, (int) ((next.B * dVar.W()) + 0.5f), dimensionBehaviour19, (int) ((next.E * dVar.x()) + 0.5f));
                                    next.f3811e.f3873e.d(next.W());
                                    next.f3813f.f3873e.d(next.x());
                                    next.f3803a = true;
                                }
                            }
                        } else {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            l(next, dimensionBehaviour20, 0, dimensionBehaviour20, 0);
                            next.f3811e.f3873e.f3907m = next.W();
                            next.f3813f.f3873e.f3907m = next.x();
                        }
                    }
                } else {
                    int W2 = next.W();
                    if (dimensionBehaviour9 == dimensionBehaviour11) {
                        i10 = (dVar.W() - next.O.f3799g) - next.Q.f3799g;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i10 = W2;
                        dimensionBehaviour = dimensionBehaviour9;
                    }
                    int x11 = next.x();
                    if (dimensionBehaviour10 == dimensionBehaviour11) {
                        i11 = (dVar.x() - next.P.f3799g) - next.R.f3799g;
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i11 = x11;
                        dimensionBehaviour2 = dimensionBehaviour10;
                    }
                    l(next, dimensionBehaviour, i10, dimensionBehaviour2, i11);
                    next.f3811e.f3873e.d(next.W());
                    next.f3813f.f3873e.d(next.x());
                    next.f3803a = true;
                }
            }
        }
        return false;
    }

    private int e(androidx.constraintlayout.core.widgets.d dVar, int i10) {
        int size = this.f3906i.size();
        long j10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            j10 = Math.max(j10, this.f3906i.get(i11).b(dVar, i10));
        }
        return (int) j10;
    }

    private void i(WidgetRun widgetRun, int i10, ArrayList<l> arrayList) {
        for (d dVar : widgetRun.f3876h.f3867k) {
            if (dVar instanceof DependencyNode) {
                a((DependencyNode) dVar, i10, 0, widgetRun.f3877i, arrayList, null);
            } else if (dVar instanceof WidgetRun) {
                a(((WidgetRun) dVar).f3876h, i10, 0, widgetRun.f3877i, arrayList, null);
            }
        }
        for (d dVar2 : widgetRun.f3877i.f3867k) {
            if (dVar2 instanceof DependencyNode) {
                a((DependencyNode) dVar2, i10, 1, widgetRun.f3876h, arrayList, null);
            } else if (dVar2 instanceof WidgetRun) {
                a(((WidgetRun) dVar2).f3877i, i10, 1, widgetRun.f3876h, arrayList, null);
            }
        }
        if (i10 == 1) {
            for (d dVar3 : ((m) widgetRun).f3921k.f3867k) {
                if (dVar3 instanceof DependencyNode) {
                    a((DependencyNode) dVar3, i10, 2, null, arrayList, null);
                }
            }
        }
    }

    private void l(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        b.a aVar = this.f3905h;
        aVar.f3886a = dimensionBehaviour;
        aVar.f3887b = dimensionBehaviour2;
        aVar.f3888c = i10;
        aVar.f3889d = i11;
        this.f3904g.b(constraintWidget, aVar);
        constraintWidget.k1(this.f3905h.f3890e);
        constraintWidget.L0(this.f3905h.f3891f);
        constraintWidget.K0(this.f3905h.f3893h);
        constraintWidget.A0(this.f3905h.f3892g);
    }

    public void c() {
        d(this.f3902e);
        this.f3906i.clear();
        l.f3913h = 0;
        i(this.f3898a.f3811e, 0, this.f3906i);
        i(this.f3898a.f3813f, 1, this.f3906i);
        this.f3899b = false;
    }

    public void d(ArrayList<WidgetRun> arrayList) {
        arrayList.clear();
        this.f3901d.f3811e.f();
        this.f3901d.f3813f.f();
        arrayList.add(this.f3901d.f3811e);
        arrayList.add(this.f3901d.f3813f);
        Iterator<ConstraintWidget> it2 = this.f3901d.L0.iterator();
        HashSet hashSet = null;
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            if (next instanceof androidx.constraintlayout.core.widgets.f) {
                arrayList.add(new i(next));
            } else {
                if (next.i0()) {
                    if (next.f3807c == null) {
                        next.f3807c = new c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f3807c);
                } else {
                    arrayList.add(next.f3811e);
                }
                if (next.k0()) {
                    if (next.f3809d == null) {
                        next.f3809d = new c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f3809d);
                } else {
                    arrayList.add(next.f3813f);
                }
                if (next instanceof t0.b) {
                    arrayList.add(new j(next));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            it3.next().f();
        }
        Iterator<WidgetRun> it4 = arrayList.iterator();
        while (it4.hasNext()) {
            WidgetRun next2 = it4.next();
            if (next2.f3870b != this.f3901d) {
                next2.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = true;
        boolean z13 = z10 & true;
        if (this.f3899b || this.f3900c) {
            Iterator<ConstraintWidget> it2 = this.f3898a.L0.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next = it2.next();
                next.n();
                next.f3803a = false;
                next.f3811e.r();
                next.f3813f.q();
            }
            this.f3898a.n();
            androidx.constraintlayout.core.widgets.d dVar = this.f3898a;
            dVar.f3803a = false;
            dVar.f3811e.r();
            this.f3898a.f3813f.q();
            this.f3900c = false;
        }
        if (b(this.f3901d)) {
            return false;
        }
        this.f3898a.m1(0);
        this.f3898a.n1(0);
        ConstraintWidget.DimensionBehaviour u10 = this.f3898a.u(0);
        ConstraintWidget.DimensionBehaviour u11 = this.f3898a.u(1);
        if (this.f3899b) {
            c();
        }
        int X = this.f3898a.X();
        int Y = this.f3898a.Y();
        this.f3898a.f3811e.f3876h.d(X);
        this.f3898a.f3813f.f3876h.d(Y);
        m();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (u10 == dimensionBehaviour || u11 == dimensionBehaviour) {
            if (z13) {
                Iterator<WidgetRun> it3 = this.f3902e.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    } else if (!it3.next().m()) {
                        z13 = false;
                        break;
                    }
                }
            }
            if (z13 && u10 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3898a.P0(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar2 = this.f3898a;
                dVar2.k1(e(dVar2, 0));
                androidx.constraintlayout.core.widgets.d dVar3 = this.f3898a;
                dVar3.f3811e.f3873e.d(dVar3.W());
            }
            if (z13 && u11 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3898a.g1(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar4 = this.f3898a;
                dVar4.L0(e(dVar4, 1));
                androidx.constraintlayout.core.widgets.d dVar5 = this.f3898a;
                dVar5.f3813f.f3873e.d(dVar5.x());
            }
        }
        androidx.constraintlayout.core.widgets.d dVar6 = this.f3898a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar6.Z[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 != dimensionBehaviour3 && dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            z11 = false;
        } else {
            int W = dVar6.W() + X;
            this.f3898a.f3811e.f3877i.d(W);
            this.f3898a.f3811e.f3873e.d(W - X);
            m();
            androidx.constraintlayout.core.widgets.d dVar7 = this.f3898a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dVar7.Z[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int x10 = dVar7.x() + Y;
                this.f3898a.f3813f.f3877i.d(x10);
                this.f3898a.f3813f.f3873e.d(x10 - Y);
            }
            m();
            z11 = true;
        }
        Iterator<WidgetRun> it4 = this.f3902e.iterator();
        while (it4.hasNext()) {
            WidgetRun next2 = it4.next();
            if (next2.f3870b != this.f3898a || next2.f3875g) {
                next2.e();
            }
        }
        Iterator<WidgetRun> it5 = this.f3902e.iterator();
        while (it5.hasNext()) {
            WidgetRun next3 = it5.next();
            if (z11 || next3.f3870b != this.f3898a) {
                if (!next3.f3876h.f3866j || ((!next3.f3877i.f3866j && !(next3 instanceof i)) || (!next3.f3873e.f3866j && !(next3 instanceof c) && !(next3 instanceof i)))) {
                    z12 = false;
                    break;
                }
            }
        }
        this.f3898a.P0(u10);
        this.f3898a.g1(u11);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f3899b) {
            Iterator<ConstraintWidget> it2 = this.f3898a.L0.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next = it2.next();
                next.n();
                next.f3803a = false;
                k kVar = next.f3811e;
                kVar.f3873e.f3866j = false;
                kVar.f3875g = false;
                kVar.r();
                m mVar = next.f3813f;
                mVar.f3873e.f3866j = false;
                mVar.f3875g = false;
                mVar.q();
            }
            this.f3898a.n();
            androidx.constraintlayout.core.widgets.d dVar = this.f3898a;
            dVar.f3803a = false;
            k kVar2 = dVar.f3811e;
            kVar2.f3873e.f3866j = false;
            kVar2.f3875g = false;
            kVar2.r();
            m mVar2 = this.f3898a.f3813f;
            mVar2.f3873e.f3866j = false;
            mVar2.f3875g = false;
            mVar2.q();
            c();
        }
        if (b(this.f3901d)) {
            return false;
        }
        this.f3898a.m1(0);
        this.f3898a.n1(0);
        this.f3898a.f3811e.f3876h.d(0);
        this.f3898a.f3813f.f3876h.d(0);
        return true;
    }

    public boolean h(boolean z10, int i10) {
        boolean z11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z12 = true;
        boolean z13 = z10 & true;
        ConstraintWidget.DimensionBehaviour u10 = this.f3898a.u(0);
        ConstraintWidget.DimensionBehaviour u11 = this.f3898a.u(1);
        int X = this.f3898a.X();
        int Y = this.f3898a.Y();
        if (z13 && (u10 == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || u11 == dimensionBehaviour)) {
            Iterator<WidgetRun> it2 = this.f3902e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                WidgetRun next = it2.next();
                if (next.f3874f == i10 && !next.m()) {
                    z13 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z13 && u10 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f3898a.P0(ConstraintWidget.DimensionBehaviour.FIXED);
                    androidx.constraintlayout.core.widgets.d dVar = this.f3898a;
                    dVar.k1(e(dVar, 0));
                    androidx.constraintlayout.core.widgets.d dVar2 = this.f3898a;
                    dVar2.f3811e.f3873e.d(dVar2.W());
                }
            } else if (z13 && u11 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3898a.g1(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar3 = this.f3898a;
                dVar3.L0(e(dVar3, 1));
                androidx.constraintlayout.core.widgets.d dVar4 = this.f3898a;
                dVar4.f3813f.f3873e.d(dVar4.x());
            }
        }
        if (i10 == 0) {
            androidx.constraintlayout.core.widgets.d dVar5 = this.f3898a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar5.Z[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int W = dVar5.W() + X;
                this.f3898a.f3811e.f3877i.d(W);
                this.f3898a.f3811e.f3873e.d(W - X);
                z11 = true;
            }
            z11 = false;
        } else {
            androidx.constraintlayout.core.widgets.d dVar6 = this.f3898a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dVar6.Z[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int x10 = dVar6.x() + Y;
                this.f3898a.f3813f.f3877i.d(x10);
                this.f3898a.f3813f.f3873e.d(x10 - Y);
                z11 = true;
            }
            z11 = false;
        }
        m();
        Iterator<WidgetRun> it3 = this.f3902e.iterator();
        while (it3.hasNext()) {
            WidgetRun next2 = it3.next();
            if (next2.f3874f == i10 && (next2.f3870b != this.f3898a || next2.f3875g)) {
                next2.e();
            }
        }
        Iterator<WidgetRun> it4 = this.f3902e.iterator();
        while (it4.hasNext()) {
            WidgetRun next3 = it4.next();
            if (next3.f3874f == i10 && (z11 || next3.f3870b != this.f3898a)) {
                if (!next3.f3876h.f3866j || !next3.f3877i.f3866j || (!(next3 instanceof c) && !next3.f3873e.f3866j)) {
                    z12 = false;
                    break;
                }
            }
        }
        this.f3898a.P0(u10);
        this.f3898a.g1(u11);
        return z12;
    }

    public void j() {
        this.f3899b = true;
    }

    public void k() {
        this.f3900c = true;
    }

    public void m() {
        boolean z10;
        f fVar;
        Iterator<ConstraintWidget> it2 = this.f3898a.L0.iterator();
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            if (!next.f3803a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = next.Z;
                boolean z11 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i10 = next.f3847w;
                int i11 = next.f3849x;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour != dimensionBehaviour3 && (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || i10 != 1)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i11 == 1)) {
                    z11 = true;
                }
                f fVar2 = next.f3811e.f3873e;
                boolean z12 = fVar2.f3866j;
                f fVar3 = next.f3813f.f3873e;
                boolean z13 = fVar3.f3866j;
                if (z12 && z13) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    l(next, dimensionBehaviour4, fVar2.f3863g, dimensionBehaviour4, fVar3.f3863g);
                    next.f3803a = true;
                } else if (z12 && z11) {
                    l(next, ConstraintWidget.DimensionBehaviour.FIXED, fVar2.f3863g, dimensionBehaviour3, fVar3.f3863g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        next.f3813f.f3873e.f3907m = next.x();
                    } else {
                        next.f3813f.f3873e.d(next.x());
                        next.f3803a = true;
                    }
                } else if (z13 && z10) {
                    l(next, dimensionBehaviour3, fVar2.f3863g, ConstraintWidget.DimensionBehaviour.FIXED, fVar3.f3863g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        next.f3811e.f3873e.f3907m = next.W();
                    } else {
                        next.f3811e.f3873e.d(next.W());
                        next.f3803a = true;
                    }
                }
                if (next.f3803a && (fVar = next.f3813f.f3922l) != null) {
                    fVar.d(next.p());
                }
            }
        }
    }

    public void n(b.InterfaceC0041b interfaceC0041b) {
        this.f3904g = interfaceC0041b;
    }
}
