package com.lowagie.text.pdf;
/* compiled from: PdfTemplate.java */
/* loaded from: classes4.dex */
public class m3 extends w0 {

    /* renamed from: o  reason: collision with root package name */
    protected int f29785o;

    /* renamed from: p  reason: collision with root package name */
    protected u1 f29786p;

    /* renamed from: q  reason: collision with root package name */
    protected j0 f29787q;

    /* renamed from: r  reason: collision with root package name */
    protected com.lowagie.text.e0 f29788r;

    /* renamed from: s  reason: collision with root package name */
    protected p0 f29789s;

    /* renamed from: t  reason: collision with root package name */
    protected f2 f29790t;

    /* JADX INFO: Access modifiers changed from: protected */
    public m3() {
        super(null);
        this.f29788r = new com.lowagie.text.e0(0.0f, 0.0f);
        this.f29785o = 1;
    }

    public static m3 e1(q3 q3Var, float f10, float f11) {
        return f1(q3Var, f10, f11, null);
    }

    static m3 f1(q3 q3Var, float f10, float f11, a2 a2Var) {
        m3 m3Var = new m3(q3Var);
        m3Var.s1(f10);
        m3Var.q1(f11);
        q3Var.q(m3Var, a2Var);
        return m3Var;
    }

    @Override // com.lowagie.text.pdf.w0
    public w0 M() {
        m3 m3Var = new m3();
        m3Var.f30006b = this.f30006b;
        m3Var.f30007c = this.f30007c;
        m3Var.f29786p = this.f29786p;
        m3Var.f29787q = this.f29787q;
        m3Var.f29788r = new com.lowagie.text.e0(this.f29788r);
        m3Var.f29790t = this.f29790t;
        p0 p0Var = this.f29789s;
        if (p0Var != null) {
            m3Var.f29789s = new p0(p0Var);
        }
        m3Var.f30010f = this.f30010f;
        return m3Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.w0
    public j0 O() {
        return this.f29787q;
    }

    public com.lowagie.text.e0 g1() {
        return this.f29788r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h3 h1(int i10) {
        return new n1(this, i10);
    }

    public o3 i1() {
        return null;
    }

    public float j1() {
        return this.f29788r.y();
    }

    public u1 k1() {
        if (this.f29786p == null) {
            this.f29786p = this.f30006b.f0();
        }
        return this.f29786p;
    }

    public f2 l1() {
        return this.f29790t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p0 m1() {
        return this.f29789s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h2 n1() {
        return O().i();
    }

    public int o1() {
        return this.f29785o;
    }

    public float p1() {
        return this.f29788r.H();
    }

    public void q1(float f10) {
        this.f29788r.S(0.0f);
        this.f29788r.W(f10);
    }

    public void r1(float f10, float f11, float f12, float f13, float f14, float f15) {
        p0 p0Var = new p0();
        this.f29789s = p0Var;
        p0Var.s(new d2(f10));
        this.f29789s.s(new d2(f11));
        this.f29789s.s(new d2(f12));
        this.f29789s.s(new d2(f13));
        this.f29789s.s(new d2(f14));
        this.f29789s.s(new d2(f15));
    }

    public void s1(float f10) {
        this.f29788r.T(0.0f);
        this.f29788r.V(f10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m3(q3 q3Var) {
        super(q3Var);
        this.f29788r = new com.lowagie.text.e0(0.0f, 0.0f);
        this.f29785o = 1;
        j0 j0Var = new j0();
        this.f29787q = j0Var;
        j0Var.b(q3Var.O());
        this.f29786p = this.f30006b.f0();
    }
}
