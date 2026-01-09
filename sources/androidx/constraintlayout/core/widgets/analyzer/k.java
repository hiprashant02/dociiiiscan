package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
/* compiled from: HorizontalWidgetRun.java */
/* loaded from: classes.dex */
public class k extends WidgetRun {

    /* renamed from: k  reason: collision with root package name */
    private static int[] f3911k = new int[2];

    /* compiled from: HorizontalWidgetRun.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3912a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f3912a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3912a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3912a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public k(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f3876h.f3861e = DependencyNode.Type.LEFT;
        this.f3877i.f3861e = DependencyNode.Type.RIGHT;
        this.f3874f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 != 0) {
                if (i14 == 1) {
                    iArr[0] = i15;
                    iArr[1] = (int) ((i15 * f10) + 0.5f);
                    return;
                }
                return;
            }
            iArr[0] = (int) ((i16 * f10) + 0.5f);
            iArr[1] = i16;
            return;
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x02b9, code lost:
        if (r14 != 1) goto L131;
     */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(androidx.constraintlayout.core.widgets.analyzer.d r17) {
        /*
            Method dump skipped, instructions count: 1087
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.k.a(androidx.constraintlayout.core.widgets.analyzer.d):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        ConstraintWidget K;
        ConstraintWidget K2;
        ConstraintWidget constraintWidget = this.f3870b;
        if (constraintWidget.f3803a) {
            this.f3873e.d(constraintWidget.W());
        }
        if (!this.f3873e.f3866j) {
            ConstraintWidget.DimensionBehaviour A = this.f3870b.A();
            this.f3872d = A;
            if (A != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (A == dimensionBehaviour && (K2 = this.f3870b.K()) != null && (K2.A() == ConstraintWidget.DimensionBehaviour.FIXED || K2.A() == dimensionBehaviour)) {
                    int W = (K2.W() - this.f3870b.O.f()) - this.f3870b.Q.f();
                    b(this.f3876h, K2.f3811e.f3876h, this.f3870b.O.f());
                    b(this.f3877i, K2.f3811e.f3877i, -this.f3870b.Q.f());
                    this.f3873e.d(W);
                    return;
                } else if (this.f3872d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f3873e.d(this.f3870b.W());
                }
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f3872d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour2 == dimensionBehaviour3 && (K = this.f3870b.K()) != null && (K.A() == ConstraintWidget.DimensionBehaviour.FIXED || K.A() == dimensionBehaviour3)) {
                b(this.f3876h, K.f3811e.f3876h, this.f3870b.O.f());
                b(this.f3877i, K.f3811e.f3877i, -this.f3870b.Q.f());
                return;
            }
        }
        f fVar = this.f3873e;
        if (fVar.f3866j) {
            ConstraintWidget constraintWidget2 = this.f3870b;
            if (constraintWidget2.f3803a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.W;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f3798f;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f3798f != null) {
                    if (constraintWidget2.i0()) {
                        this.f3876h.f3862f = this.f3870b.W[0].f();
                        this.f3877i.f3862f = -this.f3870b.W[1].f();
                        return;
                    }
                    DependencyNode h10 = h(this.f3870b.W[0]);
                    if (h10 != null) {
                        b(this.f3876h, h10, this.f3870b.W[0].f());
                    }
                    DependencyNode h11 = h(this.f3870b.W[1]);
                    if (h11 != null) {
                        b(this.f3877i, h11, -this.f3870b.W[1].f());
                    }
                    this.f3876h.f3858b = true;
                    this.f3877i.f3858b = true;
                    return;
                } else if (constraintAnchor2 != null) {
                    DependencyNode h12 = h(constraintAnchor);
                    if (h12 != null) {
                        b(this.f3876h, h12, this.f3870b.W[0].f());
                        b(this.f3877i, this.f3876h, this.f3873e.f3863g);
                        return;
                    }
                    return;
                } else {
                    ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                    if (constraintAnchor3.f3798f != null) {
                        DependencyNode h13 = h(constraintAnchor3);
                        if (h13 != null) {
                            b(this.f3877i, h13, -this.f3870b.W[1].f());
                            b(this.f3876h, this.f3877i, -this.f3873e.f3863g);
                            return;
                        }
                        return;
                    } else if (!(constraintWidget2 instanceof t0.a) && constraintWidget2.K() != null && this.f3870b.o(ConstraintAnchor.Type.CENTER).f3798f == null) {
                        b(this.f3876h, this.f3870b.K().f3811e.f3876h, this.f3870b.X());
                        b(this.f3877i, this.f3876h, this.f3873e.f3863g);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (this.f3872d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f3870b;
            int i10 = constraintWidget3.f3847w;
            if (i10 != 2) {
                if (i10 == 3) {
                    if (constraintWidget3.f3849x == 3) {
                        this.f3876h.f3857a = this;
                        this.f3877i.f3857a = this;
                        m mVar = constraintWidget3.f3813f;
                        mVar.f3876h.f3857a = this;
                        mVar.f3877i.f3857a = this;
                        fVar.f3857a = this;
                        if (constraintWidget3.k0()) {
                            this.f3873e.f3868l.add(this.f3870b.f3813f.f3873e);
                            this.f3870b.f3813f.f3873e.f3867k.add(this.f3873e);
                            m mVar2 = this.f3870b.f3813f;
                            mVar2.f3873e.f3857a = this;
                            this.f3873e.f3868l.add(mVar2.f3876h);
                            this.f3873e.f3868l.add(this.f3870b.f3813f.f3877i);
                            this.f3870b.f3813f.f3876h.f3867k.add(this.f3873e);
                            this.f3870b.f3813f.f3877i.f3867k.add(this.f3873e);
                        } else if (this.f3870b.i0()) {
                            this.f3870b.f3813f.f3873e.f3868l.add(this.f3873e);
                            this.f3873e.f3867k.add(this.f3870b.f3813f.f3873e);
                        } else {
                            this.f3870b.f3813f.f3873e.f3868l.add(this.f3873e);
                        }
                    } else {
                        f fVar2 = constraintWidget3.f3813f.f3873e;
                        fVar.f3868l.add(fVar2);
                        fVar2.f3867k.add(this.f3873e);
                        this.f3870b.f3813f.f3876h.f3867k.add(this.f3873e);
                        this.f3870b.f3813f.f3877i.f3867k.add(this.f3873e);
                        f fVar3 = this.f3873e;
                        fVar3.f3858b = true;
                        fVar3.f3867k.add(this.f3876h);
                        this.f3873e.f3867k.add(this.f3877i);
                        this.f3876h.f3868l.add(this.f3873e);
                        this.f3877i.f3868l.add(this.f3873e);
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
        }
        ConstraintWidget constraintWidget4 = this.f3870b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.W;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f3798f;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f3798f != null) {
            if (constraintWidget4.i0()) {
                this.f3876h.f3862f = this.f3870b.W[0].f();
                this.f3877i.f3862f = -this.f3870b.W[1].f();
                return;
            }
            DependencyNode h14 = h(this.f3870b.W[0]);
            DependencyNode h15 = h(this.f3870b.W[1]);
            if (h14 != null) {
                h14.b(this);
            }
            if (h15 != null) {
                h15.b(this);
            }
            this.f3878j = WidgetRun.RunType.CENTER;
        } else if (constraintAnchor5 != null) {
            DependencyNode h16 = h(constraintAnchor4);
            if (h16 != null) {
                b(this.f3876h, h16, this.f3870b.W[0].f());
                c(this.f3877i, this.f3876h, 1, this.f3873e);
            }
        } else {
            ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
            if (constraintAnchor6.f3798f != null) {
                DependencyNode h17 = h(constraintAnchor6);
                if (h17 != null) {
                    b(this.f3877i, h17, -this.f3870b.W[1].f());
                    c(this.f3876h, this.f3877i, -1, this.f3873e);
                }
            } else if (!(constraintWidget4 instanceof t0.a) && constraintWidget4.K() != null) {
                b(this.f3876h, this.f3870b.K().f3811e.f3876h, this.f3870b.X());
                c(this.f3877i, this.f3876h, 1, this.f3873e);
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.f3876h;
        if (dependencyNode.f3866j) {
            this.f3870b.m1(dependencyNode.f3863g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3871c = null;
        this.f3876h.c();
        this.f3877i.c();
        this.f3873e.c();
        this.f3875g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        if (this.f3872d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3870b.f3847w == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        this.f3875g = false;
        this.f3876h.c();
        this.f3876h.f3866j = false;
        this.f3877i.c();
        this.f3877i.f3866j = false;
        this.f3873e.f3866j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f3870b.t();
    }
}
