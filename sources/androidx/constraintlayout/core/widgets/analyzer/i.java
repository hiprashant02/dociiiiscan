package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GuidelineReference.java */
/* loaded from: classes.dex */
public class i extends WidgetRun {
    public i(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f3811e.f();
        constraintWidget.f3813f.f();
        this.f3874f = ((androidx.constraintlayout.core.widgets.f) constraintWidget).s1();
    }

    private void q(DependencyNode dependencyNode) {
        this.f3876h.f3867k.add(dependencyNode);
        dependencyNode.f3868l.add(this.f3876h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
        DependencyNode dependencyNode = this.f3876h;
        if (!dependencyNode.f3859c || dependencyNode.f3866j) {
            return;
        }
        this.f3876h.d((int) ((dependencyNode.f3868l.get(0).f3863g * ((androidx.constraintlayout.core.widgets.f) this.f3870b).v1()) + 0.5f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.f3870b;
        int t12 = fVar.t1();
        int u12 = fVar.u1();
        fVar.v1();
        if (fVar.s1() == 1) {
            if (t12 != -1) {
                this.f3876h.f3868l.add(this.f3870b.f3804a0.f3811e.f3876h);
                this.f3870b.f3804a0.f3811e.f3876h.f3867k.add(this.f3876h);
                this.f3876h.f3862f = t12;
            } else if (u12 != -1) {
                this.f3876h.f3868l.add(this.f3870b.f3804a0.f3811e.f3877i);
                this.f3870b.f3804a0.f3811e.f3877i.f3867k.add(this.f3876h);
                this.f3876h.f3862f = -u12;
            } else {
                DependencyNode dependencyNode = this.f3876h;
                dependencyNode.f3858b = true;
                dependencyNode.f3868l.add(this.f3870b.f3804a0.f3811e.f3877i);
                this.f3870b.f3804a0.f3811e.f3877i.f3867k.add(this.f3876h);
            }
            q(this.f3870b.f3811e.f3876h);
            q(this.f3870b.f3811e.f3877i);
            return;
        }
        if (t12 != -1) {
            this.f3876h.f3868l.add(this.f3870b.f3804a0.f3813f.f3876h);
            this.f3870b.f3804a0.f3813f.f3876h.f3867k.add(this.f3876h);
            this.f3876h.f3862f = t12;
        } else if (u12 != -1) {
            this.f3876h.f3868l.add(this.f3870b.f3804a0.f3813f.f3877i);
            this.f3870b.f3804a0.f3813f.f3877i.f3867k.add(this.f3876h);
            this.f3876h.f3862f = -u12;
        } else {
            DependencyNode dependencyNode2 = this.f3876h;
            dependencyNode2.f3858b = true;
            dependencyNode2.f3868l.add(this.f3870b.f3804a0.f3813f.f3877i);
            this.f3870b.f3804a0.f3813f.f3877i.f3867k.add(this.f3876h);
        }
        q(this.f3870b.f3813f.f3876h);
        q(this.f3870b.f3813f.f3877i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        if (((androidx.constraintlayout.core.widgets.f) this.f3870b).s1() == 1) {
            this.f3870b.m1(this.f3876h.f3863g);
        } else {
            this.f3870b.n1(this.f3876h.f3863g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3876h.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        return false;
    }
}
