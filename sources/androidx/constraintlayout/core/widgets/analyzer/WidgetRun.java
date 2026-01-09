package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
/* loaded from: classes.dex */
public abstract class WidgetRun implements d {

    /* renamed from: a  reason: collision with root package name */
    public int f3869a;

    /* renamed from: b  reason: collision with root package name */
    ConstraintWidget f3870b;

    /* renamed from: c  reason: collision with root package name */
    l f3871c;

    /* renamed from: d  reason: collision with root package name */
    protected ConstraintWidget.DimensionBehaviour f3872d;

    /* renamed from: e  reason: collision with root package name */
    f f3873e = new f(this);

    /* renamed from: f  reason: collision with root package name */
    public int f3874f = 0;

    /* renamed from: g  reason: collision with root package name */
    boolean f3875g = false;

    /* renamed from: h  reason: collision with root package name */
    public DependencyNode f3876h = new DependencyNode(this);

    /* renamed from: i  reason: collision with root package name */
    public DependencyNode f3877i = new DependencyNode(this);

    /* renamed from: j  reason: collision with root package name */
    protected RunType f3878j = RunType.NONE;

    /* loaded from: classes.dex */
    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3879a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f3879a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3879a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3879a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3879a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3879a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f3870b = constraintWidget;
    }

    private void l(int i10, int i11) {
        WidgetRun widgetRun;
        float f10;
        int i12;
        int i13 = this.f3869a;
        if (i13 != 0) {
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 == 3) {
                        ConstraintWidget constraintWidget = this.f3870b;
                        WidgetRun widgetRun2 = constraintWidget.f3811e;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun2.f3872d;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour == dimensionBehaviour2 && widgetRun2.f3869a == 3) {
                            m mVar = constraintWidget.f3813f;
                            if (mVar.f3872d == dimensionBehaviour2 && mVar.f3869a == 3) {
                                return;
                            }
                        }
                        if (i10 == 0) {
                            widgetRun2 = constraintWidget.f3813f;
                        }
                        if (widgetRun2.f3873e.f3866j) {
                            float v10 = constraintWidget.v();
                            if (i10 == 1) {
                                i12 = (int) ((widgetRun2.f3873e.f3863g / v10) + 0.5f);
                            } else {
                                i12 = (int) ((v10 * widgetRun2.f3873e.f3863g) + 0.5f);
                            }
                            this.f3873e.d(i12);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintWidget K = this.f3870b.K();
                if (K != null) {
                    if (i10 == 0) {
                        widgetRun = K.f3811e;
                    } else {
                        widgetRun = K.f3813f;
                    }
                    f fVar = widgetRun.f3873e;
                    if (fVar.f3866j) {
                        ConstraintWidget constraintWidget2 = this.f3870b;
                        if (i10 == 0) {
                            f10 = constraintWidget2.B;
                        } else {
                            f10 = constraintWidget2.E;
                        }
                        this.f3873e.d(g((int) ((fVar.f3863g * f10) + 0.5f), i10));
                        return;
                    }
                    return;
                }
                return;
            }
            this.f3873e.d(Math.min(g(this.f3873e.f3907m, i10), i11));
            return;
        }
        this.f3873e.d(g(i11, i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10) {
        dependencyNode.f3868l.add(dependencyNode2);
        dependencyNode.f3862f = i10;
        dependencyNode2.f3867k.add(dependencyNode);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10, f fVar) {
        dependencyNode.f3868l.add(dependencyNode2);
        dependencyNode.f3868l.add(this.f3873e);
        dependencyNode.f3864h = i10;
        dependencyNode.f3865i = fVar;
        dependencyNode2.f3867k.add(dependencyNode);
        fVar.f3867k.add(dependencyNode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void d();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void f();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int g(int i10, int i11) {
        int max;
        if (i11 == 0) {
            ConstraintWidget constraintWidget = this.f3870b;
            int i12 = constraintWidget.A;
            max = Math.max(constraintWidget.f3853z, i10);
            if (i12 > 0) {
                max = Math.min(i12, i10);
            }
            if (max == i10) {
                return i10;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f3870b;
            int i13 = constraintWidget2.D;
            max = Math.max(constraintWidget2.C, i10);
            if (i13 > 0) {
                max = Math.min(i13, i10);
            }
            if (max == i10) {
                return i10;
            }
        }
        return max;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final DependencyNode h(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3798f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f3796d;
        int i10 = a.f3879a[constraintAnchor2.f3797e.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            return null;
                        }
                        return constraintWidget.f3813f.f3877i;
                    }
                    return constraintWidget.f3813f.f3921k;
                }
                return constraintWidget.f3813f.f3876h;
            }
            return constraintWidget.f3811e.f3877i;
        }
        return constraintWidget.f3811e.f3876h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final DependencyNode i(ConstraintAnchor constraintAnchor, int i10) {
        WidgetRun widgetRun;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3798f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f3796d;
        if (i10 == 0) {
            widgetRun = constraintWidget.f3811e;
        } else {
            widgetRun = constraintWidget.f3813f;
        }
        int i11 = a.f3879a[constraintAnchor2.f3797e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f3877i;
        }
        return widgetRun.f3876h;
    }

    public long j() {
        f fVar = this.f3873e;
        if (fVar.f3866j) {
            return fVar.f3863g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f3875g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean m();

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(d dVar, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        float R;
        DependencyNode h10 = h(constraintAnchor);
        DependencyNode h11 = h(constraintAnchor2);
        if (h10.f3866j && h11.f3866j) {
            int f10 = h10.f3863g + constraintAnchor.f();
            int f11 = h11.f3863g - constraintAnchor2.f();
            int i11 = f11 - f10;
            if (!this.f3873e.f3866j && this.f3872d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            f fVar = this.f3873e;
            if (!fVar.f3866j) {
                return;
            }
            if (fVar.f3863g == i11) {
                this.f3876h.d(f10);
                this.f3877i.d(f11);
                return;
            }
            ConstraintWidget constraintWidget = this.f3870b;
            if (i10 == 0) {
                R = constraintWidget.y();
            } else {
                R = constraintWidget.R();
            }
            if (h10 == h11) {
                f10 = h10.f3863g;
                f11 = h11.f3863g;
                R = 0.5f;
            }
            this.f3876h.d((int) (f10 + 0.5f + (((f11 - f10) - this.f3873e.f3863g) * R)));
            this.f3877i.d(this.f3876h.f3863g + this.f3873e.f3863g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(d dVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(d dVar) {
    }
}
