package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;
/* compiled from: LinearSystem.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: r  reason: collision with root package name */
    public static boolean f3738r = false;

    /* renamed from: s  reason: collision with root package name */
    public static boolean f3739s = true;

    /* renamed from: t  reason: collision with root package name */
    public static boolean f3740t = true;

    /* renamed from: u  reason: collision with root package name */
    public static boolean f3741u = true;

    /* renamed from: v  reason: collision with root package name */
    public static boolean f3742v = false;

    /* renamed from: w  reason: collision with root package name */
    private static int f3743w = 1000;

    /* renamed from: x  reason: collision with root package name */
    public static long f3744x;

    /* renamed from: y  reason: collision with root package name */
    public static long f3745y;

    /* renamed from: d  reason: collision with root package name */
    private a f3749d;

    /* renamed from: g  reason: collision with root package name */
    androidx.constraintlayout.core.b[] f3752g;

    /* renamed from: n  reason: collision with root package name */
    final c f3759n;

    /* renamed from: q  reason: collision with root package name */
    private a f3762q;

    /* renamed from: a  reason: collision with root package name */
    public boolean f3746a = false;

    /* renamed from: b  reason: collision with root package name */
    int f3747b = 0;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, SolverVariable> f3748c = null;

    /* renamed from: e  reason: collision with root package name */
    private int f3750e = 32;

    /* renamed from: f  reason: collision with root package name */
    private int f3751f = 32;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3753h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3754i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean[] f3755j = new boolean[32];

    /* renamed from: k  reason: collision with root package name */
    int f3756k = 1;

    /* renamed from: l  reason: collision with root package name */
    int f3757l = 0;

    /* renamed from: m  reason: collision with root package name */
    private int f3758m = 32;

    /* renamed from: o  reason: collision with root package name */
    private SolverVariable[] f3760o = new SolverVariable[f3743w];

    /* renamed from: p  reason: collision with root package name */
    private int f3761p = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearSystem.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(a aVar);

        SolverVariable b(d dVar, boolean[] zArr);

        void c(SolverVariable solverVariable);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearSystem.java */
    /* loaded from: classes.dex */
    public class b extends androidx.constraintlayout.core.b {
        public b(c cVar) {
            this.f3732e = new h(this, cVar);
        }
    }

    public d() {
        this.f3752g = null;
        this.f3752g = new androidx.constraintlayout.core.b[32];
        C();
        c cVar = new c();
        this.f3759n = cVar;
        this.f3749d = new g(cVar);
        if (f3742v) {
            this.f3762q = new b(cVar);
        } else {
            this.f3762q = new androidx.constraintlayout.core.b(cVar);
        }
    }

    private final int B(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f3756k; i10++) {
            this.f3755j[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 >= this.f3756k * 2) {
                return i11;
            }
            if (aVar.getKey() != null) {
                this.f3755j[aVar.getKey().f3701c] = true;
            }
            SolverVariable b10 = aVar.b(this, this.f3755j);
            if (b10 != null) {
                boolean[] zArr = this.f3755j;
                int i12 = b10.f3701c;
                if (zArr[i12]) {
                    return i11;
                }
                zArr[i12] = true;
            }
            if (b10 != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f3757l; i14++) {
                    androidx.constraintlayout.core.b bVar = this.f3752g[i14];
                    if (bVar.f3728a.f3708j != SolverVariable.Type.UNRESTRICTED && !bVar.f3733f && bVar.t(b10)) {
                        float j10 = bVar.f3732e.j(b10);
                        if (j10 < 0.0f) {
                            float f11 = (-bVar.f3729b) / j10;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    androidx.constraintlayout.core.b bVar2 = this.f3752g[i13];
                    bVar2.f3728a.f3702d = -1;
                    bVar2.x(b10);
                    SolverVariable solverVariable = bVar2.f3728a;
                    solverVariable.f3702d = i13;
                    solverVariable.h(this, bVar2);
                }
            } else {
                z11 = true;
            }
        }
        return i11;
    }

    private void C() {
        int i10 = 0;
        if (f3742v) {
            while (i10 < this.f3757l) {
                androidx.constraintlayout.core.b bVar = this.f3752g[i10];
                if (bVar != null) {
                    this.f3759n.f3734a.a(bVar);
                }
                this.f3752g[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f3757l) {
            androidx.constraintlayout.core.b bVar2 = this.f3752g[i10];
            if (bVar2 != null) {
                this.f3759n.f3735b.a(bVar2);
            }
            this.f3752g[i10] = null;
            i10++;
        }
    }

    private SolverVariable a(SolverVariable.Type type, String str) {
        SolverVariable b10 = this.f3759n.f3736c.b();
        if (b10 == null) {
            b10 = new SolverVariable(type, str);
            b10.g(type, str);
        } else {
            b10.e();
            b10.g(type, str);
        }
        int i10 = this.f3761p;
        int i11 = f3743w;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f3743w = i12;
            this.f3760o = (SolverVariable[]) Arrays.copyOf(this.f3760o, i12);
        }
        SolverVariable[] solverVariableArr = this.f3760o;
        int i13 = this.f3761p;
        this.f3761p = i13 + 1;
        solverVariableArr[i13] = b10;
        return b10;
    }

    private final void l(androidx.constraintlayout.core.b bVar) {
        int i10;
        if (f3740t && bVar.f3733f) {
            bVar.f3728a.f(this, bVar.f3729b);
        } else {
            androidx.constraintlayout.core.b[] bVarArr = this.f3752g;
            int i11 = this.f3757l;
            bVarArr[i11] = bVar;
            SolverVariable solverVariable = bVar.f3728a;
            solverVariable.f3702d = i11;
            this.f3757l = i11 + 1;
            solverVariable.h(this, bVar);
        }
        if (f3740t && this.f3746a) {
            int i12 = 0;
            while (i12 < this.f3757l) {
                if (this.f3752g[i12] == null) {
                    System.out.println("WTF");
                }
                androidx.constraintlayout.core.b bVar2 = this.f3752g[i12];
                if (bVar2 != null && bVar2.f3733f) {
                    bVar2.f3728a.f(this, bVar2.f3729b);
                    if (f3742v) {
                        this.f3759n.f3734a.a(bVar2);
                    } else {
                        this.f3759n.f3735b.a(bVar2);
                    }
                    this.f3752g[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f3757l;
                        if (i13 >= i10) {
                            break;
                        }
                        androidx.constraintlayout.core.b[] bVarArr2 = this.f3752g;
                        int i15 = i13 - 1;
                        androidx.constraintlayout.core.b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        SolverVariable solverVariable2 = bVar3.f3728a;
                        if (solverVariable2.f3702d == i13) {
                            solverVariable2.f3702d = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f3752g[i14] = null;
                    }
                    this.f3757l = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f3746a = false;
        }
    }

    private void n() {
        for (int i10 = 0; i10 < this.f3757l; i10++) {
            androidx.constraintlayout.core.b bVar = this.f3752g[i10];
            bVar.f3728a.f3704f = bVar.f3729b;
        }
    }

    public static androidx.constraintlayout.core.b s(d dVar, SolverVariable solverVariable, SolverVariable solverVariable2, float f10) {
        return dVar.r().j(solverVariable, solverVariable2, f10);
    }

    private int u(a aVar) {
        boolean z10;
        int i10 = 0;
        while (true) {
            if (i10 < this.f3757l) {
                androidx.constraintlayout.core.b bVar = this.f3752g[i10];
                if (bVar.f3728a.f3708j != SolverVariable.Type.UNRESTRICTED && bVar.f3729b < 0.0f) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                i11++;
                float f10 = Float.MAX_VALUE;
                int i12 = -1;
                int i13 = -1;
                int i14 = 0;
                for (int i15 = 0; i15 < this.f3757l; i15++) {
                    androidx.constraintlayout.core.b bVar2 = this.f3752g[i15];
                    if (bVar2.f3728a.f3708j != SolverVariable.Type.UNRESTRICTED && !bVar2.f3733f && bVar2.f3729b < 0.0f) {
                        int i16 = 9;
                        if (f3741u) {
                            int f11 = bVar2.f3732e.f();
                            int i17 = 0;
                            while (i17 < f11) {
                                SolverVariable b10 = bVar2.f3732e.b(i17);
                                float j10 = bVar2.f3732e.j(b10);
                                if (j10 > 0.0f) {
                                    int i18 = 0;
                                    while (i18 < i16) {
                                        float f12 = b10.f3706h[i18] / j10;
                                        if ((f12 < f10 && i18 == i14) || i18 > i14) {
                                            i13 = b10.f3701c;
                                            i14 = i18;
                                            i12 = i15;
                                            f10 = f12;
                                        }
                                        i18++;
                                        i16 = 9;
                                    }
                                }
                                i17++;
                                i16 = 9;
                            }
                        } else {
                            for (int i19 = 1; i19 < this.f3756k; i19++) {
                                SolverVariable solverVariable = this.f3759n.f3737d[i19];
                                float j11 = bVar2.f3732e.j(solverVariable);
                                if (j11 > 0.0f) {
                                    for (int i20 = 0; i20 < 9; i20++) {
                                        float f13 = solverVariable.f3706h[i20] / j11;
                                        if ((f13 < f10 && i20 == i14) || i20 > i14) {
                                            i13 = i19;
                                            i12 = i15;
                                            i14 = i20;
                                            f10 = f13;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (i12 != -1) {
                    androidx.constraintlayout.core.b bVar3 = this.f3752g[i12];
                    bVar3.f3728a.f3702d = -1;
                    bVar3.x(this.f3759n.f3737d[i13]);
                    SolverVariable solverVariable2 = bVar3.f3728a;
                    solverVariable2.f3702d = i12;
                    solverVariable2.h(this, bVar3);
                } else {
                    z11 = true;
                }
                if (i11 > this.f3756k / 2) {
                    z11 = true;
                }
            }
            return i11;
        }
        return 0;
    }

    public static q0.a w() {
        return null;
    }

    private void y() {
        int i10 = this.f3750e * 2;
        this.f3750e = i10;
        this.f3752g = (androidx.constraintlayout.core.b[]) Arrays.copyOf(this.f3752g, i10);
        c cVar = this.f3759n;
        cVar.f3737d = (SolverVariable[]) Arrays.copyOf(cVar.f3737d, this.f3750e);
        int i11 = this.f3750e;
        this.f3755j = new boolean[i11];
        this.f3751f = i11;
        this.f3758m = i11;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f3759n;
            SolverVariable[] solverVariableArr = cVar.f3737d;
            if (i10 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i10];
            if (solverVariable != null) {
                solverVariable.e();
            }
            i10++;
        }
        cVar.f3736c.c(this.f3760o, this.f3761p);
        this.f3761p = 0;
        Arrays.fill(this.f3759n.f3737d, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f3748c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f3747b = 0;
        this.f3749d.clear();
        this.f3756k = 1;
        for (int i11 = 0; i11 < this.f3757l; i11++) {
            androidx.constraintlayout.core.b bVar = this.f3752g[i11];
            if (bVar != null) {
                bVar.f3730c = false;
            }
        }
        C();
        this.f3757l = 0;
        if (f3742v) {
            this.f3762q = new b(this.f3759n);
        } else {
            this.f3762q = new androidx.constraintlayout.core.b(this.f3759n);
        }
    }

    public void b(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f10, int i10) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable q10 = q(constraintWidget.o(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable q11 = q(constraintWidget.o(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable q12 = q(constraintWidget.o(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable q13 = q(constraintWidget.o(type4));
        SolverVariable q14 = q(constraintWidget2.o(type));
        SolverVariable q15 = q(constraintWidget2.o(type2));
        SolverVariable q16 = q(constraintWidget2.o(type3));
        SolverVariable q17 = q(constraintWidget2.o(type4));
        androidx.constraintlayout.core.b r10 = r();
        double d10 = f10;
        double d11 = i10;
        r10.q(q11, q13, q15, q17, (float) (Math.sin(d10) * d11));
        d(r10);
        androidx.constraintlayout.core.b r11 = r();
        r11.q(q10, q12, q14, q16, (float) (Math.cos(d10) * d11));
        d(r11);
    }

    public void c(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11, int i12) {
        androidx.constraintlayout.core.b r10 = r();
        r10.h(solverVariable, solverVariable2, i10, f10, solverVariable3, solverVariable4, i11);
        if (i12 != 8) {
            r10.d(this, i12);
        }
        d(r10);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(androidx.constraintlayout.core.b r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            int r0 = r5.f3757l
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.f3758m
            if (r0 >= r2) goto L12
            int r0 = r5.f3756k
            int r0 = r0 + r1
            int r2 = r5.f3751f
            if (r0 < r2) goto L15
        L12:
            r5.y()
        L15:
            boolean r0 = r6.f3733f
            r2 = 0
            if (r0 != 0) goto L84
            r6.D(r5)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L24
            return
        L24:
            r6.r()
            boolean r0 = r6.f(r5)
            if (r0 == 0) goto L7b
            androidx.constraintlayout.core.SolverVariable r0 = r5.p()
            r6.f3728a = r0
            int r3 = r5.f3757l
            r5.l(r6)
            int r4 = r5.f3757l
            int r3 = r3 + r1
            if (r4 != r3) goto L7b
            androidx.constraintlayout.core.d$a r2 = r5.f3762q
            r2.a(r6)
            androidx.constraintlayout.core.d$a r2 = r5.f3762q
            r5.B(r2, r1)
            int r2 = r0.f3702d
            r3 = -1
            if (r2 != r3) goto L7c
            androidx.constraintlayout.core.SolverVariable r2 = r6.f3728a
            if (r2 != r0) goto L59
            androidx.constraintlayout.core.SolverVariable r0 = r6.v(r0)
            if (r0 == 0) goto L59
            r6.x(r0)
        L59:
            boolean r0 = r6.f3733f
            if (r0 != 0) goto L62
            androidx.constraintlayout.core.SolverVariable r0 = r6.f3728a
            r0.h(r5, r6)
        L62:
            boolean r0 = androidx.constraintlayout.core.d.f3742v
            if (r0 == 0) goto L6e
            androidx.constraintlayout.core.c r0 = r5.f3759n
            androidx.constraintlayout.core.e<androidx.constraintlayout.core.b> r0 = r0.f3734a
            r0.a(r6)
            goto L75
        L6e:
            androidx.constraintlayout.core.c r0 = r5.f3759n
            androidx.constraintlayout.core.e<androidx.constraintlayout.core.b> r0 = r0.f3735b
            r0.a(r6)
        L75:
            int r0 = r5.f3757l
            int r0 = r0 - r1
            r5.f3757l = r0
            goto L7c
        L7b:
            r1 = r2
        L7c:
            boolean r0 = r6.s()
            if (r0 != 0) goto L83
            return
        L83:
            r2 = r1
        L84:
            if (r2 != 0) goto L89
            r5.l(r6)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.d.d(androidx.constraintlayout.core.b):void");
    }

    public androidx.constraintlayout.core.b e(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        if (f3739s && i11 == 8 && solverVariable2.f3705g && solverVariable.f3702d == -1) {
            solverVariable.f(this, solverVariable2.f3704f + i10);
            return null;
        }
        androidx.constraintlayout.core.b r10 = r();
        r10.n(solverVariable, solverVariable2, i10);
        if (i11 != 8) {
            r10.d(this, i11);
        }
        d(r10);
        return r10;
    }

    public void f(SolverVariable solverVariable, int i10) {
        if (f3739s && solverVariable.f3702d == -1) {
            float f10 = i10;
            solverVariable.f(this, f10);
            for (int i11 = 0; i11 < this.f3747b + 1; i11++) {
                SolverVariable solverVariable2 = this.f3759n.f3737d[i11];
                if (solverVariable2 != null && solverVariable2.f3712n && solverVariable2.f3713o == solverVariable.f3701c) {
                    solverVariable2.f(this, solverVariable2.f3714p + f10);
                }
            }
            return;
        }
        int i12 = solverVariable.f3702d;
        if (i12 != -1) {
            androidx.constraintlayout.core.b bVar = this.f3752g[i12];
            if (bVar.f3733f) {
                bVar.f3729b = i10;
                return;
            } else if (bVar.f3732e.f() == 0) {
                bVar.f3733f = true;
                bVar.f3729b = i10;
                return;
            } else {
                androidx.constraintlayout.core.b r10 = r();
                r10.m(solverVariable, i10);
                d(r10);
                return;
            }
        }
        androidx.constraintlayout.core.b r11 = r();
        r11.i(solverVariable, i10);
        d(r11);
    }

    public void g(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, boolean z10) {
        androidx.constraintlayout.core.b r10 = r();
        SolverVariable t10 = t();
        t10.f3703e = 0;
        r10.o(solverVariable, solverVariable2, t10, i10);
        d(r10);
    }

    public void h(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.core.b r10 = r();
        SolverVariable t10 = t();
        t10.f3703e = 0;
        r10.o(solverVariable, solverVariable2, t10, i10);
        if (i11 != 8) {
            m(r10, (int) (r10.f3732e.j(t10) * (-1.0f)), i11);
        }
        d(r10);
    }

    public void i(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, boolean z10) {
        androidx.constraintlayout.core.b r10 = r();
        SolverVariable t10 = t();
        t10.f3703e = 0;
        r10.p(solverVariable, solverVariable2, t10, i10);
        d(r10);
    }

    public void j(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.core.b r10 = r();
        SolverVariable t10 = t();
        t10.f3703e = 0;
        r10.p(solverVariable, solverVariable2, t10, i10);
        if (i11 != 8) {
            m(r10, (int) (r10.f3732e.j(t10) * (-1.0f)), i11);
        }
        d(r10);
    }

    public void k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10, int i10) {
        androidx.constraintlayout.core.b r10 = r();
        r10.k(solverVariable, solverVariable2, solverVariable3, solverVariable4, f10);
        if (i10 != 8) {
            r10.d(this, i10);
        }
        d(r10);
    }

    void m(androidx.constraintlayout.core.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public SolverVariable o(int i10, String str) {
        if (this.f3756k + 1 >= this.f3751f) {
            y();
        }
        SolverVariable a10 = a(SolverVariable.Type.ERROR, str);
        int i11 = this.f3747b + 1;
        this.f3747b = i11;
        this.f3756k++;
        a10.f3701c = i11;
        a10.f3703e = i10;
        this.f3759n.f3737d[i11] = a10;
        this.f3749d.c(a10);
        return a10;
    }

    public SolverVariable p() {
        if (this.f3756k + 1 >= this.f3751f) {
            y();
        }
        SolverVariable a10 = a(SolverVariable.Type.SLACK, null);
        int i10 = this.f3747b + 1;
        this.f3747b = i10;
        this.f3756k++;
        a10.f3701c = i10;
        this.f3759n.f3737d[i10] = a10;
        return a10;
    }

    public SolverVariable q(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f3756k + 1 >= this.f3751f) {
            y();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.i();
            if (solverVariable == null) {
                constraintAnchor.s(this.f3759n);
                solverVariable = constraintAnchor.i();
            }
            int i10 = solverVariable.f3701c;
            if (i10 == -1 || i10 > this.f3747b || this.f3759n.f3737d[i10] == null) {
                if (i10 != -1) {
                    solverVariable.e();
                }
                int i11 = this.f3747b + 1;
                this.f3747b = i11;
                this.f3756k++;
                solverVariable.f3701c = i11;
                solverVariable.f3708j = SolverVariable.Type.UNRESTRICTED;
                this.f3759n.f3737d[i11] = solverVariable;
            }
        }
        return solverVariable;
    }

    public androidx.constraintlayout.core.b r() {
        androidx.constraintlayout.core.b b10;
        if (f3742v) {
            b10 = this.f3759n.f3734a.b();
            if (b10 == null) {
                b10 = new b(this.f3759n);
                f3745y++;
            } else {
                b10.y();
            }
        } else {
            b10 = this.f3759n.f3735b.b();
            if (b10 == null) {
                b10 = new androidx.constraintlayout.core.b(this.f3759n);
                f3744x++;
            } else {
                b10.y();
            }
        }
        SolverVariable.c();
        return b10;
    }

    public SolverVariable t() {
        if (this.f3756k + 1 >= this.f3751f) {
            y();
        }
        SolverVariable a10 = a(SolverVariable.Type.SLACK, null);
        int i10 = this.f3747b + 1;
        this.f3747b = i10;
        this.f3756k++;
        a10.f3701c = i10;
        this.f3759n.f3737d[i10] = a10;
        return a10;
    }

    public c v() {
        return this.f3759n;
    }

    public int x(Object obj) {
        SolverVariable i10 = ((ConstraintAnchor) obj).i();
        if (i10 != null) {
            return (int) (i10.f3704f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (this.f3749d.isEmpty()) {
            n();
        } else if (!this.f3753h && !this.f3754i) {
            A(this.f3749d);
        } else {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 < this.f3757l) {
                    if (!this.f3752g[i10].f3733f) {
                        break;
                    }
                    i10++;
                } else {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                A(this.f3749d);
            } else {
                n();
            }
        }
    }
}
