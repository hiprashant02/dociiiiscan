package com.lowagie.text.pdf;

import java.util.List;
/* compiled from: PdfFormField.java */
/* loaded from: classes4.dex */
public class m1 extends n0 {
    public static final a2 L;
    public static final a2 M;
    public static final a2 N;
    public static final a2 O;
    public static final a2 P;
    public static final a2 Q;
    static a2[] R;
    protected m1 J;
    protected List<m1> K;

    static {
        a2 a2Var = a2.f29059f;
        L = a2Var;
        M = a2.S;
        N = a2.f29094ha;
        O = a2.f29307z7;
        P = a2Var;
        Q = a2.f29296y8;
        R = new a2[]{a2.f29050e5, a2.Xc, a2.M2, a2.M8};
    }

    protected m1(q3 q3Var) {
        super(q3Var, null);
        this.f29807n = true;
        this.f29808o = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void V(d1 d1Var, d1 d1Var2) {
        W(d1Var, d1Var2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void W(d1 d1Var, d1 d1Var2, g3 g3Var) {
        a2[] a2VarArr;
        for (a2 a2Var : R) {
            d1 u10 = d1Var2.u(a2Var);
            if (u10 != null) {
                d1 d1Var3 = (d1) w2.s1(d1Var.s(a2Var), d1Var);
                if (d1Var3 == null) {
                    d1Var3 = new d1();
                }
                d1Var3.C(u10);
                d1Var.D(a2Var, d1Var3);
                if (g3Var != null) {
                    g3Var.V0(d1Var3);
                }
            }
        }
    }

    public static n0 X(n0 n0Var) {
        m1 m1Var;
        if (n0Var.P()) {
            m1 m1Var2 = new m1(n0Var.f29804k);
            m1 m1Var3 = (m1) n0Var;
            m1Var2.J = m1Var3.J;
            m1Var2.K = m1Var3.K;
            m1Var = m1Var2;
        } else {
            m1Var = new n0(n0Var.f29804k, null);
        }
        m1Var.B(n0Var);
        m1Var.f29807n = n0Var.f29807n;
        m1Var.f29808o = n0Var.f29808o;
        m1Var.f29806m = n0Var.f29806m;
        return m1Var;
    }

    @Override // com.lowagie.text.pdf.n0
    public void S() {
        this.f29809p = true;
        m1 m1Var = this.J;
        if (m1Var != null) {
            D(a2.H8, m1Var.L());
        }
        if (this.K != null) {
            p0 p0Var = new p0();
            for (m1 m1Var2 : this.K) {
                p0Var.s(m1Var2.L());
            }
            D(a2.I6, p0Var);
        }
        if (this.f29806m == null) {
            return;
        }
        d1 d1Var = new d1();
        for (m3 m3Var : this.f29806m.keySet()) {
            V(d1Var, (d1) m3Var.n1());
        }
        D(a2.X3, d1Var);
    }

    public List<m1> T() {
        return this.K;
    }

    public m1 U() {
        return this.J;
    }
}
