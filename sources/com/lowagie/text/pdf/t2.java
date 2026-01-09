package com.lowagie.text.pdf;
/* compiled from: PdfPatternPainter.java */
/* loaded from: classes4.dex */
public final class t2 extends m3 {

    /* renamed from: u  reason: collision with root package name */
    float f29959u;

    /* renamed from: v  reason: collision with root package name */
    float f29960v;

    /* renamed from: w  reason: collision with root package name */
    boolean f29961w;

    /* renamed from: x  reason: collision with root package name */
    sj.a f29962x;

    private t2() {
        this.f29961w = false;
        this.f29785o = 3;
    }

    public void A1(float f10) {
        this.f29960v = f10;
    }

    @Override // com.lowagie.text.pdf.w0
    public void G0(t2 t2Var) {
        t1();
        super.G0(t2Var);
    }

    @Override // com.lowagie.text.pdf.w0
    public void I0(t2 t2Var, sj.a aVar, float f10) {
        t1();
        super.I0(t2Var, aVar, f10);
    }

    @Override // com.lowagie.text.pdf.w0
    public void J0(t2 t2Var) {
        t1();
        super.J0(t2Var);
    }

    @Override // com.lowagie.text.pdf.w0
    public void L0(t2 t2Var, sj.a aVar, float f10) {
        t1();
        super.L0(t2Var, aVar, f10);
    }

    @Override // com.lowagie.text.pdf.m3, com.lowagie.text.pdf.w0
    public w0 M() {
        t2 t2Var = new t2();
        t2Var.f30006b = this.f30006b;
        t2Var.f30007c = this.f30007c;
        t2Var.f29786p = this.f29786p;
        t2Var.f29787q = this.f29787q;
        t2Var.f29788r = new com.lowagie.text.e0(this.f29788r);
        t2Var.f29959u = this.f29959u;
        t2Var.f29960v = this.f29960v;
        t2Var.f29789s = this.f29789s;
        t2Var.f29961w = this.f29961w;
        t2Var.f29962x = this.f29962x;
        return t2Var;
    }

    @Override // com.lowagie.text.pdf.w0
    public void d0() {
        t1();
        super.d0();
    }

    @Override // com.lowagie.text.pdf.w0
    public void e0() {
        t1();
        super.e0();
    }

    @Override // com.lowagie.text.pdf.w0
    public void f0() {
        t1();
        super.f0();
    }

    @Override // com.lowagie.text.pdf.w0
    public void g(com.lowagie.text.o oVar, float f10, float f11, float f12, float f13, float f14, float f15) {
        if (this.f29961w && !oVar.M0()) {
            t1();
        }
        super.g(oVar, f10, f11, f12, f13, f14, f15);
    }

    @Override // com.lowagie.text.pdf.w0
    public void g0() {
        t1();
        super.g0();
    }

    @Override // com.lowagie.text.pdf.w0
    public void q0(e3 e3Var, float f10) {
        t1();
        super.q0(e3Var, f10);
    }

    @Override // com.lowagie.text.pdf.w0
    public void r0(sj.a aVar) {
        t1();
        super.r0(aVar);
    }

    @Override // com.lowagie.text.pdf.w0
    public void s0(e3 e3Var, float f10) {
        t1();
        super.s0(e3Var, f10);
    }

    @Override // com.lowagie.text.pdf.w0
    public void t0(sj.a aVar) {
        t1();
        super.t0(aVar);
    }

    void t1() {
        if (!this.f29961w) {
            return;
        }
        throw new RuntimeException(p003if.a.a("colors.are.not.allowed.in.uncolored.tile.patterns"));
    }

    public sj.a u1() {
        return this.f29962x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s2 v1(int i10) {
        return new s2(this, i10);
    }

    @Override // com.lowagie.text.pdf.w0
    public void w0(float f10) {
        t1();
        super.w0(f10);
    }

    public float w1() {
        return this.f29959u;
    }

    public float x1() {
        return this.f29960v;
    }

    public boolean y1() {
        return this.f29961w;
    }

    public void z1(float f10) {
        this.f29959u = f10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t2(q3 q3Var) {
        super(q3Var);
        this.f29961w = false;
        this.f29785o = 3;
    }
}
