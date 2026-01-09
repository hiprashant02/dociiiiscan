package com.lowagie.text.pdf;
/* compiled from: PdfImportedPage.java */
/* loaded from: classes4.dex */
public class s1 extends m3 {

    /* renamed from: u  reason: collision with root package name */
    x2 f29949u;

    /* renamed from: v  reason: collision with root package name */
    int f29950v;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s1(x2 x2Var, q3 q3Var, int i10) {
        this.f29949u = x2Var;
        this.f29950v = i10;
        this.f30006b = q3Var;
        com.lowagie.text.e0 a12 = x2Var.d().a1(i10);
        this.f29788r = a12;
        r1(1.0f, 0.0f, 0.0f, 1.0f, -a12.z(), -this.f29788r.w());
        this.f29785o = 2;
    }

    @Override // com.lowagie.text.pdf.m3, com.lowagie.text.pdf.w0
    public w0 M() {
        v1();
        return null;
    }

    @Override // com.lowagie.text.pdf.w0
    public void g(com.lowagie.text.o oVar, float f10, float f11, float f12, float f13, float f14, float f15) {
        v1();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.m3
    public h3 h1(int i10) {
        return this.f29949u.a(this.f29950v, i10);
    }

    @Override // com.lowagie.text.pdf.w0
    public void k(m3 m3Var, float f10, float f11, float f12, float f13, float f14, float f15) {
        v1();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.m3
    public h2 n1() {
        return this.f29949u.f(this.f29950v);
    }

    @Override // com.lowagie.text.pdf.w0
    public void q0(e3 e3Var, float f10) {
        v1();
    }

    @Override // com.lowagie.text.pdf.w0
    public void s0(e3 e3Var, float f10) {
        v1();
    }

    public int t1() {
        return this.f29950v;
    }

    @Override // com.lowagie.text.pdf.w0
    public void u0(c cVar, float f10) {
        v1();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x2 u1() {
        return this.f29949u;
    }

    void v1() {
        throw new RuntimeException(p003if.a.a("content.can.not.be.added.to.a.pdfimportedpage"));
    }
}
