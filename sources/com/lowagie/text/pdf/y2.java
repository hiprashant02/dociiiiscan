package com.lowagie.text.pdf;
/* compiled from: PdfRectangle.java */
/* loaded from: classes4.dex */
public class y2 extends p0 {

    /* renamed from: e  reason: collision with root package name */
    private float f30116e;

    /* renamed from: f  reason: collision with root package name */
    private float f30117f;

    /* renamed from: g  reason: collision with root package name */
    private float f30118g;

    /* renamed from: h  reason: collision with root package name */
    private float f30119h;

    public y2(float f10, float f11, float f12, float f13, int i10) {
        this.f30116e = 0.0f;
        this.f30117f = 0.0f;
        this.f30118g = 0.0f;
        this.f30119h = 0.0f;
        if (i10 != 90 && i10 != 270) {
            this.f30116e = f10;
            this.f30117f = f11;
            this.f30118g = f12;
            this.f30119h = f13;
        } else {
            this.f30116e = f11;
            this.f30117f = f10;
            this.f30118g = f13;
            this.f30119h = f12;
        }
        super.s(new d2(this.f30116e));
        super.s(new d2(this.f30117f));
        super.s(new d2(this.f30118g));
        super.s(new d2(this.f30119h));
    }

    public float J() {
        return this.f30117f;
    }

    public float K() {
        return this.f30116e;
    }

    public float L() {
        return this.f30118g;
    }

    public float M() {
        return this.f30119h;
    }

    @Override // com.lowagie.text.pdf.p0
    public boolean s(h2 h2Var) {
        return false;
    }

    @Override // com.lowagie.text.pdf.p0
    public boolean t(float[] fArr) {
        return false;
    }

    @Override // com.lowagie.text.pdf.p0
    public boolean u(int[] iArr) {
        return false;
    }

    public y2(float f10, float f11, float f12, float f13) {
        this(f10, f11, f12, f13, 0);
    }

    public y2(com.lowagie.text.e0 e0Var, int i10) {
        this(e0Var.z(), e0Var.w(), e0Var.B(), e0Var.E(), i10);
    }

    public y2(com.lowagie.text.e0 e0Var) {
        this(e0Var.z(), e0Var.w(), e0Var.B(), e0Var.E(), 0);
    }

    @Override // com.lowagie.text.pdf.p0
    public void v(h2 h2Var) {
    }
}
