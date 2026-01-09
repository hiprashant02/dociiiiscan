package com.lowagie.text.pdf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PdfContentParser.java */
/* loaded from: classes4.dex */
public class x0 {

    /* renamed from: a  reason: collision with root package name */
    private i0 f30078a;

    public x0(i0 i0Var) {
        this.f30078a = i0Var;
    }

    public boolean a() {
        while (this.f30078a.r()) {
            if (this.f30078a.m() != 4) {
                return true;
            }
        }
        return false;
    }

    public List<h2> b(List<h2> list) {
        h2 e10;
        if (list == null) {
            list = new ArrayList<>();
        } else {
            list.clear();
        }
        do {
            e10 = e();
            if (e10 == null) {
                break;
            }
            list.add(e10);
        } while (e10.q() != 200);
        return list;
    }

    public p0 c() {
        p0 p0Var = new p0();
        while (true) {
            h2 e10 = e();
            int i10 = -e10.q();
            if (i10 == 6) {
                return p0Var;
            }
            if (i10 != 8) {
                p0Var.s(e10);
            } else {
                throw new IOException(p003if.a.a("unexpected.gt.gt"));
            }
        }
    }

    public d1 d() {
        d1 d1Var = new d1();
        while (a()) {
            if (this.f30078a.m() == 8) {
                return d1Var;
            }
            if (this.f30078a.m() == 3) {
                a2 a2Var = new a2(this.f30078a.l(), false);
                h2 e10 = e();
                int i10 = -e10.q();
                if (i10 != 8) {
                    if (i10 != 6) {
                        d1Var.D(a2Var, e10);
                    } else {
                        throw new IOException(p003if.a.a("unexpected.close.bracket"));
                    }
                } else {
                    throw new IOException(p003if.a.a("unexpected.gt.gt"));
                }
            } else {
                throw new IOException(p003if.a.a("dictionary.key.is.not.a.name"));
            }
        }
        throw new IOException(p003if.a.a("unexpected.end.of.file"));
    }

    public h2 e() {
        if (!a()) {
            return null;
        }
        int m10 = this.f30078a.m();
        if (m10 != 1) {
            if (m10 != 2) {
                if (m10 != 3) {
                    if (m10 != 5) {
                        if (m10 != 7) {
                            if (m10 != 10) {
                                return new y1(-m10, this.f30078a.l());
                            }
                            return new y1(200, this.f30078a.l());
                        }
                        return d();
                    }
                    return c();
                }
                return new a2(this.f30078a.l(), false);
            }
            return new i3(this.f30078a.l(), null).v(this.f30078a.o());
        }
        return new d2(this.f30078a.l());
    }
}
