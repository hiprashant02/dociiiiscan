package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DimensionDependency.java */
/* loaded from: classes.dex */
public class f extends DependencyNode {

    /* renamed from: m  reason: collision with root package name */
    public int f3907m;

    public f(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof k) {
            this.f3861e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f3861e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
    public void d(int i10) {
        if (this.f3866j) {
            return;
        }
        this.f3866j = true;
        this.f3863g = i10;
        for (d dVar : this.f3867k) {
            dVar.a(dVar);
        }
    }
}
