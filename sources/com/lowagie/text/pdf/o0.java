package com.lowagie.text.pdf;

import java.util.HashMap;
import java.util.Map;
/* compiled from: PdfAppearance.java */
/* loaded from: classes4.dex */
public class o0 extends m3 {

    /* renamed from: u  reason: collision with root package name */
    public static final Map<String, a2> f29818u;

    static {
        HashMap hashMap = new HashMap();
        f29818u = hashMap;
        hashMap.put("Courier-BoldOblique", new a2("CoBO"));
        hashMap.put("Courier-Bold", new a2("CoBo"));
        hashMap.put("Courier-Oblique", new a2("CoOb"));
        hashMap.put("Courier", new a2("Cour"));
        hashMap.put("Helvetica-BoldOblique", new a2("HeBO"));
        hashMap.put("Helvetica-Bold", new a2("HeBo"));
        hashMap.put("Helvetica-Oblique", new a2("HeOb"));
        hashMap.put("Helvetica", a2.R5);
        hashMap.put("Symbol", new a2("Symb"));
        hashMap.put("Times-BoldItalic", new a2("TiBI"));
        hashMap.put("Times-Bold", new a2("TiBo"));
        hashMap.put("Times-Italic", new a2("TiIt"));
        hashMap.put("Times-Roman", new a2("TiRo"));
        hashMap.put("ZapfDingbats", a2.f29045dd);
        hashMap.put("HYSMyeongJo-Medium", new a2("HySm"));
        hashMap.put("HYGoThic-Medium", new a2("HyGo"));
        hashMap.put("HeiseiKakuGo-W5", new a2("KaGo"));
        hashMap.put("HeiseiMin-W3", new a2("KaMi"));
        hashMap.put("MHei-Medium", new a2("MHei"));
        hashMap.put("MSung-Light", new a2("MSun"));
        hashMap.put("STSong-Light", new a2("STSo"));
        hashMap.put("MSungStd-Light", new a2("MSun"));
        hashMap.put("STSongStd-Light", new a2("STSo"));
        hashMap.put("HYSMyeongJoStd-Medium", new a2("HySm"));
        hashMap.put("KozMinPro-Regular", new a2("KaMi"));
    }

    o0() {
        this.f30010f = 32;
    }

    @Override // com.lowagie.text.pdf.m3, com.lowagie.text.pdf.w0
    public w0 M() {
        o0 o0Var = new o0();
        o0Var.f30006b = this.f30006b;
        o0Var.f30007c = this.f30007c;
        o0Var.f29786p = this.f29786p;
        o0Var.f29787q = this.f29787q;
        o0Var.f29788r = new com.lowagie.text.e0(this.f29788r);
        o0Var.f29790t = this.f29790t;
        p0 p0Var = this.f29789s;
        if (p0Var != null) {
            o0Var.f29789s = new p0(p0Var);
        }
        o0Var.f30010f = this.f30010f;
        return o0Var;
    }

    @Override // com.lowagie.text.pdf.w0
    public void u0(c cVar, float f10) {
        r();
        this.f30008d.f30019c = f10;
        if (cVar.u() == 4) {
            this.f30008d.f30017a = new r(null, ((n) cVar).S(), cVar);
        } else {
            this.f30008d.f30017a = this.f30006b.u(cVar);
        }
        a2 a2Var = f29818u.get(cVar.w());
        if (a2Var == null) {
            if (cVar.K() && cVar.u() == 3) {
                a2Var = this.f30008d.f30017a.d();
            } else {
                a2Var = new a2(cVar.w());
                this.f30008d.f30017a.f(false);
            }
        }
        O().e(a2Var, this.f30008d.f30017a.e());
        this.f30005a.r(a2Var.d()).c(' ').f(f10).q(" Tf").u(this.f30010f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o0(u1 u1Var) {
        this.f29786p = u1Var;
    }
}
