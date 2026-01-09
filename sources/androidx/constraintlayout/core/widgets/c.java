package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
/* compiled from: ChainHead.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected ConstraintWidget f3939a;

    /* renamed from: b  reason: collision with root package name */
    protected ConstraintWidget f3940b;

    /* renamed from: c  reason: collision with root package name */
    protected ConstraintWidget f3941c;

    /* renamed from: d  reason: collision with root package name */
    protected ConstraintWidget f3942d;

    /* renamed from: e  reason: collision with root package name */
    protected ConstraintWidget f3943e;

    /* renamed from: f  reason: collision with root package name */
    protected ConstraintWidget f3944f;

    /* renamed from: g  reason: collision with root package name */
    protected ConstraintWidget f3945g;

    /* renamed from: h  reason: collision with root package name */
    protected ArrayList<ConstraintWidget> f3946h;

    /* renamed from: i  reason: collision with root package name */
    protected int f3947i;

    /* renamed from: j  reason: collision with root package name */
    protected int f3948j;

    /* renamed from: k  reason: collision with root package name */
    protected float f3949k = 0.0f;

    /* renamed from: l  reason: collision with root package name */
    int f3950l;

    /* renamed from: m  reason: collision with root package name */
    int f3951m;

    /* renamed from: n  reason: collision with root package name */
    int f3952n;

    /* renamed from: o  reason: collision with root package name */
    boolean f3953o;

    /* renamed from: p  reason: collision with root package name */
    private int f3954p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f3955q;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f3956r;

    /* renamed from: s  reason: collision with root package name */
    protected boolean f3957s;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f3958t;

    /* renamed from: u  reason: collision with root package name */
    protected boolean f3959u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f3960v;

    public c(ConstraintWidget constraintWidget, int i10, boolean z10) {
        this.f3939a = constraintWidget;
        this.f3954p = i10;
        this.f3955q = z10;
    }

    private void b() {
        int i10 = this.f3954p * 2;
        ConstraintWidget constraintWidget = this.f3939a;
        boolean z10 = true;
        this.f3953o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z11 = false;
        while (!z11) {
            this.f3947i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.F0;
            int i11 = this.f3954p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i11] = null;
            constraintWidget.E0[i11] = null;
            if (constraintWidget.V() != 8) {
                this.f3950l++;
                ConstraintWidget.DimensionBehaviour u10 = constraintWidget.u(this.f3954p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (u10 != dimensionBehaviour) {
                    this.f3951m += constraintWidget.E(this.f3954p);
                }
                int f10 = this.f3951m + constraintWidget.W[i10].f();
                this.f3951m = f10;
                int i12 = i10 + 1;
                this.f3951m = f10 + constraintWidget.W[i12].f();
                int f11 = this.f3952n + constraintWidget.W[i10].f();
                this.f3952n = f11;
                this.f3952n = f11 + constraintWidget.W[i12].f();
                if (this.f3940b == null) {
                    this.f3940b = constraintWidget;
                }
                this.f3942d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.Z;
                int i13 = this.f3954p;
                if (dimensionBehaviourArr[i13] == dimensionBehaviour) {
                    int i14 = constraintWidget.f3851y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f3948j++;
                        float f12 = constraintWidget.D0[i13];
                        if (f12 > 0.0f) {
                            this.f3949k += f12;
                        }
                        if (c(constraintWidget, i13)) {
                            if (f12 < 0.0f) {
                                this.f3956r = true;
                            } else {
                                this.f3957s = true;
                            }
                            if (this.f3946h == null) {
                                this.f3946h = new ArrayList<>();
                            }
                            this.f3946h.add(constraintWidget);
                        }
                        if (this.f3944f == null) {
                            this.f3944f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.f3945g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.E0[this.f3954p] = constraintWidget;
                        }
                        this.f3945g = constraintWidget;
                    }
                    if (this.f3954p == 0) {
                        if (constraintWidget.f3847w != 0) {
                            this.f3953o = false;
                        } else if (constraintWidget.f3853z != 0 || constraintWidget.A != 0) {
                            this.f3953o = false;
                        }
                    } else if (constraintWidget.f3849x != 0) {
                        this.f3953o = false;
                    } else if (constraintWidget.C != 0 || constraintWidget.D != 0) {
                        this.f3953o = false;
                    }
                    if (constraintWidget.f3810d0 != 0.0f) {
                        this.f3953o = false;
                        this.f3959u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.F0[this.f3954p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.W[i10 + 1].f3798f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f3796d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.W[i10].f3798f;
                if (constraintAnchor2 != null && constraintAnchor2.f3796d == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z11 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        ConstraintWidget constraintWidget6 = this.f3940b;
        if (constraintWidget6 != null) {
            this.f3951m -= constraintWidget6.W[i10].f();
        }
        ConstraintWidget constraintWidget7 = this.f3942d;
        if (constraintWidget7 != null) {
            this.f3951m -= constraintWidget7.W[i10 + 1].f();
        }
        this.f3941c = constraintWidget;
        if (this.f3954p == 0 && this.f3955q) {
            this.f3943e = constraintWidget;
        } else {
            this.f3943e = this.f3939a;
        }
        if (!this.f3957s || !this.f3956r) {
            z10 = false;
        }
        this.f3958t = z10;
    }

    private static boolean c(ConstraintWidget constraintWidget, int i10) {
        int i11;
        if (constraintWidget.V() != 8 && constraintWidget.Z[i10] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && ((i11 = constraintWidget.f3851y[i10]) == 0 || i11 == 3)) {
            return true;
        }
        return false;
    }

    public void a() {
        if (!this.f3960v) {
            b();
        }
        this.f3960v = true;
    }
}
