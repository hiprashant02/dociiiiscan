package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: AcroFields.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: i  reason: collision with root package name */
    private static final HashMap<String, String[]> f28981i;

    /* renamed from: j  reason: collision with root package name */
    private static final a2[] f28982j;

    /* renamed from: a  reason: collision with root package name */
    w2 f28983a;

    /* renamed from: b  reason: collision with root package name */
    q3 f28984b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, C0428a> f28985c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f28986d;

    /* renamed from: f  reason: collision with root package name */
    private final e4 f28988f;

    /* renamed from: e  reason: collision with root package name */
    private final Map<Integer, c> f28987e = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private boolean f28989g = true;

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, c> f28990h = new HashMap();

    /* compiled from: AcroFields.java */
    /* renamed from: com.lowagie.text.pdf.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0428a {

        /* renamed from: a  reason: collision with root package name */
        public ArrayList<d1> f28991a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<d1> f28992b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        public ArrayList<u1> f28993c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        public ArrayList<d1> f28994d = new ArrayList<>();

        /* renamed from: e  reason: collision with root package name */
        public ArrayList<Integer> f28995e = new ArrayList<>();

        /* renamed from: f  reason: collision with root package name */
        public ArrayList<Integer> f28996f = new ArrayList<>();

        void a(d1 d1Var) {
            this.f28994d.add(d1Var);
        }

        void b(int i10) {
            this.f28995e.add(Integer.valueOf(i10));
        }

        void c(int i10) {
            this.f28996f.add(Integer.valueOf(i10));
        }

        void d(d1 d1Var) {
            this.f28991a.add(d1Var);
        }

        void e(d1 d1Var) {
            this.f28992b.add(d1Var);
        }

        void f(u1 u1Var) {
            this.f28993c.add(u1Var);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void g(int i10, int i11) {
            this.f28995e.set(i10, Integer.valueOf(i11));
        }

        public d1 h(int i10) {
            return this.f28994d.get(i10);
        }

        public Integer i(int i10) {
            return this.f28995e.get(i10);
        }

        public d1 j(int i10) {
            return this.f28992b.get(i10);
        }

        public u1 k(int i10) {
            return this.f28993c.get(i10);
        }

        void l(int i10) {
            this.f28991a.remove(i10);
            this.f28992b.remove(i10);
            this.f28993c.remove(i10);
            this.f28994d.remove(i10);
            this.f28995e.remove(i10);
            this.f28996f.remove(i10);
        }

        public int m() {
            return this.f28991a.size();
        }
    }

    static {
        HashMap<String, String[]> hashMap = new HashMap<>();
        f28981i = hashMap;
        hashMap.put("CoBO", new String[]{"Courier-BoldOblique"});
        hashMap.put("CoBo", new String[]{"Courier-Bold"});
        hashMap.put("CoOb", new String[]{"Courier-Oblique"});
        hashMap.put("Cour", new String[]{"Courier"});
        hashMap.put("HeBO", new String[]{"Helvetica-BoldOblique"});
        hashMap.put("HeBo", new String[]{"Helvetica-Bold"});
        hashMap.put("HeOb", new String[]{"Helvetica-Oblique"});
        hashMap.put("Helv", new String[]{"Helvetica"});
        hashMap.put("Symb", new String[]{"Symbol"});
        hashMap.put("TiBI", new String[]{"Times-BoldItalic"});
        hashMap.put("TiBo", new String[]{"Times-Bold"});
        hashMap.put("TiIt", new String[]{"Times-Italic"});
        hashMap.put("TiRo", new String[]{"Times-Roman"});
        hashMap.put("ZaDb", new String[]{"ZapfDingbats"});
        hashMap.put("HySm", new String[]{"HYSMyeongJo-Medium", "UniKS-UCS2-H"});
        hashMap.put("HyGo", new String[]{"HYGoThic-Medium", "UniKS-UCS2-H"});
        hashMap.put("KaGo", new String[]{"HeiseiKakuGo-W5", "UniKS-UCS2-H"});
        hashMap.put("KaMi", new String[]{"HeiseiMin-W3", "UniJIS-UCS2-H"});
        hashMap.put("MHei", new String[]{"MHei-Medium", "UniCNS-UCS2-H"});
        hashMap.put("MSun", new String[]{"MSung-Light", "UniCNS-UCS2-H"});
        hashMap.put("STSo", new String[]{"STSong-Light", "UniGB-UCS2-H"});
        f28982j = new a2[]{a2.f29271w7, a2.B4, a2.G4, a2.f29237t9, a2.f29194q0, a2.f29158n0};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(w2 w2Var, q3 q3Var) {
        this.f28983a = w2Var;
        this.f28984b = q3Var;
        try {
            this.f28988f = new e4(w2Var);
            if (q3Var instanceof g3) {
                this.f28986d = ((g3) q3Var).T0();
            }
            a();
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    private void e(h2 h2Var) {
        if (!this.f28986d) {
            return;
        }
        ((g3) this.f28984b).V0(h2Var);
    }

    private int h(p0 p0Var, h2 h2Var) {
        if (h2Var != null && h2Var.h()) {
            u1 u1Var = (u1) h2Var;
            int i10 = 0;
            while (i10 < p0Var.I()) {
                h2 E = p0Var.E(i10);
                if (E.h() && ((u1) E).getNumber() == u1Var.getNumber()) {
                    p0Var.G(i10);
                    i10--;
                }
                i10++;
            }
            return p0Var.I();
        }
        return p0Var.I();
    }

    void a() {
        p0 p0Var;
        p0 p0Var2;
        d1 d1Var;
        d1 d1Var2;
        int i10;
        int i11;
        this.f28985c = new HashMap();
        d1 d1Var3 = (d1) w2.x1(this.f28983a.o0().s(a2.f29109j));
        if (d1Var3 != null && (p0Var = (p0) w2.v1(d1Var3.s(a2.I4))) != null && p0Var.I() != 0) {
            for (int i12 = 1; i12 <= this.f28983a.C0(); i12++) {
                d1 R0 = this.f28983a.R0(i12);
                h2 w12 = w2.w1(R0.s(a2.D), R0);
                if (w12 instanceof p0) {
                    p0Var2 = (p0) w12;
                } else {
                    p0Var2 = null;
                }
                if (p0Var2 != null) {
                    for (int i13 = 0; i13 < p0Var2.I(); i13++) {
                        d1 x10 = p0Var2.x(i13);
                        if (x10 == null) {
                            w2.f2(p0Var2.y(i13));
                        } else if (!a2.Hc.equals(x10.w(a2.Xa))) {
                            w2.f2(p0Var2.y(i13));
                        } else {
                            d1 d1Var4 = new d1();
                            d1Var4.E(x10);
                            u1 y10 = p0Var2.y(i13);
                            String str = "";
                            if (y10 != null) {
                                i10 = y10.getNumber();
                                d1Var = x10;
                                d1Var2 = null;
                            } else {
                                d1Var = x10;
                                d1Var2 = null;
                                i10 = -1;
                            }
                            h2 h2Var = null;
                            while (d1Var != null) {
                                d1Var4.C(d1Var);
                                i3 y11 = d1Var.y(a2.f29031cb);
                                if (y11 != null) {
                                    str = y11.x() + "." + str;
                                }
                                if (h2Var == null) {
                                    a2 a2Var = a2.f29192pc;
                                    if (d1Var.s(a2Var) != null) {
                                        h2Var = w2.v1(d1Var.s(a2Var));
                                    }
                                }
                                if (d1Var2 == null && y11 != null) {
                                    a2 a2Var2 = a2.f29192pc;
                                    if (d1Var.s(a2Var2) == null && h2Var != null) {
                                        d1Var.D(a2Var2, h2Var);
                                    }
                                    d1Var2 = d1Var;
                                }
                                a2 a2Var3 = a2.H8;
                                u1 v10 = d1Var.v(a2Var3);
                                if (v10 != null) {
                                    i11 = v10.getNumber();
                                } else {
                                    i11 = -1;
                                }
                                if (i11 != -1 && i10 != i11) {
                                    d1Var = d1Var.u(a2Var3);
                                    i10 = i11;
                                } else {
                                    d1Var = null;
                                }
                            }
                            if (str.length() > 0) {
                                str = str.substring(0, str.length() - 1);
                            }
                            C0428a c0428a = this.f28985c.get(str);
                            if (c0428a == null) {
                                c0428a = new C0428a();
                                this.f28985c.put(str, c0428a);
                            }
                            if (d1Var2 == null) {
                                c0428a.d(x10);
                            } else {
                                c0428a.d(d1Var2);
                            }
                            c0428a.e(x10);
                            c0428a.f(p0Var2.y(i13));
                            d1Var4.C(d1Var3);
                            c0428a.a(d1Var4);
                            c0428a.b(i12);
                            c0428a.c(i13);
                        }
                    }
                }
            }
            d2 x11 = d1Var3.x(a2.f29250ua);
            if (x11 != null && (x11.u() & 1) == 1) {
                for (int i14 = 0; i14 < p0Var.I(); i14++) {
                    d1 x12 = p0Var.x(i14);
                    if (x12 == null) {
                        w2.f2(p0Var.y(i14));
                    } else if (!a2.Hc.equals(x12.w(a2.Xa))) {
                        w2.f2(p0Var.y(i14));
                    } else if (((p0) w2.v1(x12.s(a2.I6))) == null) {
                        d1 d1Var5 = new d1();
                        d1Var5.E(x12);
                        i3 y12 = x12.y(a2.f29031cb);
                        if (y12 != null) {
                            String x13 = y12.x();
                            if (!this.f28985c.containsKey(x13)) {
                                C0428a c0428a2 = new C0428a();
                                this.f28985c.put(x13, c0428a2);
                                c0428a2.d(d1Var5);
                                c0428a2.e(d1Var5);
                                c0428a2.f(p0Var.y(i14));
                                c0428a2.a(d1Var5);
                                c0428a2.b(-1);
                                c0428a2.c(-1);
                            }
                        }
                    }
                }
            }
        }
    }

    public Map<String, C0428a> b() {
        return this.f28985c;
    }

    public C0428a c(String str) {
        if (this.f28988f.f() && (str = this.f28988f.c(str, this)) == null) {
            return null;
        }
        return this.f28985c.get(str);
    }

    public e4 d() {
        return this.f28988f;
    }

    public boolean f(String str, int i10) {
        d1 d1Var;
        p0 t10;
        u1 v10;
        C0428a c10 = c(str);
        int i11 = 0;
        if (c10 == null || (d1Var = (d1) w2.s1(this.f28983a.o0().s(a2.f29109j), this.f28983a.o0())) == null || (t10 = d1Var.t(a2.I4)) == null) {
            return false;
        }
        while (i11 < c10.m()) {
            int intValue = c10.i(i11).intValue();
            if (i10 == -1 || i10 == intValue) {
                u1 k10 = c10.k(i11);
                d1 j10 = c10.j(i11);
                d1 I0 = this.f28983a.I0(intValue);
                a2 a2Var = a2.D;
                p0 t11 = I0.t(a2Var);
                if (t11 != null) {
                    if (h(t11, k10) == 0) {
                        I0.G(a2Var);
                        e(I0);
                    } else {
                        e(t11);
                    }
                }
                w2.O1(k10);
                while (true) {
                    a2 a2Var2 = a2.H8;
                    v10 = j10.v(a2Var2);
                    if (v10 == null) {
                        break;
                    }
                    j10 = j10.u(a2Var2);
                    if (h(j10.t(a2.I6), k10) != 0) {
                        break;
                    }
                    w2.O1(v10);
                    k10 = v10;
                }
                if (v10 == null) {
                    h(t10, k10);
                    e(t10);
                }
                if (i10 != -1) {
                    c10.l(i11);
                    i11--;
                }
            }
            i11++;
        }
        if (i10 == -1 || c10.m() == 0) {
            this.f28985c.remove(str);
        }
        return true;
    }

    public boolean g(int i10) {
        if (i10 < 1) {
            return false;
        }
        int size = this.f28985c.size();
        String[] strArr = new String[size];
        this.f28985c.keySet().toArray(strArr);
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            boolean f10 = f(strArr[i11], i10);
            if (!z10 && !f10) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }
}
