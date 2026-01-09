package com.lowagie.text.pdf;
/* compiled from: PdfSpotColor.java */
/* loaded from: classes4.dex */
public class e3 {

    /* renamed from: a  reason: collision with root package name */
    public a2 f29485a;

    /* renamed from: b  reason: collision with root package name */
    public sj.a f29486b;

    public e3(String str, sj.a aVar) {
        this.f29485a = new a2(str);
        this.f29486b = aVar;
    }

    public sj.a a() {
        return this.f29486b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h2 b(q3 q3Var) {
        o1 b10;
        p0 p0Var = new p0(a2.f29166na);
        p0Var.s(this.f29485a);
        sj.a aVar = this.f29486b;
        if (aVar instanceof p) {
            int i10 = ((p) aVar).E;
            if (i10 != 1) {
                if (i10 == 2) {
                    p0Var.s(a2.J3);
                    i iVar = (i) this.f29486b;
                    b10 = o1.b(q3Var, new float[]{0.0f, 1.0f}, null, new float[]{0.0f, 0.0f, 0.0f, 0.0f}, new float[]{iVar.l(), iVar.m(), iVar.n(), iVar.k()}, 1.0f);
                } else {
                    throw new RuntimeException(p003if.a.a("only.rgb.gray.and.cmyk.are.supported.as.alternative.color.spaces"));
                }
            } else {
                p0Var.s(a2.H3);
                b10 = o1.b(q3Var, new float[]{0.0f, 1.0f}, null, new float[]{0.0f}, new float[]{((v) this.f29486b).k()}, 1.0f);
            }
        } else {
            p0Var.s(a2.I3);
            b10 = o1.b(q3Var, new float[]{0.0f, 1.0f}, null, new float[]{1.0f, 1.0f, 1.0f}, new float[]{this.f29486b.f() / 255.0f, this.f29486b.d() / 255.0f, this.f29486b.c() / 255.0f}, 1.0f);
        }
        p0Var.s(b10.a());
        return p0Var;
    }
}
