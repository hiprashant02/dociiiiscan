package sf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.a2;
import com.lowagie.text.pdf.d1;
import com.lowagie.text.pdf.d2;
import com.lowagie.text.pdf.g0;
import com.lowagie.text.pdf.h0;
import com.lowagie.text.pdf.h2;
import com.lowagie.text.pdf.h3;
import com.lowagie.text.pdf.i0;
import com.lowagie.text.pdf.i3;
import com.lowagie.text.pdf.p0;
import com.lowagie.text.pdf.u1;
import com.lowagie.text.pdf.w2;
import com.lowagie.text.pdf.x0;
import com.lowagie.text.pdf.y1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Stack;
/* compiled from: PdfContentStreamHandler.java */
/* loaded from: classes4.dex */
public class m {

    /* renamed from: a */
    private Map<String, sf.a> f52430a;

    /* renamed from: b */
    private Stack<sf.c> f52431b;

    /* renamed from: c */
    private sf.e f52432c;

    /* renamed from: d */
    private sf.e f52433d;

    /* renamed from: e */
    private final Stack<List<sf.p>> f52434e = new Stack<>();

    /* renamed from: f */
    private final Stack<String> f52435f = new Stack<>();

    /* renamed from: g */
    private List<sf.p> f52436g = new ArrayList();

    /* renamed from: h */
    private final sf.o f52437h;

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class b implements sf.a {
        private b() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            String lowerCase = ((a2) list.get(0)).toString().substring(1).toLowerCase(Locale.ROOT);
            if (!"artifact".equals(lowerCase) && !"placedpdf".equals(lowerCase)) {
                mVar.x(lowerCase);
            } else {
                mVar.x(null);
            }
        }

        @Override // sf.a
        public String b() {
            return "BMC";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class c implements sf.a {
        private c() {
        }

        private d1 c(List<h2> list, d1 d1Var) {
            h2 h2Var = list.get(1);
            if (h2Var.i()) {
                d1 u10 = d1Var.u(a2.f29189p9);
                a2 a2Var = (a2) h2Var;
                u1 v10 = u10.v(a2Var);
                if (v10 != null) {
                    h2Var = v10.e();
                } else {
                    h2Var = u10.u(a2Var);
                }
            }
            return (d1) h2Var;
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            String lowerCase = list.get(0).toString().substring(1).toLowerCase(Locale.ROOT);
            if (!"artifact".equals(lowerCase) && !"placedpdf".equals(lowerCase) && mVar.f52435f.peek() != null) {
                if ("l".equals(lowerCase)) {
                    lowerCase = "ul";
                }
            } else {
                lowerCase = null;
            }
            d1 c10 = c(list, d1Var);
            if (c10 != null && lowerCase != null) {
                i3 y10 = c10.y(a2.f29062f4);
                if (y10 != null) {
                    mVar.x(lowerCase);
                    mVar.f52436g.add(new sf.b(y10.toString()));
                    mVar.w();
                    mVar.x(null);
                    return;
                } else if (c10.s(a2.Tb) != null) {
                    lowerCase = "";
                }
            }
            mVar.x(lowerCase);
        }

        @Override // sf.a
        public String b() {
            return "BDC";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class d implements sf.a {
        d() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.f52432c = new sf.e();
            mVar.f52433d = mVar.f52432c;
        }

        @Override // sf.a
        public String b() {
            return "BT";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public class e implements sf.a {
        private e() {
            m.this = r1;
        }

        private byte[] c(h2 h2Var) {
            int q10 = h2Var.q();
            if (q10 != 5) {
                if (q10 != 7) {
                    if (q10 == 10) {
                        return c(w2.m1(h2Var));
                    }
                    throw new IllegalStateException("Unsupported type: " + h2Var.getClass().getCanonicalName());
                }
                return w2.B1((h0) w2.m1(h2Var));
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (h2 h2Var2 : ((p0) h2Var).D()) {
                byteArrayOutputStream.write(c(h2Var2));
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void d(byte[] bArr, d1 d1Var) {
            try {
                x0 x0Var = new x0(new i0(bArr));
                ArrayList arrayList = new ArrayList();
                while (!x0Var.b(arrayList).isEmpty()) {
                    m.this.r((y1) arrayList.get(arrayList.size() - 1), arrayList, d1Var);
                }
            } catch (Exception e10) {
                throw new ExceptionConverter(e10);
            }
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            h2 h2Var = list.get(0);
            if (h2Var instanceof a2) {
                a2 a2Var = (a2) h2Var;
                d1 u10 = d1Var.u(a2.Xc);
                if (u10 == null) {
                    return;
                }
                h3 h3Var = (h3) u10.z(a2Var);
                if (a2.f29161n5.equals(h3Var.w(a2.Xa))) {
                    d1 u11 = h3Var.u(a2.K9);
                    try {
                        byte[] c10 = c(h3Var);
                        new C0701m().a(list, mVar, d1Var);
                        d(c10, u11);
                        new k().a(list, mVar, d1Var);
                    } catch (IOException e10) {
                        throw new ExceptionConverter(e10);
                    }
                }
            }
        }

        @Override // sf.a
        public String b() {
            return "Do";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class f implements sf.a {
        private f() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.w();
        }

        @Override // sf.a
        public String b() {
            return "EMC";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class g implements sf.a {
        g() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.f52432c = null;
            mVar.f52433d = null;
        }

        @Override // sf.a
        public String b() {
            return "ET";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class h implements sf.a {
        h() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            ((sf.c) mVar.f52431b.peek()).l(m.n(list));
        }

        @Override // sf.a
        public String b() {
            return "cm";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class i implements sf.a {

        /* renamed from: a */
        private final w f52439a;

        /* renamed from: b */
        private final u f52440b;

        public i(w wVar, u uVar) {
            this.f52439a = wVar;
            this.f52440b = uVar;
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            this.f52439a.a(new ArrayList(0), mVar, d1Var);
            this.f52440b.a(list, mVar, d1Var);
        }

        @Override // sf.a
        public String b() {
            return "'";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class j implements sf.a {

        /* renamed from: a */
        private final t f52441a;

        /* renamed from: b */
        private final n f52442b;

        /* renamed from: c */
        private final i f52443c;

        public j(t tVar, n nVar, i iVar) {
            this.f52441a = tVar;
            this.f52442b = nVar;
            this.f52443c = iVar;
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(0, (d2) list.get(0));
            this.f52441a.a(arrayList, mVar, d1Var);
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(0, (d2) list.get(1));
            this.f52442b.a(arrayList2, mVar, d1Var);
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(0, (i3) list.get(2));
            this.f52443c.a(arrayList3, mVar, d1Var);
        }

        @Override // sf.a
        public String b() {
            return "\"";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class k implements sf.a {
        k() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.f52431b.pop();
        }

        @Override // sf.a
        public String b() {
            return "Q";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class l implements sf.a {
        l() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            a2 a2Var = (a2) list.get(0);
            d1 u10 = d1Var.u(a2.f29280x4);
            if (u10 != null) {
                d1 u11 = u10.u(a2Var);
                if (u11 != null) {
                    p0 t10 = u11.t(a2.f29050e5);
                    if (t10 != null) {
                        com.lowagie.text.pdf.j jVar = new com.lowagie.text.pdf.j((g0) t10.E(0));
                        float t11 = t10.A(1).t();
                        mVar.p().n(jVar);
                        mVar.p().o(t11);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException(p003if.a.c("1.is.an.unknown.graphics.state.dictionary", a2Var));
            }
            throw new IllegalArgumentException(p003if.a.c("resources.do.not.contain.extgstate.entry.unable.to.process.operator.1", b()));
        }

        @Override // sf.a
        public String b() {
            return "gs";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* renamed from: sf.m$m */
    /* loaded from: classes4.dex */
    public static class C0701m implements sf.a {
        C0701m() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.f52431b.push(new sf.c((sf.c) mVar.f52431b.peek()));
        }

        @Override // sf.a
        public String b() {
            return "q";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class n implements sf.a {
        n() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.p().m(((d2) list.get(0)).t());
        }

        @Override // sf.a
        public String b() {
            return "Tc";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class o implements sf.a {
        o() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            float t10 = ((d2) list.get(1)).t();
            mVar.p().n(new com.lowagie.text.pdf.j((g0) d1Var.u(a2.f29050e5).s((a2) list.get(0))));
            mVar.p().o(t10);
        }

        @Override // sf.a
        public String b() {
            return "Tf";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class p implements sf.a {
        p() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.p().p(((d2) list.get(0)).t());
        }

        @Override // sf.a
        public String b() {
            return "Tz";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class q implements sf.a {
        q() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.p().q(((d2) list.get(0)).t());
        }

        @Override // sf.a
        public String b() {
            return "TL";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class r implements sf.a {
        r() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.p().r(((d2) list.get(0)).u());
        }

        @Override // sf.a
        public String b() {
            return "Tr";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class s implements sf.a {
        s() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.p().s(((d2) list.get(0)).t());
        }

        @Override // sf.a
        public String b() {
            return "Ts";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class t implements sf.a {
        t() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.p().t(((d2) list.get(0)).t());
        }

        @Override // sf.a
        public String b() {
            return "Tw";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class u implements sf.a {
        u() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.m((i3) list.get(0));
        }

        @Override // sf.a
        public String b() {
            return "Tj";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class v implements sf.a {
        v() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            for (h2 h2Var : ((p0) list.get(0)).D()) {
                if (h2Var instanceof i3) {
                    mVar.m((i3) h2Var);
                } else {
                    mVar.l(((d2) h2Var).t());
                }
            }
        }

        @Override // sf.a
        public String b() {
            return "TJ";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class w implements sf.a {

        /* renamed from: a */
        private final x f52444a;

        public w(x xVar) {
            this.f52444a = xVar;
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(0, new d2(0));
            arrayList.add(1, new d2(-mVar.p().j()));
            this.f52444a.a(arrayList, mVar, d1Var);
        }

        @Override // sf.a
        public String b() {
            return "T*";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class x implements sf.a {
        x() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.f52432c = new sf.e(((d2) list.get(0)).t(), ((d2) list.get(1)).t()).b(mVar.f52433d);
            mVar.f52433d = mVar.f52432c;
        }

        @Override // sf.a
        public String b() {
            return "Td";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class y implements sf.a {

        /* renamed from: a */
        private final x f52445a;

        /* renamed from: b */
        private final q f52446b;

        public y(x xVar, q qVar) {
            this.f52445a = xVar;
            this.f52446b = qVar;
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            float t10 = ((d2) list.get(1)).t();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(0, new d2(-t10));
            this.f52446b.a(arrayList, mVar, d1Var);
            this.f52445a.a(list, mVar, d1Var);
        }

        @Override // sf.a
        public String b() {
            return "TD";
        }
    }

    /* compiled from: PdfContentStreamHandler.java */
    /* loaded from: classes4.dex */
    public static class z implements sf.a {
        z() {
        }

        @Override // sf.a
        public void a(List<h2> list, m mVar, d1 d1Var) {
            mVar.f52433d = m.n(list);
            mVar.f52432c = mVar.f52433d;
        }

        @Override // sf.a
        public String b() {
            return "Tm";
        }
    }

    public m(sf.o oVar) {
        this.f52437h = oVar;
        q();
        z();
    }

    public static sf.e n(List<h2> list) {
        return new sf.e(((d2) list.get(0)).t(), ((d2) list.get(1)).t(), ((d2) list.get(2)).t(), ((d2) list.get(3)).t(), ((d2) list.get(4)).t(), ((d2) list.get(5)).t());
    }

    public /* synthetic */ void s(List list, d1 d1Var, sf.a aVar) {
        aVar.a(list, this, d1Var);
    }

    public static /* synthetic */ boolean t(String str) {
        return !str.isEmpty();
    }

    void l(float f10) {
        this.f52432c = new sf.e(((-f10) / 1000.0f) * p().h() * p().i(), 0.0f).b(this.f52432c);
    }

    void m(i3 i3Var) {
        sf.g gVar = new sf.g(i3Var, p(), this.f52432c);
        if (this.f52435f.peek() != null) {
            this.f52436g.add(gVar);
        }
        this.f52432c = new sf.e(gVar.v(p()), 0.0f).b(this.f52432c);
    }

    public String o() {
        if (this.f52435f.size() <= 0) {
            StringBuilder sb2 = new StringBuilder();
            for (sf.p pVar : this.f52436g) {
                sb2.append(pVar.getText());
            }
            return sb2.toString().trim();
        }
        throw new RuntimeException("can't get text with unprocessed stack items");
    }

    sf.c p() {
        return this.f52431b.peek();
    }

    protected void q() {
        this.f52430a = new HashMap();
        y(new C0701m());
        y(new k());
        y(new h());
        y(new l());
        n nVar = new n();
        y(nVar);
        t tVar = new t();
        y(tVar);
        y(new p());
        q qVar = new q();
        y(qVar);
        y(new o());
        y(new r());
        y(new s());
        y(new d());
        y(new g());
        x xVar = new x();
        y(xVar);
        y(new y(xVar, qVar));
        y(new z());
        w wVar = new w(xVar);
        y(wVar);
        u uVar = new u();
        y(new u());
        i iVar = new i(wVar, uVar);
        y(iVar);
        y(new j(tVar, nVar, iVar));
        y(new v());
        y(new b());
        y(new c());
        y(new f());
        y(new e());
    }

    public void r(y1 y1Var, List<h2> list, d1 d1Var) {
        v(y1Var.toString()).ifPresent(new sf.i(this, list, d1Var));
    }

    public Optional<sf.a> v(String str) {
        return Optional.ofNullable(this.f52430a.get(str));
    }

    public void w() {
        String pop = this.f52435f.pop();
        List<sf.p> pop2 = this.f52434e.pop();
        this.f52437h.reset();
        for (sf.p pVar : this.f52436g) {
            pVar.b(this.f52437h, pop);
        }
        sf.b f10 = this.f52437h.f(pop);
        Optional.ofNullable(f10).map(new sf.j()).filter(new sf.k()).ifPresent(new sf.l(pop2, f10));
        this.f52436g = pop2;
    }

    public void x(String str) {
        this.f52435f.push(str);
        this.f52434e.push(this.f52436g);
        this.f52436g = new ArrayList();
    }

    public void y(sf.a aVar) {
        String b10 = aVar.b();
        if (!this.f52430a.containsKey(b10)) {
            this.f52430a.put(b10, aVar);
            return;
        }
        throw new IllegalArgumentException(p003if.a.c("operator.1.already.registered", b10));
    }

    public void z() {
        Stack<sf.c> stack = this.f52431b;
        if (stack == null || stack.isEmpty()) {
            this.f52431b = new Stack<>();
        }
        this.f52431b.add(new sf.c());
        this.f52432c = null;
        this.f52433d = null;
    }
}
