package rf;

import com.lowagie.text.pdf.PdfXConformanceException;
import com.lowagie.text.pdf.a2;
import com.lowagie.text.pdf.d1;
import com.lowagie.text.pdf.d2;
import com.lowagie.text.pdf.h2;
import com.lowagie.text.pdf.i3;
import com.lowagie.text.pdf.k0;
import com.lowagie.text.pdf.p;
import com.lowagie.text.pdf.p0;
import com.lowagie.text.pdf.p1;
import com.lowagie.text.pdf.q3;
import com.lowagie.text.pdf.r1;
import com.lowagie.text.pdf.u3;
import com.lowagie.text.pdf.w3;
/* compiled from: PdfXConformanceImp.java */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    protected int f51901a = 0;

    public static void a(q3 q3Var, int i10, Object obj) {
        h2 s10;
        if (q3Var != null && q3Var.n0()) {
            int b02 = q3Var.b0();
            if (i10 != 1) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            if (i10 != 6) {
                                if (i10 == 7) {
                                    throw new PdfXConformanceException(p003if.a.a("layers.are.not.allowed"));
                                }
                                return;
                            }
                            d1 d1Var = (d1) obj;
                            h2 s11 = d1Var.s(a2.f29146m0);
                            if (s11 != null && !p1.f29830k.equals(s11) && !p1.f29831l.equals(s11)) {
                                throw new PdfXConformanceException(p003if.a.c("blend.mode.1.not.allowed", s11.toString()));
                            }
                            h2 s12 = d1Var.s(a2.f29266w0);
                            if (s12 != null) {
                                double s13 = ((d2) s12).s();
                                if (s13 != 1.0d) {
                                    throw new PdfXConformanceException(p003if.a.c("transparency.is.not.allowed.ca.eq.1", String.valueOf(s13)));
                                }
                            }
                            h2 s14 = d1Var.s(a2.f29278x0);
                            if (s14 != null) {
                                double s15 = ((d2) s14).s();
                                if (s15 != 1.0d) {
                                    throw new PdfXConformanceException(p003if.a.c("transparency.is.not.allowed.ca.eq.1", String.valueOf(s15)));
                                }
                                return;
                            }
                            return;
                        }
                        r1 r1Var = (r1) obj;
                        if (r1Var.s(a2.f29310za) == null) {
                            if (b02 != 1 || (s10 = r1Var.s(a2.M2)) == null) {
                                return;
                            }
                            if (s10.i()) {
                                if (a2.I3.equals(s10)) {
                                    throw new PdfXConformanceException(p003if.a.a("colorspace.rgb.is.not.allowed"));
                                }
                                return;
                            } else if (s10.f() && a2.f29302z0.equals(((p0) s10).E(0))) {
                                throw new PdfXConformanceException(p003if.a.a("colorspace.calrgb.is.not.allowed"));
                            } else {
                                return;
                            }
                        }
                        throw new PdfXConformanceException(p003if.a.a("the.smask.key.is.not.allowed.in.images"));
                    }
                    com.lowagie.text.pdf.c cVar = (com.lowagie.text.pdf.c) obj;
                    if (!cVar.I()) {
                        throw new PdfXConformanceException(p003if.a.c("all.the.fonts.must.be.embedded.this.one.isn.t.1", cVar.w()));
                    }
                } else if (b02 == 1) {
                    throw new PdfXConformanceException(p003if.a.a("colorspace.rgb.is.not.allowed"));
                }
            } else if (b02 == 1) {
                if (obj instanceof p) {
                    p pVar = (p) obj;
                    int g10 = pVar.g();
                    if (g10 != 0) {
                        if (g10 != 3) {
                            if (g10 != 4) {
                                if (g10 == 5) {
                                    a(q3Var, 1, ((u3) pVar).k().M().c());
                                    return;
                                }
                                return;
                            }
                            a(q3Var, 1, ((k0) pVar).k().u1());
                            return;
                        }
                        a(q3Var, 1, ((w3) pVar).k().a());
                        return;
                    }
                    throw new PdfXConformanceException(p003if.a.a("colorspace.rgb.is.not.allowed"));
                } else if (!(obj instanceof sj.a)) {
                } else {
                    throw new PdfXConformanceException(p003if.a.a("colorspace.rgb.is.not.allowed"));
                }
            }
        }
    }

    public void b(d1 d1Var) {
        if (f() && !e()) {
            a2 a2Var = a2.f29284x8;
            if (d1Var.s(a2Var) == null) {
                d1 d1Var2 = new d1(a2.f29272w8);
                d1Var2.D(a2.f29248u8, new i3("SWOP CGATS TR 001-1995"));
                d1Var2.D(a2.f29260v8, new i3("CGATS TR 001"));
                d1Var2.D(a2.G9, new i3("http://www.color.org"));
                d1Var2.D(a2.f29186p6, new i3(""));
                d1Var2.D(a2.f29094ha, a2.G5);
                d1Var.D(a2Var, new p0(d1Var2));
            }
        }
    }

    public void c(d1 d1Var) {
        if (f() && !e()) {
            a2 a2Var = a2.H5;
            if (d1Var.s(a2Var) == null) {
                if (g()) {
                    d1Var.D(a2Var, new i3("PDF/X-1:2001"));
                    d1Var.D(new a2("GTS_PDFXConformance"), new i3("PDF/X-1a:2001"));
                } else if (h()) {
                    d1Var.D(a2Var, new i3("PDF/X-3:2002"));
                }
            }
            a2 a2Var2 = a2.f29263vb;
            if (d1Var.s(a2Var2) == null) {
                d1Var.D(a2Var2, new i3("Pdf document"));
            }
            a2 a2Var3 = a2.f29087h3;
            if (d1Var.s(a2Var3) == null) {
                d1Var.D(a2Var3, new i3("Unknown"));
            }
            a2 a2Var4 = a2.Kb;
            if (d1Var.s(a2Var4) == null) {
                d1Var.D(a2Var4, new a2("False"));
            }
        }
    }

    public int d() {
        return this.f51901a;
    }

    public boolean e() {
        int i10 = this.f51901a;
        if (i10 != 3 && i10 != 4) {
            return false;
        }
        return true;
    }

    public boolean f() {
        if (this.f51901a != 0) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f51901a == 1) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f51901a == 2) {
            return true;
        }
        return false;
    }
}
