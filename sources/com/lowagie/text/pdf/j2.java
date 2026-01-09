package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
/* compiled from: PdfPCell.java */
/* loaded from: classes4.dex */
public class j2 extends com.lowagie.text.e0 {
    private float A;
    private boolean B;
    private m2 C;
    private int D;
    private int E;
    private com.lowagie.text.o F;
    private k2 G;
    private boolean H;
    private boolean I;
    protected com.lowagie.text.d0 J;
    private int K;

    /* renamed from: t  reason: collision with root package name */
    private l f29696t;

    /* renamed from: u  reason: collision with root package name */
    private int f29697u;

    /* renamed from: v  reason: collision with root package name */
    private float f29698v;

    /* renamed from: w  reason: collision with root package name */
    private float f29699w;

    /* renamed from: x  reason: collision with root package name */
    private float f29700x;

    /* renamed from: y  reason: collision with root package name */
    private float f29701y;

    /* renamed from: z  reason: collision with root package name */
    private float f29702z;

    public j2() {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        l lVar = new l(null);
        this.f29696t = lVar;
        this.f29697u = 4;
        this.f29698v = 2.0f;
        this.f29699w = 2.0f;
        this.f29700x = 2.0f;
        this.f29701y = 2.0f;
        this.f29702z = 0.0f;
        this.B = false;
        this.D = 1;
        this.E = 1;
        this.I = false;
        this.f28871j = 0.5f;
        this.f28869h = 15;
        lVar.D(0.0f, 1.0f);
    }

    public void A0(boolean z10) {
        this.B = z10;
    }

    public void B0(float f10) {
        this.f29701y = f10;
        this.f29700x = f10;
        this.f29698v = f10;
        this.f29699w = f10;
    }

    public void C0(float f10) {
        this.f29701y = f10;
    }

    @Override // com.lowagie.text.e0
    public int D() {
        return this.K;
    }

    public void D0(float f10) {
        this.f29698v = f10;
    }

    public void E0(float f10) {
        this.f29699w = f10;
    }

    public void F0(float f10) {
        this.f29700x = f10;
    }

    public void G0(com.lowagie.text.d0 d0Var) {
        this.C = null;
        this.F = null;
        l lVar = this.f29696t;
        this.J = d0Var;
        lVar.L(d0Var);
    }

    public void H0(int i10) {
        this.E = i10;
    }

    public void I0(int i10) {
        this.f29696t.F(i10);
    }

    public void J0(boolean z10) {
        this.f29696t.M(z10);
    }

    public void K0(boolean z10) {
        this.I = z10;
    }

    public void L0(boolean z10) {
        this.H = z10;
    }

    public void M0(int i10) {
        boolean z10;
        m2 m2Var = this.C;
        if (m2Var != null) {
            if (i10 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            m2Var.Q(z10);
        }
        this.f29697u = i10;
    }

    public void Y(com.lowagie.text.j jVar) {
        if (this.C != null) {
            this.C = null;
            this.f29696t.L(null);
        }
        this.f29696t.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(float f10) {
        float B = B() - f0();
        float z10 = z() + e0();
        float g02 = (f10 - g0()) - d0();
        if (D() != 90 && D() != 270) {
            this.f29696t.G(z10, g02 + 0.001f, B, 0.0f);
        } else {
            this.f29696t.G(0.0f, z10, g02 + 0.001f, B);
        }
        try {
            this.f29696t.p(true);
        } catch (DocumentException unused) {
        }
    }

    public k2 a0() {
        return this.G;
    }

    public int b0() {
        return this.D;
    }

    public l c0() {
        return this.f29696t;
    }

    public float d0() {
        float f10;
        if (r0()) {
            float s10 = s();
            if (K()) {
                f10 = 1.0f;
            } else {
                f10 = 2.0f;
            }
            return this.f29701y + (s10 / f10);
        }
        return this.f29701y;
    }

    public float e0() {
        float f10;
        if (r0()) {
            float t10 = t();
            if (K()) {
                f10 = 1.0f;
            } else {
                f10 = 2.0f;
            }
            return this.f29698v + (t10 / f10);
        }
        return this.f29698v;
    }

    public float f0() {
        float f10;
        if (r0()) {
            float u10 = u();
            if (K()) {
                f10 = 1.0f;
            } else {
                f10 = 2.0f;
            }
            return this.f29699w + (u10 / f10);
        }
        return this.f29699w;
    }

    public float g0() {
        float f10;
        if (r0()) {
            float v10 = v();
            if (K()) {
                f10 = 1.0f;
            } else {
                f10 = 2.0f;
            }
            return this.f29700x + (v10 / f10);
        }
        return this.f29700x;
    }

    public float h0() {
        return this.f29702z;
    }

    public int i0() {
        return this.f29696t.i();
    }

    public com.lowagie.text.o j0() {
        return this.F;
    }

    public float k0() {
        boolean z10;
        float E;
        float e02;
        float f10;
        float w02;
        float v02;
        if (D() != 90 && D() != 270) {
            z10 = false;
        } else {
            z10 = true;
        }
        com.lowagie.text.o j02 = j0();
        if (j02 != null) {
            j02.S0(100.0f);
            if (z10) {
                w02 = j02.v0();
            } else {
                w02 = j02.w0();
            }
            j02.S0(((((B() - f0()) - e0()) - z()) / w02) * 100.0f);
            if (z10) {
                v02 = j02.w0();
            } else {
                v02 = j02.v0();
            }
            S(((E() - g0()) - d0()) - v02);
        } else if ((z10 && p0()) || c0() == null) {
            S(E() - h0());
        } else {
            l e10 = l.e(c0());
            float f11 = 20000.0f;
            if (z10) {
                E = B() - f0();
                f10 = z() + e0();
                e02 = 0.0f;
            } else {
                if (!q0()) {
                    f11 = B() - f0();
                }
                E = E() - g0();
                e02 = e0() + z();
                if (p0()) {
                    f10 = (E() + d0()) - h0();
                } else {
                    f10 = -1.07374182E9f;
                }
            }
            l2.h(e10, e02, f10, f11, E);
            try {
                e10.p(true);
                if (z10) {
                    S(((E() - g0()) - d0()) - e10.k());
                } else {
                    float n10 = e10.n();
                    if (s0()) {
                        n10 += e10.j();
                    }
                    S(n10 - d0());
                }
            } catch (DocumentException e11) {
                throw new ExceptionConverter(e11);
            }
        }
        float y10 = y();
        if (p0()) {
            return h0();
        }
        if (y10 < l0()) {
            return l0();
        }
        return y10;
    }

    public float l0() {
        return this.A;
    }

    public int m0() {
        return this.E;
    }

    public int n0() {
        return this.f29696t.m();
    }

    public int o0() {
        return this.f29697u;
    }

    public boolean p0() {
        if (h0() > 0.0f) {
            return true;
        }
        return false;
    }

    public boolean q0() {
        return this.B;
    }

    public boolean r0() {
        return this.I;
    }

    public boolean s0() {
        return this.H;
    }

    public void t0(k2 k2Var) {
        if (k2Var == null) {
            this.G = null;
            return;
        }
        k2 k2Var2 = this.G;
        if (k2Var2 == null) {
            this.G = k2Var;
        } else if (k2Var2 instanceof of.a) {
            ((of.a) k2Var2).b(k2Var);
        } else {
            of.a aVar = new of.a();
            aVar.b(this.G);
            aVar.b(k2Var);
            this.G = aVar;
        }
    }

    public void u0(int i10) {
        this.D = i10;
    }

    public void v0(l lVar) {
        this.f29696t = lVar;
    }

    public void w0(float f10) {
        this.f29702z = f10;
        this.A = 0.0f;
    }

    public void x0(int i10) {
        this.f29696t.t(i10);
    }

    public void y0(float f10, float f11) {
        this.f29696t.D(f10, f11);
    }

    public void z0(float f10) {
        this.A = f10;
        this.f29702z = 0.0f;
    }

    public j2(com.lowagie.text.d0 d0Var) {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        l lVar = new l(null);
        this.f29696t = lVar;
        this.f29697u = 4;
        this.f29698v = 2.0f;
        this.f29699w = 2.0f;
        this.f29700x = 2.0f;
        this.f29701y = 2.0f;
        this.f29702z = 0.0f;
        this.B = false;
        this.D = 1;
        this.E = 1;
        this.I = false;
        this.f28871j = 0.5f;
        this.f28869h = 15;
        this.J = d0Var;
        lVar.b(d0Var);
        this.f29696t.D(0.0f, 1.0f);
    }

    public j2(com.lowagie.text.o oVar, boolean z10) {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        l lVar = new l(null);
        this.f29696t = lVar;
        this.f29697u = 4;
        this.f29698v = 2.0f;
        this.f29699w = 2.0f;
        this.f29700x = 2.0f;
        this.f29701y = 2.0f;
        this.f29702z = 0.0f;
        this.B = false;
        this.D = 1;
        this.E = 1;
        this.I = false;
        this.f28871j = 0.5f;
        this.f28869h = 15;
        if (z10) {
            this.F = oVar;
            lVar.D(0.0f, 1.0f);
            B0(this.f28871j / 2.0f);
            return;
        }
        com.lowagie.text.d0 d0Var = new com.lowagie.text.d0(new com.lowagie.text.f(oVar, 0.0f, 0.0f));
        this.J = d0Var;
        lVar.b(d0Var);
        this.f29696t.D(0.0f, 1.0f);
        B0(0.0f);
    }

    public j2(m2 m2Var) {
        this(m2Var, (j2) null);
    }

    public j2(m2 m2Var, j2 j2Var) {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        l lVar = new l(null);
        this.f29696t = lVar;
        this.f29697u = 4;
        this.f29698v = 2.0f;
        this.f29699w = 2.0f;
        this.f29700x = 2.0f;
        this.f29701y = 2.0f;
        this.f29702z = 0.0f;
        this.B = false;
        this.D = 1;
        this.E = 1;
        this.I = false;
        this.f28871j = 0.5f;
        this.f28869h = 15;
        lVar.D(0.0f, 1.0f);
        this.C = m2Var;
        m2Var.c0(100.0f);
        m2Var.Q(true);
        this.f29696t.a(m2Var);
        if (j2Var != null) {
            i(j2Var);
            this.f29697u = j2Var.f29697u;
            this.f29698v = j2Var.f29698v;
            this.f29699w = j2Var.f29699w;
            this.f29700x = j2Var.f29700x;
            this.f29701y = j2Var.f29701y;
            this.D = j2Var.D;
            this.E = j2Var.E;
            this.G = j2Var.G;
            this.H = j2Var.H;
            this.I = j2Var.I;
            this.K = j2Var.K;
            return;
        }
        B0(0.0f);
    }

    public j2(j2 j2Var) {
        super(j2Var.f28862a, j2Var.f28863b, j2Var.f28864c, j2Var.f28865d);
        this.f29696t = new l(null);
        this.f29697u = 4;
        this.f29698v = 2.0f;
        this.f29699w = 2.0f;
        this.f29700x = 2.0f;
        this.f29701y = 2.0f;
        this.f29702z = 0.0f;
        this.B = false;
        this.D = 1;
        this.E = 1;
        this.I = false;
        i(j2Var);
        this.f29697u = j2Var.f29697u;
        this.f29698v = j2Var.f29698v;
        this.f29699w = j2Var.f29699w;
        this.f29700x = j2Var.f29700x;
        this.f29701y = j2Var.f29701y;
        this.J = j2Var.J;
        this.f29702z = j2Var.f29702z;
        this.A = j2Var.A;
        this.B = j2Var.B;
        this.D = j2Var.D;
        this.E = j2Var.E;
        m2 m2Var = j2Var.C;
        if (m2Var != null) {
            this.C = new m2(m2Var);
        }
        this.F = com.lowagie.text.o.p0(j2Var.F);
        this.G = j2Var.G;
        this.H = j2Var.H;
        this.f29696t = l.e(j2Var.f29696t);
        this.I = j2Var.I;
        this.K = j2Var.K;
    }
}
