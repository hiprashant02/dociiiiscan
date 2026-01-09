package com.lowagie.text.pdf;

import java.util.HashMap;
import java.util.Map;
/* compiled from: PdfAcroForm.java */
/* loaded from: classes4.dex */
public class l0 extends d1 {

    /* renamed from: k  reason: collision with root package name */
    private q3 f29738k;

    /* renamed from: l  reason: collision with root package name */
    private Map<m3, Object> f29739l = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    private p0 f29740m = new p0();

    /* renamed from: n  reason: collision with root package name */
    private p0 f29741n = new p0();

    /* renamed from: o  reason: collision with root package name */
    private int f29742o = 0;

    public l0(q3 q3Var) {
        this.f29738k = q3Var;
    }

    public void I(u1 u1Var) {
        this.f29740m.s(u1Var);
    }

    public void J(Map<m3, Object> map) {
        this.f29739l.putAll(map);
    }

    public boolean K() {
        if (this.f29740m.I() == 0) {
            return false;
        }
        D(a2.I4, this.f29740m);
        int i10 = this.f29742o;
        if (i10 != 0) {
            D(a2.f29250ua, new d2(i10));
        }
        if (this.f29741n.I() > 0) {
            D(a2.J2, this.f29741n);
        }
        if (this.f29739l.isEmpty()) {
            return true;
        }
        d1 d1Var = new d1();
        for (m3 m3Var : this.f29739l.keySet()) {
            m1.V(d1Var, (d1) m3Var.n1());
        }
        D(a2.X3, d1Var);
        D(a2.f29183p3, new i3("/Helv 0 Tf 0 g "));
        d1 d1Var2 = (d1) d1Var.s(a2.f29050e5);
        if (d1Var2 != null) {
            this.f29738k.H(d1Var2);
        }
        return true;
    }
}
