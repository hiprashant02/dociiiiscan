package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
/* compiled from: PdfICCBased.java */
/* loaded from: classes4.dex */
public class q1 extends h3 {
    public q1(tj.a aVar, int i10) {
        try {
            int d10 = aVar.d();
            if (d10 != 1) {
                if (d10 != 3) {
                    if (d10 == 4) {
                        D(a2.A, a2.J3);
                    } else {
                        throw new PdfException(p003if.a.b("1.component.s.is.not.supported", d10));
                    }
                } else {
                    D(a2.A, a2.I3);
                }
            } else {
                D(a2.A, a2.H3);
            }
            D(a2.f29307z7, new d2(d10));
            this.f29624a = aVar.a();
            I(i10);
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }
}
