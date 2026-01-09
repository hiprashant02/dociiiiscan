package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
/* compiled from: PdfPattern.java */
/* loaded from: classes4.dex */
public class s2 extends h3 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public s2(t2 t2Var, int i10) {
        d2 d2Var = new d2(1);
        p0 m12 = t2Var.m1();
        if (m12 != null) {
            D(a2.f29091h7, m12);
        }
        D(a2.Tb, a2.M8);
        D(a2.X, new y2(t2Var.g1()));
        D(a2.K9, t2Var.n1());
        D(a2.f29203qb, d2Var);
        D(a2.N8, d2Var);
        if (t2Var.y1()) {
            D(a2.E8, new d2(2));
        } else {
            D(a2.E8, d2Var);
        }
        D(a2.Yc, new d2(t2Var.w1()));
        D(a2.f29033cd, new d2(t2Var.x1()));
        byte[] b12 = t2Var.b1(null);
        this.f29624a = b12;
        D(a2.T6, new d2(b12.length));
        try {
            I(i10);
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }
}
