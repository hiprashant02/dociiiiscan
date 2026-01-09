package com.lowagie.text.pdf;

import java.util.HashMap;
import java.util.Map;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: PdfAnnotation.java */
/* loaded from: classes4.dex */
public class n0 extends d1 {
    public static final a2 A;
    public static final a2 B;
    public static final a2 C;
    public static final a2 D;
    public static final a2 E;
    public static final a2 F;
    public static final a2 G;
    public static final a2 H;
    public static final a2 I;

    /* renamed from: r  reason: collision with root package name */
    public static final a2 f29795r;

    /* renamed from: s  reason: collision with root package name */
    public static final a2 f29796s;

    /* renamed from: t  reason: collision with root package name */
    public static final a2 f29797t;

    /* renamed from: u  reason: collision with root package name */
    public static final a2 f29798u;

    /* renamed from: v  reason: collision with root package name */
    public static final a2 f29799v;

    /* renamed from: w  reason: collision with root package name */
    public static final a2 f29800w;

    /* renamed from: x  reason: collision with root package name */
    public static final a2 f29801x;

    /* renamed from: y  reason: collision with root package name */
    public static final a2 f29802y;

    /* renamed from: z  reason: collision with root package name */
    public static final a2 f29803z;

    /* renamed from: k  reason: collision with root package name */
    protected q3 f29804k;

    /* renamed from: l  reason: collision with root package name */
    protected u1 f29805l;

    /* renamed from: m  reason: collision with root package name */
    protected Map<m3, Object> f29806m;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f29807n = false;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f29808o = true;

    /* renamed from: p  reason: collision with root package name */
    protected boolean f29809p = false;

    /* renamed from: q  reason: collision with root package name */
    private int f29810q = -1;

    static {
        a2 a2Var = a2.f29307z7;
        f29795r = a2Var;
        f29796s = a2.f29038d6;
        f29797t = a2.W7;
        f29798u = a2.f29296y8;
        f29799v = a2.f29031cb;
        f29800w = a2Var;
        f29801x = a2.f29273w9;
        a2 a2Var2 = a2.f29171o3;
        f29802y = a2Var2;
        f29803z = a2.f29062f4;
        A = a2.Sc;
        B = a2Var2;
        C = a2.Xb;
        D = a2.f29037d5;
        E = a2.f29073g0;
        F = a2.G6;
        G = a2.B4;
        H = a2.f29192pc;
        I = a2.f29230t0;
    }

    public n0(q3 q3Var, com.lowagie.text.e0 e0Var) {
        this.f29804k = q3Var;
        if (e0Var != null) {
            D(a2.D9, new y2(e0Var));
        }
    }

    protected static n0 I(q3 q3Var, com.lowagie.text.e0 e0Var, a2 a2Var) {
        n0 n0Var = new n0(q3Var, e0Var);
        n0Var.D(a2.Xa, a2.Z6);
        if (!a2Var.equals(f29796s)) {
            n0Var.D(a2.I5, a2Var);
        }
        return n0Var;
    }

    public static n0 J(q3 q3Var, com.lowagie.text.e0 e0Var, a2 a2Var, m0 m0Var) {
        n0 I2 = I(q3Var, e0Var, a2Var);
        I2.F(a2.f29059f, m0Var);
        return I2;
    }

    public static n0 K(q3 q3Var, com.lowagie.text.e0 e0Var, String str, k1 k1Var, String str2, boolean z10) {
        n0 n0Var = new n0(q3Var, e0Var);
        n0Var.D(a2.Xa, a2.f29130ka);
        n0Var.D(a2.B4, new d2(4));
        n0Var.D(a2.Tb, a2.C);
        n0Var.R();
        u1 a10 = q3Var.B(m0.I(str, k1Var, str2, n0Var.L())).a();
        if (z10) {
            d1 d1Var = new d1();
            d1Var.D(new a2("PV"), a10);
            n0Var.D(a2.f29072g, d1Var);
        }
        n0Var.D(a2.f29059f, a10);
        return n0Var;
    }

    public u1 L() {
        if (this.f29805l == null) {
            this.f29805l = this.f29804k.f0();
        }
        return this.f29805l;
    }

    public int M() {
        return this.f29810q;
    }

    public HashMap<m3, Object> N() {
        return (HashMap) this.f29806m;
    }

    public boolean O() {
        return this.f29808o;
    }

    public boolean P() {
        return this.f29807n;
    }

    public boolean Q() {
        return this.f29809p;
    }

    public void R() {
        D(a2.f29296y8, this.f29804k.M());
    }

    public void S() {
        this.f29809p = true;
    }

    public n0(q3 q3Var, float f10, float f11, float f12, float f13, i3 i3Var, i3 i3Var2) {
        this.f29804k = q3Var;
        D(a2.Xa, a2.f29107ib);
        D(a2.f29031cb, i3Var);
        D(a2.D9, new y2(f10, f11, f12, f13));
        D(a2.Z2, i3Var2);
    }

    public n0(q3 q3Var, float f10, float f11, float f12, float f13, m0 m0Var) {
        this.f29804k = q3Var;
        D(a2.Xa, a2.Z6);
        D(a2.D9, new y2(f10, f11, f12, f13));
        D(a2.f29059f, m0Var);
        D(a2.f29158n0, new r0(0.0f, 0.0f, 0.0f));
        D(a2.f29230t0, new v0(0, 0, LoaderCallbackInterface.INIT_FAILED));
    }
}
