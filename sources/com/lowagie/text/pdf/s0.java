package com.lowagie.text.pdf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PdfCell.java */
/* loaded from: classes4.dex */
public class s0 extends com.lowagie.text.e0 {
    private float A;
    private boolean B;
    private float C;
    private boolean D;
    private boolean E;
    private boolean F;
    private int G;
    private x1 H;
    private x1 I;
    private int J;

    /* renamed from: t  reason: collision with root package name */
    private List<x1> f29942t;

    /* renamed from: u  reason: collision with root package name */
    private x1 f29943u;

    /* renamed from: v  reason: collision with root package name */
    private List<com.lowagie.text.o> f29944v;

    /* renamed from: w  reason: collision with root package name */
    private float f29945w;

    /* renamed from: x  reason: collision with root package name */
    private int f29946x;

    /* renamed from: y  reason: collision with root package name */
    private int f29947y;

    /* renamed from: z  reason: collision with root package name */
    private float f29948z;

    public s0(com.lowagie.text.c cVar, int i10, float f10, float f11, float f12, float f13, float f14) {
        super(f10, f12, f11, f12);
        x1 x1Var;
        String h02;
        float f15;
        float f16;
        this.B = false;
        this.C = 0.0f;
        i(cVar);
        this.A = f14;
        this.f29948z = f13;
        this.G = cVar.i0();
        this.D = cVar.k0();
        this.E = cVar.m0();
        this.F = cVar.l0();
        this.f29942t = new ArrayList();
        this.f29944v = new ArrayList();
        this.f29945w = cVar.e0();
        int d02 = cVar.d0();
        float f17 = f13 + f14;
        float f02 = f10 + f17 + f0(4);
        float f03 = (f11 - f17) - f0(8);
        this.C = 0.0f;
        this.f29947y = cVar.g0();
        Iterator b02 = cVar.b0();
        while (b02.hasNext()) {
            com.lowagie.text.j jVar = (com.lowagie.text.j) b02.next();
            int type = jVar.type();
            if (type != 14) {
                switch (type) {
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                        Y((com.lowagie.text.o) jVar, f02, f03, this.f29945w * 0.4f, d02);
                        continue;
                    default:
                        ArrayList arrayList = new ArrayList();
                        k0(jVar, null, arrayList);
                        float o10 = jVar instanceof com.lowagie.text.d0 ? ((com.lowagie.text.d0) jVar).o() : this.f29945w;
                        if (jVar instanceof com.lowagie.text.c0) {
                            com.lowagie.text.c0 c0Var = (com.lowagie.text.c0) jVar;
                            f15 = c0Var.u() + f02;
                            f16 = f03 - c0Var.v();
                        } else {
                            f15 = f02;
                            f16 = f03;
                        }
                        if (this.f29943u == null) {
                            this.f29943u = new x1(f15, f16, d02, o10);
                        }
                        ArrayList<com.lowagie.text.j> h10 = jVar.h();
                        if (h10.isEmpty()) {
                            Z(this.f29943u);
                            this.f29943u = new x1(f15, f16, d02, o10);
                        } else {
                            Iterator<com.lowagie.text.j> it2 = h10.iterator();
                            int i11 = 0;
                            while (it2.hasNext()) {
                                int i12 = i11 + 1;
                                u0 u0Var = new u0((com.lowagie.text.f) it2.next(), arrayList.get(i11));
                                while (true) {
                                    u0Var = this.f29943u.b(u0Var);
                                    if (u0Var != null) {
                                        Z(this.f29943u);
                                        this.f29943u = new x1(f15, f16, d02, o10);
                                    }
                                }
                                i11 = i12;
                            }
                        }
                        int type2 = jVar.type();
                        if (type2 == 12 || type2 == 13 || type2 == 16) {
                            this.f29943u.t();
                            e0();
                            break;
                        } else {
                            continue;
                        }
                        break;
                }
            } else {
                x1 x1Var2 = this.f29943u;
                if (x1Var2 != null && x1Var2.w() > 0) {
                    this.f29943u.t();
                    Z(this.f29943u);
                }
                a0((com.lowagie.text.x) jVar, f02, f03, d02);
                this.f29943u = new x1(f02, f03, d02, this.f29945w);
            }
        }
        e0();
        if (this.f29942t.size() > cVar.f0()) {
            while (this.f29942t.size() > cVar.f0()) {
                n0(this.f29942t.size() - 1);
            }
            if (cVar.f0() > 0 && (h02 = cVar.h0()) != null && h02.length() > 0) {
                List<x1> list = this.f29942t;
                x1 x1Var3 = list.get(list.size() - 1);
                this.I = x1Var3;
                if (x1Var3.w() >= 0) {
                    x1 x1Var4 = this.I;
                    u0 e10 = x1Var4.e(x1Var4.w() - 1);
                    float H = new u0(h02, e10).H();
                    while (e10.toString().length() > 0 && e10.H() + H > f03 - f02) {
                        e10.B(e10.toString().substring(0, e10.y() - 1));
                    }
                    e10.B(e10.toString() + h02);
                } else {
                    this.I.b(new u0(new com.lowagie.text.f(h02), (m0) null));
                }
            }
        }
        if (this.E && (x1Var = this.I) != null) {
            this.C -= x1Var.f();
        }
        if (!this.f29942t.isEmpty()) {
            this.H = this.f29942t.get(0);
            float d03 = d0();
            float l10 = this.C - this.H.l();
            this.C = l10;
            this.H.f30083e = d03;
            this.C = l10 + d03;
        }
        S((((f12 - this.C) - (b0() * 2.0f)) - (c0() * 2.0f)) - (f0(1) + f0(2)));
        this.f29946x = i10;
    }

    private float Y(com.lowagie.text.o oVar, float f10, float f11, float f12, int i10) {
        float f13;
        com.lowagie.text.o p02 = com.lowagie.text.o.p0(oVar);
        float f14 = f11 - f10;
        if (p02.w0() > f14) {
            p02.U0(f14, Float.MAX_VALUE);
        }
        e0();
        if (this.f29943u == null) {
            this.f29943u = new x1(f10, f11, i10, this.f29945w);
        }
        x1 x1Var = this.f29943u;
        if ((p02.b0() & 2) == 2) {
            f13 = f14 - p02.w0();
        } else if ((p02.b0() & 1) == 1) {
            f13 = (((f14 - 0.0f) - p02.w0()) / 2.0f) + 0.0f;
        } else {
            f13 = 0.0f;
        }
        x1Var.b(new u0(new com.lowagie.text.f(p02, f13, 0.0f), (m0) null));
        Z(x1Var);
        return x1Var.l();
    }

    private void Z(x1 x1Var) {
        this.f29942t.add(x1Var);
        this.C += x1Var.l();
        this.I = x1Var;
        this.f29943u = null;
    }

    private void a0(com.lowagie.text.x xVar, float f10, float f11, int i10) {
        ArrayList arrayList = new ArrayList();
        k0(xVar, null, arrayList);
        int i11 = 0;
        for (com.lowagie.text.j jVar : xVar.i()) {
            int type = jVar.type();
            if (type != 14) {
                if (type == 15) {
                    com.lowagie.text.y yVar = (com.lowagie.text.y) jVar;
                    x1 x1Var = new x1(yVar.u() + f10, f11, i10, yVar.o());
                    this.f29943u = x1Var;
                    x1Var.v(yVar);
                    Iterator<com.lowagie.text.j> it2 = yVar.h().iterator();
                    while (it2.hasNext()) {
                        int i12 = i11 + 1;
                        u0 u0Var = new u0((com.lowagie.text.f) it2.next(), arrayList.get(i11));
                        while (true) {
                            u0Var = this.f29943u.b(u0Var);
                            if (u0Var != null) {
                                Z(this.f29943u);
                                this.f29943u = new x1(yVar.u() + f10, f11, i10, yVar.o());
                            }
                        }
                        this.f29943u.t();
                        Z(this.f29943u);
                        this.f29943u = new x1(yVar.u() + f10, f11, i10, this.f29945w);
                        i11 = i12;
                    }
                }
            } else {
                com.lowagie.text.x xVar2 = (com.lowagie.text.x) jVar;
                a0(xVar2, xVar2.a() + f10, f11, i10);
            }
        }
    }

    private float d0() {
        u0 e10;
        x1 x1Var = this.H;
        if (x1Var != null && (e10 = x1Var.e(0)) != null) {
            if (e10.g() != null) {
                return this.H.e(0).g().v0();
            }
            if (this.D) {
                return this.H.d();
            }
            return this.f29945w;
        }
        return 0.0f;
    }

    private void e0() {
        x1 x1Var = this.f29943u;
        if (x1Var != null && x1Var.w() > 0) {
            Z(this.f29943u);
        }
    }

    private float f0(int i10) {
        float v10;
        if (this.F) {
            if (i10 != 1) {
                if (i10 != 4) {
                    if (i10 != 8) {
                        v10 = s();
                    } else {
                        v10 = u();
                    }
                } else {
                    v10 = t();
                }
            } else {
                v10 = v();
            }
            if (!K()) {
                return v10 / 2.0f;
            }
            return v10;
        }
        return 0.0f;
    }

    private float m0() {
        float f10 = 0.0f;
        if (this.f29942t.isEmpty()) {
            return 0.0f;
        }
        this.f29942t.size();
        for (x1 x1Var : this.f29942t) {
            f10 += x1Var.l();
        }
        return f10;
    }

    private x1 n0(int i10) {
        x1 remove = this.f29942t.remove(i10);
        this.C -= remove.l();
        if (i10 == 0 && !this.f29942t.isEmpty()) {
            this.H = this.f29942t.get(0);
            float d02 = d0();
            float l10 = this.C - this.H.l();
            this.C = l10;
            this.H.f30083e = d02;
            this.C = l10 + d02;
        }
        return remove;
    }

    @Override // com.lowagie.text.e0
    public float B() {
        return super.C(this.f29948z);
    }

    @Override // com.lowagie.text.e0
    public float E() {
        return super.F(this.f29948z);
    }

    @Override // com.lowagie.text.e0
    public com.lowagie.text.e0 M(float f10, float f11) {
        com.lowagie.text.e0 e0Var = new com.lowagie.text.e0(z(), w(), B(), E());
        e0Var.i(this);
        if (E() > f10) {
            e0Var.W(f10);
            int i10 = this.f28869h;
            e0Var.P(i10 - (i10 & 1));
        }
        if (w() < f11) {
            e0Var.S(f11);
            int i11 = this.f28869h;
            e0Var.P(i11 - (i11 & 2));
        }
        return e0Var;
    }

    @Override // com.lowagie.text.e0
    public void S(float f10) {
        float f11;
        super.S(f10);
        float d02 = d0();
        float b02 = (this.f28865d - f10) - (((b0() * 2.0f) + (c0() * 2.0f)) + (f0(1) + f0(2)));
        int i10 = this.G;
        if (i10 != 5) {
            if (i10 != 6) {
                f11 = 0.0f;
            } else {
                f11 = b02 - this.C;
            }
        } else {
            f11 = (b02 - this.C) / 2.0f;
        }
        float b03 = f11 + b0() + c0() + f0(1);
        x1 x1Var = this.H;
        if (x1Var != null) {
            x1Var.f30083e = d02 + b03;
            this.C += b03;
        }
    }

    public float b0() {
        return this.A;
    }

    public float c0() {
        return this.f29948z;
    }

    public ArrayList<com.lowagie.text.o> g0(float f10, float f11) {
        if (E() < f11) {
            return new ArrayList<>();
        }
        float min = Math.min(E(), f10);
        ArrayList<com.lowagie.text.o> arrayList = new ArrayList<>();
        Iterator<com.lowagie.text.o> it2 = this.f29944v.iterator();
        while (it2.hasNext() && !this.B) {
            com.lowagie.text.o next = it2.next();
            float Z = min - next.Z();
            if (Z > this.A + f11) {
                next.V0(next.Y(), Z);
                arrayList.add(next);
                it2.remove();
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList<com.lowagie.text.pdf.x1> h0(float r8, float r9) {
        /*
            r7 = this;
            float r0 = r7.E()
            float r8 = java.lang.Math.min(r0, r8)
            float r0 = r7.f29948z
            float r0 = r0 + r8
            r7.W(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            float r1 = r7.E()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 >= 0) goto L1c
            return r0
        L1c:
            java.util.List<com.lowagie.text.pdf.x1> r1 = r7.f29942t
            int r1 = r1.size()
            r2 = 1
            r3 = 0
            r4 = r3
        L25:
            if (r4 >= r1) goto L4f
            if (r2 == 0) goto L4f
            java.util.List<com.lowagie.text.pdf.x1> r5 = r7.f29942t
            java.lang.Object r5 = r5.get(r4)
            com.lowagie.text.pdf.x1 r5 = (com.lowagie.text.pdf.x1) r5
            r7.f29943u = r5
            float r5 = r5.l()
            float r8 = r8 - r5
            float r5 = r7.A
            float r5 = r5 + r9
            r6 = 2
            float r6 = r7.f0(r6)
            float r5 = r5 + r6
            int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r5 <= 0) goto L4b
            com.lowagie.text.pdf.x1 r5 = r7.f29943u
            r0.add(r5)
            goto L4c
        L4b:
            r2 = r3
        L4c:
            int r4 = r4 + 1
            goto L25
        L4f:
            boolean r8 = r7.B
            r9 = 0
            if (r8 != 0) goto L76
            if (r2 == 0) goto L60
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.f29942t = r8
            r7.C = r9
            goto L76
        L60:
            int r8 = r0.size()
            r2 = r9
            r1 = r3
        L66:
            if (r1 >= r8) goto L77
            com.lowagie.text.pdf.x1 r4 = r7.n0(r3)
            r7.f29943u = r4
            float r4 = r4.l()
            float r2 = r2 + r4
            int r1 = r1 + 1
            goto L66
        L76:
            r2 = r9
        L77:
            int r8 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r8 <= 0) goto L9d
            java.util.List<com.lowagie.text.o> r8 = r7.f29944v
            java.util.Iterator r8 = r8.iterator()
        L81:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L9d
            java.lang.Object r9 = r8.next()
            com.lowagie.text.o r9 = (com.lowagie.text.o) r9
            float r1 = r9.Y()
            float r3 = r9.Z()
            float r3 = r3 - r2
            float r4 = r7.f29945w
            float r3 = r3 - r4
            r9.V0(r1, r3)
            goto L81
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.s0.h0(float, float):java.util.ArrayList");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i0() {
        return this.B;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j0() {
        if (!this.B && (!this.f29942t.isEmpty() || !this.f29944v.isEmpty())) {
            return false;
        }
        return true;
    }

    protected void k0(com.lowagie.text.j jVar, m0 m0Var, List<m0> list) {
        String r10;
        if (jVar.type() == 17 && (r10 = ((com.lowagie.text.a) jVar).r()) != null) {
            m0Var = new m0(r10);
        }
        switch (jVar.type()) {
            case 10:
                list.add(m0Var);
                return;
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
                Iterator it2 = ((ArrayList) jVar).iterator();
                while (it2.hasNext()) {
                    k0((com.lowagie.text.j) it2.next(), m0Var, list);
                }
                return;
            case 14:
                for (com.lowagie.text.j jVar2 : ((com.lowagie.text.x) jVar).i()) {
                    k0(jVar2, m0Var, list);
                }
                return;
            default:
                int size = jVar.h().size();
                while (true) {
                    int i10 = size - 1;
                    if (size > 0) {
                        list.add(m0Var);
                        size = i10;
                    } else {
                        return;
                    }
                }
        }
    }

    public float l0() {
        float f10 = 0.0f;
        for (com.lowagie.text.o oVar : this.f29944v) {
            f10 += oVar.v0();
        }
        return m0() + this.f29948z + (this.A * 2.0f) + f10;
    }

    public int o0() {
        return this.f29946x;
    }

    public int p0() {
        return this.f29947y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q0(int i10) {
        this.J = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r0() {
        this.B = true;
    }

    @Override // com.lowagie.text.e0
    public float w() {
        return super.x(this.f29948z);
    }

    @Override // com.lowagie.text.e0
    public float z() {
        return super.A(this.f29948z);
    }
}
