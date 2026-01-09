package com.lowagie.text.pdf;

import com.ironsource.b9;
import java.net.URL;
/* compiled from: PdfAction.java */
/* loaded from: classes4.dex */
public class m0 extends d1 {
    public m0() {
    }

    public static m0 I(String str, k1 k1Var, String str2, u1 u1Var) {
        m0 m0Var = new m0();
        m0Var.D(a2.f29094ha, a2.I9);
        m0Var.D(a2.f29273w9, new z2(str, k1Var, str2));
        m0Var.D(new a2("OP"), new d2(0));
        m0Var.D(new a2("AN"), u1Var);
        return m0Var;
    }

    public m0(URL url) {
        this(url.toExternalForm());
    }

    public m0(String str) {
        this(str, false);
    }

    public m0(String str, boolean z10) {
        a2 a2Var = a2.f29094ha;
        a2 a2Var2 = a2.f29057ec;
        D(a2Var, a2Var2);
        D(a2Var2, new i3(str));
        if (z10) {
            D(a2.f29270w6, q0.f29843e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0(u1 u1Var) {
        D(a2.f29094ha, a2.B5);
        D(a2.f29171o3, u1Var);
    }

    public m0(String str, String str2) {
        D(a2.f29094ha, a2.D5);
        D(a2.B4, new i3(str));
        D(a2.f29171o3, new i3(str2));
    }

    public m0(String str, int i10) {
        D(a2.f29094ha, a2.D5);
        D(a2.B4, new i3(str));
        a2 a2Var = a2.f29171o3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b9.i.f23666d);
        sb2.append(i10 - 1);
        sb2.append(" /FitH 10000]");
        D(a2Var, new y1(sb2.toString()));
    }

    public m0(int i10) {
        a2 a2Var = a2.f29094ha;
        D(a2Var, a2.G7);
        if (i10 == 1) {
            D(a2.f29307z7, a2.Q4);
        } else if (i10 == 2) {
            D(a2.f29307z7, a2.f29067f9);
        } else if (i10 == 3) {
            D(a2.f29307z7, a2.O7);
        } else if (i10 == 4) {
            D(a2.f29307z7, a2.P6);
        } else if (i10 == 5) {
            D(a2Var, a2.B6);
            D(a2.F6, new i3("this.print(true);\r"));
        } else {
            throw new RuntimeException(p003if.a.a("invalid.named.action"));
        }
    }

    public m0(String str, String str2, String str3, String str4) {
        D(a2.f29094ha, a2.Q6);
        if (str2 == null && str3 == null && str4 == null) {
            D(a2.B4, new i3(str));
            return;
        }
        d1 d1Var = new d1();
        d1Var.D(a2.B4, new i3(str));
        if (str2 != null) {
            d1Var.D(a2.f29296y8, new i3(str2));
        }
        if (str3 != null) {
            d1Var.D(a2.W7, new i3(str3));
        }
        if (str4 != null) {
            d1Var.D(a2.f29171o3, new i3(str4));
        }
        D(a2.Kc, d1Var);
    }
}
