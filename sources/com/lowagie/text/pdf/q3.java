package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.e1;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;
import okhttp3.internal.http2.Settings;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: PdfWriter.java */
/* loaded from: classes4.dex */
public class q3 extends com.lowagie.text.h {

    /* renamed from: h0 */
    public static final a2 f29846h0 = new a2("1.2");

    /* renamed from: i0 */
    public static final a2 f29847i0 = new a2("1.3");

    /* renamed from: j0 */
    public static final a2 f29848j0 = new a2("1.4");

    /* renamed from: k0 */
    public static final a2 f29849k0 = new a2("1.5");

    /* renamed from: l0 */
    public static final a2 f29850l0 = new a2("1.6");

    /* renamed from: m0 */
    public static final a2 f29851m0 = new a2("1.7");

    /* renamed from: n0 */
    public static final a2 f29852n0 = a2.Gc;

    /* renamed from: o0 */
    public static final a2 f29853o0 = a2.Rc;

    /* renamed from: p0 */
    public static final a2 f29854p0 = a2.Y3;

    /* renamed from: q0 */
    public static final a2 f29855q0 = a2.Qc;

    /* renamed from: r0 */
    public static final a2 f29856r0 = a2.W3;

    /* renamed from: s0 */
    public static final a2 f29857s0 = a2.W7;

    /* renamed from: t0 */
    public static final a2 f29858t0 = a2.f29230t0;
    protected LinkedHashMap<u1, Object[]> A;
    protected int B;
    protected HashMap<w2, x2> C;
    protected x2 D;
    protected HashMap<e3, k> E;
    protected int F;
    protected HashMap<t2, a2> G;
    protected int H;
    protected HashMap<c3, Object> I;
    protected HashMap<b3, Object> J;
    protected HashMap<d1, h2[]> K;
    protected HashMap<Object, h2[]> L;
    protected boolean M;
    protected k3 N;
    protected Set<f2> O;
    protected List<f2> P;
    protected g2 Q;
    protected p0 R;
    protected p0 S;
    protected d1 T;
    private float U;
    protected int V;
    protected float W;
    protected d1 X;
    protected HashMap<k, k> Y;
    protected k Z;

    /* renamed from: a0 */
    protected k f29859a0;

    /* renamed from: b0 */
    protected k f29860b0;

    /* renamed from: c0 */
    protected d1 f29861c0;

    /* renamed from: d0 */
    private HashMap<Long, a2> f29862d0;

    /* renamed from: e0 */
    protected HashMap<h3, u1> f29863e0;

    /* renamed from: f0 */
    private boolean f29864f0;

    /* renamed from: g */
    protected e1 f29865g;

    /* renamed from: g0 */
    private boolean f29866g0;

    /* renamed from: h */
    protected w0 f29867h;

    /* renamed from: i */
    protected w0 f29868i;

    /* renamed from: j */
    protected a f29869j;

    /* renamed from: k */
    protected d1 f29870k;

    /* renamed from: l */
    protected r2 f29871l;

    /* renamed from: m */
    protected ArrayList<u1> f29872m;

    /* renamed from: n */
    protected int f29873n;

    /* renamed from: o */
    protected a2 f29874o;

    /* renamed from: p */
    private p2 f29875p;

    /* renamed from: q */
    protected int f29876q;

    /* renamed from: r */
    protected List f29877r;

    /* renamed from: s */
    protected rf.b f29878s;

    /* renamed from: t */
    protected byte[] f29879t;

    /* renamed from: u */
    private rf.d f29880u;

    /* renamed from: v */
    protected i1 f29881v;

    /* renamed from: w */
    protected boolean f29882w;

    /* renamed from: x */
    protected int f29883x;

    /* renamed from: y */
    protected LinkedHashMap<c, r> f29884y;

    /* renamed from: z */
    protected int f29885z;

    /* compiled from: PdfWriter.java */
    /* loaded from: classes4.dex */
    public static class b extends d1 {
        b(int i10, u1 u1Var, u1 u1Var2, u1 u1Var3, h2 h2Var, int i11) {
            D(a2.f29298ya, new d2(i10));
            D(a2.f29018ba, u1Var);
            if (u1Var2 != null) {
                D(a2.f29186p6, u1Var2);
            }
            if (u1Var3 != null) {
                D(a2.f29196q4, u1Var3);
            }
            if (h2Var != null) {
                D(a2.f29064f6, h2Var);
            }
            if (i11 > 0) {
                D(a2.f29054e9, new d2(i11));
            }
        }

        @Override // com.lowagie.text.pdf.d1, com.lowagie.text.pdf.h2
        public void p(q3 q3Var, OutputStream outputStream) {
            outputStream.write(com.lowagie.text.h.a("trailer\n"));
            super.p(null, outputStream);
            outputStream.write(10);
        }
    }

    public q3(e1 e1Var, OutputStream outputStream) {
        super(e1Var, outputStream);
        this.f29871l = new r2(this);
        this.f29872m = new ArrayList<>();
        this.f29873n = 1;
        this.f29874o = null;
        this.f29876q = 0;
        this.f29878s = new rf.b();
        this.f29879t = null;
        this.f29880u = new rf.d();
        this.f29882w = false;
        this.f29883x = -1;
        this.f29884y = new LinkedHashMap<>();
        this.f29885z = 1;
        this.A = new LinkedHashMap<>();
        this.B = 1;
        this.C = new HashMap<>();
        this.E = new HashMap<>();
        this.F = 1;
        this.G = new HashMap<>();
        this.H = 1;
        this.I = new HashMap<>();
        this.J = new HashMap<>();
        this.K = new LinkedHashMap();
        this.L = new HashMap<>();
        this.M = false;
        this.O = new HashSet();
        this.P = new ArrayList();
        this.R = new p0();
        this.S = new p0();
        this.U = 2.5f;
        this.V = 1;
        this.W = 0.0f;
        this.X = new d1();
        this.Y = new HashMap<>();
        this.f29861c0 = new d1();
        this.f29862d0 = new HashMap<>();
        this.f29863e0 = new HashMap<>();
        this.f29865g = e1Var;
        this.f29867h = new w0(this);
        this.f29868i = new w0(this);
    }

    public static q3 X(com.lowagie.text.i iVar, OutputStream outputStream) {
        e1 e1Var = new e1();
        e1Var.B0(iVar.v());
        iVar.q(e1Var);
        q3 q3Var = new q3(e1Var, outputStream);
        e1Var.b1(q3Var);
        return q3Var;
    }

    private static void Z(p0 p0Var, v1 v1Var) {
        if (!v1Var.M()) {
            return;
        }
        if (v1Var.K() == null) {
            p0Var.s(v1Var.b());
        }
        ArrayList<v1> I = v1Var.I();
        if (I == null) {
            return;
        }
        p0 p0Var2 = new p0();
        if (v1Var.K() != null) {
            p0Var2.s(new i3(v1Var.K(), "UnicodeBig"));
        }
        Iterator<v1> it2 = I.iterator();
        while (it2.hasNext()) {
            Z(p0Var2, it2.next());
        }
        if (p0Var2.I() > 0) {
            p0Var.s(p0Var2);
        }
    }

    private void m(a2 a2Var, a2 a2Var2) {
        p0 p0Var = new p0();
        Iterator<f2> it2 = this.O.iterator();
        while (it2.hasNext()) {
            v1 v1Var = (v1) it2.next();
            d1 u10 = v1Var.u(a2.f29083gc);
            if (u10 != null && u10.s(a2Var2) != null) {
                p0Var.s(v1Var.b());
            }
        }
        if (p0Var.I() == 0) {
            return;
        }
        d1 d1Var = (d1) this.Q.s(a2.f29171o3);
        a2 a2Var3 = a2.L;
        p0 p0Var2 = (p0) d1Var.s(a2Var3);
        if (p0Var2 == null) {
            p0Var2 = new p0();
            d1Var.D(a2Var3, p0Var2);
        }
        d1 d1Var2 = new d1();
        d1Var2.D(a2.A4, a2Var);
        d1Var2.D(a2.D0, new p0(a2Var2));
        d1Var2.D(a2.f29028c8, p0Var);
        p0Var2.s(d1Var2);
    }

    public static /* synthetic */ boolean q0(f2 f2Var) {
        if (((v1) f2Var).J() == null) {
            return true;
        }
        return false;
    }

    public void A(c3 c3Var) {
        if (!this.I.containsKey(c3Var)) {
            c3Var.O(this.H);
            this.H++;
            this.I.put(c3Var, null);
            z(c3Var.M());
        }
    }

    public void A0(d1 d1Var, boolean z10) {
        List list = this.f29877r;
        if (list != null && !list.isEmpty()) {
            d1 d1Var2 = new d1();
            u1 f02 = f0();
            Object[] b10 = v3.b(this, f02, this.f29877r, z10);
            d1Var2.D(a2.O4, (u1) b10[0]);
            d1Var2.D(a2.N6, (u1) b10[1]);
            d1Var2.D(a2.f29011b3, new d2(((Integer) b10[2]).intValue()));
            E(d1Var2, f02);
            d1Var.D(a2.f29236t8, f02);
        }
    }

    public t1 B(h2 h2Var) {
        return this.f29869j.b(h2Var);
    }

    public t1 C(h2 h2Var, int i10) {
        return this.f29869j.c(h2Var, i10);
    }

    public t1 D(h2 h2Var, int i10, boolean z10) {
        return this.f29869j.d(h2Var, i10, z10);
    }

    public t1 E(h2 h2Var, u1 u1Var) {
        return this.f29869j.e(h2Var, u1Var);
    }

    public t1 F(h2 h2Var, u1 u1Var, boolean z10) {
        return this.f29869j.f(h2Var, u1Var, z10);
    }

    public t1 G(h2 h2Var, boolean z10) {
        return this.f29869j.g(h2Var, z10);
    }

    public void H(d1 d1Var) {
        for (r rVar : this.f29884y.values()) {
            if (d1Var.s(rVar.d()) != null) {
                rVar.f(false);
            }
        }
    }

    public void I(boolean z10) {
        if (this.Q == null) {
            this.Q = new g2();
        }
        if (z10) {
            this.Q.G(a2.f29028c8);
            this.Q.G(a2.f29171o3);
        }
        if (this.Q.s(a2.f29028c8) == null) {
            p0 p0Var = new p0();
            Iterator<f2> it2 = this.O.iterator();
            while (it2.hasNext()) {
                p0Var.s(((v1) it2.next()).b());
            }
            this.Q.D(a2.f29028c8, p0Var);
        }
        if (this.Q.s(a2.f29171o3) != null) {
            return;
        }
        p0 p0Var2 = new p0();
        for (f2 f2Var : (List) this.P.stream().filter(new p3()).collect(Collectors.toList())) {
            Z(p0Var2, (v1) f2Var);
        }
        d1 d1Var = new d1();
        this.Q.D(a2.f29171o3, d1Var);
        d1Var.D(a2.f29200q8, p0Var2);
        p0 p0Var3 = new p0();
        Iterator<f2> it3 = this.O.iterator();
        while (it3.hasNext()) {
            v1 v1Var = (v1) it3.next();
            if (!v1Var.L()) {
                p0Var3.s(v1Var.b());
            }
        }
        if (p0Var3.I() > 0) {
            d1Var.D(a2.f29092h8, p0Var3);
        }
        p0 p0Var4 = this.R;
        if (p0Var4 != null && p0Var4.I() > 0) {
            d1Var.D(a2.A9, this.R);
        }
        p0 p0Var5 = this.S;
        if (p0Var5 != null && p0Var5.I() > 0) {
            d1Var.D(a2.f29039d7, this.S);
        }
        a2 a2Var = a2.f29264vc;
        m(a2Var, a2.f29071fd);
        m(a2Var, a2Var);
        a2 a2Var2 = a2.f29080g9;
        m(a2Var2, a2Var2);
        a2 a2Var3 = a2.f29292y4;
        m(a2Var3, a2Var3);
        d1Var.D(a2.f29003a7, a2.Bc);
    }

    protected d1 J(u1 u1Var) {
        e1.b z12 = this.f29865g.z1(u1Var);
        if (this.M) {
            try {
                j0().I();
                z12.D(a2.Sa, this.N.J());
                d1 d1Var = new d1();
                a2 a2Var = a2.f29127k7;
                q0 q0Var = q0.f29843e;
                d1Var.D(a2Var, q0Var);
                if (this.f29864f0) {
                    d1Var.D(a2.f29156mc, q0Var);
                }
                z12.D(a2.f29139l7, d1Var);
            } catch (Exception e10) {
                throw new ExceptionConverter(e10);
            }
        }
        if (!this.O.isEmpty()) {
            I(false);
            z12.D(a2.f29053e8, this.Q);
        }
        return z12;
    }

    public a2 K() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CS");
        int i10 = this.F;
        this.F = i10 + 1;
        sb2.append(i10);
        return new a2(sb2.toString());
    }

    public int L() {
        return this.f29883x;
    }

    public u1 M() {
        return d0(this.f29873n);
    }

    public int N() {
        return this.f29873n;
    }

    public d1 O() {
        return this.X;
    }

    public w0 P() {
        if (this.f28893d) {
            return this.f29867h;
        }
        throw new RuntimeException(p003if.a.a("the.document.is.not.open"));
    }

    public w0 Q() {
        if (this.f28893d) {
            return this.f29868i;
        }
        throw new RuntimeException(p003if.a.a("the.document.is.not.open"));
    }

    public i1 R() {
        return this.f29881v;
    }

    public d1 S() {
        if (this.f29870k == null) {
            this.f29870k = new d1();
        }
        return this.f29870k;
    }

    public u1 T(a2 a2Var) {
        return (u1) this.f29861c0.s(a2Var);
    }

    public s1 U(w2 w2Var, int i10) {
        x2 x2Var = this.C.get(w2Var);
        if (x2Var == null) {
            x2Var = w2Var.y1(this);
            this.C.put(w2Var, x2Var);
        }
        return x2Var.b(i10);
    }

    public int V() {
        return this.f29869j.j();
    }

    public d1 W() {
        return this.f29865g.C1();
    }

    public int Y(w2 w2Var, int i10, int i11) {
        if (this.D == null && this.C.get(w2Var) == null) {
            this.C.put(w2Var, w2Var.y1(this));
        }
        x2 x2Var = this.C.get(w2Var);
        this.D = x2Var;
        int c10 = x2Var.c(i10, i11);
        this.D = null;
        return c10;
    }

    e0 a0() {
        return this.f28892c;
    }

    @Override // com.lowagie.text.h, com.lowagie.text.g
    public void b() {
        super.b();
        try {
            this.f29878s.h(this.f28892c);
            this.f29869j = new a(this);
            if (this.f29880u.h()) {
                d1 d1Var = new d1();
                d1Var.D(a2.f29293y5, new p0(new float[]{2.2f, 2.2f, 2.2f}));
                d1Var.D(a2.f29091h7, new p0(new float[]{0.4124f, 0.2126f, 0.0193f, 0.3576f, 0.7152f, 0.1192f, 0.1805f, 0.0722f, 0.9505f}));
                d1Var.D(a2.Pc, new p0(new float[]{0.9505f, 1.0f, 1.089f}));
                p0 p0Var = new p0(a2.f29302z0);
                p0Var.s(d1Var);
                u0(a2.A3, B(p0Var).a());
            }
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public int b0() {
        return this.f29880u.d();
    }

    public p2 c0() {
        return this.f29875p;
    }

    @Override // com.lowagie.text.h, com.lowagie.text.g
    public void close() {
        h2 g10;
        h2 h2Var;
        u1 u1Var;
        if (this.f28893d) {
            if (this.f29873n - 1 == this.f29872m.size()) {
                try {
                    s();
                    d1 J = J(this.f29871l.b());
                    if (this.f29879t != null) {
                        h3 h3Var = new h3(this.f29879t);
                        a2 a2Var = a2.Tb;
                        a2 a2Var2 = a2.f29235t7;
                        h3Var.D(a2Var, a2Var2);
                        h3Var.D(a2.Xa, a2.Wc);
                        i1 i1Var = this.f29881v;
                        if (i1Var != null && !i1Var.r()) {
                            p0 p0Var = new p0();
                            p0Var.s(a2.f29123k3);
                            h3Var.D(a2.N4, p0Var);
                        }
                        J.D(a2Var2, this.f29869j.b(h3Var).a());
                    }
                    if (n0()) {
                        this.f29880u.c(W());
                        this.f29880u.b(S());
                    }
                    d1 d1Var = this.f29870k;
                    if (d1Var != null) {
                        J.C(d1Var);
                    }
                    A0(J, false);
                    t1 G = G(J, false);
                    t1 G2 = G(W(), false);
                    this.f29869j.i();
                    i1 i1Var2 = this.f29881v;
                    if (i1Var2 != null) {
                        u1Var = G(i1Var2.m(), false).a();
                        h2Var = this.f29881v.o();
                    } else {
                        d1 W = W();
                        a2 a2Var3 = a2.L4;
                        if (W.r(a2Var3)) {
                            g10 = W().s(a2Var3);
                        } else {
                            g10 = i1.g(i1.f());
                        }
                        h2Var = g10;
                        u1Var = null;
                    }
                    this.f29869j.o(this.f28892c, G.a(), G2.a(), u1Var, h2Var, this.f29876q);
                    this.f28892c.write(com.lowagie.text.h.a("startxref\n"));
                    this.f28892c.write(com.lowagie.text.h.a(String.valueOf(this.f29869j.l())));
                    this.f28892c.write(com.lowagie.text.h.a("\n%%EOF\n"));
                    super.close();
                    return;
                } catch (IOException e10) {
                    throw new ExceptionConverter(e10);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("The page ");
            sb2.append(this.f29872m.size());
            sb2.append(" was requested but the document has only ");
            sb2.append(this.f29873n - 1);
            sb2.append(" pages.");
            throw new RuntimeException(sb2.toString());
        }
    }

    public u1 d0(int i10) {
        int i11 = i10 - 1;
        if (i11 >= 0) {
            if (i11 < this.f29872m.size()) {
                u1 u1Var = this.f29872m.get(i11);
                if (u1Var == null) {
                    u1 k10 = this.f29869j.k();
                    this.f29872m.set(i11, k10);
                    return k10;
                }
                return u1Var;
            }
            int size = i11 - this.f29872m.size();
            for (int i12 = 0; i12 < size; i12++) {
                this.f29872m.add(null);
            }
            u1 k11 = this.f29869j.k();
            this.f29872m.add(k11);
            return k11;
        }
        throw new IndexOutOfBoundsException(p003if.a.a("the.page.number.must.be.gt.eq.1"));
    }

    public e1 e0() {
        return this.f29865g;
    }

    public u1 f0() {
        return this.f29869j.k();
    }

    public rf.b g0() {
        return this.f29878s;
    }

    public u1 h0(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        for (h3 h3Var : this.f29863e0.keySet()) {
            if (Arrays.equals(bArr, h3Var.d())) {
                return this.f29863e0.get(h3Var);
            }
        }
        h3 h3Var2 = new h3(bArr);
        try {
            t1 B = B(h3Var2);
            this.f29863e0.put(h3Var2, B.a());
            return B.a();
        } catch (IOException unused) {
            return null;
        }
    }

    protected u1 i(q1 q1Var) {
        try {
            return B(q1Var).a();
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public float i0() {
        return this.U;
    }

    u1 j(r1 r1Var, u1 u1Var) {
        if (!this.f29861c0.r(r1Var.N())) {
            rf.d.a(this, 5, r1Var);
            if (u1Var instanceof g0) {
                g0 g0Var = (g0) u1Var;
                u1Var = new u1(0, Y(g0Var.s(), g0Var.getNumber(), g0Var.r()));
            }
            try {
                if (u1Var == null) {
                    u1Var = B(r1Var).a();
                } else {
                    E(r1Var, u1Var);
                }
                this.f29861c0.D(r1Var.N(), u1Var);
                return u1Var;
            } catch (IOException e10) {
                throw new ExceptionConverter(e10);
            }
        }
        return (u1) this.f29861c0.s(r1Var.N());
    }

    public k3 j0() {
        if (this.M && this.N == null) {
            this.N = new k3(this);
        }
        return this.N;
    }

    public a2 k0() {
        return this.f29874o;
    }

    public u1 l(o2 o2Var, y0 y0Var) {
        if (this.f28893d) {
            try {
                o2Var.I(B(y0Var).a());
                h2 h2Var = this.T;
                if (h2Var != null) {
                    o2Var.D(a2.E5, h2Var);
                    this.T = null;
                } else if (this.f29866g0) {
                    d1 d1Var = new d1();
                    a2 a2Var = a2.Tb;
                    a2 a2Var2 = a2.E5;
                    d1Var.D(a2Var, a2Var2);
                    d1Var.D(a2.f29094ha, a2.Ib);
                    d1Var.D(a2.f29135l3, a2.I3);
                    o2Var.D(a2Var2, d1Var);
                }
                this.f29871l.a(o2Var);
                this.f29873n++;
                return null;
            } catch (IOException e10) {
                throw new ExceptionConverter(e10);
            }
        }
        throw new PdfException(p003if.a.a("the.document.is.not.open"));
    }

    public float l0() {
        return this.W;
    }

    public boolean m0() {
        return this.f29882w;
    }

    public void n(n0 n0Var) {
        this.f29865g.R0(n0Var);
    }

    public boolean n0() {
        return this.f29880u.f();
    }

    public a2 o(com.lowagie.text.o oVar) {
        return p(oVar, null);
    }

    public boolean o0() {
        return this.f29866g0;
    }

    public a2 p(com.lowagie.text.o oVar, u1 u1Var) {
        u1 u1Var2;
        a2 N;
        byte[] d12;
        if (this.f29862d0.containsKey(oVar.t0())) {
            return this.f29862d0.get(oVar.t0());
        }
        if (oVar.J0()) {
            N = new a2("img" + this.f29862d0.size());
            if (oVar instanceof com.lowagie.text.t) {
                try {
                    ((com.lowagie.text.t) oVar).e1(m3.e1(this, 0.0f, 0.0f));
                } catch (Exception e10) {
                    throw new DocumentException(e10);
                }
            }
        } else {
            u1 g02 = oVar.g0();
            if (g02 != null) {
                a2 a2Var = new a2("img" + this.f29862d0.size());
                this.f29862d0.put(oVar.t0(), a2Var);
                this.f29861c0.D(a2Var, g02);
                return a2Var;
            }
            com.lowagie.text.o i02 = oVar.i0();
            if (i02 != null) {
                u1Var2 = T(this.f29862d0.get(i02.t0()));
            } else {
                u1Var2 = null;
            }
            r1 r1Var = new r1(oVar, "img" + this.f29862d0.size(), u1Var2);
            if ((oVar instanceof com.lowagie.text.r) && (d12 = ((com.lowagie.text.r) oVar).d1()) != null) {
                d1 d1Var = new d1();
                d1Var.D(a2.D6, h0(d12));
                r1Var.D(a2.f29255v3, d1Var);
            }
            if (oVar.G0()) {
                u1 i10 = i(new q1(oVar.h0(), oVar.f0()));
                p0 p0Var = new p0();
                p0Var.s(a2.f29051e6);
                p0Var.s(i10);
                a2 a2Var2 = a2.M2;
                p0 t10 = r1Var.t(a2Var2);
                if (t10 != null) {
                    if (t10.I() > 1 && a2.f29174o6.equals(t10.E(0))) {
                        t10.H(1, p0Var);
                    } else {
                        r1Var.D(a2Var2, p0Var);
                    }
                } else {
                    r1Var.D(a2Var2, p0Var);
                }
            }
            j(r1Var, u1Var);
            N = r1Var.N();
        }
        this.f29862d0.put(oVar.t0(), N);
        return N;
    }

    public boolean p0() {
        return this.M;
    }

    public a2 q(m3 m3Var, a2 a2Var) {
        u1 k12 = m3Var.k1();
        Object[] objArr = this.A.get(k12);
        try {
            if (objArr == null) {
                if (a2Var == null) {
                    a2Var = new a2("Xf" + this.B);
                    this.B = this.B + 1;
                }
                if (m3Var.o1() == 2) {
                    s1 s1Var = (s1) m3Var;
                    w2 d10 = s1Var.u1().d();
                    if (!this.C.containsKey(d10)) {
                        this.C.put(d10, s1Var.u1());
                    }
                    m3Var = null;
                }
                this.A.put(k12, new Object[]{a2Var, m3Var});
                return a2Var;
            }
            return (a2) objArr[0];
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public void r(TreeMap treeMap) {
        for (Map.Entry entry : treeMap.entrySet()) {
            String str = (String) entry.getKey();
            Object[] objArr = (Object[]) entry.getValue();
            c1 c1Var = (c1) objArr[2];
            if (objArr[1] == null) {
                objArr[1] = f0();
            }
            if (c1Var == null) {
                E(new i3("invalid_" + str), (u1) objArr[1]);
            } else {
                E(c1Var, (u1) objArr[1]);
            }
        }
    }

    public void r0() {
        this.f29867h.b0();
        this.f29868i.b0();
    }

    public void s() {
        for (r rVar : this.f29884y.values()) {
            rVar.g(this);
        }
        for (Object[] objArr : this.A.values()) {
            m3 m3Var = (m3) objArr[1];
            if (m3Var == null || !(m3Var.k1() instanceof g0)) {
                if (m3Var != null && m3Var.o1() == 1) {
                    E(m3Var.h1(this.f29883x), m3Var.k1());
                }
            }
        }
        for (x2 x2Var : this.C.values()) {
            this.D = x2Var;
            x2Var.g();
        }
        this.D = null;
        for (k kVar : this.E.values()) {
            E(kVar.c(this), kVar.b());
        }
        for (t2 t2Var : this.G.keySet()) {
            E(t2Var.v1(this.f29883x), t2Var.k1());
        }
        for (c3 c3Var : this.I.keySet()) {
            c3Var.I();
        }
        for (b3 b3Var : this.J.keySet()) {
            b3Var.a();
        }
        for (Map.Entry<d1, h2[]> entry : this.K.entrySet()) {
            E(entry.getKey(), (u1) entry.getValue()[1]);
        }
        for (Map.Entry<Object, h2[]> entry2 : this.L.entrySet()) {
            Object key = entry2.getKey();
            h2[] value = entry2.getValue();
            if (key instanceof w1) {
                w1 w1Var = (w1) key;
                E(w1Var.a(), w1Var.b());
            } else if ((key instanceof d1) && !(key instanceof v1)) {
                E((d1) key, (u1) value[1]);
            }
        }
        for (f2 f2Var : this.O) {
            E(f2Var.a(), f2Var.b());
        }
    }

    public void s0(char c10) {
        this.f29878s.e(c10);
    }

    public k t(e3 e3Var) {
        k kVar = this.E.get(e3Var);
        if (kVar == null) {
            k kVar2 = new k(K(), this.f29869j.k(), e3Var);
            this.E.put(e3Var, kVar2);
            return kVar2;
        }
        return kVar;
    }

    public void t0(int i10) {
        if (i10 >= 0 && i10 <= 9) {
            this.f29883x = i10;
        } else {
            this.f29883x = -1;
        }
    }

    public r u(c cVar) {
        if (cVar.u() == 4) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("F");
            int i10 = this.f29885z;
            this.f29885z = i10 + 1;
            sb2.append(i10);
            return new r(new a2(sb2.toString()), ((n) cVar).S(), cVar);
        }
        r rVar = this.f29884y.get(cVar);
        if (rVar == null) {
            rf.d.a(this, 4, cVar);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("F");
            int i11 = this.f29885z;
            this.f29885z = i11 + 1;
            sb3.append(i11);
            r rVar2 = new r(new a2(sb3.toString()), this.f29869j.k(), cVar);
            this.f29884y.put(cVar, rVar2);
            return rVar2;
        }
        return rVar;
    }

    public void u0(a2 a2Var, h2 h2Var) {
        if (h2Var == null || h2Var.j()) {
            this.X.G(a2Var);
        }
        this.X.D(a2Var, h2Var);
    }

    public h2[] v(d1 d1Var) {
        if (!this.K.containsKey(d1Var)) {
            rf.d.a(this, 6, d1Var);
            HashMap<d1, h2[]> hashMap = this.K;
            hashMap.put(d1Var, new h2[]{new a2("GS" + (this.K.size() + 1)), f0()});
        }
        return this.K.get(d1Var);
    }

    public void v0(byte[] bArr, byte[] bArr2, int i10, int i11) {
        if (!this.f29865g.isOpen()) {
            i1 i1Var = new i1();
            this.f29881v = i1Var;
            i1Var.t(i11, 0);
            this.f29881v.v(bArr, bArr2, i10);
            return;
        }
        throw new DocumentException(p003if.a.a("encryption.can.only.be.added.before.opening.the.document"));
    }

    public a2 w(t2 t2Var) {
        a2 a2Var = this.G.get(t2Var);
        if (a2Var == null) {
            try {
                a2 a2Var2 = new a2("P" + this.H);
                this.H = this.H + 1;
                this.G.put(t2Var, a2Var2);
                return a2Var2;
            } catch (Exception e10) {
                throw new ExceptionConverter(e10);
            }
        }
        return a2Var;
    }

    public void w0() {
        this.f29882w = true;
        s0('5');
    }

    public k x(sj.a aVar) {
        int h10 = p.h(aVar);
        if (h10 != 4 && h10 != 5) {
            try {
                if (h10 != 0) {
                    if (h10 != 1) {
                        if (h10 != 2) {
                            if (h10 == 3) {
                                k t10 = t(((w3) aVar).k());
                                k kVar = this.Y.get(t10);
                                if (kVar == null) {
                                    k kVar2 = new k(K(), this.f29869j.k(), null);
                                    p0 p0Var = new p0(a2.M8);
                                    p0Var.s(t10.b());
                                    E(p0Var, kVar2.b());
                                    this.Y.put(t10, kVar2);
                                    return kVar2;
                                }
                                return kVar;
                            }
                            throw new RuntimeException(p003if.a.a("invalid.color.type"));
                        }
                        if (this.f29860b0 == null) {
                            this.f29860b0 = new k(K(), this.f29869j.k(), null);
                            p0 p0Var2 = new p0(a2.M8);
                            p0Var2.s(a2.J3);
                            E(p0Var2, this.f29860b0.b());
                        }
                        return this.f29860b0;
                    }
                    if (this.f29859a0 == null) {
                        this.f29859a0 = new k(K(), this.f29869j.k(), null);
                        p0 p0Var3 = new p0(a2.M8);
                        p0Var3.s(a2.H3);
                        E(p0Var3, this.f29859a0.b());
                    }
                    return this.f29859a0;
                }
                if (this.Z == null) {
                    this.Z = new k(K(), this.f29869j.k(), null);
                    p0 p0Var4 = new p0(a2.M8);
                    p0Var4.s(a2.I3);
                    E(p0Var4, this.Z.b());
                }
                return this.Z;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }
        throw new RuntimeException(p003if.a.a("an.uncolored.tile.pattern.can.not.have.another.pattern.or.shading.as.color"));
    }

    public void x0(p2 p2Var) {
        if (p2Var == null) {
            this.f29875p = null;
            return;
        }
        p2 p2Var2 = this.f29875p;
        if (p2Var2 == null) {
            this.f29875p = p2Var;
        } else if (p2Var2 instanceof of.c) {
            ((of.c) p2Var2).l(p2Var);
        } else {
            of.c cVar = new of.c();
            cVar.l(this.f29875p);
            cVar.l(p2Var);
            this.f29875p = cVar;
        }
    }

    public h2[] y(Object obj, u1 u1Var) {
        if (!this.L.containsKey(obj)) {
            if (obj instanceof f2) {
                rf.d.a(this, 7, null);
            }
            HashMap<Object, h2[]> hashMap = this.L;
            hashMap.put(obj, new h2[]{new a2("Pr" + (this.L.size() + 1)), u1Var});
        }
        return this.L.get(obj);
    }

    public void y0(char c10) {
        this.f29878s.f(c10);
    }

    void z(b3 b3Var) {
        if (!this.J.containsKey(b3Var)) {
            this.J.put(b3Var, null);
            b3Var.e(this.J.size());
        }
    }

    public void z0(byte[] bArr) {
        this.f29879t = bArr;
    }

    /* compiled from: PdfWriter.java */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a */
        private TreeSet<C0430a> f29886a;

        /* renamed from: b */
        private int f29887b;

        /* renamed from: c */
        private long f29888c;

        /* renamed from: d */
        private q3 f29889d;

        /* renamed from: e */
        private e f29890e;

        /* renamed from: f */
        private e f29891f;

        /* renamed from: g */
        private int f29892g;

        /* renamed from: h */
        private int f29893h = 0;

        a(q3 q3Var) {
            TreeSet<C0430a> treeSet = new TreeSet<>();
            this.f29886a = treeSet;
            treeSet.add(new C0430a(0, 0L, Settings.DEFAULT_INITIAL_WINDOW_SIZE));
            this.f29888c = q3Var.a0().b();
            this.f29887b = 1;
            this.f29889d = q3Var;
        }

        private C0430a h(h2 h2Var, int i10) {
            if (this.f29893h >= 200) {
                i();
            }
            if (this.f29890e == null) {
                this.f29890e = new e();
                this.f29891f = new e();
                this.f29892g = j();
                this.f29893h = 0;
            }
            int T = this.f29891f.T();
            int i11 = this.f29893h;
            this.f29893h = i11 + 1;
            q3 q3Var = this.f29889d;
            i1 i1Var = q3Var.f29881v;
            q3Var.f29881v = null;
            h2Var.p(q3Var, this.f29891f);
            this.f29889d.f29881v = i1Var;
            this.f29891f.c(' ');
            this.f29890e.k(i10).c(' ').k(T).c(' ');
            return new C0430a(2, i10, this.f29892g, i11);
        }

        public void i() {
            if (this.f29893h == 0) {
                return;
            }
            int T = this.f29890e.T();
            this.f29890e.n(this.f29891f);
            h3 h3Var = new h3(this.f29890e.V());
            h3Var.I(this.f29889d.L());
            h3Var.D(a2.Tb, a2.Z7);
            h3Var.D(a2.f29307z7, new d2(this.f29893h));
            h3Var.D(a2.O4, new d2(T));
            c(h3Var, this.f29892g);
            this.f29890e = null;
            this.f29891f = null;
            this.f29893h = 0;
        }

        public t1 b(h2 h2Var) {
            return c(h2Var, j());
        }

        t1 c(h2 h2Var, int i10) {
            return d(h2Var, i10, true);
        }

        t1 d(h2 h2Var, int i10, boolean z10) {
            if (z10 && h2Var.c() && this.f29889d.m0()) {
                C0430a h10 = h(h2Var, i10);
                t1 t1Var = new t1(i10, h2Var, this.f29889d);
                if (!this.f29886a.add(h10)) {
                    this.f29886a.remove(h10);
                    this.f29886a.add(h10);
                }
                return t1Var;
            }
            t1 t1Var2 = new t1(i10, h2Var, this.f29889d);
            C0430a c0430a = new C0430a(i10, this.f29888c);
            if (!this.f29886a.add(c0430a)) {
                this.f29886a.remove(c0430a);
                this.f29886a.add(c0430a);
            }
            t1Var2.b(this.f29889d.a0());
            this.f29888c = this.f29889d.a0().b();
            return t1Var2;
        }

        public t1 e(h2 h2Var, u1 u1Var) {
            return c(h2Var, u1Var.getNumber());
        }

        t1 f(h2 h2Var, u1 u1Var, boolean z10) {
            return d(h2Var, u1Var.getNumber(), z10);
        }

        t1 g(h2 h2Var, boolean z10) {
            return d(h2Var, j(), z10);
        }

        int j() {
            int i10 = this.f29887b;
            this.f29887b = i10 + 1;
            this.f29886a.add(new C0430a(i10, 0L, Settings.DEFAULT_INITIAL_WINDOW_SIZE));
            return i10;
        }

        public u1 k() {
            return new u1(0, j());
        }

        public long l() {
            return this.f29888c;
        }

        public void m(int i10) {
            this.f29887b = i10;
        }

        public int n() {
            return Math.max(this.f29886a.last().b() + 1, this.f29887b);
        }

        public void o(OutputStream outputStream, u1 u1Var, u1 u1Var2, u1 u1Var3, h2 h2Var, int i10) {
            boolean z10;
            int i11;
            if (!this.f29889d.m0() && this.f29888c <= 9999999999L) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                i();
                i11 = j();
                this.f29886a.add(new C0430a(i11, this.f29888c));
            } else {
                i11 = 0;
            }
            int b10 = this.f29886a.first().b();
            ArrayList arrayList = new ArrayList();
            Iterator<C0430a> it2 = this.f29886a.iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                C0430a next = it2.next();
                if (b10 + i12 == next.b()) {
                    i12++;
                } else {
                    arrayList.add(Integer.valueOf(b10));
                    arrayList.add(Integer.valueOf(i12));
                    b10 = next.b();
                    i12 = 1;
                }
            }
            arrayList.add(Integer.valueOf(b10));
            arrayList.add(Integer.valueOf(i12));
            b bVar = new b(n(), u1Var, u1Var2, u1Var3, h2Var, i10);
            if (z10) {
                int numberOfLeadingZeros = 8 - (Long.numberOfLeadingZeros(this.f29888c) >> 3);
                e eVar = new e();
                Iterator<C0430a> it3 = this.f29886a.iterator();
                while (it3.hasNext()) {
                    it3.next().c(numberOfLeadingZeros, eVar);
                }
                h3 h3Var = new h3(eVar.V());
                h3Var.I(this.f29889d.L());
                h3Var.E(bVar);
                h3Var.D(a2.Dc, new p0(new int[]{1, numberOfLeadingZeros, 2}));
                h3Var.D(a2.Tb, a2.Zc);
                p0 p0Var = new p0();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    p0Var.s(new d2(((Integer) it4.next()).intValue()));
                }
                h3Var.D(a2.f29162n6, p0Var);
                q3 q3Var = this.f29889d;
                i1 i1Var = q3Var.f29881v;
                q3Var.f29881v = null;
                new t1(i11, h3Var, this.f29889d).b(this.f29889d.a0());
                this.f29889d.f29881v = i1Var;
                return;
            }
            outputStream.write(com.lowagie.text.h.a("xref\n"));
            Iterator<C0430a> it5 = this.f29886a.iterator();
            for (int i13 = 0; i13 < arrayList.size(); i13 += 2) {
                int intValue = ((Integer) arrayList.get(i13)).intValue();
                int intValue2 = ((Integer) arrayList.get(i13 + 1)).intValue();
                outputStream.write(com.lowagie.text.h.a(String.valueOf(intValue)));
                outputStream.write(com.lowagie.text.h.a(TokenAuthenticationScheme.SCHEME_DELIMITER));
                outputStream.write(com.lowagie.text.h.a(String.valueOf(intValue2)));
                outputStream.write(10);
                while (true) {
                    int i14 = intValue2 - 1;
                    if (intValue2 > 0) {
                        it5.next().d(outputStream);
                        intValue2 = i14;
                    }
                }
            }
            bVar.p(this.f29889d, outputStream);
        }

        /* compiled from: PdfWriter.java */
        /* renamed from: com.lowagie.text.pdf.q3$a$a */
        /* loaded from: classes4.dex */
        public static class C0430a implements Comparable<C0430a> {

            /* renamed from: a */
            private int f29894a;

            /* renamed from: b */
            private long f29895b;

            /* renamed from: c */
            private int f29896c;

            /* renamed from: d */
            private int f29897d;

            public C0430a(int i10, long j10, int i11) {
                this.f29894a = 0;
                this.f29895b = j10;
                this.f29896c = i10;
                this.f29897d = i11;
            }

            @Override // java.lang.Comparable
            /* renamed from: a */
            public int compareTo(C0430a c0430a) {
                return Integer.compare(this.f29896c, c0430a.f29896c);
            }

            int b() {
                return this.f29896c;
            }

            public void c(int i10, OutputStream outputStream) {
                outputStream.write((byte) this.f29894a);
                while (true) {
                    i10--;
                    if (i10 >= 0) {
                        outputStream.write((byte) ((this.f29895b >>> (i10 * 8)) & 255));
                    } else {
                        outputStream.write((byte) ((this.f29897d >>> 8) & LoaderCallbackInterface.INIT_FAILED));
                        outputStream.write((byte) (this.f29897d & LoaderCallbackInterface.INIT_FAILED));
                        return;
                    }
                }
            }

            public void d(OutputStream outputStream) {
                char c10;
                if (this.f29897d == 65535) {
                    c10 = 'f';
                } else {
                    c10 = 'n';
                }
                outputStream.write(com.lowagie.text.h.a(String.format("%010d %05d %c \n", Long.valueOf(this.f29895b), Integer.valueOf(this.f29897d), Character.valueOf(c10))));
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof C0430a) || this.f29896c != ((C0430a) obj).f29896c) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return this.f29896c;
            }

            public C0430a(int i10, long j10) {
                this.f29894a = 1;
                this.f29895b = j10;
                this.f29896c = i10;
                this.f29897d = 0;
            }

            public C0430a(int i10, int i11, long j10, int i12) {
                this.f29894a = i10;
                this.f29895b = j10;
                this.f29896c = i11;
                this.f29897d = i12;
            }
        }
    }
}
