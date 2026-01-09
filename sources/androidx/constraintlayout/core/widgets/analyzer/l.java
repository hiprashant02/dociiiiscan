package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RunGroup.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: h  reason: collision with root package name */
    public static int f3913h;

    /* renamed from: c  reason: collision with root package name */
    WidgetRun f3916c;

    /* renamed from: d  reason: collision with root package name */
    WidgetRun f3917d;

    /* renamed from: f  reason: collision with root package name */
    int f3919f;

    /* renamed from: g  reason: collision with root package name */
    int f3920g;

    /* renamed from: a  reason: collision with root package name */
    public int f3914a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3915b = false;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<WidgetRun> f3918e = new ArrayList<>();

    public l(WidgetRun widgetRun, int i10) {
        this.f3916c = null;
        this.f3917d = null;
        int i11 = f3913h;
        this.f3919f = i11;
        f3913h = i11 + 1;
        this.f3916c = widgetRun;
        this.f3917d = widgetRun;
        this.f3920g = i10;
    }

    private long c(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f3860d;
        if (widgetRun instanceof j) {
            return j10;
        }
        int size = dependencyNode.f3867k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = dependencyNode.f3867k.get(i10);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.f3860d != widgetRun) {
                    j11 = Math.min(j11, c(dependencyNode2, dependencyNode2.f3862f + j10));
                }
            }
        }
        if (dependencyNode == widgetRun.f3877i) {
            long j12 = j10 - widgetRun.j();
            return Math.min(Math.min(j11, c(widgetRun.f3876h, j12)), j12 - widgetRun.f3876h.f3862f);
        }
        return j11;
    }

    private long d(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f3860d;
        if (widgetRun instanceof j) {
            return j10;
        }
        int size = dependencyNode.f3867k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = dependencyNode.f3867k.get(i10);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.f3860d != widgetRun) {
                    j11 = Math.max(j11, d(dependencyNode2, dependencyNode2.f3862f + j10));
                }
            }
        }
        if (dependencyNode == widgetRun.f3876h) {
            long j12 = j10 + widgetRun.j();
            return Math.max(Math.max(j11, d(widgetRun.f3877i, j12)), j12 - widgetRun.f3877i.f3862f);
        }
        return j11;
    }

    public void a(WidgetRun widgetRun) {
        this.f3918e.add(widgetRun);
        this.f3917d = widgetRun;
    }

    public long b(androidx.constraintlayout.core.widgets.d dVar, int i10) {
        WidgetRun widgetRun;
        WidgetRun widgetRun2;
        WidgetRun widgetRun3;
        long j10;
        int i11;
        DependencyNode dependencyNode;
        DependencyNode dependencyNode2;
        WidgetRun widgetRun4;
        WidgetRun widgetRun5 = this.f3916c;
        long j11 = 0;
        if (widgetRun5 instanceof c) {
            if (((c) widgetRun5).f3874f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(widgetRun5 instanceof k)) {
                return 0L;
            }
        } else if (!(widgetRun5 instanceof m)) {
            return 0L;
        }
        if (i10 == 0) {
            widgetRun = dVar.f3811e;
        } else {
            widgetRun = dVar.f3813f;
        }
        DependencyNode dependencyNode3 = widgetRun.f3876h;
        if (i10 == 0) {
            widgetRun2 = dVar.f3811e;
        } else {
            widgetRun2 = dVar.f3813f;
        }
        DependencyNode dependencyNode4 = widgetRun2.f3877i;
        boolean contains = widgetRun5.f3876h.f3868l.contains(dependencyNode3);
        boolean contains2 = this.f3916c.f3877i.f3868l.contains(dependencyNode4);
        long j12 = this.f3916c.j();
        if (contains && contains2) {
            long d10 = d(this.f3916c.f3876h, 0L);
            long c10 = c(this.f3916c.f3877i, 0L);
            long j13 = d10 - j12;
            WidgetRun widgetRun6 = this.f3916c;
            int i12 = widgetRun6.f3877i.f3862f;
            if (j13 >= (-i12)) {
                j13 += i12;
            }
            int i13 = widgetRun6.f3876h.f3862f;
            long j14 = ((-c10) - j12) - i13;
            if (j14 >= i13) {
                j14 -= i13;
            }
            float q10 = widgetRun6.f3870b.q(i10);
            if (q10 > 0.0f) {
                j11 = (((float) j14) / q10) + (((float) j13) / (1.0f - q10));
            }
            float f10 = (float) j11;
            long j15 = (f10 * q10) + 0.5f + j12 + (f10 * (1.0f - q10)) + 0.5f;
            j10 = widgetRun4.f3876h.f3862f + j15;
            i11 = this.f3916c.f3877i.f3862f;
        } else if (contains) {
            return Math.max(d(this.f3916c.f3876h, dependencyNode2.f3862f), this.f3916c.f3876h.f3862f + j12);
        } else if (contains2) {
            return Math.max(-c(this.f3916c.f3877i, dependencyNode.f3862f), (-this.f3916c.f3877i.f3862f) + j12);
        } else {
            j10 = widgetRun3.f3876h.f3862f + this.f3916c.j();
            i11 = this.f3916c.f3877i.f3862f;
        }
        return j10 - i11;
    }
}
