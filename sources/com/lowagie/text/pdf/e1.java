package com.lowagie.text.pdf;

import com.lowagie.text.BadElementException;
import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
/* compiled from: PdfDocument.java */
/* loaded from: classes4.dex */
public class e1 extends com.lowagie.text.i {

    /* renamed from: n0 */
    protected static final DecimalFormat f29447n0 = new DecimalFormat("0000000000000000");
    protected int E;
    protected float G;
    protected float H;
    protected float I;
    protected float J;
    protected i2 Q;
    protected i2 R;
    protected String W;
    protected m0 X;
    protected d1 Y;
    rf.a Z;

    /* renamed from: a0 */
    protected int f29448a0;

    /* renamed from: h0 */
    protected u1 f29455h0;

    /* renamed from: i0 */
    protected j0 f29456i0;

    /* renamed from: v */
    protected q3 f29461v;

    /* renamed from: w */
    protected w0 f29462w;

    /* renamed from: x */
    protected w0 f29463x;

    /* renamed from: y */
    protected float f29464y = 0.0f;

    /* renamed from: z */
    protected int f29465z = 0;
    protected float A = 0.0f;
    protected boolean B = false;
    protected int C = 0;
    protected m0 D = null;
    protected byte[] F = null;
    protected boolean K = true;
    protected x1 L = null;
    protected List<x1> M = new ArrayList();
    protected int N = -1;
    protected a O = new a();
    protected c P = new c();
    protected rf.c S = new rf.c();
    protected TreeMap<String, Object[]> T = new TreeMap<>();
    protected HashMap<String, u1> U = new HashMap<>();
    protected HashMap<String, u1> V = new HashMap<>();

    /* renamed from: b0 */
    protected com.lowagie.text.e0 f29449b0 = null;

    /* renamed from: c0 */
    protected HashMap<String, y2> f29450c0 = new HashMap<>();

    /* renamed from: d0 */
    protected HashMap<String, y2> f29451d0 = new HashMap<>();

    /* renamed from: e0 */
    private boolean f29452e0 = true;

    /* renamed from: f0 */
    protected int f29453f0 = -1;

    /* renamed from: g0 */
    protected d1 f29454g0 = null;

    /* renamed from: j0 */
    protected boolean f29457j0 = false;

    /* renamed from: k0 */
    protected float f29458k0 = -1.0f;

    /* renamed from: l0 */
    protected com.lowagie.text.o f29459l0 = null;

    /* renamed from: m0 */
    private boolean f29460m0 = false;

    /* compiled from: PdfDocument.java */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a */
        float f29466a = 0.0f;

        /* renamed from: b */
        float f29467b = 0.0f;

        /* renamed from: c */
        float f29468c = 0.0f;

        /* renamed from: d */
        float f29469d = 0.0f;

        /* renamed from: e */
        float f29470e = 0.0f;

        /* renamed from: f */
        float f29471f = 0.0f;

        /* renamed from: g */
        float f29472g = 0.0f;

        /* renamed from: h */
        float f29473h = 0.0f;

        /* renamed from: i */
        float f29474i = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PdfDocument.java */
    /* loaded from: classes4.dex */
    public static class b extends d1 {

        /* renamed from: k */
        q3 f29475k;

        b(u1 u1Var, q3 q3Var) {
            super(d1.f29429j);
            this.f29475k = q3Var;
            D(a2.D8, u1Var);
        }

        void I(TreeMap<String, Object[]> treeMap, Map<String, u1> map, Map<String, u1> map2, q3 q3Var) {
            if (treeMap.isEmpty() && map.isEmpty() && map2.isEmpty()) {
                return;
            }
            try {
                d1 d1Var = new d1();
                if (!treeMap.isEmpty()) {
                    p0 p0Var = new p0();
                    for (Map.Entry<String, Object[]> entry : treeMap.entrySet()) {
                        String key = entry.getKey();
                        Object[] value = entry.getValue();
                        if (value[2] != null) {
                            p0Var.s(new i3(key, null));
                            p0Var.s((u1) value[1]);
                        }
                    }
                    if (p0Var.I() > 0) {
                        d1 d1Var2 = new d1();
                        d1Var2.D(a2.H7, p0Var);
                        d1Var.D(a2.G3, q3Var.B(d1Var2).a());
                    }
                }
                if (!map.isEmpty()) {
                    d1Var.D(a2.B6, q3Var.B(b2.c(map, q3Var)).a());
                }
                if (!map2.isEmpty()) {
                    d1Var.D(a2.f29148m4, q3Var.B(b2.c(map2, q3Var)).a());
                }
                if (d1Var.H() > 0) {
                    D(a2.H7, q3Var.B(d1Var).a());
                }
            } catch (IOException e10) {
                throw new ExceptionConverter(e10);
            }
        }

        void J(d1 d1Var) {
            try {
                D(a2.f29072g, this.f29475k.B(d1Var).a());
            } catch (Exception e10) {
                throw new ExceptionConverter(e10);
            }
        }

        void K(m0 m0Var) {
            D(a2.f29140l8, m0Var);
        }
    }

    /* compiled from: PdfDocument.java */
    /* loaded from: classes4.dex */
    public static class c extends d1 {
        c() {
        }

        void I(String str) {
            D(a2.R, new i3(str, "UnicodeBig"));
        }

        void J() {
            b1 b1Var = new b1();
            D(a2.f29074g3, b1Var);
            D(a2.f29295y7, b1Var);
        }

        void K(String str) {
            D(a2.f29087h3, new i3(str, "UnicodeBig"));
        }

        void L(String str) {
            D(a2.H6, new i3(str, "UnicodeBig"));
        }

        void M(String str) {
            D(a2.f29177o9, new i3(str));
        }

        void N(String str) {
            D(a2.Va, new i3(str, "UnicodeBig"));
        }

        void O(String str) {
            D(a2.f29263vb, new i3(str, "UnicodeBig"));
        }

        void P(String str, String str2) {
            if (!str.equals("Producer") && !str.equals("CreationDate")) {
                D(new a2(str), new i3(str2, "UnicodeBig"));
            }
        }
    }

    /* compiled from: PdfDocument.java */
    /* loaded from: classes4.dex */
    public static class d {

        /* renamed from: d */
        float f29479d;

        /* renamed from: e */
        float f29480e;

        /* renamed from: i */
        public l3 f29484i;

        /* renamed from: a */
        float f29476a = -1.0f;

        /* renamed from: b */
        float f29477b = -1.0f;

        /* renamed from: c */
        w0 f29478c = null;

        /* renamed from: f */
        Map<s0, Integer> f29481f = new HashMap();

        /* renamed from: g */
        Map<s0, Integer> f29482g = new HashMap();

        /* renamed from: h */
        Map<Integer, Set<s0>> f29483h = new HashMap();

        protected d() {
        }

        public static /* synthetic */ Set f(Integer num) {
            return new HashSet();
        }

        public int b(s0 s0Var, int i10) {
            Integer valueOf;
            Integer num = this.f29482g.get(s0Var);
            if (num == null) {
                valueOf = 1;
            } else {
                valueOf = Integer.valueOf(num.intValue() + 1);
            }
            this.f29482g.put(s0Var, valueOf);
            this.f29483h.computeIfAbsent(Integer.valueOf(i10), new f1()).add(s0Var);
            return valueOf.intValue();
        }

        public int c(s0 s0Var) {
            if (s0Var.p0() == 1) {
                return 1;
            }
            Integer num = this.f29481f.get(s0Var);
            if (num == null) {
                num = Integer.valueOf(s0Var.p0());
            }
            Integer valueOf = Integer.valueOf(num.intValue() - 1);
            this.f29481f.put(s0Var, valueOf);
            if (valueOf.intValue() < 1) {
                return 1;
            }
            return valueOf.intValue();
        }

        public int d(s0 s0Var) {
            Integer num = this.f29481f.get(s0Var);
            if (num == null) {
                return s0Var.p0();
            }
            return num.intValue();
        }

        public boolean e(s0 s0Var, int i10) {
            Set<s0> set = this.f29483h.get(Integer.valueOf(i10));
            if (set != null) {
                return set.contains(s0Var);
            }
            return false;
        }

        public int g(s0 s0Var) {
            Integer num = this.f29482g.get(s0Var);
            if (num == null) {
                num = 0;
            }
            return num.intValue();
        }
    }

    public e1() {
        r();
        n();
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    private void Z0(com.lowagie.text.l0 l0Var) {
        boolean z10;
        float f10;
        y1();
        l3 l3Var = new l3(l0Var, H1(), I1(), J1() - this.A);
        d dVar = new d();
        dVar.f29476a = J1();
        dVar.f29477b = this.A;
        dVar.f29478c = new w0(this.f29461v);
        dVar.f29481f = new HashMap();
        dVar.f29484i = l3Var;
        ArrayList<s0> c02 = l3Var.c0();
        ArrayList<s0> b02 = l3Var.b0();
        List<List<s0>> w12 = w1(b02, dVar);
        ?? r62 = 0;
        boolean z11 = false;
        while (!b02.isEmpty()) {
            dVar.f29479d = 0.0f;
            Iterator<List<s0>> it2 = w12.iterator();
            boolean z12 = r62;
            while (it2.hasNext()) {
                List<s0> next = it2.next();
                e1(w12, dVar);
                T1(dVar, next, z12 & l3Var.d0());
                if (!O1(next)) {
                    break;
                }
                m1(next, dVar);
                it2.remove();
                z12 = true;
            }
            b02.clear();
            HashSet hashSet = new HashSet();
            Iterator<List<s0>> it3 = w12.iterator();
            while (it3.hasNext()) {
                Iterator it4 = ((ArrayList) it3.next()).iterator();
                while (it4.hasNext()) {
                    s0 s0Var = (s0) it4.next();
                    if (!hashSet.contains(s0Var)) {
                        b02.add(s0Var);
                        hashSet.add(s0Var);
                    }
                }
            }
            com.lowagie.text.e0 e0Var = new com.lowagie.text.e0(l3Var);
            e0Var.P(l3Var.l());
            e0Var.R(l3Var.r());
            e0Var.Q(l3Var.m());
            e0Var.O(l3Var.k());
            w0 Q = this.f29461v.Q();
            Q.a0(e0Var.M(C0(), G1()));
            Q.d(dVar.f29478c);
            e0Var.O(null);
            com.lowagie.text.e0 M = e0Var.M(C0(), G1());
            M.P(l3Var.l());
            Q.a0(M);
            dVar.f29478c = new w0(null);
            if (!w12.isEmpty()) {
                this.f29463x.E0(l3Var.r());
                this.f29452e0 = r62;
                float f11 = dVar.f29479d;
                d();
                float f12 = this.A;
                if (f12 > 0.0f) {
                    f10 = 6.0f;
                    this.A = f12 + 6.0f;
                    P1();
                    y1();
                    this.O.f29473h = this.A - this.f29464y;
                    this.A = 0.0f;
                    z10 = true;
                } else {
                    y1();
                    z10 = r62;
                    f10 = 0.0f;
                }
                int size = c02.size();
                if (size > 0) {
                    float F = c02.get(r62).F(0.0f);
                    for (int i10 = r62; i10 < size; i10++) {
                        s0 s0Var2 = c02.get(i10);
                        s0Var2.W((J1() - F) + s0Var2.F(0.0f));
                        s0Var2.S((J1() - F) + s0Var2.x(0.0f));
                        dVar.f29476a = s0Var2.w();
                        dVar.f29478c.a0(s0Var2.M(J1(), G1()));
                        for (com.lowagie.text.o oVar : s0Var2.g0(J1(), G1())) {
                            this.f29463x.f(oVar);
                        }
                        this.M = s0Var2.h0(J1(), G1());
                        float F2 = s0Var2.F(J1());
                        this.f29462w.U(0.0f, F2 - f10);
                        this.f29462w.U(0.0f, (y1() - F2) + f10);
                    }
                    this.A = (J1() - dVar.f29476a) + l3Var.Z();
                    this.f29462w.U(0.0f, (dVar.f29476a - J1()) - this.A);
                } else if (z10) {
                    dVar.f29476a = J1();
                    this.f29462w.U(0.0f, -l3Var.Z());
                }
                dVar.f29477b = this.A - f10;
                int min = Math.min(b02.size(), l3Var.a0());
                for (int i11 = 0; i11 < min; i11++) {
                    s0 s0Var3 = b02.get(i11);
                    if (s0Var3.F(-l3Var.Z()) > dVar.f29479d) {
                        float w10 = (dVar.f29476a - f11) + s0Var3.w();
                        float l02 = s0Var3.l0();
                        float f13 = dVar.f29476a;
                        if (w10 > f13 - l02) {
                            f11 += w10 - (f13 - l02);
                        }
                    }
                }
                int size2 = b02.size();
                l3Var.W(J1());
                l3Var.S((dVar.f29476a - f11) + l3Var.x(l3Var.Z()));
                for (int i12 = 0; i12 < size2; i12++) {
                    s0 s0Var4 = b02.get(i12);
                    float w11 = (dVar.f29476a - f11) + s0Var4.w();
                    float F3 = (dVar.f29476a - f11) + s0Var4.F(-l3Var.Z());
                    if (F3 > J1() - this.A) {
                        F3 = J1() - this.A;
                    }
                    s0Var4.W(F3);
                    s0Var4.S(w11);
                }
                z11 = true;
            }
            r62 = 0;
        }
        float E = l3Var.E() - l3Var.w();
        if (z11) {
            this.A = E;
            this.f29462w.U(0.0f, -(E - (dVar.f29477b * 2.0f)));
        } else {
            this.A = dVar.f29477b + E;
            this.f29462w.U(0.0f, -E);
        }
        this.f29452e0 = false;
    }

    static m2 s1(com.lowagie.text.c0 c0Var) {
        boolean z10;
        m2 m2Var = new m2(1);
        m2Var.c0(100.0f);
        j2 j2Var = new j2();
        j2Var.P(0);
        j2Var.B0(0.0f);
        int i10 = 0;
        while (i10 < c0Var.size()) {
            if (c0Var.get(i10) instanceof com.lowagie.text.f) {
                com.lowagie.text.c0 c0Var2 = new com.lowagie.text.c0();
                do {
                    com.lowagie.text.f fVar = (com.lowagie.text.f) c0Var.get(i10);
                    i10++;
                    if (fVar.i().equals("\n")) {
                        z10 = true;
                        break;
                    }
                    c0Var2.add(fVar);
                    if (i10 >= c0Var.size()) {
                        break;
                    }
                } while (c0Var.get(i10) instanceof com.lowagie.text.f);
                z10 = false;
                i10--;
                c0Var2.H(c0Var.o());
                j2Var.Y(c0Var2);
                if (z10) {
                    j2Var.Y(new com.lowagie.text.f("\n"));
                }
            } else {
                j2Var.Y(c0Var.get(i10));
            }
            i10++;
        }
        m2Var.a(j2Var);
        return m2Var;
    }

    public HashMap<String, u1> A1() {
        return this.V;
    }

    public HashMap<String, u1> B1() {
        return this.U;
    }

    public c C1() {
        return this.P;
    }

    m0 D1(String str) {
        Object[] objArr = this.T.get(str);
        if (objArr == null) {
            objArr = new Object[3];
        }
        Object obj = objArr[0];
        if (obj == null) {
            if (objArr[1] == null) {
                objArr[1] = this.f29461v.f0();
            }
            m0 m0Var = new m0((u1) objArr[1]);
            objArr[0] = m0Var;
            this.T.put(str, objArr);
            return m0Var;
        }
        return (m0) obj;
    }

    public j0 E1() {
        return this.f29456i0;
    }

    public float F1(boolean z10) {
        if (z10) {
            v1();
        }
        return (C0() - this.A) - this.O.f29473h;
    }

    float G1() {
        return u(this.O.f29474i);
    }

    protected float H1() {
        a aVar = this.O;
        return i0(aVar.f29466a + aVar.f29468c + aVar.f29469d + aVar.f29467b);
    }

    protected void I0(com.lowagie.text.o oVar) {
        boolean z10;
        boolean z11;
        float k02;
        if (oVar.F0()) {
            this.f29463x.f(oVar);
            this.f29452e0 = false;
            return;
        }
        if (this.A != 0.0f && (J1() - this.A) - oVar.v0() < G1()) {
            if (!this.f29457j0 && this.f29459l0 == null) {
                this.f29459l0 = oVar;
                return;
            }
            d();
            if (this.A != 0.0f && (J1() - this.A) - oVar.v0() < G1()) {
                this.f29459l0 = oVar;
                return;
            }
        }
        this.f29452e0 = false;
        if (oVar == this.f29459l0) {
            this.f29459l0 = null;
        }
        if ((oVar.b0() & 4) == 4 && (oVar.b0() & 1) != 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((oVar.b0() & 8) == 8) {
            z11 = true;
        } else {
            z11 = false;
        }
        float f10 = this.f29464y;
        float f11 = f10 / 2.0f;
        if (z10) {
            f11 += f10;
        }
        float f12 = f11;
        float J1 = ((J1() - this.A) - oVar.v0()) - f12;
        float[] Q0 = oVar.Q0();
        float H1 = H1() - Q0[4];
        if ((oVar.b0() & 2) == 2) {
            H1 = (I1() - oVar.w0()) - Q0[4];
        }
        if ((oVar.b0() & 1) == 1) {
            H1 = (H1() + (((I1() - H1()) - oVar.w0()) / 2.0f)) - Q0[4];
        }
        if (oVar.E0()) {
            H1 = oVar.Y();
        }
        if (z10) {
            float f13 = this.f29458k0;
            if (f13 < 0.0f || f13 < this.A + oVar.v0() + f12) {
                this.f29458k0 = this.A + oVar.v0() + f12;
            }
            if ((oVar.b0() & 2) == 2) {
                this.O.f29472g += oVar.w0() + oVar.k0();
            } else {
                this.O.f29469d += oVar.w0() + oVar.l0();
            }
        } else if ((oVar.b0() & 2) == 2) {
            H1 -= oVar.l0();
        } else {
            if ((oVar.b0() & 1) == 1) {
                k02 = oVar.k0() - oVar.l0();
            } else {
                k02 = oVar.k0();
            }
            H1 += k02;
        }
        this.f29463x.g(oVar, Q0[0], Q0[1], Q0[2], Q0[3], H1, J1 - Q0[5]);
        if (!z10 && !z11) {
            this.A += oVar.v0() + f12;
            y1();
            this.f29462w.U(0.0f, -(oVar.v0() + f12));
            P1();
        }
    }

    protected float I1() {
        a aVar = this.O;
        return s0(aVar.f29470e + aVar.f29471f + aVar.f29472g);
    }

    protected float J1() {
        return G0(this.O.f29473h);
    }

    protected void K1() {
        this.f28928n++;
        this.Z.h();
        this.f29456i0 = new j0();
        this.f29461v.r0();
        this.f29463x = new w0(this.f29461v);
        w0 w0Var = new w0(this.f29461v);
        this.f29462w = w0Var;
        w0Var.b0();
        this.f29462w.o();
        this.E = this.f29462w.Z0();
        this.f29448a0 = 0;
        U1();
        this.f29458k0 = -1.0f;
        a aVar = this.O;
        aVar.f29472g = 0.0f;
        aVar.f29469d = 0.0f;
        aVar.f29474i = 0.0f;
        aVar.f29473h = 0.0f;
        this.A = 0.0f;
        this.f29450c0 = new HashMap<>(this.f29451d0);
        if (this.f28918d.k() != null || this.f28918d.J() || this.f28918d.m() != null) {
            f(this.f28918d);
        }
        float f10 = this.f29464y;
        int i10 = this.f29465z;
        t1();
        this.f29462w.U(c0(), C0());
        u1();
        this.f29452e0 = true;
        try {
            com.lowagie.text.o oVar = this.f29459l0;
            if (oVar != null) {
                I0(oVar);
                this.f29459l0 = null;
            }
            this.f29464y = f10;
            this.f29465z = i10;
            k1();
            p2 c02 = this.f29461v.c0();
            if (c02 != null) {
                if (this.K) {
                    c02.b(this.f29461v, this);
                }
                c02.c(this.f29461v, this);
            }
            this.K = false;
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    boolean L1() {
        q3 q3Var = this.f29461v;
        if (q3Var != null && (q3Var.P().Z0() != 0 || this.f29461v.Q().Z0() != 0 || (!this.f29452e0 && !this.f29461v.g()))) {
            return false;
        }
        return true;
    }

    boolean M1(String str, c1 c1Var) {
        Object[] objArr = this.T.get(str);
        if (objArr == null) {
            objArr = new Object[3];
        }
        if (objArr[2] != null) {
            return false;
        }
        objArr[2] = c1Var;
        this.T.put(str, objArr);
        if (!c1Var.K()) {
            c1Var.J(this.f29461v.M());
            return true;
        }
        return true;
    }

    void N1(String str, float f10, float f11, float f12, float f13) {
        this.Z.c(new n0(this.f29461v, f10, f11, f12, f13, D1(str)));
    }

    protected boolean O1(List<s0> list) {
        boolean z10 = true;
        for (s0 s0Var : list) {
            z10 &= s0Var.j0();
        }
        return z10;
    }

    protected void P1() {
        this.N = -1;
        k1();
        List<x1> list = this.M;
        if (list != null && !list.isEmpty()) {
            this.M.add(this.L);
            this.A += this.L.l();
        }
        this.L = new x1(H1(), I1(), this.f29465z, this.f29464y);
    }

    void Q1(i2 i2Var) {
        i2Var.S(this.f29461v.f0());
        if (i2Var.P() != null) {
            i2Var.D(a2.H8, i2Var.P().L());
        }
        List<i2> K = i2Var.K();
        int size = K.size();
        for (i2 i2Var2 : K) {
            Q1(i2Var2);
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                K.get(i10).D(a2.f29054e9, K.get(i10 - 1).L());
            }
            if (i10 < size - 1) {
                K.get(i10).D(a2.N7, K.get(i10 + 1).L());
            }
        }
        if (size > 0) {
            i2Var.D(a2.O4, K.get(0).L());
            i2Var.D(a2.N6, K.get(size - 1).L());
        }
        for (i2 i2Var3 : K) {
            this.f29461v.E(i2Var3, i2Var3.L());
        }
    }

    public void R0(n0 n0Var) {
        this.f29452e0 = false;
        this.Z.a(n0Var);
    }

    void R1(String str, int i10, float f10, float f11, float f12, float f13) {
        R0(new n0(this.f29461v, f10, f11, f12, f13, new m0(str, i10)));
    }

    void S1(String str, String str2, float f10, float f11, float f12, float f13) {
        this.Z.c(new n0(this.f29461v, f10, f11, f12, f13, new m0(str, str2)));
    }

    protected void T0(com.lowagie.text.o oVar) {
        if (oVar.F0()) {
            System.out.println("Warning: absoluteY of image is invalid in footer");
        }
        oVar.U(this.A);
        oVar.b0();
        throw null;
    }

    protected void T1(d dVar, List list, boolean z10) {
        float f10;
        if (z10) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                s0 s0Var = (s0) it2.next();
                if (!s0Var.i0() && s0Var.w() < G1()) {
                    return;
                }
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            s0 s0Var2 = (s0) it3.next();
            if (!dVar.e(s0Var2, w())) {
                if (dVar.g(s0Var2) >= 1) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                ArrayList<x1> h02 = s0Var2.h0(dVar.f29476a, G1() - f10);
                this.M = h02;
                if (h02 != null && !h02.isEmpty()) {
                    float F = s0Var2.F(dVar.f29476a - dVar.f29477b);
                    this.f29462w.U(0.0f, F);
                    float y12 = y1() - F;
                    this.f29462w.U(0.0f, y12);
                    float f11 = dVar.f29477b;
                    if (f11 + y12 > this.A) {
                        this.A = f11 + y12;
                    }
                    dVar.b(s0Var2, w());
                }
                float max = Math.max(s0Var2.w(), G1());
                com.lowagie.text.e0 M = dVar.f29484i.M(dVar.f29476a, G1());
                float max2 = Math.max(M.w(), max);
                com.lowagie.text.e0 M2 = s0Var2.M(M.E(), max2);
                if (M2.y() > 0.0f) {
                    dVar.f29479d = max2;
                    dVar.f29478c.a0(M2);
                }
                for (com.lowagie.text.o oVar : s0Var2.g0(dVar.f29476a, G1())) {
                    this.f29463x.f(oVar);
                }
            }
        }
    }

    protected void U1() {
        this.f28918d = this.f29449b0;
        if (this.f28923i && (w() & 1) == 0) {
            this.f28920f = this.G;
            this.f28919e = this.H;
        } else {
            this.f28919e = this.G;
            this.f28920f = this.H;
        }
        if (this.f28924j && (w() & 1) == 0) {
            this.f28921g = this.J;
            this.f28922h = this.I;
            return;
        }
        this.f28921g = this.I;
        this.f28922h = this.J;
    }

    void V1(i2 i2Var) {
        List<i2> K = i2Var.K();
        i2 P = i2Var.P();
        if (K.isEmpty()) {
            if (P != null) {
                P.Q(P.J() + 1);
                return;
            }
            return;
        }
        for (i2 i2Var2 : K) {
            V1(i2Var2);
        }
        if (P != null) {
            if (i2Var.N()) {
                P.Q(i2Var.J() + P.J() + 1);
                return;
            }
            P.Q(P.J() + 1);
            i2Var.Q(-i2Var.J());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:342:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0828  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0838  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void W1(com.lowagie.text.pdf.x1 r47, com.lowagie.text.pdf.w0 r48, com.lowagie.text.pdf.w0 r49, java.lang.Object[] r50, float r51) {
        /*
            Method dump skipped, instructions count: 2124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.e1.W1(com.lowagie.text.pdf.x1, com.lowagie.text.pdf.w0, com.lowagie.text.pdf.w0, java.lang.Object[], float):void");
    }

    void X0(m2 m2Var) {
        l lVar = new l(this.f29461v.P());
        if (m2Var.u() && !x1(m2Var, 0.0f) && this.A > 0.0f) {
            d();
        }
        if (this.A > 0.0f || m2Var.J()) {
            com.lowagie.text.c0 c0Var = new com.lowagie.text.c0();
            c0Var.H(0.0f);
            lVar.a(c0Var);
        }
        lVar.a(m2Var);
        boolean H = m2Var.H();
        m2Var.S(true);
        int i10 = 0;
        while (true) {
            lVar.G(H1(), G1(), I1(), J1() - this.A);
            if ((lVar.o() & 1) != 0) {
                this.f29462w.U(0.0f, (lVar.n() - J1()) + this.A);
                this.A = J1() - lVar.n();
                break;
            }
            if (J1() - this.A == lVar.n()) {
                i10++;
            } else {
                i10 = 0;
            }
            if (i10 == 3) {
                f(new com.lowagie.text.c0("ERROR: Infinite table loop"));
                break;
            }
            d();
        }
        m2Var.S(H);
    }

    void X1() {
        if (this.Q.K().size() == 0) {
            return;
        }
        Q1(this.Q);
        q3 q3Var = this.f29461v;
        i2 i2Var = this.Q;
        q3Var.E(i2Var, i2Var.L());
    }

    protected void a1(float f10, float f11, com.lowagie.text.l lVar) {
        if (f10 == 0.0f || this.f29452e0 || this.A + this.L.l() + this.f29464y > J1() - G1()) {
            return;
        }
        this.f29464y = f10;
        k1();
        if (lVar.o() || lVar.n()) {
            com.lowagie.text.l lVar2 = new com.lowagie.text.l(lVar);
            lVar2.q(lVar2.l() & (-5) & (-9));
            lVar = lVar2;
        }
        new com.lowagie.text.f(TokenAuthenticationScheme.SCHEME_DELIMITER, lVar).e(this);
        k1();
        this.f29464y = f11;
    }

    @Override // com.lowagie.text.i, com.lowagie.text.g
    public void b() {
        if (!this.f28916b) {
            super.b();
            this.f29461v.b();
            i2 i2Var = new i2(this.f29461v);
            this.Q = i2Var;
            this.R = i2Var;
        }
        try {
            K1();
        } catch (DocumentException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public void b1(q3 q3Var) {
        if (this.f29461v == null) {
            this.f29461v = q3Var;
            this.Z = new rf.a(q3Var);
            return;
        }
        throw new DocumentException(p003if.a.a("you.can.only.add.a.writer.to.a.pdfdocument.once"));
    }

    @Override // com.lowagie.text.i, com.lowagie.text.g
    public boolean c(com.lowagie.text.e0 e0Var) {
        q3 q3Var = this.f29461v;
        if (q3Var != null && q3Var.g()) {
            return false;
        }
        this.f29449b0 = new com.lowagie.text.e0(e0Var);
        return true;
    }

    @Override // com.lowagie.text.i, java.lang.AutoCloseable, com.lowagie.text.g
    public void close() {
        boolean z10;
        if (this.f28917c) {
            return;
        }
        try {
            if (this.f29459l0 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            d();
            if (this.f29459l0 != null || z10) {
                d();
            }
            if (!this.Z.f()) {
                p2 c02 = this.f29461v.c0();
                if (c02 != null) {
                    c02.e(this.f29461v, this);
                }
                super.close();
                this.f29461v.r(this.T);
                f1();
                X1();
                this.f29461v.close();
                return;
            }
            throw new RuntimeException(p003if.a.a("not.all.annotations.could.be.added.to.the.document.the.document.doesn.t.have.enough.pages"));
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    @Override // com.lowagie.text.i, com.lowagie.text.g
    public boolean d() {
        this.N = -1;
        if (L1()) {
            U1();
            return false;
        } else if (this.f28916b && !this.f28917c) {
            p2 c02 = this.f29461v.c0();
            if (c02 != null) {
                c02.j(this.f29461v, this);
            }
            super.d();
            a aVar = this.O;
            aVar.f29469d = 0.0f;
            aVar.f29472g = 0.0f;
            try {
                y1();
                int D = this.f28918d.D();
                if (this.f29461v.n0()) {
                    if (this.f29450c0.containsKey("art") && this.f29450c0.containsKey("trim")) {
                        throw new PdfXConformanceException(p003if.a.a("only.one.of.artbox.or.trimbox.can.exist.in.the.page"));
                    }
                    if (!this.f29450c0.containsKey("art") && !this.f29450c0.containsKey("trim")) {
                        if (this.f29450c0.containsKey("crop")) {
                            HashMap<String, y2> hashMap = this.f29450c0;
                            hashMap.put("trim", hashMap.get("crop"));
                        } else {
                            HashMap<String, y2> hashMap2 = this.f29450c0;
                            com.lowagie.text.e0 e0Var = this.f28918d;
                            hashMap2.put("trim", new y2(e0Var, e0Var.D()));
                        }
                    }
                }
                this.f29456i0.c(this.f29461v.O());
                if (this.f29461v.o0()) {
                    d1 d1Var = new d1();
                    d1Var.D(a2.f29135l3, a2.I3);
                    this.f29456i0.c(d1Var);
                }
                o2 o2Var = new o2(new y2(this.f28918d, D), this.f29450c0, this.f29456i0.i(), D);
                o2Var.D(a2.f29069fb, this.f29461v.k0());
                if (this.F != null) {
                    h3 h3Var = new h3(this.F);
                    a2 a2Var = a2.Tb;
                    a2 a2Var2 = a2.f29235t7;
                    h3Var.D(a2Var, a2Var2);
                    h3Var.D(a2.Xa, a2.Wc);
                    i1 R = this.f29461v.R();
                    if (R != null && !R.r()) {
                        p0 p0Var = new p0();
                        p0Var.s(a2.f29123k3);
                        h3Var.D(a2.N4, p0Var);
                    }
                    o2Var.D(a2Var2, this.f29461v.B(h3Var).a());
                }
                int i10 = this.f29453f0;
                if (i10 > 0) {
                    o2Var.D(a2.Z3, new d2(i10));
                    this.f29453f0 = 0;
                }
                d1 d1Var2 = this.f29454g0;
                if (d1Var2 != null) {
                    o2Var.D(a2.f29072g, this.f29461v.B(d1Var2).a());
                    this.f29454g0 = null;
                }
                u1 u1Var = this.f29455h0;
                if (u1Var != null) {
                    o2Var.D(a2.f29155mb, u1Var);
                    this.f29455h0 = null;
                }
                if (this.f29461v.l0() > 0.0f) {
                    o2Var.D(a2.f29168nc, new d2(this.f29461v.l0()));
                }
                if (this.Z.f()) {
                    p0 i11 = this.Z.i(this.f29461v, this.f28918d);
                    if (i11.I() != 0) {
                        o2Var.D(a2.D, i11);
                    }
                }
                if (this.f29461v.p0()) {
                    o2Var.D(a2.Ra, new d2(this.f29461v.N() - 1));
                }
                if (this.f29462w.Z0() > this.E) {
                    this.f29462w.F();
                } else {
                    this.f29462w = null;
                }
                this.f29461v.l(o2Var, new y0(this.f29461v.Q(), this.f29463x, this.f29462w, this.f29461v.P(), this.f28918d));
                K1();
                return true;
            } catch (DocumentException | IOException e10) {
                throw new ExceptionConverter(e10);
            }
        } else {
            throw new RuntimeException(p003if.a.a("the.document.is.not.open"));
        }
    }

    protected void e1(List<List<s0>> list, d dVar) {
        dVar.f29480e = G1();
        boolean z10 = false;
        int i10 = 1;
        for (s0 s0Var : list.get(0)) {
            i10 = Math.max(dVar.d(s0Var), i10);
        }
        int i11 = i10 + 0;
        if (i11 == list.size()) {
            i11 = list.size() - 1;
        } else {
            z10 = true;
        }
        if (i11 >= 0 && i11 < list.size()) {
            for (s0 s0Var2 : list.get(i11)) {
                com.lowagie.text.e0 M = s0Var2.M(dVar.f29476a, G1());
                if (z10) {
                    dVar.f29480e = Math.max(dVar.f29480e, M.E());
                } else if (dVar.d(s0Var2) == 1) {
                    dVar.f29480e = Math.max(dVar.f29480e, M.w());
                }
            }
        }
    }

    @Override // com.lowagie.text.i, com.lowagie.text.k
    public boolean f(com.lowagie.text.j jVar) {
        com.lowagie.text.z a10;
        boolean z10;
        q3 q3Var = this.f29461v;
        if (q3Var != null && q3Var.g()) {
            return false;
        }
        try {
            int type = jVar.type();
            if (type != 22) {
                if (type != 23) {
                    float f10 = 0.0f;
                    if (type != 29) {
                        if (type != 30) {
                            if (type != 40) {
                                if (type != 50) {
                                    if (type != 55) {
                                        switch (type) {
                                            case 0:
                                                this.P.P(((com.lowagie.text.b0) jVar).f(), ((com.lowagie.text.b0) jVar).a());
                                                break;
                                            case 1:
                                                this.P.O(((com.lowagie.text.b0) jVar).a());
                                                break;
                                            case 2:
                                                this.P.N(((com.lowagie.text.b0) jVar).a());
                                                break;
                                            case 3:
                                                this.P.L(((com.lowagie.text.b0) jVar).a());
                                                break;
                                            case 4:
                                                this.P.I(((com.lowagie.text.b0) jVar).a());
                                                break;
                                            case 5:
                                                this.P.M(((com.lowagie.text.b0) jVar).a());
                                                break;
                                            case 6:
                                                this.P.J();
                                                break;
                                            case 7:
                                                this.P.K(((com.lowagie.text.b0) jVar).a());
                                                break;
                                            default:
                                                switch (type) {
                                                    case 10:
                                                        if (this.L == null) {
                                                            k1();
                                                        }
                                                        u0 u0Var = new u0((com.lowagie.text.f) jVar, this.D);
                                                        while (true) {
                                                            u0 b10 = this.L.b(u0Var);
                                                            if (b10 != null) {
                                                                k1();
                                                                b10.E();
                                                                u0Var = b10;
                                                            } else {
                                                                this.f29452e0 = false;
                                                                if (u0Var.n("NEWPAGE")) {
                                                                    d();
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 11:
                                                        this.C++;
                                                        this.f29464y = ((com.lowagie.text.d0) jVar).o();
                                                        jVar.e(this);
                                                        this.C--;
                                                        break;
                                                    case 12:
                                                        this.C++;
                                                        com.lowagie.text.c0 c0Var = (com.lowagie.text.c0) jVar;
                                                        a1(c0Var.A(), this.f29464y, c0Var.l());
                                                        this.f29465z = c0Var.r();
                                                        this.f29464y = c0Var.B();
                                                        k1();
                                                        if (this.A + this.L.l() + this.f29464y > J1() - G1()) {
                                                            d();
                                                        }
                                                        this.O.f29466a += c0Var.u();
                                                        this.O.f29470e += c0Var.v();
                                                        k1();
                                                        p2 c02 = this.f29461v.c0();
                                                        if (c02 != null && !this.B) {
                                                            c02.g(this.f29461v, this, J1() - this.A);
                                                        }
                                                        if (c0Var.w()) {
                                                            k1();
                                                            m2 s12 = s1(c0Var);
                                                            this.O.f29466a -= c0Var.u();
                                                            this.O.f29470e -= c0Var.v();
                                                            f(s12);
                                                            this.O.f29466a += c0Var.u();
                                                            this.O.f29470e += c0Var.v();
                                                        } else {
                                                            this.L.u(c0Var.t());
                                                            jVar.e(this);
                                                            k1();
                                                            a1(c0Var.z(), c0Var.B(), c0Var.l());
                                                        }
                                                        if (c02 != null && !this.B) {
                                                            c02.a(this.f29461v, this, J1() - this.A);
                                                        }
                                                        this.f29465z = 0;
                                                        this.O.f29466a -= c0Var.u();
                                                        this.O.f29470e -= c0Var.v();
                                                        k1();
                                                        this.C--;
                                                        break;
                                                    case 13:
                                                    case 16:
                                                        com.lowagie.text.h0 h0Var = (com.lowagie.text.h0) jVar;
                                                        p2 c03 = this.f29461v.c0();
                                                        if (h0Var.t() && h0Var.q() != null) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        if (h0Var.u()) {
                                                            d();
                                                        }
                                                        if (z10) {
                                                            float J1 = J1() - this.A;
                                                            int D = this.f28918d.D();
                                                            if (D == 90 || D == 180) {
                                                                J1 = this.f28918d.y() - J1;
                                                            }
                                                            c1 c1Var = new c1(2, J1);
                                                            while (this.R.O() >= h0Var.l()) {
                                                                this.R = this.R.P();
                                                            }
                                                            this.R = new i2(this.R, c1Var, h0Var.k(), h0Var.s());
                                                        }
                                                        k1();
                                                        this.O.f29467b += h0Var.o();
                                                        this.O.f29471f += h0Var.p();
                                                        if (h0Var.t() && c03 != null) {
                                                            if (jVar.type() == 16) {
                                                                c03.k(this.f29461v, this, J1() - this.A, h0Var.q());
                                                            } else {
                                                                c03.f(this.f29461v, this, J1() - this.A, h0Var.l(), h0Var.q());
                                                            }
                                                        }
                                                        if (z10) {
                                                            this.B = true;
                                                            f(h0Var.q());
                                                            this.B = false;
                                                        }
                                                        this.O.f29467b += h0Var.m();
                                                        jVar.e(this);
                                                        y1();
                                                        this.O.f29467b -= h0Var.o() + h0Var.m();
                                                        this.O.f29471f -= h0Var.p();
                                                        if (h0Var.b() && c03 != null) {
                                                            if (jVar.type() == 16) {
                                                                c03.i(this.f29461v, this, J1() - this.A);
                                                                break;
                                                            } else {
                                                                c03.d(this.f29461v, this, J1() - this.A);
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    case 14:
                                                        com.lowagie.text.x xVar = (com.lowagie.text.x) jVar;
                                                        if (xVar.j()) {
                                                            xVar.k();
                                                        }
                                                        this.O.f29468c += xVar.a();
                                                        this.O.f29470e += xVar.f();
                                                        jVar.e(this);
                                                        this.O.f29468c -= xVar.a();
                                                        this.O.f29470e -= xVar.f();
                                                        k1();
                                                        break;
                                                    case 15:
                                                        this.C++;
                                                        com.lowagie.text.y yVar = (com.lowagie.text.y) jVar;
                                                        a1(yVar.A(), this.f29464y, yVar.l());
                                                        this.f29465z = yVar.r();
                                                        this.O.f29468c += yVar.u();
                                                        this.O.f29470e += yVar.v();
                                                        this.f29464y = yVar.B();
                                                        k1();
                                                        this.L.v(yVar);
                                                        jVar.e(this);
                                                        a1(yVar.z(), yVar.B(), yVar.l());
                                                        if (this.L.k()) {
                                                            this.L.t();
                                                        }
                                                        k1();
                                                        this.O.f29468c -= yVar.u();
                                                        this.O.f29470e -= yVar.v();
                                                        this.C--;
                                                        break;
                                                    case 17:
                                                        this.C++;
                                                        com.lowagie.text.a aVar = (com.lowagie.text.a) jVar;
                                                        String r10 = aVar.r();
                                                        this.f29464y = aVar.o();
                                                        if (r10 != null) {
                                                            this.D = new m0(r10);
                                                        }
                                                        jVar.e(this);
                                                        this.D = null;
                                                        this.C--;
                                                        break;
                                                    default:
                                                        switch (type) {
                                                            case 32:
                                                            case 33:
                                                            case 34:
                                                            case 35:
                                                            case 36:
                                                                if (this.f29460m0) {
                                                                    T0((com.lowagie.text.o) jVar);
                                                                    break;
                                                                } else {
                                                                    I0((com.lowagie.text.o) jVar);
                                                                    break;
                                                                }
                                                            default:
                                                                return false;
                                                        }
                                                }
                                        }
                                    } else {
                                        nf.a aVar2 = (nf.a) jVar;
                                        w0 w0Var = this.f29463x;
                                        float H1 = H1();
                                        float G1 = G1();
                                        float I1 = I1();
                                        float J12 = J1();
                                        float J13 = J1() - this.A;
                                        if (this.C > 0) {
                                            f10 = this.f29464y;
                                        }
                                        aVar2.a(w0Var, H1, G1, I1, J12, J13 - f10);
                                        this.f29452e0 = false;
                                    }
                                } else {
                                    if ((jVar instanceof com.lowagie.text.a0) && (a10 = ((com.lowagie.text.a0) jVar).a()) != null) {
                                        a10.e(this);
                                    }
                                    ((com.lowagie.text.z) jVar).e(this);
                                }
                            } else {
                                v1();
                                y1();
                                float o10 = ((d0) jVar).o(this.f29461v.P(), this, J1() - this.A);
                                this.A += o10;
                                this.f29462w.U(0.0f, o10 * (-1.0f));
                                this.f29452e0 = false;
                            }
                        } else {
                            this.f29463x.a0((com.lowagie.text.e0) jVar);
                            this.f29452e0 = false;
                        }
                    } else {
                        if (this.L == null) {
                            k1();
                        }
                        com.lowagie.text.b bVar = (com.lowagie.text.b) jVar;
                        com.lowagie.text.e0 e0Var = new com.lowagie.text.e0(0.0f, 0.0f);
                        if (this.L != null) {
                            e0Var = new com.lowagie.text.e0(bVar.k(I1() - this.L.x()), bVar.s((J1() - this.A) - 20.0f), bVar.q((I1() - this.L.x()) + 20.0f), bVar.m(J1() - this.A));
                        }
                        this.Z.c(rf.a.d(this.f29461v, bVar, e0Var));
                        this.f29452e0 = false;
                    }
                } else {
                    m2 m2Var = (m2) jVar;
                    if (m2Var.f0() > m2Var.s()) {
                        v1();
                        y1();
                        X0(m2Var);
                        this.f29452e0 = false;
                        P1();
                    }
                }
            } else if (jVar instanceof com.lowagie.text.j0) {
                m2 Y = ((com.lowagie.text.j0) jVar).Y();
                if (Y.f0() > Y.s()) {
                    v1();
                    y1();
                    X0(Y);
                    this.f29452e0 = false;
                }
            } else if (!(jVar instanceof com.lowagie.text.l0)) {
                return false;
            } else {
                try {
                    m2 b02 = ((com.lowagie.text.l0) jVar).b0();
                    if (b02.f0() > b02.s()) {
                        v1();
                        y1();
                        X0(b02);
                        this.f29452e0 = false;
                    }
                } catch (BadElementException unused) {
                    float h02 = ((com.lowagie.text.l0) jVar).h0();
                    if (Float.isNaN(h02)) {
                        h02 = this.f29464y;
                    }
                    k1();
                    this.M.add(new x1(H1(), I1(), this.f29465z, h02));
                    this.A += h02;
                    Z0((com.lowagie.text.l0) jVar);
                }
            }
            this.N = jVar.type();
            return true;
        } catch (Exception e10) {
            throw new DocumentException(e10);
        }
    }

    void f1() {
        if (this.Q.K().size() == 0) {
            return;
        }
        V1(this.Q);
    }

    @Override // com.lowagie.text.i, com.lowagie.text.g
    public boolean k(float f10, float f11, float f12, float f13) {
        q3 q3Var = this.f29461v;
        if (q3Var != null && q3Var.g()) {
            return false;
        }
        this.G = f10;
        this.H = f11;
        this.I = f12;
        this.J = f13;
        return true;
    }

    protected void k1() {
        if (this.M == null) {
            this.M = new ArrayList();
        }
        x1 x1Var = this.L;
        if (x1Var != null) {
            if (this.A + x1Var.l() + this.f29464y < J1() - G1()) {
                if (this.L.w() > 0) {
                    this.A += this.L.l();
                    this.M.add(this.L);
                    this.f29452e0 = false;
                }
            } else {
                d();
            }
        }
        float f10 = this.f29458k0;
        if (f10 > -1.0f && this.A > f10) {
            this.f29458k0 = -1.0f;
            a aVar = this.O;
            aVar.f29472g = 0.0f;
            aVar.f29469d = 0.0f;
        }
        this.L = new x1(H1(), I1(), this.f29465z, this.f29464y);
    }

    protected void m1(List<s0> list, d dVar) {
        for (s0 s0Var : list) {
            dVar.c(s0Var);
        }
    }

    protected void v1() {
        try {
            int i10 = this.N;
            if (i10 == 11 || i10 == 10) {
                P1();
                y1();
            }
        } catch (DocumentException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    protected List<List<s0>> w1(List<s0> list, d dVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<s0> it2 = list.iterator();
        s0 s0Var = null;
        while (true) {
            boolean z10 = false;
            if (!it2.hasNext()) {
                break;
            }
            s0 next = it2.next();
            boolean z11 = !it2.hasNext();
            boolean z12 = !it2.hasNext();
            if (s0Var != null && next.z() <= s0Var.z()) {
                z12 = false;
                z11 = true;
            }
            if (z12) {
                arrayList2.add(next);
                z10 = true;
            }
            if (z11) {
                if (!arrayList2.isEmpty()) {
                    arrayList.add(arrayList2);
                }
                arrayList2 = new ArrayList();
            }
            if (!z10) {
                arrayList2.add(next);
            }
            s0Var = next;
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            List list2 = (List) arrayList.get(size);
            for (int i10 = 0; i10 < list2.size(); i10++) {
                s0 s0Var2 = (s0) list2.get(i10);
                int p02 = s0Var2.p0();
                for (int i11 = 1; i11 < p02; i11++) {
                    int i12 = size + i11;
                    if (arrayList.size() < i12) {
                        List list3 = (List) arrayList.get(i12);
                        if (list3.size() > i10) {
                            list3.add(i10, s0Var2);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    boolean x1(m2 m2Var, float f10) {
        if (!m2Var.I()) {
            m2Var.b0(((I1() - H1()) * m2Var.E()) / 100.0f);
        }
        v1();
        float C = m2Var.C();
        float f11 = 0.0f;
        if (this.A > 0.0f) {
            f11 = m2Var.i0();
        }
        if (C + f11 <= ((J1() - this.A) - G1()) - f10) {
            return true;
        }
        return false;
    }

    protected float y1() {
        if (this.M == null) {
            return 0.0f;
        }
        x1 x1Var = this.L;
        if (x1Var != null && x1Var.w() > 0) {
            this.M.add(this.L);
            this.L = new x1(H1(), I1(), this.f29465z, this.f29464y);
        }
        if (this.M.isEmpty()) {
            return 0.0f;
        }
        Object[] objArr = new Object[2];
        objArr[1] = Float.valueOf(0.0f);
        l1 l1Var = null;
        float f10 = 0.0f;
        for (x1 x1Var2 : this.M) {
            float m10 = x1Var2.m() - H1();
            a aVar = this.O;
            float f11 = m10 + aVar.f29466a + aVar.f29468c + aVar.f29467b;
            this.f29462w.U(f11, -x1Var2.l());
            if (x1Var2.r() != null) {
                l.O(this.f29463x, 0, new com.lowagie.text.d0(x1Var2.r()), this.f29462w.R() - x1Var2.q(), this.f29462w.S(), 0.0f);
            }
            objArr[0] = l1Var;
            W1(x1Var2, this.f29462w, this.f29463x, objArr, this.f29461v.i0());
            l1Var = (l1) objArr[0];
            f10 += x1Var2.l();
            this.f29462w.U(-f11, 0.0f);
        }
        this.M = new ArrayList();
        return f10;
    }

    public b z1(u1 u1Var) {
        b bVar = new b(u1Var, this.f29461v);
        if (this.Q.K().size() > 0) {
            bVar.D(a2.C8, a2.f29132kc);
            bVar.D(a2.f29236t8, this.Q.L());
        }
        this.f29461v.g0().a(bVar);
        this.S.a(bVar);
        bVar.I(this.T, B1(), this.V, this.f29461v);
        String str = this.W;
        if (str != null) {
            bVar.K(D1(str));
        } else {
            m0 m0Var = this.X;
            if (m0Var != null) {
                bVar.K(m0Var);
            }
        }
        d1 d1Var = this.Y;
        if (d1Var != null) {
            bVar.J(d1Var);
        }
        if (this.Z.g()) {
            try {
                bVar.D(a2.f29109j, this.f29461v.B(this.Z.e()).a());
            } catch (IOException e10) {
                throw new ExceptionConverter(e10);
            }
        }
        return bVar;
    }

    protected void t1() {
    }

    protected void u1() {
    }
}
