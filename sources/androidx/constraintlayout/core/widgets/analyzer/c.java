package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: ChainRun.java */
/* loaded from: classes.dex */
public class c extends WidgetRun {

    /* renamed from: k  reason: collision with root package name */
    ArrayList<WidgetRun> f3896k;

    /* renamed from: l  reason: collision with root package name */
    private int f3897l;

    public c(ConstraintWidget constraintWidget, int i10) {
        super(constraintWidget);
        this.f3896k = new ArrayList<>();
        this.f3874f = i10;
        q();
    }

    private void q() {
        ConstraintWidget constraintWidget;
        boolean z10;
        int S;
        ConstraintWidget constraintWidget2 = this.f3870b;
        ConstraintWidget L = constraintWidget2.L(this.f3874f);
        while (true) {
            ConstraintWidget constraintWidget3 = L;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            }
            L = constraintWidget2.L(this.f3874f);
        }
        this.f3870b = constraintWidget;
        this.f3896k.add(constraintWidget.N(this.f3874f));
        ConstraintWidget J = constraintWidget.J(this.f3874f);
        while (J != null) {
            this.f3896k.add(J.N(this.f3874f));
            J = J.J(this.f3874f);
        }
        Iterator<WidgetRun> it2 = this.f3896k.iterator();
        while (it2.hasNext()) {
            WidgetRun next = it2.next();
            int i10 = this.f3874f;
            if (i10 == 0) {
                next.f3870b.f3807c = this;
            } else if (i10 == 1) {
                next.f3870b.f3809d = this;
            }
        }
        if (this.f3874f == 0 && ((androidx.constraintlayout.core.widgets.d) this.f3870b.K()).P1()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && this.f3896k.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.f3896k;
            this.f3870b = arrayList.get(arrayList.size() - 1).f3870b;
        }
        if (this.f3874f == 0) {
            S = this.f3870b.z();
        } else {
            S = this.f3870b.S();
        }
        this.f3897l = S;
    }

    private ConstraintWidget r() {
        for (int i10 = 0; i10 < this.f3896k.size(); i10++) {
            WidgetRun widgetRun = this.f3896k.get(i10);
            if (widgetRun.f3870b.V() != 8) {
                return widgetRun.f3870b;
            }
        }
        return null;
    }

    private ConstraintWidget s() {
        for (int size = this.f3896k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.f3896k.get(size);
            if (widgetRun.f3870b.V() != 8) {
                return widgetRun.f3870b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:271:0x0400, code lost:
        r7 = r7 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e9  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(androidx.constraintlayout.core.widgets.analyzer.d r27) {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.c.a(androidx.constraintlayout.core.widgets.analyzer.d):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        Iterator<WidgetRun> it2 = this.f3896k.iterator();
        while (it2.hasNext()) {
            it2.next().d();
        }
        int size = this.f3896k.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = this.f3896k.get(0).f3870b;
        ConstraintWidget constraintWidget2 = this.f3896k.get(size - 1).f3870b;
        if (this.f3874f == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.O;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.Q;
            DependencyNode i10 = i(constraintAnchor, 0);
            int f10 = constraintAnchor.f();
            ConstraintWidget r10 = r();
            if (r10 != null) {
                f10 = r10.O.f();
            }
            if (i10 != null) {
                b(this.f3876h, i10, f10);
            }
            DependencyNode i11 = i(constraintAnchor2, 0);
            int f11 = constraintAnchor2.f();
            ConstraintWidget s10 = s();
            if (s10 != null) {
                f11 = s10.Q.f();
            }
            if (i11 != null) {
                b(this.f3877i, i11, -f11);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.P;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.R;
            DependencyNode i12 = i(constraintAnchor3, 1);
            int f12 = constraintAnchor3.f();
            ConstraintWidget r11 = r();
            if (r11 != null) {
                f12 = r11.P.f();
            }
            if (i12 != null) {
                b(this.f3876h, i12, f12);
            }
            DependencyNode i13 = i(constraintAnchor4, 1);
            int f13 = constraintAnchor4.f();
            ConstraintWidget s11 = s();
            if (s11 != null) {
                f13 = s11.R.f();
            }
            if (i13 != null) {
                b(this.f3877i, i13, -f13);
            }
        }
        this.f3876h.f3857a = this;
        this.f3877i.f3857a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        for (int i10 = 0; i10 < this.f3896k.size(); i10++) {
            this.f3896k.get(i10).e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3871c = null;
        Iterator<WidgetRun> it2 = this.f3896k.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long j() {
        int size = this.f3896k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            WidgetRun widgetRun = this.f3896k.get(i10);
            j10 = j10 + widgetRun.f3876h.f3862f + widgetRun.j() + widgetRun.f3877i.f3862f;
        }
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        int size = this.f3896k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f3896k.get(i10).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        if (this.f3874f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb2.append(str);
        Iterator<WidgetRun> it2 = this.f3896k.iterator();
        while (it2.hasNext()) {
            sb2.append("<");
            sb2.append(it2.next());
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
