package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
/* compiled from: VerticalWidgetRun.java */
/* loaded from: classes.dex */
public class m extends WidgetRun {

    /* renamed from: k  reason: collision with root package name */
    public DependencyNode f3921k;

    /* renamed from: l  reason: collision with root package name */
    f f3922l;

    /* compiled from: VerticalWidgetRun.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3923a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f3923a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3923a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3923a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public m(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f3921k = dependencyNode;
        this.f3922l = null;
        this.f3876h.f3861e = DependencyNode.Type.TOP;
        this.f3877i.f3861e = DependencyNode.Type.BOTTOM;
        dependencyNode.f3861e = DependencyNode.Type.BASELINE;
        this.f3874f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
        f fVar;
        float f10;
        float v10;
        float f11;
        int i10;
        ConstraintWidget constraintWidget;
        int i11 = a.f3923a[this.f3878j.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    ConstraintWidget constraintWidget2 = this.f3870b;
                    n(dVar, constraintWidget2.P, constraintWidget2.R, 1);
                    return;
                }
            } else {
                o(dVar);
            }
        } else {
            p(dVar);
        }
        f fVar2 = this.f3873e;
        if (fVar2.f3859c && !fVar2.f3866j && this.f3872d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f3870b;
            int i12 = constraintWidget3.f3849x;
            if (i12 != 2) {
                if (i12 == 3 && constraintWidget3.f3811e.f3873e.f3866j) {
                    int w10 = constraintWidget3.w();
                    if (w10 != -1) {
                        if (w10 != 0) {
                            if (w10 != 1) {
                                i10 = 0;
                                this.f3873e.d(i10);
                            } else {
                                ConstraintWidget constraintWidget4 = this.f3870b;
                                f10 = constraintWidget4.f3811e.f3873e.f3863g;
                                v10 = constraintWidget4.v();
                            }
                        } else {
                            f11 = constraintWidget.f3811e.f3873e.f3863g * this.f3870b.v();
                            i10 = (int) (f11 + 0.5f);
                            this.f3873e.d(i10);
                        }
                    } else {
                        ConstraintWidget constraintWidget5 = this.f3870b;
                        f10 = constraintWidget5.f3811e.f3873e.f3863g;
                        v10 = constraintWidget5.v();
                    }
                    f11 = f10 / v10;
                    i10 = (int) (f11 + 0.5f);
                    this.f3873e.d(i10);
                }
            } else {
                ConstraintWidget K = constraintWidget3.K();
                if (K != null) {
                    if (K.f3813f.f3873e.f3866j) {
                        this.f3873e.d((int) ((fVar.f3863g * this.f3870b.E) + 0.5f));
                    }
                }
            }
        }
        DependencyNode dependencyNode = this.f3876h;
        if (dependencyNode.f3859c) {
            DependencyNode dependencyNode2 = this.f3877i;
            if (dependencyNode2.f3859c) {
                if (dependencyNode.f3866j && dependencyNode2.f3866j && this.f3873e.f3866j) {
                    return;
                }
                if (!this.f3873e.f3866j && this.f3872d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f3870b;
                    if (constraintWidget6.f3847w == 0 && !constraintWidget6.k0()) {
                        int i13 = this.f3876h.f3868l.get(0).f3863g;
                        DependencyNode dependencyNode3 = this.f3876h;
                        int i14 = i13 + dependencyNode3.f3862f;
                        int i15 = this.f3877i.f3868l.get(0).f3863g + this.f3877i.f3862f;
                        dependencyNode3.d(i14);
                        this.f3877i.d(i15);
                        this.f3873e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f3873e.f3866j && this.f3872d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f3869a == 1 && this.f3876h.f3868l.size() > 0 && this.f3877i.f3868l.size() > 0) {
                    int i16 = (this.f3877i.f3868l.get(0).f3863g + this.f3877i.f3862f) - (this.f3876h.f3868l.get(0).f3863g + this.f3876h.f3862f);
                    f fVar3 = this.f3873e;
                    int i17 = fVar3.f3907m;
                    if (i16 < i17) {
                        fVar3.d(i16);
                    } else {
                        fVar3.d(i17);
                    }
                }
                if (this.f3873e.f3866j && this.f3876h.f3868l.size() > 0 && this.f3877i.f3868l.size() > 0) {
                    DependencyNode dependencyNode4 = this.f3876h.f3868l.get(0);
                    DependencyNode dependencyNode5 = this.f3877i.f3868l.get(0);
                    int i18 = dependencyNode4.f3863g + this.f3876h.f3862f;
                    int i19 = dependencyNode5.f3863g + this.f3877i.f3862f;
                    float R = this.f3870b.R();
                    if (dependencyNode4 == dependencyNode5) {
                        i18 = dependencyNode4.f3863g;
                        i19 = dependencyNode5.f3863g;
                        R = 0.5f;
                    }
                    this.f3876h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f3873e.f3863g) * R)));
                    this.f3877i.d(this.f3876h.f3863g + this.f3873e.f3863g);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        ConstraintWidget K;
        ConstraintWidget K2;
        ConstraintWidget constraintWidget = this.f3870b;
        if (constraintWidget.f3803a) {
            this.f3873e.d(constraintWidget.x());
        }
        if (!this.f3873e.f3866j) {
            this.f3872d = this.f3870b.T();
            if (this.f3870b.Z()) {
                this.f3922l = new androidx.constraintlayout.core.widgets.analyzer.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f3872d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (K2 = this.f3870b.K()) != null && K2.T() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int x10 = (K2.x() - this.f3870b.P.f()) - this.f3870b.R.f();
                    b(this.f3876h, K2.f3813f.f3876h, this.f3870b.P.f());
                    b(this.f3877i, K2.f3813f.f3877i, -this.f3870b.R.f());
                    this.f3873e.d(x10);
                    return;
                } else if (this.f3872d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f3873e.d(this.f3870b.x());
                }
            }
        } else if (this.f3872d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (K = this.f3870b.K()) != null && K.T() == ConstraintWidget.DimensionBehaviour.FIXED) {
            b(this.f3876h, K.f3813f.f3876h, this.f3870b.P.f());
            b(this.f3877i, K.f3813f.f3877i, -this.f3870b.R.f());
            return;
        }
        f fVar = this.f3873e;
        boolean z10 = fVar.f3866j;
        if (z10) {
            ConstraintWidget constraintWidget2 = this.f3870b;
            if (constraintWidget2.f3803a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.W;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f3798f;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f3798f != null) {
                    if (constraintWidget2.k0()) {
                        this.f3876h.f3862f = this.f3870b.W[2].f();
                        this.f3877i.f3862f = -this.f3870b.W[3].f();
                    } else {
                        DependencyNode h10 = h(this.f3870b.W[2]);
                        if (h10 != null) {
                            b(this.f3876h, h10, this.f3870b.W[2].f());
                        }
                        DependencyNode h11 = h(this.f3870b.W[3]);
                        if (h11 != null) {
                            b(this.f3877i, h11, -this.f3870b.W[3].f());
                        }
                        this.f3876h.f3858b = true;
                        this.f3877i.f3858b = true;
                    }
                    if (this.f3870b.Z()) {
                        b(this.f3921k, this.f3876h, this.f3870b.p());
                        return;
                    }
                    return;
                } else if (constraintAnchor2 != null) {
                    DependencyNode h12 = h(constraintAnchor);
                    if (h12 != null) {
                        b(this.f3876h, h12, this.f3870b.W[2].f());
                        b(this.f3877i, this.f3876h, this.f3873e.f3863g);
                        if (this.f3870b.Z()) {
                            b(this.f3921k, this.f3876h, this.f3870b.p());
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                    if (constraintAnchor3.f3798f != null) {
                        DependencyNode h13 = h(constraintAnchor3);
                        if (h13 != null) {
                            b(this.f3877i, h13, -this.f3870b.W[3].f());
                            b(this.f3876h, this.f3877i, -this.f3873e.f3863g);
                        }
                        if (this.f3870b.Z()) {
                            b(this.f3921k, this.f3876h, this.f3870b.p());
                            return;
                        }
                        return;
                    }
                    ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                    if (constraintAnchor4.f3798f != null) {
                        DependencyNode h14 = h(constraintAnchor4);
                        if (h14 != null) {
                            b(this.f3921k, h14, 0);
                            b(this.f3876h, this.f3921k, -this.f3870b.p());
                            b(this.f3877i, this.f3876h, this.f3873e.f3863g);
                            return;
                        }
                        return;
                    } else if (!(constraintWidget2 instanceof t0.a) && constraintWidget2.K() != null && this.f3870b.o(ConstraintAnchor.Type.CENTER).f3798f == null) {
                        b(this.f3876h, this.f3870b.K().f3813f.f3876h, this.f3870b.Y());
                        b(this.f3877i, this.f3876h, this.f3873e.f3863g);
                        if (this.f3870b.Z()) {
                            b(this.f3921k, this.f3876h, this.f3870b.p());
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (!z10 && this.f3872d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f3870b;
            int i10 = constraintWidget3.f3849x;
            if (i10 != 2) {
                if (i10 == 3 && !constraintWidget3.k0()) {
                    ConstraintWidget constraintWidget4 = this.f3870b;
                    if (constraintWidget4.f3847w != 3) {
                        f fVar2 = constraintWidget4.f3811e.f3873e;
                        this.f3873e.f3868l.add(fVar2);
                        fVar2.f3867k.add(this.f3873e);
                        f fVar3 = this.f3873e;
                        fVar3.f3858b = true;
                        fVar3.f3867k.add(this.f3876h);
                        this.f3873e.f3867k.add(this.f3877i);
                    }
                }
            } else {
                ConstraintWidget K3 = constraintWidget3.K();
                if (K3 != null) {
                    f fVar4 = K3.f3813f.f3873e;
                    this.f3873e.f3868l.add(fVar4);
                    fVar4.f3867k.add(this.f3873e);
                    f fVar5 = this.f3873e;
                    fVar5.f3858b = true;
                    fVar5.f3867k.add(this.f3876h);
                    this.f3873e.f3867k.add(this.f3877i);
                }
            }
        } else {
            fVar.b(this);
        }
        ConstraintWidget constraintWidget5 = this.f3870b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.W;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f3798f;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f3798f != null) {
            if (constraintWidget5.k0()) {
                this.f3876h.f3862f = this.f3870b.W[2].f();
                this.f3877i.f3862f = -this.f3870b.W[3].f();
            } else {
                DependencyNode h15 = h(this.f3870b.W[2]);
                DependencyNode h16 = h(this.f3870b.W[3]);
                if (h15 != null) {
                    h15.b(this);
                }
                if (h16 != null) {
                    h16.b(this);
                }
                this.f3878j = WidgetRun.RunType.CENTER;
            }
            if (this.f3870b.Z()) {
                c(this.f3921k, this.f3876h, 1, this.f3922l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode h17 = h(constraintAnchor5);
            if (h17 != null) {
                b(this.f3876h, h17, this.f3870b.W[2].f());
                c(this.f3877i, this.f3876h, 1, this.f3873e);
                if (this.f3870b.Z()) {
                    c(this.f3921k, this.f3876h, 1, this.f3922l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f3872d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.f3870b.v() > 0.0f) {
                    k kVar = this.f3870b.f3811e;
                    if (kVar.f3872d == dimensionBehaviour3) {
                        kVar.f3873e.f3867k.add(this.f3873e);
                        this.f3873e.f3868l.add(this.f3870b.f3811e.f3873e);
                        this.f3873e.f3857a = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f3798f != null) {
                DependencyNode h18 = h(constraintAnchor7);
                if (h18 != null) {
                    b(this.f3877i, h18, -this.f3870b.W[3].f());
                    c(this.f3876h, this.f3877i, -1, this.f3873e);
                    if (this.f3870b.Z()) {
                        c(this.f3921k, this.f3876h, 1, this.f3922l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f3798f != null) {
                    DependencyNode h19 = h(constraintAnchor8);
                    if (h19 != null) {
                        b(this.f3921k, h19, 0);
                        c(this.f3876h, this.f3921k, -1, this.f3922l);
                        c(this.f3877i, this.f3876h, 1, this.f3873e);
                    }
                } else if (!(constraintWidget5 instanceof t0.a) && constraintWidget5.K() != null) {
                    b(this.f3876h, this.f3870b.K().f3813f.f3876h, this.f3870b.Y());
                    c(this.f3877i, this.f3876h, 1, this.f3873e);
                    if (this.f3870b.Z()) {
                        c(this.f3921k, this.f3876h, 1, this.f3922l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f3872d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.f3870b.v() > 0.0f) {
                        k kVar2 = this.f3870b.f3811e;
                        if (kVar2.f3872d == dimensionBehaviour5) {
                            kVar2.f3873e.f3867k.add(this.f3873e);
                            this.f3873e.f3868l.add(this.f3870b.f3811e.f3873e);
                            this.f3873e.f3857a = this;
                        }
                    }
                }
            }
        }
        if (this.f3873e.f3868l.size() == 0) {
            this.f3873e.f3859c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.f3876h;
        if (dependencyNode.f3866j) {
            this.f3870b.n1(dependencyNode.f3863g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3871c = null;
        this.f3876h.c();
        this.f3877i.c();
        this.f3921k.c();
        this.f3873e.c();
        this.f3875g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        if (this.f3872d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3870b.f3849x == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        this.f3875g = false;
        this.f3876h.c();
        this.f3876h.f3866j = false;
        this.f3877i.c();
        this.f3877i.f3866j = false;
        this.f3921k.c();
        this.f3921k.f3866j = false;
        this.f3873e.f3866j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f3870b.t();
    }
}
