package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
/* compiled from: Flow.java */
/* loaded from: classes.dex */
public class e extends h {

    /* renamed from: x1  reason: collision with root package name */
    private ConstraintWidget[] f4000x1;

    /* renamed from: a1  reason: collision with root package name */
    private int f3977a1 = -1;

    /* renamed from: b1  reason: collision with root package name */
    private int f3978b1 = -1;

    /* renamed from: c1  reason: collision with root package name */
    private int f3979c1 = -1;

    /* renamed from: d1  reason: collision with root package name */
    private int f3980d1 = -1;

    /* renamed from: e1  reason: collision with root package name */
    private int f3981e1 = -1;

    /* renamed from: f1  reason: collision with root package name */
    private int f3982f1 = -1;

    /* renamed from: g1  reason: collision with root package name */
    private float f3983g1 = 0.5f;

    /* renamed from: h1  reason: collision with root package name */
    private float f3984h1 = 0.5f;

    /* renamed from: i1  reason: collision with root package name */
    private float f3985i1 = 0.5f;

    /* renamed from: j1  reason: collision with root package name */
    private float f3986j1 = 0.5f;

    /* renamed from: k1  reason: collision with root package name */
    private float f3987k1 = 0.5f;

    /* renamed from: l1  reason: collision with root package name */
    private float f3988l1 = 0.5f;

    /* renamed from: m1  reason: collision with root package name */
    private int f3989m1 = 0;

    /* renamed from: n1  reason: collision with root package name */
    private int f3990n1 = 0;

    /* renamed from: o1  reason: collision with root package name */
    private int f3991o1 = 2;

    /* renamed from: p1  reason: collision with root package name */
    private int f3992p1 = 2;

    /* renamed from: q1  reason: collision with root package name */
    private int f3993q1 = 0;

    /* renamed from: r1  reason: collision with root package name */
    private int f3994r1 = -1;

    /* renamed from: s1  reason: collision with root package name */
    private int f3995s1 = 0;

    /* renamed from: t1  reason: collision with root package name */
    private ArrayList<a> f3996t1 = new ArrayList<>();

    /* renamed from: u1  reason: collision with root package name */
    private ConstraintWidget[] f3997u1 = null;

    /* renamed from: v1  reason: collision with root package name */
    private ConstraintWidget[] f3998v1 = null;

    /* renamed from: w1  reason: collision with root package name */
    private int[] f3999w1 = null;

    /* renamed from: y1  reason: collision with root package name */
    private int f4001y1 = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Flow.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        private int f4002a;

        /* renamed from: d  reason: collision with root package name */
        private ConstraintAnchor f4005d;

        /* renamed from: e  reason: collision with root package name */
        private ConstraintAnchor f4006e;

        /* renamed from: f  reason: collision with root package name */
        private ConstraintAnchor f4007f;

        /* renamed from: g  reason: collision with root package name */
        private ConstraintAnchor f4008g;

        /* renamed from: h  reason: collision with root package name */
        private int f4009h;

        /* renamed from: i  reason: collision with root package name */
        private int f4010i;

        /* renamed from: j  reason: collision with root package name */
        private int f4011j;

        /* renamed from: k  reason: collision with root package name */
        private int f4012k;

        /* renamed from: q  reason: collision with root package name */
        private int f4018q;

        /* renamed from: b  reason: collision with root package name */
        private ConstraintWidget f4003b = null;

        /* renamed from: c  reason: collision with root package name */
        int f4004c = 0;

        /* renamed from: l  reason: collision with root package name */
        private int f4013l = 0;

        /* renamed from: m  reason: collision with root package name */
        private int f4014m = 0;

        /* renamed from: n  reason: collision with root package name */
        private int f4015n = 0;

        /* renamed from: o  reason: collision with root package name */
        private int f4016o = 0;

        /* renamed from: p  reason: collision with root package name */
        private int f4017p = 0;

        public a(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11) {
            this.f4009h = 0;
            this.f4010i = 0;
            this.f4011j = 0;
            this.f4012k = 0;
            this.f4018q = 0;
            this.f4002a = i10;
            this.f4005d = constraintAnchor;
            this.f4006e = constraintAnchor2;
            this.f4007f = constraintAnchor3;
            this.f4008g = constraintAnchor4;
            this.f4009h = e.this.z1();
            this.f4010i = e.this.B1();
            this.f4011j = e.this.A1();
            this.f4012k = e.this.y1();
            this.f4018q = i11;
        }

        private void h() {
            this.f4013l = 0;
            this.f4014m = 0;
            this.f4003b = null;
            this.f4004c = 0;
            int i10 = this.f4016o;
            for (int i11 = 0; i11 < i10 && this.f4015n + i11 < e.this.f4001y1; i11++) {
                ConstraintWidget constraintWidget = e.this.f4000x1[this.f4015n + i11];
                if (this.f4002a != 0) {
                    int l22 = e.this.l2(constraintWidget, this.f4018q);
                    int k22 = e.this.k2(constraintWidget, this.f4018q);
                    int i12 = e.this.f3990n1;
                    if (constraintWidget.V() == 8) {
                        i12 = 0;
                    }
                    this.f4014m += k22 + i12;
                    if (this.f4003b == null || this.f4004c < l22) {
                        this.f4003b = constraintWidget;
                        this.f4004c = l22;
                        this.f4013l = l22;
                    }
                } else {
                    int W = constraintWidget.W();
                    int i13 = e.this.f3989m1;
                    if (constraintWidget.V() == 8) {
                        i13 = 0;
                    }
                    this.f4013l += W + i13;
                    int k23 = e.this.k2(constraintWidget, this.f4018q);
                    if (this.f4003b == null || this.f4004c < k23) {
                        this.f4003b = constraintWidget;
                        this.f4004c = k23;
                        this.f4014m = k23;
                    }
                }
            }
        }

        public void b(ConstraintWidget constraintWidget) {
            int i10 = 0;
            if (this.f4002a == 0) {
                int l22 = e.this.l2(constraintWidget, this.f4018q);
                if (constraintWidget.A() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f4017p++;
                    l22 = 0;
                }
                int i11 = e.this.f3989m1;
                if (constraintWidget.V() != 8) {
                    i10 = i11;
                }
                this.f4013l += l22 + i10;
                int k22 = e.this.k2(constraintWidget, this.f4018q);
                if (this.f4003b == null || this.f4004c < k22) {
                    this.f4003b = constraintWidget;
                    this.f4004c = k22;
                    this.f4014m = k22;
                }
            } else {
                int l23 = e.this.l2(constraintWidget, this.f4018q);
                int k23 = e.this.k2(constraintWidget, this.f4018q);
                if (constraintWidget.T() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f4017p++;
                    k23 = 0;
                }
                int i12 = e.this.f3990n1;
                if (constraintWidget.V() != 8) {
                    i10 = i12;
                }
                this.f4014m += k23 + i10;
                if (this.f4003b == null || this.f4004c < l23) {
                    this.f4003b = constraintWidget;
                    this.f4004c = l23;
                    this.f4013l = l23;
                }
            }
            this.f4016o++;
        }

        public void c() {
            this.f4004c = 0;
            this.f4003b = null;
            this.f4013l = 0;
            this.f4014m = 0;
            this.f4015n = 0;
            this.f4016o = 0;
            this.f4017p = 0;
        }

        public void d(boolean z10, int i10, boolean z11) {
            boolean z12;
            ConstraintWidget constraintWidget;
            int i11;
            char c10;
            float f10;
            float f11;
            int i12;
            int i13;
            int i14 = this.f4016o;
            for (int i15 = 0; i15 < i14 && this.f4015n + i15 < e.this.f4001y1; i15++) {
                ConstraintWidget constraintWidget2 = e.this.f4000x1[this.f4015n + i15];
                if (constraintWidget2 != null) {
                    constraintWidget2.u0();
                }
            }
            if (i14 != 0 && this.f4003b != null) {
                if (z11 && i10 == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                int i16 = -1;
                int i17 = -1;
                for (int i18 = 0; i18 < i14; i18++) {
                    if (z10) {
                        i13 = (i14 - 1) - i18;
                    } else {
                        i13 = i18;
                    }
                    if (this.f4015n + i13 >= e.this.f4001y1) {
                        break;
                    }
                    ConstraintWidget constraintWidget3 = e.this.f4000x1[this.f4015n + i13];
                    if (constraintWidget3 != null && constraintWidget3.V() == 0) {
                        if (i16 == -1) {
                            i16 = i18;
                        }
                        i17 = i18;
                    }
                }
                ConstraintWidget constraintWidget4 = null;
                if (this.f4002a == 0) {
                    ConstraintWidget constraintWidget5 = this.f4003b;
                    constraintWidget5.e1(e.this.f3978b1);
                    int i19 = this.f4010i;
                    if (i10 > 0) {
                        i19 += e.this.f3990n1;
                    }
                    constraintWidget5.P.a(this.f4006e, i19);
                    if (z11) {
                        constraintWidget5.R.a(this.f4008g, this.f4012k);
                    }
                    if (i10 > 0) {
                        this.f4006e.f3796d.R.a(constraintWidget5.P, 0);
                    }
                    char c11 = 3;
                    if (e.this.f3992p1 == 3 && !constraintWidget5.Z()) {
                        for (int i20 = 0; i20 < i14; i20++) {
                            if (z10) {
                                i12 = (i14 - 1) - i20;
                            } else {
                                i12 = i20;
                            }
                            if (this.f4015n + i12 >= e.this.f4001y1) {
                                break;
                            }
                            constraintWidget = e.this.f4000x1[this.f4015n + i12];
                            if (constraintWidget.Z()) {
                                break;
                            }
                        }
                    }
                    constraintWidget = constraintWidget5;
                    int i21 = 0;
                    while (i21 < i14) {
                        if (z10) {
                            i11 = (i14 - 1) - i21;
                        } else {
                            i11 = i21;
                        }
                        if (this.f4015n + i11 < e.this.f4001y1) {
                            ConstraintWidget constraintWidget6 = e.this.f4000x1[this.f4015n + i11];
                            if (constraintWidget6 == null) {
                                constraintWidget6 = constraintWidget4;
                                c10 = c11;
                            } else {
                                if (i21 == 0) {
                                    constraintWidget6.k(constraintWidget6.O, this.f4005d, this.f4009h);
                                }
                                if (i11 == 0) {
                                    int i22 = e.this.f3977a1;
                                    float f12 = e.this.f3983g1;
                                    if (z10) {
                                        f12 = 1.0f - f12;
                                    }
                                    if (this.f4015n == 0 && e.this.f3979c1 != -1) {
                                        i22 = e.this.f3979c1;
                                        if (z10) {
                                            f11 = e.this.f3985i1;
                                            f10 = 1.0f - f11;
                                            f12 = f10;
                                        } else {
                                            f10 = e.this.f3985i1;
                                            f12 = f10;
                                        }
                                    } else if (z11 && e.this.f3981e1 != -1) {
                                        i22 = e.this.f3981e1;
                                        if (z10) {
                                            f11 = e.this.f3987k1;
                                            f10 = 1.0f - f11;
                                            f12 = f10;
                                        } else {
                                            f10 = e.this.f3987k1;
                                            f12 = f10;
                                        }
                                    }
                                    constraintWidget6.N0(i22);
                                    constraintWidget6.M0(f12);
                                }
                                if (i21 == i14 - 1) {
                                    constraintWidget6.k(constraintWidget6.Q, this.f4007f, this.f4011j);
                                }
                                if (constraintWidget4 != null) {
                                    constraintWidget6.O.a(constraintWidget4.Q, e.this.f3989m1);
                                    if (i21 == i16) {
                                        constraintWidget6.O.u(this.f4009h);
                                    }
                                    constraintWidget4.Q.a(constraintWidget6.O, 0);
                                    if (i21 == i17 + 1) {
                                        constraintWidget4.Q.u(this.f4011j);
                                    }
                                }
                                if (constraintWidget6 != constraintWidget5) {
                                    c10 = 3;
                                    if (e.this.f3992p1 != 3 || !constraintWidget.Z() || constraintWidget6 == constraintWidget || !constraintWidget6.Z()) {
                                        int i23 = e.this.f3992p1;
                                        if (i23 != 0) {
                                            if (i23 != 1) {
                                                if (z12) {
                                                    constraintWidget6.P.a(this.f4006e, this.f4010i);
                                                    constraintWidget6.R.a(this.f4008g, this.f4012k);
                                                } else {
                                                    constraintWidget6.P.a(constraintWidget5.P, 0);
                                                    constraintWidget6.R.a(constraintWidget5.R, 0);
                                                }
                                            } else {
                                                constraintWidget6.R.a(constraintWidget5.R, 0);
                                            }
                                        } else {
                                            constraintWidget6.P.a(constraintWidget5.P, 0);
                                        }
                                    } else {
                                        constraintWidget6.S.a(constraintWidget.S, 0);
                                    }
                                } else {
                                    c10 = 3;
                                }
                            }
                            i21++;
                            c11 = c10;
                            constraintWidget4 = constraintWidget6;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                ConstraintWidget constraintWidget7 = this.f4003b;
                constraintWidget7.N0(e.this.f3977a1);
                int i24 = this.f4009h;
                if (i10 > 0) {
                    i24 += e.this.f3989m1;
                }
                if (z10) {
                    constraintWidget7.Q.a(this.f4007f, i24);
                    if (z11) {
                        constraintWidget7.O.a(this.f4005d, this.f4011j);
                    }
                    if (i10 > 0) {
                        this.f4007f.f3796d.O.a(constraintWidget7.Q, 0);
                    }
                } else {
                    constraintWidget7.O.a(this.f4005d, i24);
                    if (z11) {
                        constraintWidget7.Q.a(this.f4007f, this.f4011j);
                    }
                    if (i10 > 0) {
                        this.f4005d.f3796d.Q.a(constraintWidget7.O, 0);
                    }
                }
                for (int i25 = 0; i25 < i14 && this.f4015n + i25 < e.this.f4001y1; i25++) {
                    ConstraintWidget constraintWidget8 = e.this.f4000x1[this.f4015n + i25];
                    if (constraintWidget8 != null) {
                        if (i25 == 0) {
                            constraintWidget8.k(constraintWidget8.P, this.f4006e, this.f4010i);
                            int i26 = e.this.f3978b1;
                            float f13 = e.this.f3984h1;
                            if (this.f4015n == 0 && e.this.f3980d1 != -1) {
                                i26 = e.this.f3980d1;
                                f13 = e.this.f3986j1;
                            } else if (z11 && e.this.f3982f1 != -1) {
                                i26 = e.this.f3982f1;
                                f13 = e.this.f3988l1;
                            }
                            constraintWidget8.e1(i26);
                            constraintWidget8.d1(f13);
                        }
                        if (i25 == i14 - 1) {
                            constraintWidget8.k(constraintWidget8.R, this.f4008g, this.f4012k);
                        }
                        if (constraintWidget4 != null) {
                            constraintWidget8.P.a(constraintWidget4.R, e.this.f3990n1);
                            if (i25 == i16) {
                                constraintWidget8.P.u(this.f4010i);
                            }
                            constraintWidget4.R.a(constraintWidget8.P, 0);
                            if (i25 == i17 + 1) {
                                constraintWidget4.R.u(this.f4012k);
                            }
                        }
                        if (constraintWidget8 != constraintWidget7) {
                            if (z10) {
                                int i27 = e.this.f3991o1;
                                if (i27 != 0) {
                                    if (i27 != 1) {
                                        if (i27 == 2) {
                                            constraintWidget8.O.a(constraintWidget7.O, 0);
                                            constraintWidget8.Q.a(constraintWidget7.Q, 0);
                                        }
                                    } else {
                                        constraintWidget8.O.a(constraintWidget7.O, 0);
                                    }
                                } else {
                                    constraintWidget8.Q.a(constraintWidget7.Q, 0);
                                }
                            } else {
                                int i28 = e.this.f3991o1;
                                if (i28 != 0) {
                                    if (i28 != 1) {
                                        if (i28 == 2) {
                                            if (z12) {
                                                constraintWidget8.O.a(this.f4005d, this.f4009h);
                                                constraintWidget8.Q.a(this.f4007f, this.f4011j);
                                            } else {
                                                constraintWidget8.O.a(constraintWidget7.O, 0);
                                                constraintWidget8.Q.a(constraintWidget7.Q, 0);
                                            }
                                        }
                                    } else {
                                        constraintWidget8.Q.a(constraintWidget7.Q, 0);
                                    }
                                } else {
                                    constraintWidget8.O.a(constraintWidget7.O, 0);
                                }
                                constraintWidget4 = constraintWidget8;
                            }
                        }
                        constraintWidget4 = constraintWidget8;
                    }
                }
            }
        }

        public int e() {
            if (this.f4002a == 1) {
                return this.f4014m - e.this.f3990n1;
            }
            return this.f4014m;
        }

        public int f() {
            if (this.f4002a == 0) {
                return this.f4013l - e.this.f3989m1;
            }
            return this.f4013l;
        }

        public void g(int i10) {
            int i11 = this.f4017p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f4016o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.f4015n + i14 < e.this.f4001y1; i14++) {
                ConstraintWidget constraintWidget = e.this.f4000x1[this.f4015n + i14];
                if (this.f4002a == 0) {
                    if (constraintWidget != null && constraintWidget.A() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3847w == 0) {
                        e.this.D1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i13, constraintWidget.T(), constraintWidget.x());
                    }
                } else if (constraintWidget != null && constraintWidget.T() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3849x == 0) {
                    e.this.D1(constraintWidget, constraintWidget.A(), constraintWidget.W(), ConstraintWidget.DimensionBehaviour.FIXED, i13);
                }
            }
            h();
        }

        public void i(int i10) {
            this.f4015n = i10;
        }

        public void j(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11, int i12, int i13, int i14, int i15) {
            this.f4002a = i10;
            this.f4005d = constraintAnchor;
            this.f4006e = constraintAnchor2;
            this.f4007f = constraintAnchor3;
            this.f4008g = constraintAnchor4;
            this.f4009h = i11;
            this.f4010i = i12;
            this.f4011j = i13;
            this.f4012k = i14;
            this.f4018q = i15;
        }
    }

    private void j2(boolean z10) {
        ConstraintWidget constraintWidget;
        float f10;
        int i10;
        if (this.f3999w1 != null && this.f3998v1 != null && this.f3997u1 != null) {
            for (int i11 = 0; i11 < this.f4001y1; i11++) {
                this.f4000x1[i11].u0();
            }
            int[] iArr = this.f3999w1;
            int i12 = iArr[0];
            int i13 = iArr[1];
            float f11 = this.f3983g1;
            ConstraintWidget constraintWidget2 = null;
            int i14 = 0;
            while (i14 < i12) {
                if (z10) {
                    i10 = (i12 - i14) - 1;
                    f10 = 1.0f - this.f3983g1;
                } else {
                    f10 = f11;
                    i10 = i14;
                }
                ConstraintWidget constraintWidget3 = this.f3998v1[i10];
                if (constraintWidget3 != null && constraintWidget3.V() != 8) {
                    if (i14 == 0) {
                        constraintWidget3.k(constraintWidget3.O, this.O, z1());
                        constraintWidget3.N0(this.f3977a1);
                        constraintWidget3.M0(f10);
                    }
                    if (i14 == i12 - 1) {
                        constraintWidget3.k(constraintWidget3.Q, this.Q, A1());
                    }
                    if (i14 > 0 && constraintWidget2 != null) {
                        constraintWidget3.k(constraintWidget3.O, constraintWidget2.Q, this.f3989m1);
                        constraintWidget2.k(constraintWidget2.Q, constraintWidget3.O, 0);
                    }
                    constraintWidget2 = constraintWidget3;
                }
                i14++;
                f11 = f10;
            }
            for (int i15 = 0; i15 < i13; i15++) {
                ConstraintWidget constraintWidget4 = this.f3997u1[i15];
                if (constraintWidget4 != null && constraintWidget4.V() != 8) {
                    if (i15 == 0) {
                        constraintWidget4.k(constraintWidget4.P, this.P, B1());
                        constraintWidget4.e1(this.f3978b1);
                        constraintWidget4.d1(this.f3984h1);
                    }
                    if (i15 == i13 - 1) {
                        constraintWidget4.k(constraintWidget4.R, this.R, y1());
                    }
                    if (i15 > 0 && constraintWidget2 != null) {
                        constraintWidget4.k(constraintWidget4.P, constraintWidget2.R, this.f3990n1);
                        constraintWidget2.k(constraintWidget2.R, constraintWidget4.P, 0);
                    }
                    constraintWidget2 = constraintWidget4;
                }
            }
            for (int i16 = 0; i16 < i12; i16++) {
                for (int i17 = 0; i17 < i13; i17++) {
                    int i18 = (i17 * i12) + i16;
                    if (this.f3995s1 == 1) {
                        i18 = (i16 * i13) + i17;
                    }
                    ConstraintWidget[] constraintWidgetArr = this.f4000x1;
                    if (i18 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i18]) != null && constraintWidget.V() != 8) {
                        ConstraintWidget constraintWidget5 = this.f3998v1[i16];
                        ConstraintWidget constraintWidget6 = this.f3997u1[i17];
                        if (constraintWidget != constraintWidget5) {
                            constraintWidget.k(constraintWidget.O, constraintWidget5.O, 0);
                            constraintWidget.k(constraintWidget.Q, constraintWidget5.Q, 0);
                        }
                        if (constraintWidget != constraintWidget6) {
                            constraintWidget.k(constraintWidget.P, constraintWidget6.P, 0);
                            constraintWidget.k(constraintWidget.R, constraintWidget6.R, 0);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int k2(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.T() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f3849x;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.E * i10);
                if (i12 != constraintWidget.x()) {
                    constraintWidget.Y0(true);
                    D1(constraintWidget, constraintWidget.A(), constraintWidget.W(), ConstraintWidget.DimensionBehaviour.FIXED, i12);
                }
                return i12;
            } else if (i11 == 1) {
                return constraintWidget.x();
            } else {
                if (i11 == 3) {
                    return (int) ((constraintWidget.W() * constraintWidget.f3810d0) + 0.5f);
                }
            }
        }
        return constraintWidget.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int l2(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.A() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f3847w;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.B * i10);
                if (i12 != constraintWidget.W()) {
                    constraintWidget.Y0(true);
                    D1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i12, constraintWidget.T(), constraintWidget.x());
                }
                return i12;
            } else if (i11 == 1) {
                return constraintWidget.W();
            } else {
                if (i11 == 3) {
                    return (int) ((constraintWidget.x() * constraintWidget.f3810d0) + 0.5f);
                }
            }
        }
        return constraintWidget.W();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m2(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.e.m2(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    private void n2(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        boolean z10;
        int i14;
        boolean z11;
        int i15;
        ConstraintAnchor constraintAnchor;
        int A1;
        ConstraintAnchor constraintAnchor2;
        int y12;
        boolean z12;
        int i16;
        if (i10 == 0) {
            return;
        }
        this.f3996t1.clear();
        a aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
        this.f3996t1.add(aVar);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i18];
                int l22 = l2(constraintWidget, i12);
                if (constraintWidget.A() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                if ((i17 == i12 || this.f3989m1 + i17 + l22 > i12) && aVar.f4003b != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12 && i18 > 0 && (i16 = this.f3994r1) > 0 && i18 % i16 == 0) {
                    z12 = true;
                }
                if (z12) {
                    aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                    aVar.i(i18);
                    this.f3996t1.add(aVar);
                } else if (i18 > 0) {
                    i17 += this.f3989m1 + l22;
                    aVar.b(constraintWidget);
                    i18++;
                    i13 = i19;
                }
                i17 = l22;
                aVar.b(constraintWidget);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i21];
                int k22 = k2(constraintWidget2, i12);
                if (constraintWidget2.T() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                if ((i20 == i12 || this.f3990n1 + i20 + k22 > i12) && aVar.f4003b != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && i21 > 0 && (i14 = this.f3994r1) > 0 && i21 % i14 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                    aVar.i(i21);
                    this.f3996t1.add(aVar);
                } else if (i21 > 0) {
                    i20 += this.f3990n1 + k22;
                    aVar.b(constraintWidget2);
                    i21++;
                    i13 = i22;
                }
                i20 = k22;
                aVar.b(constraintWidget2);
                i21++;
                i13 = i22;
            }
        }
        int size = this.f3996t1.size();
        ConstraintAnchor constraintAnchor3 = this.O;
        ConstraintAnchor constraintAnchor4 = this.P;
        ConstraintAnchor constraintAnchor5 = this.Q;
        ConstraintAnchor constraintAnchor6 = this.R;
        int z13 = z1();
        int B1 = B1();
        int A12 = A1();
        int y13 = y1();
        ConstraintWidget.DimensionBehaviour A = A();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (A != dimensionBehaviour && T() != dimensionBehaviour) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (i13 > 0 && z11) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = this.f3996t1.get(i23);
                if (i11 == 0) {
                    aVar2.g(i12 - aVar2.f());
                } else {
                    aVar2.g(i12 - aVar2.e());
                }
            }
        }
        int i24 = B1;
        int i25 = A12;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = z13;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i30 = y13;
        while (i28 < size) {
            a aVar3 = this.f3996t1.get(i28);
            if (i11 == 0) {
                if (i28 < size - 1) {
                    constraintAnchor2 = this.f3996t1.get(i28 + 1).f4003b.P;
                    y12 = 0;
                } else {
                    constraintAnchor2 = this.R;
                    y12 = y1();
                }
                ConstraintAnchor constraintAnchor9 = aVar3.f4003b.R;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i31 = i26;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i32 = i27;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i15 = i28;
                aVar3.j(i11, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i29, i24, i25, y12, i12);
                int max = Math.max(i32, aVar3.f());
                i26 = i31 + aVar3.e();
                if (i15 > 0) {
                    i26 += this.f3990n1;
                }
                constraintAnchor8 = constraintAnchor11;
                i27 = max;
                i24 = 0;
                constraintAnchor7 = constraintAnchor9;
                constraintAnchor = constraintAnchor14;
                int i33 = y12;
                constraintAnchor6 = constraintAnchor2;
                i30 = i33;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i34 = i26;
                int i35 = i27;
                i15 = i28;
                if (i15 < size - 1) {
                    constraintAnchor = this.f3996t1.get(i15 + 1).f4003b.O;
                    A1 = 0;
                } else {
                    constraintAnchor = this.Q;
                    A1 = A1();
                }
                ConstraintAnchor constraintAnchor16 = aVar3.f4003b.Q;
                aVar3.j(i11, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i29, i24, A1, i30, i12);
                i27 = i35 + aVar3.f();
                int max2 = Math.max(i34, aVar3.e());
                if (i15 > 0) {
                    i27 += this.f3989m1;
                }
                i26 = max2;
                i29 = 0;
                i25 = A1;
                constraintAnchor8 = constraintAnchor16;
            }
            i28 = i15 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = i27;
        iArr[1] = i26;
    }

    private void o2(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        boolean z10;
        int i14;
        boolean z11;
        int i15;
        ConstraintAnchor constraintAnchor;
        int A1;
        ConstraintAnchor constraintAnchor2;
        int y12;
        boolean z12;
        int i16;
        if (i10 == 0) {
            return;
        }
        this.f3996t1.clear();
        a aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
        this.f3996t1.add(aVar);
        if (i11 == 0) {
            int i17 = 0;
            i13 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i10) {
                int i20 = i17 + 1;
                ConstraintWidget constraintWidget = constraintWidgetArr[i19];
                int l22 = l2(constraintWidget, i12);
                if (constraintWidget.A() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i21 = i13;
                if ((i18 == i12 || this.f3989m1 + i18 + l22 > i12) && aVar.f4003b != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12 && i19 > 0 && (i16 = this.f3994r1) > 0 && i20 > i16) {
                    z12 = true;
                }
                if (z12) {
                    aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                    aVar.i(i19);
                    this.f3996t1.add(aVar);
                    i17 = i20;
                    i18 = l22;
                } else {
                    if (i19 > 0) {
                        i18 += this.f3989m1 + l22;
                    } else {
                        i18 = l22;
                    }
                    i17 = 0;
                }
                aVar.b(constraintWidget);
                i19++;
                i13 = i21;
            }
        } else {
            int i22 = 0;
            i13 = 0;
            int i23 = 0;
            while (i23 < i10) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i23];
                int k22 = k2(constraintWidget2, i12);
                if (constraintWidget2.T() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i24 = i13;
                if ((i22 == i12 || this.f3990n1 + i22 + k22 > i12) && aVar.f4003b != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && i23 > 0 && (i14 = this.f3994r1) > 0 && i14 < 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                    aVar.i(i23);
                    this.f3996t1.add(aVar);
                } else if (i23 > 0) {
                    i22 += this.f3990n1 + k22;
                    aVar.b(constraintWidget2);
                    i23++;
                    i13 = i24;
                }
                i22 = k22;
                aVar.b(constraintWidget2);
                i23++;
                i13 = i24;
            }
        }
        int size = this.f3996t1.size();
        ConstraintAnchor constraintAnchor3 = this.O;
        ConstraintAnchor constraintAnchor4 = this.P;
        ConstraintAnchor constraintAnchor5 = this.Q;
        ConstraintAnchor constraintAnchor6 = this.R;
        int z13 = z1();
        int B1 = B1();
        int A12 = A1();
        int y13 = y1();
        ConstraintWidget.DimensionBehaviour A = A();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (A != dimensionBehaviour && T() != dimensionBehaviour) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (i13 > 0 && z11) {
            for (int i25 = 0; i25 < size; i25++) {
                a aVar2 = this.f3996t1.get(i25);
                if (i11 == 0) {
                    aVar2.g(i12 - aVar2.f());
                } else {
                    aVar2.g(i12 - aVar2.e());
                }
            }
        }
        int i26 = B1;
        int i27 = A12;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        int i31 = z13;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i32 = y13;
        while (i30 < size) {
            a aVar3 = this.f3996t1.get(i30);
            if (i11 == 0) {
                if (i30 < size - 1) {
                    constraintAnchor2 = this.f3996t1.get(i30 + 1).f4003b.P;
                    y12 = 0;
                } else {
                    constraintAnchor2 = this.R;
                    y12 = y1();
                }
                ConstraintAnchor constraintAnchor9 = aVar3.f4003b.R;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i33 = i28;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i34 = i29;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i15 = i30;
                aVar3.j(i11, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i31, i26, i27, y12, i12);
                int max = Math.max(i34, aVar3.f());
                i28 = i33 + aVar3.e();
                if (i15 > 0) {
                    i28 += this.f3990n1;
                }
                constraintAnchor8 = constraintAnchor11;
                i29 = max;
                i26 = 0;
                constraintAnchor7 = constraintAnchor9;
                constraintAnchor = constraintAnchor14;
                int i35 = y12;
                constraintAnchor6 = constraintAnchor2;
                i32 = i35;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i36 = i28;
                int i37 = i29;
                i15 = i30;
                if (i15 < size - 1) {
                    constraintAnchor = this.f3996t1.get(i15 + 1).f4003b.O;
                    A1 = 0;
                } else {
                    constraintAnchor = this.Q;
                    A1 = A1();
                }
                ConstraintAnchor constraintAnchor16 = aVar3.f4003b.Q;
                aVar3.j(i11, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i31, i26, A1, i32, i12);
                i29 = i37 + aVar3.f();
                int max2 = Math.max(i36, aVar3.e());
                if (i15 > 0) {
                    i29 += this.f3989m1;
                }
                i28 = max2;
                i31 = 0;
                i27 = A1;
                constraintAnchor8 = constraintAnchor16;
            }
            i30 = i15 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = i29;
        iArr[1] = i28;
    }

    private void p2(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.f3996t1.size() == 0) {
            aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
            this.f3996t1.add(aVar);
        } else {
            a aVar2 = this.f3996t1.get(0);
            aVar2.c();
            aVar = aVar2;
            aVar.j(i11, this.O, this.P, this.Q, this.R, z1(), B1(), A1(), y1(), i12);
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.b(constraintWidgetArr[i13]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void A2(float f10) {
        this.f3988l1 = f10;
    }

    public void B2(int i10) {
        this.f3982f1 = i10;
    }

    @Override // androidx.constraintlayout.core.widgets.h
    public void C1(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int[] iArr;
        boolean z10;
        if (this.M0 > 0 && !E1()) {
            H1(0, 0);
            G1(false);
            return;
        }
        int z12 = z1();
        int A1 = A1();
        int B1 = B1();
        int y12 = y1();
        int[] iArr2 = new int[2];
        int i16 = (i11 - z12) - A1;
        int i17 = this.f3995s1;
        if (i17 == 1) {
            i16 = (i13 - B1) - y12;
        }
        int i18 = i16;
        if (i17 == 0) {
            if (this.f3977a1 == -1) {
                this.f3977a1 = 0;
            }
            if (this.f3978b1 == -1) {
                this.f3978b1 = 0;
            }
        } else {
            if (this.f3977a1 == -1) {
                this.f3977a1 = 0;
            }
            if (this.f3978b1 == -1) {
                this.f3978b1 = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr = this.L0;
        int i19 = 0;
        int i20 = 0;
        while (true) {
            i14 = this.M0;
            if (i19 >= i14) {
                break;
            }
            if (this.L0[i19].V() == 8) {
                i20++;
            }
            i19++;
        }
        if (i20 > 0) {
            constraintWidgetArr = new ConstraintWidget[i14 - i20];
            int i21 = 0;
            for (int i22 = 0; i22 < this.M0; i22++) {
                ConstraintWidget constraintWidget = this.L0[i22];
                if (constraintWidget.V() != 8) {
                    constraintWidgetArr[i21] = constraintWidget;
                    i21++;
                }
            }
            i15 = i21;
        } else {
            i15 = i14;
        }
        this.f4000x1 = constraintWidgetArr;
        this.f4001y1 = i15;
        int i23 = this.f3993q1;
        if (i23 != 0) {
            if (i23 != 1) {
                if (i23 != 2) {
                    if (i23 != 3) {
                        z10 = true;
                        iArr = iArr2;
                    } else {
                        z10 = true;
                        iArr = iArr2;
                        o2(constraintWidgetArr, i15, this.f3995s1, i18, iArr2);
                    }
                } else {
                    z10 = true;
                    iArr = iArr2;
                    m2(constraintWidgetArr, i15, this.f3995s1, i18, iArr2);
                }
            } else {
                z10 = true;
                iArr = iArr2;
                n2(constraintWidgetArr, i15, this.f3995s1, i18, iArr2);
            }
        } else {
            iArr = iArr2;
            z10 = true;
            p2(constraintWidgetArr, i15, this.f3995s1, i18, iArr2);
        }
        int i24 = iArr[0] + z12 + A1;
        int i25 = iArr[z10 ? 1 : 0] + B1 + y12;
        if (i10 == 1073741824) {
            i24 = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            i24 = Math.min(i24, i11);
        } else if (i10 != 0) {
            i24 = 0;
        }
        if (i12 == 1073741824) {
            i25 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            i25 = Math.min(i25, i13);
        } else if (i12 != 0) {
            i25 = 0;
        }
        H1(i24, i25);
        k1(i24);
        L0(i25);
        if (this.M0 <= 0) {
            z10 = false;
        }
        G1(z10);
    }

    public void C2(int i10) {
        this.f3994r1 = i10;
    }

    public void D2(int i10) {
        this.f3995s1 = i10;
    }

    public void E2(int i10) {
        this.f3992p1 = i10;
    }

    public void F2(float f10) {
        this.f3984h1 = f10;
    }

    public void G2(int i10) {
        this.f3990n1 = i10;
    }

    public void H2(int i10) {
        this.f3978b1 = i10;
    }

    public void I2(int i10) {
        this.f3993q1 = i10;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.d dVar, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        super.g(dVar, z10);
        if (K() != null && ((d) K()).P1()) {
            z11 = true;
        } else {
            z11 = false;
        }
        int i10 = this.f3993q1;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        int size = this.f3996t1.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            a aVar = this.f3996t1.get(i11);
                            if (i11 == size - 1) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            aVar.d(z11, i11, z13);
                        }
                    }
                } else {
                    j2(z11);
                }
            } else {
                int size2 = this.f3996t1.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    a aVar2 = this.f3996t1.get(i12);
                    if (i12 == size2 - 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    aVar2.d(z11, i12, z12);
                }
            }
        } else if (this.f3996t1.size() > 0) {
            this.f3996t1.get(0).d(z11, 0, true);
        }
        G1(false);
    }

    public void q2(float f10) {
        this.f3985i1 = f10;
    }

    public void r2(int i10) {
        this.f3979c1 = i10;
    }

    public void s2(float f10) {
        this.f3986j1 = f10;
    }

    public void t2(int i10) {
        this.f3980d1 = i10;
    }

    public void u2(int i10) {
        this.f3991o1 = i10;
    }

    public void v2(float f10) {
        this.f3983g1 = f10;
    }

    public void w2(int i10) {
        this.f3989m1 = i10;
    }

    public void x2(int i10) {
        this.f3977a1 = i10;
    }

    public void y2(float f10) {
        this.f3987k1 = f10;
    }

    public void z2(int i10) {
        this.f3981e1 = i10;
    }
}
