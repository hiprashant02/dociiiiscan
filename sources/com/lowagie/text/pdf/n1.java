package com.lowagie.text.pdf;
/* compiled from: PdfFormXObject.java */
/* loaded from: classes4.dex */
public class n1 extends h3 {

    /* renamed from: v  reason: collision with root package name */
    public static final d2 f29811v = new d2(0);

    /* renamed from: w  reason: collision with root package name */
    public static final d2 f29812w = new d2(1);

    /* renamed from: x  reason: collision with root package name */
    public static final y1 f29813x = new y1("[1 0 0 1 0 0]");

    /* JADX INFO: Access modifiers changed from: package-private */
    public n1(m3 m3Var, int i10) {
        D(a2.Tb, a2.Xc);
        D(a2.Xa, a2.f29161n5);
        D(a2.K9, m3Var.n1());
        D(a2.X, new y2(m3Var.g1()));
        D(a2.f29173o5, f29812w);
        if (m3Var.l1() != null) {
            D(a2.f29004a8, m3Var.l1().b());
        }
        m3Var.i1();
        p0 m12 = m3Var.m1();
        if (m12 == null) {
            D(a2.f29091h7, f29813x);
        } else {
            D(a2.f29091h7, m12);
        }
        byte[] b12 = m3Var.b1(null);
        this.f29624a = b12;
        D(a2.T6, new d2(b12.length));
        I(i10);
    }
}
