package com.lowagie.text.pdf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* compiled from: ColumnText.java */
/* loaded from: classes4.dex */
public class l {
    protected float C;
    protected l E;
    protected LinkedList<com.lowagie.text.j> F;
    private boolean H;
    protected com.lowagie.text.d0 I;
    private float K;

    /* renamed from: b  reason: collision with root package name */
    protected float f29713b;

    /* renamed from: c  reason: collision with root package name */
    protected float f29714c;

    /* renamed from: d  reason: collision with root package name */
    protected float f29715d;

    /* renamed from: e  reason: collision with root package name */
    protected float f29716e;

    /* renamed from: g  reason: collision with root package name */
    protected List<float[]> f29718g;

    /* renamed from: h  reason: collision with root package name */
    protected List<float[]> f29719h;

    /* renamed from: i  reason: collision with root package name */
    protected d f29720i;

    /* renamed from: j  reason: collision with root package name */
    protected float f29721j;

    /* renamed from: n  reason: collision with root package name */
    protected w0 f29725n;

    /* renamed from: o  reason: collision with root package name */
    protected w0[] f29726o;

    /* renamed from: p  reason: collision with root package name */
    protected int f29727p;

    /* renamed from: y  reason: collision with root package name */
    private int f29736y;

    /* renamed from: z  reason: collision with root package name */
    private float f29737z;

    /* renamed from: a  reason: collision with root package name */
    protected int f29712a = 0;

    /* renamed from: f  reason: collision with root package name */
    protected int f29717f = 0;

    /* renamed from: k  reason: collision with root package name */
    protected float f29722k = 16.0f;

    /* renamed from: l  reason: collision with root package name */
    protected float f29723l = 16.0f;

    /* renamed from: m  reason: collision with root package name */
    protected float f29724m = 0.0f;

    /* renamed from: q  reason: collision with root package name */
    protected float f29728q = 0.0f;

    /* renamed from: r  reason: collision with root package name */
    protected float f29729r = 0.0f;

    /* renamed from: s  reason: collision with root package name */
    protected float f29730s = 0.0f;

    /* renamed from: t  reason: collision with root package name */
    protected float f29731t = 0.0f;

    /* renamed from: u  reason: collision with root package name */
    protected float f29732u = -1.0f;

    /* renamed from: v  reason: collision with root package name */
    protected boolean f29733v = false;

    /* renamed from: w  reason: collision with root package name */
    private float f29734w = 0.0f;

    /* renamed from: x  reason: collision with root package name */
    private boolean f29735x = true;
    private boolean A = false;
    private int B = 0;
    protected boolean D = false;
    protected int G = 0;
    private boolean J = false;
    private boolean L = true;

    public l(w0 w0Var) {
        this.f29725n = w0Var;
    }

    public static void O(w0 w0Var, int i10, com.lowagie.text.d0 d0Var, float f10, float f11, float f12) {
        P(w0Var, i10, d0Var, f10, f11, f12, 1, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
        if (r1 == 2) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void P(com.lowagie.text.pdf.w0 r18, int r19, com.lowagie.text.d0 r20, float r21, float r22, float r23, int r24, int r25) {
        /*
            r0 = r19
            r1 = r23
            r7 = r24
            r8 = 0
            r9 = 2
            if (r0 == 0) goto L11
            r2 = 1
            if (r0 == r2) goto L11
            if (r0 == r9) goto L11
            r15 = r8
            goto L12
        L11:
            r15 = r0
        L12:
            r18.m0()
            com.lowagie.text.pdf.l r14 = new com.lowagie.text.pdf.l
            r13 = r18
            r14.<init>(r13)
            r0 = 1184645120(0x469c4000, float:20000.0)
            r2 = 0
            if (r15 == 0) goto L2c
            r3 = -962838528(0xffffffffc69c4000, float:-20000.0)
            if (r15 == r9) goto L29
            r10 = r0
            goto L2a
        L29:
            r10 = r2
        L2a:
            r11 = r3
            goto L2e
        L2c:
            r10 = r0
            r11 = r2
        L2e:
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
            r16 = 1073741824(0x40000000, float:2.0)
            if (r0 != 0) goto L42
            float r11 = r11 + r21
            float r0 = r22 + r12
            float r10 = r10 + r21
            float r1 = r22 + r16
            r16 = r1
            r1 = r10
            goto L66
        L42:
            double r0 = (double) r1
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r2 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r0 = r0 / r2
            double r2 = java.lang.Math.cos(r0)
            float r4 = (float) r2
            double r0 = java.lang.Math.sin(r0)
            float r2 = (float) r0
            float r3 = -r2
            r0 = r18
            r1 = r4
            r5 = r21
            r6 = r22
            r0.y(r1, r2, r3, r4, r5, r6)
            r1 = r10
            r0 = r12
        L66:
            r12 = r11
            r2 = 1073741824(0x40000000, float:2.0)
            r10 = r14
            r11 = r20
            r13 = r0
            r0 = r14
            r14 = r1
            r1 = r15
            r15 = r16
            r16 = r2
            r17 = r1
            r10.I(r11, r12, r13, r14, r15, r16, r17)
            r2 = 3
            if (r7 != r2) goto L83
            if (r1 != 0) goto L80
            r8 = r9
            goto L84
        L80:
            if (r1 != r9) goto L83
            goto L84
        L83:
            r8 = r1
        L84:
            r0.t(r8)
            r1 = r25
            r0.u(r1)
            r0.F(r7)
            r0.o()     // Catch: com.lowagie.text.DocumentException -> L96
            r18.h0()
            return
        L96:
            r0 = move-exception
            r1 = r0
            com.lowagie.text.ExceptionConverter r0 = new com.lowagie.text.ExceptionConverter
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.l.P(com.lowagie.text.pdf.w0, int, com.lowagie.text.d0, float, float, float, int, int):void");
    }

    private void c() {
        if (this.f29720i == null && this.I != null) {
            this.f29720i = new d();
            Iterator<com.lowagie.text.j> it2 = this.I.h().iterator();
            while (it2.hasNext()) {
                this.f29720i.a(new u0((com.lowagie.text.f) it2.next(), (m0) null));
            }
            this.I = null;
        }
    }

    public static l e(l lVar) {
        l lVar2 = new l(null);
        lVar2.s(lVar);
        return lVar2;
    }

    public void A(float f10) {
        this.f29729r = f10;
        this.f29735x = true;
    }

    public void B(float f10) {
        this.f29728q = f10;
        this.f29735x = true;
    }

    public void C(float f10) {
        this.f29723l = f10;
        this.f29724m = 0.0f;
    }

    public void D(float f10, float f11) {
        this.f29723l = f10;
        this.f29724m = f11;
    }

    public void E(float f10) {
        this.f29730s = f10;
        this.f29735x = true;
    }

    public void F(int i10) {
        if (i10 >= 0 && i10 <= 3) {
            this.f29712a = i10;
            return;
        }
        throw new RuntimeException(p003if.a.b("invalid.run.direction.1", i10));
    }

    public void G(float f10, float f11, float f12, float f13) {
        this.f29715d = Math.min(f10, f12);
        this.f29713b = Math.max(f11, f13);
        this.f29714c = Math.min(f11, f13);
        float max = Math.max(f10, f12);
        this.f29716e = max;
        this.f29721j = this.f29713b;
        float f14 = max - this.f29715d;
        this.f29732u = f14;
        if (f14 < 0.0f) {
            this.f29732u = 0.0f;
        }
        this.f29733v = true;
    }

    public void H(float f10, float f11, float f12, float f13, float f14, int i10) {
        C(f14);
        this.f29717f = i10;
        G(f10, f11, f12, f13);
    }

    public void I(com.lowagie.text.d0 d0Var, float f10, float f11, float f12, float f13, float f14, int i10) {
        b(d0Var);
        H(f10, f11, f12, f13, f14, i10);
    }

    protected void J(l lVar) {
        this.f29713b = lVar.f29713b;
        this.f29714c = lVar.f29714c;
        this.f29717f = lVar.f29717f;
        this.f29718g = null;
        if (lVar.f29718g != null) {
            this.f29718g = new ArrayList(lVar.f29718g);
        }
        this.f29719h = null;
        if (lVar.f29719h != null) {
            this.f29719h = new ArrayList(lVar.f29719h);
        }
        this.f29721j = lVar.f29721j;
        this.f29722k = lVar.f29722k;
        this.f29723l = lVar.f29723l;
        this.f29724m = lVar.f29724m;
        this.f29725n = lVar.f29725n;
        this.f29726o = lVar.f29726o;
        this.f29727p = lVar.f29727p;
        this.f29728q = lVar.f29728q;
        this.f29729r = lVar.f29729r;
        this.f29730s = lVar.f29730s;
        this.f29731t = lVar.f29731t;
        this.f29732u = lVar.f29732u;
        this.f29733v = lVar.f29733v;
        this.f29734w = lVar.f29734w;
        this.f29735x = lVar.f29735x;
        this.f29736y = lVar.f29736y;
        this.B = lVar.B;
        this.f29712a = lVar.f29712a;
        this.C = lVar.C;
        this.D = lVar.D;
        this.H = lVar.H;
        if (lVar.D) {
            LinkedList<com.lowagie.text.j> linkedList = new LinkedList<>(lVar.F);
            this.F = linkedList;
            if (this.H) {
                this.F.set(0, new m2((m2) linkedList.getFirst()));
            }
            l lVar2 = lVar.E;
            if (lVar2 != null) {
                this.E = e(lVar2);
            }
        }
        this.G = lVar.G;
        this.f29737z = lVar.f29737z;
        this.f29715d = lVar.f29715d;
        this.f29716e = lVar.f29716e;
        this.A = lVar.A;
        this.I = lVar.I;
        this.J = lVar.J;
        this.K = lVar.K;
        this.L = lVar.L;
    }

    public void K(float f10) {
        this.f29734w = f10;
    }

    public void L(com.lowagie.text.d0 d0Var) {
        this.f29720i = null;
        this.D = false;
        this.E = null;
        this.F = null;
        this.G = 0;
        this.H = false;
        this.I = d0Var;
    }

    public void M(boolean z10) {
        this.J = z10;
    }

    public void N(float f10) {
        this.f29721j = f10;
    }

    public void Q(float f10) {
        if (f10 > this.K) {
            this.K = f10;
        }
    }

    public boolean R() {
        if (this.D && !this.F.isEmpty() && this.F.getFirst().type() == 55) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.lowagie.text.j r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            boolean r0 = r6 instanceof com.lowagie.text.o
            r1 = 1
            if (r0 == 0) goto L71
            com.lowagie.text.o r6 = (com.lowagie.text.o) r6
            com.lowagie.text.pdf.m2 r0 = new com.lowagie.text.pdf.m2
            r0.<init>(r1)
            float r2 = r6.D0()
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 != 0) goto L23
            float r2 = r6.w0()
            r0.b0(r2)
            r0.V(r1)
            goto L26
        L23:
            r0.c0(r2)
        L26:
            float r2 = r6.y0()
            r0.X(r2)
            float r2 = r6.z0()
            r0.Y(r2)
            int r2 = r6.b0()
            if (r2 == 0) goto L45
            r4 = 2
            if (r2 == r4) goto L41
            r0.T(r1)
            goto L49
        L41:
            r0.T(r4)
            goto L49
        L45:
            r2 = 0
            r0.T(r2)
        L49:
            com.lowagie.text.pdf.j2 r2 = new com.lowagie.text.pdf.j2
            r2.<init>(r6, r1)
            r2.B0(r3)
            int r3 = r6.l()
            r2.P(r3)
            sj.a r3 = r6.m()
            r2.Q(r3)
            float r3 = r6.r()
            r2.R(r3)
            sj.a r6 = r6.k()
            r2.O(r6)
            r0.a(r2)
            r6 = r0
        L71:
            int r0 = r6.type()
            r2 = 10
            if (r0 != r2) goto L82
            com.lowagie.text.c0 r0 = new com.lowagie.text.c0
            com.lowagie.text.f r6 = (com.lowagie.text.f) r6
            r0.<init>(r6)
        L80:
            r6 = r0
            goto L92
        L82:
            int r0 = r6.type()
            r2 = 11
            if (r0 != r2) goto L92
            com.lowagie.text.c0 r0 = new com.lowagie.text.c0
            com.lowagie.text.d0 r6 = (com.lowagie.text.d0) r6
            r0.<init>(r6)
            goto L80
        L92:
            boolean r0 = r6 instanceof com.lowagie.text.j0
            java.lang.String r2 = "element.not.allowed"
            if (r0 == 0) goto La9
            com.lowagie.text.j0 r6 = (com.lowagie.text.j0) r6     // Catch: com.lowagie.text.DocumentException -> L9f
            com.lowagie.text.pdf.m2 r6 = r6.Y()     // Catch: com.lowagie.text.DocumentException -> L9f
            goto Ld4
        L9f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = p003if.a.a(r2)
            r6.<init>(r0)
            throw r6
        La9:
            int r0 = r6.type()
            r3 = 12
            if (r0 == r3) goto Ld4
            int r0 = r6.type()
            r3 = 14
            if (r0 == r3) goto Ld4
            int r0 = r6.type()
            r3 = 23
            if (r0 == r3) goto Ld4
            int r0 = r6.type()
            r3 = 55
            if (r0 != r3) goto Lca
            goto Ld4
        Lca:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = p003if.a.a(r2)
            r6.<init>(r0)
            throw r6
        Ld4:
            boolean r0 = r5.D
            if (r0 != 0) goto Le6
            r5.D = r1
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r5.F = r0
            r0 = 0
            r5.f29720i = r0
            r5.I = r0
        Le6:
            java.util.LinkedList<com.lowagie.text.j> r0 = r5.F
            r0.add(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.l.a(com.lowagie.text.j):void");
    }

    public void b(com.lowagie.text.d0 d0Var) {
        if (d0Var != null && !this.D) {
            c();
            if (this.f29720i == null) {
                this.I = d0Var;
                return;
            }
            Iterator<com.lowagie.text.j> it2 = d0Var.h().iterator();
            while (it2.hasNext()) {
                this.f29720i.a(new u0((com.lowagie.text.f) it2.next(), (m0) null));
            }
        }
    }

    protected List<float[]> d(float[] fArr) {
        int i10;
        if (fArr.length >= 4) {
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 < fArr.length - 2 && fArr.length != (i10 = i11 + 3)) {
                float f10 = fArr[i11];
                float f11 = fArr[i11 + 1];
                i11 += 2;
                float f12 = fArr[i11];
                float f13 = fArr[i10];
                if (f11 != f13) {
                    float f14 = (f10 - f12) / (f11 - f13);
                    float[] fArr2 = {Math.min(f11, f13), Math.max(f11, f13), f14, f10 - (f14 * f11)};
                    arrayList.add(fArr2);
                    this.f29713b = Math.max(this.f29713b, fArr2[1]);
                    this.f29714c = Math.min(this.f29714c, fArr2[0]);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            throw new RuntimeException(p003if.a.a("no.valid.column.line.found"));
        }
        throw new RuntimeException(p003if.a.a("no.valid.column.line.found"));
    }

    protected float[] f() {
        float g10 = g(this.f29718g);
        int i10 = this.f29727p;
        if (i10 == 1 || i10 == 2) {
            return null;
        }
        float g11 = g(this.f29719h);
        if (this.f29727p == 2) {
            return null;
        }
        return new float[]{g10, g11};
    }

    protected float g(List<float[]> list) {
        this.f29727p = 0;
        float f10 = this.f29721j;
        if (f10 >= this.f29714c && f10 <= this.f29713b) {
            for (float[] fArr : list) {
                float f11 = this.f29721j;
                if (f11 >= fArr[0] && f11 <= fArr[1]) {
                    return (fArr[2] * f11) + fArr[3];
                }
            }
            this.f29727p = 2;
            return 0.0f;
        }
        this.f29727p = 1;
        return 0.0f;
    }

    protected float[] h() {
        boolean z10 = false;
        while (true) {
            if (z10 && this.f29722k == 0.0f) {
                return null;
            }
            float[] f10 = f();
            int i10 = this.f29727p;
            if (i10 == 1) {
                return null;
            }
            this.f29721j -= this.f29722k;
            if (i10 != 2) {
                float[] f11 = f();
                int i11 = this.f29727p;
                if (i11 == 1) {
                    return null;
                }
                if (i11 == 2) {
                    this.f29721j -= this.f29722k;
                } else {
                    float f12 = f10[0];
                    if (f12 < f11[1]) {
                        float f13 = f11[0];
                        float f14 = f10[1];
                        if (f13 < f14) {
                            return new float[]{f12, f14, f11[0], f11[1]};
                        }
                    } else {
                        continue;
                    }
                }
            }
            z10 = true;
        }
    }

    public int i() {
        return this.f29717f;
    }

    public float j() {
        return this.C;
    }

    public float k() {
        return this.K;
    }

    public float l() {
        return this.f29728q;
    }

    public int m() {
        return this.f29712a;
    }

    public float n() {
        return this.f29721j;
    }

    public int o() {
        return p(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0115, code lost:
        r23.f29720i.o();
     */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int p(boolean r24) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.l.p(boolean):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0589 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected int q(boolean r24) {
        /*
            Method dump skipped, instructions count: 1498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.l.q(boolean):int");
    }

    public boolean r() {
        return this.J;
    }

    public l s(l lVar) {
        J(lVar);
        if (lVar.f29720i != null) {
            this.f29720i = new d(lVar.f29720i);
        }
        return this;
    }

    public void t(int i10) {
        this.f29717f = i10;
    }

    public void u(int i10) {
        this.B = i10;
    }

    public void v(w0 w0Var) {
        this.f29725n = w0Var;
        this.f29726o = null;
        l lVar = this.E;
        if (lVar != null) {
            lVar.v(w0Var);
        }
    }

    public void w(w0[] w0VarArr) {
        this.f29726o = w0VarArr;
        this.f29725n = w0VarArr[3];
        l lVar = this.E;
        if (lVar != null) {
            lVar.w(w0VarArr);
        }
    }

    public void x(float[] fArr, float[] fArr2) {
        this.f29713b = -1.0E21f;
        this.f29714c = 1.0E21f;
        N(Math.max(fArr[1], fArr[fArr.length - 1]));
        this.f29719h = d(fArr2);
        this.f29718g = d(fArr);
        this.f29732u = -1.0f;
        this.f29733v = false;
    }

    public void y(float f10) {
        this.f29731t = f10;
    }

    public void z(float f10) {
        this.K = f10;
    }
}
