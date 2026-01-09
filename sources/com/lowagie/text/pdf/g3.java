package com.lowagie.text.pdf;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.lowagie.text.DocumentException;
import com.lowagie.text.exceptions.BadPasswordException;
import com.lowagie.text.pdf.a;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.OutputStream;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PdfStamperImp.java */
/* loaded from: classes4.dex */
public class g3 extends q3 {
    boolean A0;
    private boolean B0;
    protected com.lowagie.text.pdf.a C0;
    protected boolean D0;
    protected boolean E0;
    protected int[] F0;
    protected Set<String> G0;
    protected boolean H0;
    private Calendar H1;
    protected rf.c I0;
    protected Map<m3, Object> J0;
    protected boolean K0;
    protected int L0;
    protected boolean M0;
    protected x N0;
    protected int O0;
    protected m0 P0;
    private boolean Q0;
    private h2 R0;

    /* renamed from: u0  reason: collision with root package name */
    HashMap<w2, x> f29588u0;

    /* renamed from: v0  reason: collision with root package name */
    HashMap<w2, t3> f29589v0;

    /* renamed from: w0  reason: collision with root package name */
    t3 f29590w0;

    /* renamed from: x0  reason: collision with root package name */
    w2 f29591x0;

    /* renamed from: y0  reason: collision with root package name */
    x f29592y0;

    /* renamed from: z0  reason: collision with root package name */
    HashMap<d1, a> f29593z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PdfStamperImp.java */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        d1 f29594a;

        /* renamed from: b  reason: collision with root package name */
        x3 f29595b;

        /* renamed from: c  reason: collision with root package name */
        x3 f29596c;

        /* renamed from: e  reason: collision with root package name */
        int f29598e = 0;

        /* renamed from: d  reason: collision with root package name */
        j0 f29597d = new j0();

        a(g3 g3Var, d1 d1Var) {
            this.f29594a = d1Var;
            this.f29597d.j(d1Var.u(a2.K9), g3Var.F0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g3(w2 w2Var, OutputStream outputStream, char c10, boolean z10) {
        super(new e1(), outputStream);
        this.f29588u0 = new HashMap<>();
        this.f29589v0 = new HashMap<>();
        this.f29592y0 = new x();
        this.f29593z0 = new HashMap<>();
        this.A0 = false;
        this.B0 = true;
        this.D0 = false;
        this.E0 = false;
        this.F0 = new int[]{0};
        this.G0 = new HashSet();
        this.H0 = false;
        this.I0 = new rf.c();
        this.J0 = new HashMap();
        this.K0 = false;
        this.L0 = 0;
        this.Q0 = true;
        this.R0 = null;
        this.H1 = null;
        if (w2Var.L1()) {
            if (!w2Var.N1()) {
                w2Var.l2(true);
                this.f29591x0 = w2Var;
                this.f29590w0 = w2Var.A1();
                this.M0 = z10;
                if (z10) {
                    if (!w2Var.M1()) {
                        if (w2Var.I1()) {
                            this.f29881v = new i1(w2Var.s0());
                        }
                        this.f29878s.d(true);
                        this.f29590w0.n();
                        byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
                        while (true) {
                            int read = this.f29590w0.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            this.f28892c.write(bArr, 0, read);
                        }
                        this.f29590w0.close();
                        this.f29876q = w2Var.u0();
                        w2Var.k2(true);
                    } else {
                        throw new DocumentException(p003if.a.a("append.mode.requires.a.document.without.errors.even.if.recovery.was.possible"));
                    }
                } else if (c10 == 0) {
                    super.y0(w2Var.z1());
                } else {
                    super.y0(c10);
                }
                super.b();
                this.f29865g.b1(this);
                if (z10) {
                    this.f29869j.m(w2Var.G1());
                    this.N0 = new x();
                    if (w2Var.K1()) {
                        this.f29882w = true;
                    }
                    if (w2Var.J1()) {
                        this.f29882w = false;
                    }
                }
                this.O0 = w2Var.G1();
                return;
            }
            throw new DocumentException(p003if.a.a("the.original.document.was.reused.read.it.again.from.file"));
        }
        throw new BadPasswordException(p003if.a.a("pdfreader.not.opened.with.owner.password"));
    }

    private void O0() {
        int i10;
        h2 s10;
        o0 o0Var;
        a2 w10;
        u1 u1Var;
        if (!this.M0) {
            for (int i11 = 1; i11 <= this.f29591x0.C0(); i11++) {
                d1 I0 = this.f29591x0.I0(i11);
                p0 t10 = I0.t(a2.D);
                if (t10 != null) {
                    int i12 = 0;
                    for (int i13 = 0; i13 < t10.I(); i13++) {
                        h2 C = t10.C(i13);
                        if (!(C instanceof u1) || C.h()) {
                            d1 d1Var = (d1) C;
                            a2 a2Var = a2.Xa;
                            if (d1Var.s(a2Var).equals(a2.f29197q5)) {
                                d2 x10 = d1Var.x(a2.B4);
                                if (x10 != null) {
                                    i10 = x10.u();
                                } else {
                                    i10 = 0;
                                }
                                if ((i10 & 4) != 0 && (i10 & 2) == 0 && (s10 = d1Var.s(a2.F)) != null) {
                                    if (s10 instanceof u1) {
                                        s10 = w2.m1(s10);
                                    }
                                    d1 d1Var2 = (d1) s10;
                                    h2 s11 = d1Var2.s(a2.f29307z7);
                                    h2 m12 = w2.m1(s11);
                                    if ((s11 instanceof u1) && !s11.h()) {
                                        o0Var = new o0((u1) s11);
                                    } else if (m12 instanceof h3) {
                                        ((d1) m12).D(a2Var, a2.f29161n5);
                                        o0Var = new o0((u1) s11);
                                    } else if (m12.g() && (w10 = d1Var2.w(a2.L)) != null && (u1Var = (u1) ((d1) m12).s(w10)) != null) {
                                        o0 o0Var2 = new o0(u1Var);
                                        if (u1Var.h()) {
                                            ((d1) w2.m1(u1Var)).D(a2Var, a2.f29161n5);
                                        }
                                        o0Var = o0Var2;
                                    } else {
                                        o0Var = null;
                                    }
                                    if (o0Var != null) {
                                        com.lowagie.text.e0 B0 = w2.B0(d1Var.t(a2.D9));
                                        w0 Q0 = Q0(i11);
                                        Q0.F0("Q ");
                                        Q0.j(o0Var, B0.z(), B0.w());
                                        Q0.F0("q ");
                                    }
                                }
                            }
                        }
                    }
                    while (i12 < t10.I()) {
                        d1 x11 = t10.x(i12);
                        if (x11 != null && a2.f29197q5.equals(x11.s(a2.Xa))) {
                            t10.G(i12);
                            i12--;
                        }
                        i12++;
                    }
                    if (t10.F()) {
                        a2 a2Var2 = a2.D;
                        w2.O1(I0.s(a2Var2));
                        I0.G(a2Var2);
                    }
                }
            }
            return;
        }
        throw new IllegalArgumentException(p003if.a.a("freetext.flattening.is.not.supported.in.append.mode"));
    }

    private void W0(g0 g0Var) {
        while (g0Var != null) {
            d1 d1Var = (d1) w2.v1(g0Var);
            g0 g0Var2 = (g0) d1Var.s(a2.O4);
            if (g0Var2 != null) {
                W0(g0Var2);
            }
            w2.O1(d1Var.s(a2.E3));
            w2.O1(d1Var.s(a2.f29059f));
            w2.O1(g0Var);
            g0Var = (g0) d1Var.s(a2.N7);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f A[Catch: IOException -> 0x0168, TryCatch #0 {IOException -> 0x0168, blocks: (B:2:0x0000, B:4:0x000b, B:7:0x001a, B:9:0x0021, B:10:0x0025, B:12:0x002b, B:14:0x0037, B:15:0x0041, B:17:0x0047, B:19:0x004d, B:21:0x0053, B:22:0x0058, B:24:0x0061, B:25:0x0068, B:27:0x006e, B:29:0x007a, B:32:0x0081, B:34:0x008f, B:36:0x009f, B:38:0x00a9, B:40:0x00b2, B:42:0x00ba, B:44:0x00c2, B:46:0x00ca, B:53:0x00e3, B:54:0x0106, B:55:0x0133, B:33:0x0084, B:56:0x0155, B:58:0x015b, B:8:0x001e), top: B:64:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void B0(com.lowagie.text.pdf.n0 r10, com.lowagie.text.pdf.d1 r11) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.g3.B0(com.lowagie.text.pdf.n0, com.lowagie.text.pdf.d1):void");
    }

    void C0(u1 u1Var) {
        d1 o02 = this.f29591x0.o0();
        a2 a2Var = a2.f29109j;
        d1 d1Var = (d1) w2.t1(o02.s(a2Var), o02);
        if (d1Var == null) {
            d1Var = new d1();
            o02.D(a2Var, d1Var);
            V0(o02);
        }
        a2 a2Var2 = a2.I4;
        p0 p0Var = (p0) w2.t1(d1Var.s(a2Var2), d1Var);
        if (p0Var == null) {
            p0Var = new p0();
            d1Var.D(a2Var2, p0Var);
            V0(d1Var);
        }
        a2 a2Var3 = a2.f29183p3;
        if (!d1Var.r(a2Var3)) {
            d1Var.D(a2Var3, new i3("/Helv 0 Tf 0 g "));
            V0(d1Var);
        }
        p0Var.s(u1Var);
        V0(p0Var);
    }

    void D0() {
        if (this.J0.isEmpty()) {
            return;
        }
        d1 o02 = this.f29591x0.o0();
        a2 a2Var = a2.f29109j;
        d1 d1Var = (d1) w2.s1(o02.s(a2Var), o02);
        if (d1Var == null) {
            d1Var = new d1();
            o02.D(a2Var, d1Var);
            V0(o02);
        }
        a2 a2Var2 = a2.X3;
        d1 d1Var2 = (d1) w2.s1(d1Var.s(a2Var2), d1Var);
        if (d1Var2 == null) {
            d1Var2 = new d1();
            d1Var.D(a2Var2, d1Var2);
            V0(d1Var);
        }
        V0(d1Var2);
        for (m3 m3Var : this.J0.keySet()) {
            m1.W(d1Var2, (d1) m3Var.n1(), this);
        }
        a2 a2Var3 = a2.f29050e5;
        d1 u10 = d1Var2.u(a2Var3);
        if (u10 == null) {
            u10 = new d1();
            d1Var2.D(a2Var3, u10);
        }
        a2 a2Var4 = a2.R5;
        if (!u10.r(a2Var4)) {
            d1 d1Var3 = new d1(a2Var3);
            d1Var3.D(a2.V, a2.S5);
            d1Var3.D(a2.f29184p4, a2.Lc);
            d1Var3.D(a2.F7, a2Var4);
            d1Var3.D(a2.Xa, a2.Vb);
            u10.D(a2Var4, B(d1Var3).a());
        }
        a2 a2Var5 = a2.f29045dd;
        if (!u10.r(a2Var5)) {
            d1 d1Var4 = new d1(a2Var3);
            d1Var4.D(a2.V, a2.f29058ed);
            d1Var4.D(a2.F7, a2Var5);
            d1Var4.D(a2.Xa, a2.Vb);
            u10.D(a2Var5, B(d1Var4).a());
        }
        a2 a2Var6 = a2.f29183p3;
        if (d1Var.s(a2Var6) == null) {
            d1Var.D(a2Var6, new i3("/Helv 0 Tf 0 g "));
            V0(d1Var);
        }
    }

    void E0() {
        HashMap<String, u1> A1 = this.f29865g.A1();
        if (A1.isEmpty()) {
            return;
        }
        d1 o02 = this.f29591x0.o0();
        a2 a2Var = a2.H7;
        d1 d1Var = (d1) w2.s1(o02.s(a2Var), o02);
        if (d1Var == null) {
            d1Var = new d1();
            o02.D(a2Var, d1Var);
            V0(o02);
        }
        V0(d1Var);
        HashMap<String, h2> b10 = b2.b((d1) w2.v1(d1Var.s(a2.f29148m4)));
        for (Map.Entry<String, u1> entry : A1.entrySet()) {
            String key = entry.getKey();
            int i10 = 0;
            while (b10.containsKey(key)) {
                i10++;
                key = key + TokenAuthenticationScheme.SCHEME_DELIMITER + i10;
            }
            b10.put(key, entry.getValue());
        }
        h2 c10 = b2.c(b10, this);
        a2 a2Var2 = a2.f29148m4;
        h2 s10 = d1Var.s(a2Var2);
        if (s10 != null) {
            w2.O1(s10);
        }
        d1Var.D(a2Var2, B(c10).a());
    }

    void F0() {
        p0 p0Var;
        for (a aVar : this.f29593z0.values()) {
            d1 d1Var = aVar.f29594a;
            V0(d1Var);
            a2 a2Var = a2.Z2;
            h2 s12 = w2.s1(d1Var.s(a2Var), d1Var);
            if (s12 == null) {
                p0Var = new p0();
                d1Var.D(a2Var, p0Var);
            } else if (s12.f()) {
                p0Var = (p0) s12;
                V0(p0Var);
            } else if (s12.l()) {
                p0Var = new p0();
                p0Var.s(d1Var.s(a2Var));
                d1Var.D(a2Var, p0Var);
            } else {
                p0Var = new p0();
                d1Var.D(a2Var, p0Var);
            }
            e eVar = new e();
            if (aVar.f29595b != null) {
                eVar.r(y0.f30110v);
                H0(d1Var, eVar);
                eVar.n(aVar.f29595b.N());
                eVar.r(y0.f30111w);
            }
            if (aVar.f29596c != null) {
                eVar.r(y0.f30110v);
            }
            h3 h3Var = new h3(eVar.V());
            h3Var.I(this.f29883x);
            p0Var.v(B(h3Var).a());
            eVar.reset();
            if (aVar.f29596c != null) {
                eVar.c(' ');
                byte[] bArr = y0.f30111w;
                eVar.r(bArr);
                e N = aVar.f29596c.N();
                eVar.s(N.x(), 0, aVar.f29598e);
                eVar.r(y0.f30110v);
                H0(d1Var, eVar);
                eVar.s(N.x(), aVar.f29598e, N.T() - aVar.f29598e);
                eVar.r(bArr);
                h3 h3Var2 = new h3(eVar.V());
                h3Var2.I(this.f29883x);
                p0Var.s(B(h3Var2).a());
            }
            G0(aVar);
        }
    }

    void G0(a aVar) {
        aVar.f29594a.D(a2.K9, aVar.f29597d.i());
    }

    void H0(d1 d1Var, e eVar) {
        if (!this.B0) {
            return;
        }
        com.lowagie.text.e0 f12 = this.f29591x0.f1(d1Var);
        int D = f12.D();
        if (D != 90) {
            if (D != 180) {
                if (D == 270) {
                    eVar.r(y0.f30114z);
                    eVar.c('0').c(' ');
                    eVar.f(f12.B());
                    eVar.r(y0.A);
                    return;
                }
                return;
            }
            eVar.r(y0.f30113y);
            eVar.f(f12.B());
            eVar.c(' ');
            eVar.f(f12.E());
            eVar.r(y0.A);
            return;
        }
        eVar.r(y0.f30112x);
        eVar.f(f12.E());
        eVar.c(' ').c('0').r(y0.A);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(45:5|(1:7)|8|(1:10)|11|(1:13)|14|(4:16|(2:20|(1:22))|23|(1:25))|26|(1:28)|29|(2:31|(1:33)(3:34|(1:36)|37))|38|(1:40)(1:214)|(2:42|(29:44|(1:46)(2:210|(1:212))|47|(1:51)|52|(1:209)(1:56)|57|(1:59)|60|(1:62)(1:208)|(14:176|177|178|(1:180)(1:206)|181|182|(3:201|202|(1:204))|184|(1:186)|187|188|(1:192)|193|(1:197)(1:196))(1:64)|65|66|(5:68|(3:70|(3:(1:76)(1:80)|77|78)|79)|84|85|(4:88|(2:90|91)(1:93)|92|86))(2:155|(4:158|(4:161|(1:163)(1:167)|164|165)|166|156))|94|95|96|(4:98|(1:100)(1:145)|101|(3:103|(1:105)(1:142)|106)(2:143|144))(2:146|(3:148|(1:150)|151)(2:152|144))|107|(3:109|(2:112|110)|113)|114|(1:116)|(3:118|(4:121|(3:127|128|129)(3:123|124|125)|126|119)|130)|131|(1:(1:134)(1:140))(1:141)|135|(1:137)|138|139))|213|(0)(0)|47|(2:49|51)|52|(1:54)|209|57|(0)|60|(0)(0)|(0)(0)|65|66|(0)(0)|94|95|96|(0)(0)|107|(0)|114|(0)|(0)|131|(0)(0)|135|(0)|138|139) */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0283 A[Catch: all -> 0x044e, TryCatch #3 {all -> 0x044e, blocks: (B:100:0x0267, B:102:0x0283, B:104:0x028d, B:107:0x0299, B:112:0x02a2, B:113:0x02a5, B:114:0x02a8, B:115:0x02aa, B:117:0x02b2, B:119:0x02ba, B:120:0x02c4, B:122:0x02c8, B:124:0x02d0, B:127:0x02da, B:131:0x02e6), top: B:197:0x0267 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void I0(java.util.Map<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instructions count: 1109
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.g3.I0(java.util.Map):void");
    }

    void J0(int i10) {
        if (this.C0 == null || i10 > this.f29591x0.C0()) {
            return;
        }
        for (a.C0428a c0428a : this.C0.b().values()) {
            for (int i11 = 0; i11 < c0428a.m(); i11++) {
                int intValue = c0428a.i(i11).intValue();
                if (intValue >= i10) {
                    c0428a.g(i11, intValue + 1);
                }
            }
        }
    }

    void K0() {
        d1 o02 = this.f29591x0.o0();
        a2 a2Var = a2.f29236t8;
        g0 g0Var = (g0) o02.s(a2Var);
        if (g0Var == null) {
            return;
        }
        W0(g0Var);
        w2.O1(g0Var);
        o02.G(a2Var);
        V0(o02);
    }

    void L0() {
        h2 s10 = this.f29591x0.o0().s(a2.f29109j);
        if (s10 == null) {
            return;
        }
        d1 d1Var = (d1) w2.m1(s10);
        w2 w2Var = this.f29591x0;
        a2 a2Var = a2.Vc;
        w2Var.P1(d1Var.s(a2Var));
        d1Var.G(a2Var);
        a2 a2Var2 = a2.I4;
        h2 s11 = d1Var.s(a2Var2);
        if (s11 != null) {
            d1 d1Var2 = new d1();
            d1Var2.D(a2.I6, s11);
            a1(d1Var2);
            w2.O1(s11);
            d1Var.D(a2Var2, new p0());
        }
        d1Var.G(a2.f29250ua);
    }

    void M0(m1 m1Var, List<n0> list) {
        list.add(m1Var);
        List<m1> T = m1Var.T();
        if (T != null) {
            for (m1 m1Var2 : T) {
                M0(m1Var2, list);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void N0() {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.g3.N0():void");
    }

    @Override // com.lowagie.text.pdf.q3
    public w0 P() {
        throw new UnsupportedOperationException(p003if.a.a("use.pdfstamper.getundercontent.or.pdfstamper.getovercontent"));
    }

    com.lowagie.text.pdf.a P0() {
        if (this.C0 == null) {
            this.C0 = new com.lowagie.text.pdf.a(this.f29591x0, this);
        }
        return this.C0;
    }

    @Override // com.lowagie.text.pdf.q3
    public w0 Q() {
        throw new UnsupportedOperationException(p003if.a.a("use.pdfstamper.getundercontent.or.pdfstamper.getovercontent"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w0 Q0(int i10) {
        if (i10 >= 1 && i10 <= this.f29591x0.C0()) {
            a R0 = R0(i10);
            if (R0.f29596c == null) {
                R0.f29596c = new x3(this, R0);
            }
            return R0.f29596c;
        }
        return null;
    }

    a R0(int i10) {
        d1 I0 = this.f29591x0.I0(i10);
        a aVar = this.f29593z0.get(I0);
        if (aVar == null) {
            a aVar2 = new a(this, I0);
            this.f29593z0.put(I0, aVar2);
            return aVar2;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S0(int i10, com.lowagie.text.e0 e0Var) {
        d1 d1Var;
        h2 h2Var;
        com.lowagie.text.e0 e0Var2 = new com.lowagie.text.e0(e0Var);
        int D = e0Var2.D() % 360;
        d1 d1Var2 = new d1(a2.f29308z8);
        d1 d1Var3 = new d1();
        p0 p0Var = new p0();
        p0Var.s(a2.P8);
        p0Var.s(a2.f29107ib);
        p0Var.s(a2.f29114j6);
        p0Var.s(a2.f29126k6);
        p0Var.s(a2.f29138l6);
        d1Var3.D(a2.f29165n9, p0Var);
        d1Var2.D(a2.K9, d1Var3);
        d1Var2.D(a2.f29030ca, new d2(D));
        d1Var2.D(a2.f29199q7, new y2(e0Var2, D));
        g0 u10 = this.f29591x0.u(d1Var2);
        if (i10 > this.f29591x0.C0()) {
            w2 w2Var = this.f29591x0;
            h2Var = new g0(this.f29591x0, ((g0) w2Var.R0(w2Var.C0()).s(a2.H8)).getNumber());
            d1Var = (d1) w2.m1(h2Var);
            p0 p0Var2 = (p0) w2.s1(d1Var.s(a2.I6), d1Var);
            p0Var2.s(u10);
            V0(p0Var2);
            this.f29591x0.f30043j.f(i10, u10);
        } else {
            if (i10 < 1) {
                i10 = 1;
            }
            d1 I0 = this.f29591x0.I0(i10);
            g0 T0 = this.f29591x0.T0(i10);
            this.f29591x0.g2(i10);
            h2 g0Var = new g0(this.f29591x0, ((g0) I0.s(a2.H8)).getNumber());
            d1Var = (d1) w2.m1(g0Var);
            p0 p0Var3 = (p0) w2.s1(d1Var.s(a2.I6), d1Var);
            int I = p0Var3.I();
            int number = T0.getNumber();
            int i11 = 0;
            while (true) {
                if (i11 >= I) {
                    break;
                } else if (number == ((g0) p0Var3.E(i11)).getNumber()) {
                    p0Var3.r(i11, u10);
                    break;
                } else {
                    i11++;
                }
            }
            if (I != p0Var3.I()) {
                V0(p0Var3);
                this.f29591x0.f30043j.f(i10, u10);
                J0(i10);
                h2Var = g0Var;
            } else {
                throw new RuntimeException(p003if.a.a("internal.inconsistence"));
            }
        }
        d1Var2.D(a2.H8, h2Var);
        while (d1Var != null) {
            V0(d1Var);
            a2 a2Var = a2.f29011b3;
            d1Var.D(a2Var, new d2(((d2) w2.v1(d1Var.s(a2Var))).u() + 1));
            d1Var = d1Var.u(a2.H8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean T0() {
        return this.M0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean U0() {
        if (this.f29869j.n() > 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void V0(h2 h2Var) {
        g0 e10;
        if (this.M0 && h2Var != null) {
            if (h2Var.q() == 10) {
                e10 = (g0) h2Var;
            } else {
                e10 = h2Var.e();
            }
            if (e10 != null) {
                this.N0.g(e10.getNumber(), 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X0(boolean z10) {
        this.E0 = z10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lowagie.text.pdf.q3
    public int Y(w2 w2Var, int i10, int i11) {
        x xVar = this.f29588u0.get(w2Var);
        if (xVar != null) {
            int c10 = xVar.c(i10);
            if (c10 == 0) {
                int V = V();
                xVar.g(i10, V);
                return V;
            }
            return c10;
        }
        x2 x2Var = this.D;
        if (x2Var == null) {
            if (this.M0 && i10 < this.O0) {
                return i10;
            }
            int c11 = this.f29592y0.c(i10);
            if (c11 == 0) {
                int V2 = V();
                this.f29592y0.g(i10, V2);
                return V2;
            }
            return c11;
        }
        return x2Var.c(i10, i11);
    }

    void Y0() {
        HashMap<String, u1> B1 = this.f29865g.B1();
        if (B1.isEmpty()) {
            return;
        }
        d1 o02 = this.f29591x0.o0();
        a2 a2Var = a2.H7;
        d1 d1Var = (d1) w2.s1(o02.s(a2Var), o02);
        if (d1Var == null) {
            d1Var = new d1();
            o02.D(a2Var, d1Var);
            V0(o02);
        }
        V0(d1Var);
        d1Var.D(a2.B6, B(b2.c(B1, this)).a());
    }

    void Z0() {
        boolean z10;
        if (this.f29877r == null) {
            return;
        }
        K0();
        if (this.f29877r.isEmpty()) {
            return;
        }
        d1 o02 = this.f29591x0.o0();
        if (o02.s(a2.G3) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        A0(o02, z10);
        V0(o02);
    }

    void a1(h2 h2Var) {
        p0 p0Var;
        h2 O1 = w2.O1(h2Var);
        if (O1 == null || !O1.g() || (p0Var = (p0) w2.O1(((d1) O1).s(a2.I6))) == null) {
            return;
        }
        for (int i10 = 0; i10 < p0Var.I(); i10++) {
            a1(p0Var.E(i10));
        }
    }

    @Override // com.lowagie.text.pdf.q3
    public u1 d0(int i10) {
        g0 T0 = this.f29591x0.T0(i10);
        if (T0 != null) {
            return T0;
        }
        throw new IllegalArgumentException(p003if.a.b("invalid.page.number.1", i10));
    }

    @Override // com.lowagie.text.pdf.q3
    public void n(n0 n0Var) {
        throw new RuntimeException(p003if.a.a("unsupported.in.this.context.use.pdfstamper.addannotation"));
    }
}
