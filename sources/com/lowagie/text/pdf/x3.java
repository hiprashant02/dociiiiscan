package com.lowagie.text.pdf;

import com.lowagie.text.pdf.g3;
/* compiled from: StampContent.java */
/* loaded from: classes4.dex */
public class x3 extends w0 {

    /* renamed from: o  reason: collision with root package name */
    g3.a f30098o;

    /* renamed from: p  reason: collision with root package name */
    j0 f30099p;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x3(g3 g3Var, g3.a aVar) {
        super(g3Var);
        this.f30098o = aVar;
        this.f30099p = aVar.f29597d;
    }

    @Override // com.lowagie.text.pdf.w0
    public w0 M() {
        return new x3((g3) this.f30006b, this.f30098o);
    }

    @Override // com.lowagie.text.pdf.w0
    j0 O() {
        return this.f30099p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.w0
    public void e(n0 n0Var) {
        ((g3) this.f30006b).B0(n0Var, this.f30098o.f29594a);
    }
}
