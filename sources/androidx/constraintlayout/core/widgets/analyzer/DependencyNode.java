package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class DependencyNode implements d {

    /* renamed from: d  reason: collision with root package name */
    WidgetRun f3860d;

    /* renamed from: f  reason: collision with root package name */
    int f3862f;

    /* renamed from: g  reason: collision with root package name */
    public int f3863g;

    /* renamed from: a  reason: collision with root package name */
    public d f3857a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3858b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3859c = false;

    /* renamed from: e  reason: collision with root package name */
    Type f3861e = Type.UNKNOWN;

    /* renamed from: h  reason: collision with root package name */
    int f3864h = 1;

    /* renamed from: i  reason: collision with root package name */
    f f3865i = null;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3866j = false;

    /* renamed from: k  reason: collision with root package name */
    List<d> f3867k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    List<DependencyNode> f3868l = new ArrayList();

    /* loaded from: classes.dex */
    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f3860d = widgetRun;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
        for (DependencyNode dependencyNode : this.f3868l) {
            if (!dependencyNode.f3866j) {
                return;
            }
        }
        this.f3859c = true;
        d dVar2 = this.f3857a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f3858b) {
            this.f3860d.a(this);
            return;
        }
        DependencyNode dependencyNode2 = null;
        int i10 = 0;
        for (DependencyNode dependencyNode3 : this.f3868l) {
            if (!(dependencyNode3 instanceof f)) {
                i10++;
                dependencyNode2 = dependencyNode3;
            }
        }
        if (dependencyNode2 != null && i10 == 1 && dependencyNode2.f3866j) {
            f fVar = this.f3865i;
            if (fVar != null) {
                if (fVar.f3866j) {
                    this.f3862f = this.f3864h * fVar.f3863g;
                } else {
                    return;
                }
            }
            d(dependencyNode2.f3863g + this.f3862f);
        }
        d dVar3 = this.f3857a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f3867k.add(dVar);
        if (this.f3866j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f3868l.clear();
        this.f3867k.clear();
        this.f3866j = false;
        this.f3863g = 0;
        this.f3859c = false;
        this.f3858b = false;
    }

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

    public String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3860d.f3870b.t());
        sb2.append(":");
        sb2.append(this.f3861e);
        sb2.append("(");
        if (this.f3866j) {
            obj = Integer.valueOf(this.f3863g);
        } else {
            obj = "unresolved";
        }
        sb2.append(obj);
        sb2.append(") <t=");
        sb2.append(this.f3868l.size());
        sb2.append(":d=");
        sb2.append(this.f3867k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
