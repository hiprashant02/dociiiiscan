package com.cv.lufick.common.helper;

import android.text.TextUtils;
import com.cv.lufick.common.pdf_helper.IPDFFontFamily;
import com.cv.lufick.pdfpreviewcompress.helper.WatermarkUIHandler;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes2.dex */
public class PageLayoutManager extends com.lowagie.text.pdf.q2 {
    private int P;
    a3 Q;
    y2 R;

    /* renamed from: e  reason: collision with root package name */
    private com.lowagie.text.pdf.m2 f13283e;

    /* renamed from: l  reason: collision with root package name */
    private com.lowagie.text.pdf.m2 f13290l;

    /* renamed from: a  reason: collision with root package name */
    public float f13279a = z2.f13685a;

    /* renamed from: b  reason: collision with root package name */
    public float f13280b = z2.f13686b;

    /* renamed from: c  reason: collision with root package name */
    public float f13281c = z2.f13687c;

    /* renamed from: d  reason: collision with root package name */
    public float f13282d = z2.f13688d;

    /* renamed from: f  reason: collision with root package name */
    private String f13284f = z2.f13689e;

    /* renamed from: g  reason: collision with root package name */
    private int f13285g = z2.f13690f;

    /* renamed from: h  reason: collision with root package name */
    private int f13286h = z2.f13691g;

    /* renamed from: i  reason: collision with root package name */
    private String f13287i = z2.f13692h;

    /* renamed from: j  reason: collision with root package name */
    private int f13288j = z2.f13693i;

    /* renamed from: k  reason: collision with root package name */
    private int f13289k = z2.f13694j;

    /* renamed from: m  reason: collision with root package name */
    private String f13291m = z2.f13695k;

    /* renamed from: n  reason: collision with root package name */
    private int f13292n = z2.f13696l;

    /* renamed from: o  reason: collision with root package name */
    private int f13293o = z2.f13697m;

    /* renamed from: p  reason: collision with root package name */
    private String f13294p = z2.f13698n;

    /* renamed from: q  reason: collision with root package name */
    private int f13295q = z2.f13699o;

    /* renamed from: r  reason: collision with root package name */
    private int f13296r = z2.f13700p;

    /* renamed from: s  reason: collision with root package name */
    private String f13297s = z2.f13701q;

    /* renamed from: t  reason: collision with root package name */
    private PositionType f13298t = z2.f13702r;

    /* renamed from: u  reason: collision with root package name */
    private sj.a f13299u = z2.f13703s;

    /* renamed from: v  reason: collision with root package name */
    private sj.a f13300v = z2.f13704t;

    /* renamed from: w  reason: collision with root package name */
    private sj.a f13301w = z2.f13705u;

    /* renamed from: x  reason: collision with root package name */
    private sj.a f13302x = z2.f13706v;

    /* renamed from: y  reason: collision with root package name */
    private sj.a f13303y = z2.f13707w;

    /* renamed from: z  reason: collision with root package name */
    private IPDFFontFamily f13304z = z2.f13708x;
    private IPDFFontFamily A = z2.f13709y;
    private IPDFFontFamily B = z2.f13710z;
    private int C = z2.A;
    private int D = z2.B;
    private boolean E = z2.C;
    private boolean F = z2.D;
    private boolean G = z2.F;
    private boolean H = z2.G;
    private boolean I = z2.H;
    private boolean J = z2.I;
    private int K = z2.J;
    private boolean L = z2.K;
    private boolean M = z2.L;
    private boolean N = false;
    private int O = 1;

    /* loaded from: classes2.dex */
    public enum PositionType {
        HEADER,
        FOOTER,
        ALIGN_LEFT,
        ALIGN_CENTER,
        ALIGN_RIGHT
    }

    public PageLayoutManager(y2 y2Var, WatermarkUIHandler.PDFType pDFType) {
        this.R = y2Var;
        this.Q = new a3(pDFType);
        try {
            B();
            C();
            A();
            z();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void A() {
        this.F = z2.c("PDF_SKEY_isHeaderTitleEnabled", z2.D);
        this.I = z2.c("PDF_SKEY_headerTitleSOFP", z2.H);
        this.f13284f = z2.l("PDF_SKEY_hTitle", z2.f13689e);
        this.f13285g = z2.g("PDF_SKEY_hTitleSize", z2.f13690f);
        PositionType positionType = PositionType.ALIGN_LEFT;
        this.f13286h = z2.b("PDF_SKEY_hTitleAlignment", positionType);
        this.f13287i = z2.l("PDF_SKEY_hSubtitle", z2.f13692h);
        this.f13288j = z2.g("PDF_SKEY_hSubTitleSize", z2.f13693i);
        this.f13289k = z2.b("PDF_SKEY_hSubTitleAlignment", positionType);
        this.A = z2.f("PDF_SKEY_hFontFamily", z2.f13709y);
        this.f13299u = z2.d("PDF_SKEY_hTitleColor", z2.f13703s);
        this.f13300v = z2.d("PDF_SKEY_hSubTitleColor", z2.f13704t);
        this.L = z2.c("PDF_SKEY_headerOverlapOnDocument", z2.K);
    }

    private void B() {
        this.f13279a = z2.g("PDF_SKEY_mLeft", (int) z2.f13685a);
        this.f13280b = z2.g("PDF_SKEY_mRight", (int) z2.f13686b);
        this.f13281c = z2.g("PDF_SKEY_mTop", (int) z2.f13687c);
        this.f13282d = z2.g("PDF_SKEY_mBottom", (int) z2.f13688d);
        this.C = z2.g("PDF_SKEY_marginBTWBodyAndHF", z2.A);
    }

    private void C() {
        this.K = 1;
        this.E = z2.c("PDF_SKEY_isPagingEnabled", z2.C);
        this.f13297s = z2.l("PDF_SKEY_pageNumberTitle", z2.f13701q);
        this.H = z2.c("PDF_SKEY_pageNumberSOFP", z2.G);
        this.K = z2.g("PDF_SKEY_pageStartNumber", z2.J);
        this.D = z2.g("PDF_SKEY_pdfPageNumberTextSize", z2.B);
        this.f13298t = z2.i();
        this.f13304z = z2.f("PDF_SKEY_pageNumberFontFamily", z2.f13708x);
        this.f13301w = z2.d("PDF_SKEY_pageNumberColor", z2.f13705u);
    }

    public static void y(com.lowagie.text.pdf.q3 q3Var, com.lowagie.text.i iVar) {
        try {
            if (!TextUtils.isEmpty(h0.f13406a)) {
                com.lowagie.text.pdf.w0 Q = q3Var.Q();
                com.lowagie.text.e0 x10 = iVar.x();
                Q.r0(new sj.a(Integer.parseInt(h0.f13406a)));
                Q.Z(x10.z(), x10.w(), x10.H(), x10.y());
                Q.K();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void z() {
        this.G = z2.c("PDF_SKEY_isFooterTitleEnabled", z2.F);
        this.J = z2.c("PDF_SKEY_footerTitleSOFP", z2.I);
        this.f13291m = z2.l("PDF_SKEY_fTitle", z2.f13695k);
        this.f13292n = z2.g("PDF_SKEY_fTitleSize", z2.f13696l);
        PositionType positionType = PositionType.ALIGN_LEFT;
        this.f13293o = z2.b("PDF_SKEY_fTitleAlignment", positionType);
        this.f13294p = z2.l("PDF_SKEY_fSubtitle", z2.f13698n);
        this.f13295q = z2.g("PDF_SKEY_fSubTitleSize", z2.f13699o);
        this.f13296r = z2.b("PDF_SKEY_fSubTitleAlignment", positionType);
        this.B = z2.f("PDF_SKEY_fFontFamily", z2.f13710z);
        this.f13302x = z2.d("PDF_SKEY_fTitleColor", z2.f13706v);
        this.f13303y = z2.d("PDF_SKEY_fSubTitleColor", z2.f13707w);
        this.M = z2.c("PDF_SKEY_footerOverlapOnDocument", z2.L);
    }

    public void D(int i10) {
        this.P = i10;
    }

    @Override // com.lowagie.text.pdf.p2
    public void j(com.lowagie.text.pdf.q3 q3Var, com.lowagie.text.i iVar) {
        try {
            com.lowagie.text.pdf.w0 P = q3Var.P();
            P.S0(0);
            if (this.R.f13667f) {
                this.Q.d(P, iVar.x());
            }
            if (this.R.f13669h && u()) {
                com.lowagie.text.pdf.m2 m2Var = this.f13283e;
                if (m2Var != null) {
                    iVar.f(m2Var);
                }
                if (this.f13290l != null) {
                    this.f13290l.j0(0, -1, iVar.c0(), iVar.t() + o(iVar, false, false), q3Var.P());
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    void l() {
        com.lowagie.text.pdf.j2 q10;
        try {
            ArrayList arrayList = new ArrayList();
            if (this.G && n()) {
                com.lowagie.text.pdf.j2 t10 = t(this.f13291m, this.f13292n, this.f13293o, this.B, this.f13302x);
                if (t10 != null) {
                    arrayList.add(t10);
                }
                com.lowagie.text.pdf.j2 s10 = s(this.f13294p, this.f13295q, this.f13296r, this.B, this.f13303y);
                if (s10 != null) {
                    arrayList.add(s10);
                }
            }
            if (this.E && this.f13298t == PositionType.FOOTER && x() && (q10 = q()) != null) {
                arrayList.add(q10);
            }
            if (arrayList.size() > 0) {
                com.lowagie.text.pdf.m2 m2Var = new com.lowagie.text.pdf.m2(1);
                this.f13290l = m2Var;
                m2Var.c0(100.0f);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    this.f13290l.a((com.lowagie.text.pdf.j2) it2.next());
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    void m() {
        com.lowagie.text.pdf.j2 q10;
        try {
            ArrayList arrayList = new ArrayList();
            if (this.E && this.f13298t == PositionType.HEADER && x() && (q10 = q()) != null) {
                arrayList.add(q10);
            }
            if (this.F && v()) {
                com.lowagie.text.pdf.j2 t10 = t(this.f13284f, this.f13285g, this.f13286h, this.A, this.f13299u);
                if (t10 != null) {
                    arrayList.add(t10);
                }
                com.lowagie.text.pdf.j2 s10 = s(this.f13287i, this.f13288j, this.f13289k, this.A, this.f13300v);
                if (s10 != null) {
                    arrayList.add(s10);
                }
            }
            if (arrayList.size() > 0) {
                com.lowagie.text.pdf.m2 m2Var = new com.lowagie.text.pdf.m2(1);
                this.f13283e = m2Var;
                m2Var.c0(100.0f);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    this.f13283e.a((com.lowagie.text.pdf.j2) it2.next());
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    boolean n() {
        if (this.J || this.O > 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float o(com.lowagie.text.i iVar, boolean z10, boolean z11) {
        if ((this.M && z11) || this.f13290l == null) {
            return 0.0f;
        }
        this.f13290l.b0((iVar.x().H() - iVar.o0()) - iVar.u0());
        this.f13290l.j(true);
        float C = 0.0f + this.f13290l.C();
        if (z10) {
            return C + this.C;
        }
        return C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float p(com.lowagie.text.i iVar) {
        if (this.L || this.f13283e == null) {
            return 0.0f;
        }
        this.f13283e.b0((iVar.x().H() - iVar.o0()) - iVar.u0());
        this.f13283e.j(true);
        return 0.0f + this.f13283e.C() + this.C;
    }

    com.lowagie.text.pdf.j2 q() {
        if (TextUtils.isEmpty(this.f13297s)) {
            return null;
        }
        String str = this.f13297s + "";
        if (str.contains("(total_count)")) {
            str = str.replace("(total_count)", String.valueOf((z2.g("PDF_SKEY_pageStartNumber", z2.J) + r()) - 1));
        }
        if (str.contains("(current_page)")) {
            str = str.replace("(current_page)", String.valueOf(this.K));
            this.K++;
        }
        com.lowagie.text.pdf.j2 j2Var = new com.lowagie.text.pdf.j2(new com.lowagie.text.d0(str, new com.lowagie.text.l(this.f13304z.font, this.D, 0, this.f13301w)));
        j2Var.x0(2);
        j2Var.M0(1);
        j2Var.J0(true);
        j2Var.C0(4.0f);
        j2Var.F0(4.0f);
        if (!this.N) {
            j2Var.P(0);
        }
        return j2Var;
    }

    int r() {
        return this.P;
    }

    com.lowagie.text.pdf.j2 s(String str, int i10, int i11, IPDFFontFamily iPDFFontFamily, sj.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.lowagie.text.pdf.j2 j2Var = new com.lowagie.text.pdf.j2(new com.lowagie.text.d0(str, new com.lowagie.text.l(iPDFFontFamily.font, i10, 0, aVar)));
        j2Var.x0(i11);
        j2Var.M0(1);
        j2Var.C0(4.0f);
        j2Var.F0(4.0f);
        j2Var.J0(true);
        if (!this.N) {
            j2Var.P(0);
        }
        return j2Var;
    }

    com.lowagie.text.pdf.j2 t(String str, int i10, int i11, IPDFFontFamily iPDFFontFamily, sj.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.lowagie.text.pdf.j2 j2Var = new com.lowagie.text.pdf.j2(new com.lowagie.text.d0(str, new com.lowagie.text.l(iPDFFontFamily.font, i10, 0, aVar)));
        j2Var.x0(i11);
        j2Var.M0(1);
        j2Var.C0(6.0f);
        j2Var.F0(6.0f);
        j2Var.J0(true);
        if (!this.N) {
            j2Var.P(0);
        }
        return j2Var;
    }

    boolean u() {
        if (!this.E && !this.G && !this.F) {
            return false;
        }
        return true;
    }

    boolean v() {
        if (this.I || this.O > 1) {
            return true;
        }
        return false;
    }

    public void w(int i10) {
        if (this.R.f13669h && u()) {
            this.O = i10;
            m();
            l();
        }
    }

    boolean x() {
        if (this.H || this.O > 1) {
            return true;
        }
        return false;
    }
}
