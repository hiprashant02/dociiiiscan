package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HelperReferences.java */
/* loaded from: classes.dex */
public class j extends WidgetRun {
    public j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    private void q(DependencyNode dependencyNode) {
        this.f3876h.f3867k.add(dependencyNode);
        dependencyNode.f3868l.add(this.f3876h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
        androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) this.f3870b;
        int v12 = aVar.v1();
        int i10 = 0;
        int i11 = -1;
        for (DependencyNode dependencyNode : this.f3876h.f3868l) {
            int i12 = dependencyNode.f3863g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (v12 != 0 && v12 != 2) {
            this.f3876h.d(i10 + aVar.w1());
        } else {
            this.f3876h.d(i11 + aVar.w1());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        ConstraintWidget constraintWidget = this.f3870b;
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            this.f3876h.f3858b = true;
            androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) constraintWidget;
            int v12 = aVar.v1();
            boolean u12 = aVar.u1();
            int i10 = 0;
            if (v12 != 0) {
                if (v12 != 1) {
                    if (v12 != 2) {
                        if (v12 == 3) {
                            this.f3876h.f3861e = DependencyNode.Type.BOTTOM;
                            while (i10 < aVar.M0) {
                                ConstraintWidget constraintWidget2 = aVar.L0[i10];
                                if (u12 || constraintWidget2.V() != 8) {
                                    DependencyNode dependencyNode = constraintWidget2.f3813f.f3877i;
                                    dependencyNode.f3867k.add(this.f3876h);
                                    this.f3876h.f3868l.add(dependencyNode);
                                }
                                i10++;
                            }
                            q(this.f3870b.f3813f.f3876h);
                            q(this.f3870b.f3813f.f3877i);
                            return;
                        }
                        return;
                    }
                    this.f3876h.f3861e = DependencyNode.Type.TOP;
                    while (i10 < aVar.M0) {
                        ConstraintWidget constraintWidget3 = aVar.L0[i10];
                        if (u12 || constraintWidget3.V() != 8) {
                            DependencyNode dependencyNode2 = constraintWidget3.f3813f.f3876h;
                            dependencyNode2.f3867k.add(this.f3876h);
                            this.f3876h.f3868l.add(dependencyNode2);
                        }
                        i10++;
                    }
                    q(this.f3870b.f3813f.f3876h);
                    q(this.f3870b.f3813f.f3877i);
                    return;
                }
                this.f3876h.f3861e = DependencyNode.Type.RIGHT;
                while (i10 < aVar.M0) {
                    ConstraintWidget constraintWidget4 = aVar.L0[i10];
                    if (u12 || constraintWidget4.V() != 8) {
                        DependencyNode dependencyNode3 = constraintWidget4.f3811e.f3877i;
                        dependencyNode3.f3867k.add(this.f3876h);
                        this.f3876h.f3868l.add(dependencyNode3);
                    }
                    i10++;
                }
                q(this.f3870b.f3811e.f3876h);
                q(this.f3870b.f3811e.f3877i);
                return;
            }
            this.f3876h.f3861e = DependencyNode.Type.LEFT;
            while (i10 < aVar.M0) {
                ConstraintWidget constraintWidget5 = aVar.L0[i10];
                if (u12 || constraintWidget5.V() != 8) {
                    DependencyNode dependencyNode4 = constraintWidget5.f3811e.f3876h;
                    dependencyNode4.f3867k.add(this.f3876h);
                    this.f3876h.f3868l.add(dependencyNode4);
                }
                i10++;
            }
            q(this.f3870b.f3811e.f3876h);
            q(this.f3870b.f3811e.f3877i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        ConstraintWidget constraintWidget = this.f3870b;
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            int v12 = ((androidx.constraintlayout.core.widgets.a) constraintWidget).v1();
            if (v12 != 0 && v12 != 1) {
                this.f3870b.n1(this.f3876h.f3863g);
            } else {
                this.f3870b.m1(this.f3876h.f3863g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3871c = null;
        this.f3876h.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        return false;
    }
}
