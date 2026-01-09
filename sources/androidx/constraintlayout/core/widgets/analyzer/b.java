package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
/* compiled from: BasicMeasure.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<ConstraintWidget> f3880a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private a f3881b = new a();

    /* renamed from: c  reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.d f3882c;

    /* compiled from: BasicMeasure.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: k  reason: collision with root package name */
        public static int f3883k = 0;

        /* renamed from: l  reason: collision with root package name */
        public static int f3884l = 1;

        /* renamed from: m  reason: collision with root package name */
        public static int f3885m = 2;

        /* renamed from: a  reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f3886a;

        /* renamed from: b  reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f3887b;

        /* renamed from: c  reason: collision with root package name */
        public int f3888c;

        /* renamed from: d  reason: collision with root package name */
        public int f3889d;

        /* renamed from: e  reason: collision with root package name */
        public int f3890e;

        /* renamed from: f  reason: collision with root package name */
        public int f3891f;

        /* renamed from: g  reason: collision with root package name */
        public int f3892g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f3893h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f3894i;

        /* renamed from: j  reason: collision with root package name */
        public int f3895j;
    }

    /* compiled from: BasicMeasure.java */
    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0041b {
        void a();

        void b(ConstraintWidget constraintWidget, a aVar);
    }

    public b(androidx.constraintlayout.core.widgets.d dVar) {
        this.f3882c = dVar;
    }

    private boolean a(InterfaceC0041b interfaceC0041b, ConstraintWidget constraintWidget, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        this.f3881b.f3886a = constraintWidget.A();
        this.f3881b.f3887b = constraintWidget.T();
        this.f3881b.f3888c = constraintWidget.W();
        this.f3881b.f3889d = constraintWidget.x();
        a aVar = this.f3881b;
        aVar.f3894i = false;
        aVar.f3895j = i10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f3886a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (aVar.f3887b == dimensionBehaviour2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && constraintWidget.f3810d0 > 0.0f) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z11 && constraintWidget.f3810d0 > 0.0f) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z12 && constraintWidget.f3851y[0] == 4) {
            aVar.f3886a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z13 && constraintWidget.f3851y[1] == 4) {
            aVar.f3887b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        interfaceC0041b.b(constraintWidget, aVar);
        constraintWidget.k1(this.f3881b.f3890e);
        constraintWidget.L0(this.f3881b.f3891f);
        constraintWidget.K0(this.f3881b.f3893h);
        constraintWidget.A0(this.f3881b.f3892g);
        a aVar2 = this.f3881b;
        aVar2.f3895j = a.f3883k;
        return aVar2.f3894i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
        if (r8 != r9) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0094, code lost:
        if (r5.f3810d0 <= 0.0f) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(androidx.constraintlayout.core.widgets.d r13) {
        /*
            r12 = this;
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r0 = r13.L0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.T1(r1)
            androidx.constraintlayout.core.widgets.analyzer.b$b r2 = r13.I1()
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r0) goto La4
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r5 = r13.L0
            java.lang.Object r5 = r5.get(r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.f
            if (r6 == 0) goto L22
            goto La0
        L22:
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.a
            if (r6 == 0) goto L28
            goto La0
        L28:
            boolean r6 = r5.l0()
            if (r6 == 0) goto L30
            goto La0
        L30:
            if (r1 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.k r6 = r5.f3811e
            if (r6 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.m r7 = r5.f3813f
            if (r7 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.f r6 = r6.f3873e
            boolean r6 = r6.f3866j
            if (r6 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.f r6 = r7.f3873e
            boolean r6 = r6.f3866j
            if (r6 == 0) goto L47
            goto La0
        L47:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = r5.u(r3)
            r7 = 1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = r5.u(r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r6 != r9) goto L60
            int r10 = r5.f3847w
            if (r10 == r7) goto L60
            if (r8 != r9) goto L60
            int r10 = r5.f3849x
            if (r10 == r7) goto L60
            r10 = r7
            goto L61
        L60:
            r10 = r3
        L61:
            if (r10 != 0) goto L97
            boolean r11 = r13.T1(r7)
            if (r11 == 0) goto L97
            boolean r11 = r5 instanceof androidx.constraintlayout.core.widgets.h
            if (r11 != 0) goto L97
            if (r6 != r9) goto L7c
            int r11 = r5.f3847w
            if (r11 != 0) goto L7c
            if (r8 == r9) goto L7c
            boolean r11 = r5.i0()
            if (r11 != 0) goto L7c
            r10 = r7
        L7c:
            if (r8 != r9) goto L8b
            int r11 = r5.f3849x
            if (r11 != 0) goto L8b
            if (r6 == r9) goto L8b
            boolean r11 = r5.i0()
            if (r11 != 0) goto L8b
            r10 = r7
        L8b:
            if (r6 == r9) goto L8f
            if (r8 != r9) goto L97
        L8f:
            float r6 = r5.f3810d0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L97
            goto L98
        L97:
            r7 = r10
        L98:
            if (r7 == 0) goto L9b
            goto La0
        L9b:
            int r6 = androidx.constraintlayout.core.widgets.analyzer.b.a.f3883k
            r12.a(r2, r5, r6)
        La0:
            int r4 = r4 + 1
            goto L12
        La4:
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.b.b(androidx.constraintlayout.core.widgets.d):void");
    }

    private void c(androidx.constraintlayout.core.widgets.d dVar, String str, int i10, int i11, int i12) {
        int I = dVar.I();
        int H = dVar.H();
        dVar.a1(0);
        dVar.Z0(0);
        dVar.k1(i11);
        dVar.L0(i12);
        dVar.a1(I);
        dVar.Z0(H);
        this.f3882c.X1(i10);
        this.f3882c.s1();
    }

    public long d(androidx.constraintlayout.core.widgets.d dVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i19;
        androidx.constraintlayout.core.widgets.d dVar2;
        int i20;
        boolean z13;
        boolean z14;
        boolean z15;
        int i21;
        int i22;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        b bVar = this;
        InterfaceC0041b I1 = dVar.I1();
        int size = dVar.L0.size();
        int W = dVar.W();
        int x10 = dVar.x();
        boolean b10 = androidx.constraintlayout.core.widgets.g.b(i10, 128);
        if (!b10 && !androidx.constraintlayout.core.widgets.g.b(i10, 64)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            for (int i23 = 0; i23 < size; i23++) {
                ConstraintWidget constraintWidget = dVar.L0.get(i23);
                ConstraintWidget.DimensionBehaviour A = constraintWidget.A();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (A == dimensionBehaviour) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (constraintWidget.T() == dimensionBehaviour) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (z19 && z20 && constraintWidget.v() > 0.0f) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                if ((constraintWidget.i0() && z21) || ((constraintWidget.k0() && z21) || (constraintWidget instanceof androidx.constraintlayout.core.widgets.h) || constraintWidget.i0() || constraintWidget.k0())) {
                    z10 = false;
                    break;
                }
            }
        }
        if (z10) {
            boolean z22 = androidx.constraintlayout.core.d.f3738r;
        }
        if ((i13 == 1073741824 && i15 == 1073741824) || b10) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z23 = z10 & z11;
        int i24 = 2;
        if (z23) {
            int min = Math.min(dVar.G(), i14);
            int min2 = Math.min(dVar.F(), i16);
            if (i13 == 1073741824 && dVar.W() != min) {
                dVar.k1(min);
                dVar.M1();
            }
            if (i15 == 1073741824 && dVar.x() != min2) {
                dVar.L0(min2);
                dVar.M1();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                z12 = dVar.F1(b10);
                i19 = 2;
            } else {
                boolean G1 = dVar.G1(b10);
                if (i13 == 1073741824) {
                    G1 &= dVar.H1(b10, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    z12 = dVar.H1(b10, 1) & G1;
                    i19++;
                } else {
                    z12 = G1;
                }
            }
            if (z12) {
                if (i13 == 1073741824) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (i15 == 1073741824) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                dVar.p1(z17, z18);
            }
        } else {
            z12 = false;
            i19 = 0;
        }
        if (!z12 || i19 != 2) {
            int J1 = dVar.J1();
            if (size > 0) {
                b(dVar);
            }
            e(dVar);
            int size2 = bVar.f3880a.size();
            if (size > 0) {
                c(dVar, "First pass", 0, W, x10);
            }
            if (size2 > 0) {
                ConstraintWidget.DimensionBehaviour A2 = dVar.A();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (A2 == dimensionBehaviour2) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (dVar.T() == dimensionBehaviour2) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                int max = Math.max(dVar.W(), bVar.f3882c.I());
                int max2 = Math.max(dVar.x(), bVar.f3882c.H());
                int i25 = 0;
                boolean z24 = false;
                while (i25 < size2) {
                    ConstraintWidget constraintWidget2 = bVar.f3880a.get(i25);
                    if (!(constraintWidget2 instanceof androidx.constraintlayout.core.widgets.h)) {
                        i22 = J1;
                    } else {
                        int W2 = constraintWidget2.W();
                        int x11 = constraintWidget2.x();
                        i22 = J1;
                        boolean a10 = bVar.a(I1, constraintWidget2, a.f3884l) | z24;
                        int W3 = constraintWidget2.W();
                        int x12 = constraintWidget2.x();
                        if (W3 != W2) {
                            constraintWidget2.k1(W3);
                            if (z13 && constraintWidget2.M() > max) {
                                max = Math.max(max, constraintWidget2.M() + constraintWidget2.o(ConstraintAnchor.Type.RIGHT).f());
                            }
                            z16 = true;
                        } else {
                            z16 = a10;
                        }
                        if (x12 != x11) {
                            constraintWidget2.L0(x12);
                            if (z14 && constraintWidget2.r() > max2) {
                                max2 = Math.max(max2, constraintWidget2.r() + constraintWidget2.o(ConstraintAnchor.Type.BOTTOM).f());
                            }
                            z16 = true;
                        }
                        z24 = z16 | ((androidx.constraintlayout.core.widgets.h) constraintWidget2).F1();
                    }
                    i25++;
                    J1 = i22;
                    i24 = 2;
                }
                int i26 = J1;
                int i27 = i24;
                int i28 = 0;
                while (i28 < i27) {
                    int i29 = 0;
                    while (i29 < size2) {
                        ConstraintWidget constraintWidget3 = bVar.f3880a.get(i29);
                        if (((constraintWidget3 instanceof t0.a) && !(constraintWidget3 instanceof androidx.constraintlayout.core.widgets.h)) || (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.f) || constraintWidget3.V() == 8 || ((z23 && constraintWidget3.f3811e.f3873e.f3866j && constraintWidget3.f3813f.f3873e.f3866j) || (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.h))) {
                            z15 = z23;
                            i21 = size2;
                        } else {
                            int W4 = constraintWidget3.W();
                            int x13 = constraintWidget3.x();
                            z15 = z23;
                            int p10 = constraintWidget3.p();
                            int i30 = a.f3884l;
                            i21 = size2;
                            if (i28 == 1) {
                                i30 = a.f3885m;
                            }
                            boolean a11 = bVar.a(I1, constraintWidget3, i30) | z24;
                            int W5 = constraintWidget3.W();
                            int x14 = constraintWidget3.x();
                            if (W5 != W4) {
                                constraintWidget3.k1(W5);
                                if (z13 && constraintWidget3.M() > max) {
                                    max = Math.max(max, constraintWidget3.M() + constraintWidget3.o(ConstraintAnchor.Type.RIGHT).f());
                                }
                                a11 = true;
                            }
                            if (x14 != x13) {
                                constraintWidget3.L0(x14);
                                if (z14 && constraintWidget3.r() > max2) {
                                    max2 = Math.max(max2, constraintWidget3.r() + constraintWidget3.o(ConstraintAnchor.Type.BOTTOM).f());
                                }
                                a11 = true;
                            }
                            if (constraintWidget3.Z() && p10 != constraintWidget3.p()) {
                                z24 = true;
                            } else {
                                z24 = a11;
                            }
                        }
                        i29++;
                        bVar = this;
                        z23 = z15;
                        size2 = i21;
                    }
                    boolean z25 = z23;
                    int i31 = size2;
                    if (!z24) {
                        break;
                    }
                    i28++;
                    c(dVar, "intermediate pass", i28, W, x10);
                    bVar = this;
                    z23 = z25;
                    size2 = i31;
                    i27 = 2;
                    z24 = false;
                }
                dVar2 = dVar;
                i20 = i26;
            } else {
                dVar2 = dVar;
                i20 = J1;
            }
            dVar2.W1(i20);
            return 0L;
        }
        return 0L;
    }

    public void e(androidx.constraintlayout.core.widgets.d dVar) {
        this.f3880a.clear();
        int size = dVar.L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = dVar.L0.get(i10);
            ConstraintWidget.DimensionBehaviour A = constraintWidget.A();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (A == dimensionBehaviour || constraintWidget.T() == dimensionBehaviour) {
                this.f3880a.add(constraintWidget);
            }
        }
        dVar.M1();
    }
}
