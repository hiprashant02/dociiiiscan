package km;

import java.io.IOException;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class k extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.q f47923a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f47924b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.asn1.r f47925c;

    /* renamed from: d  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47900d = new org.bouncycastle.asn1.q("2.5.29.9").z();

    /* renamed from: e  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47901e = new org.bouncycastle.asn1.q("2.5.29.14").z();

    /* renamed from: f  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47902f = new org.bouncycastle.asn1.q("2.5.29.15").z();

    /* renamed from: g  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47903g = new org.bouncycastle.asn1.q("2.5.29.16").z();

    /* renamed from: h  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47904h = new org.bouncycastle.asn1.q("2.5.29.17").z();

    /* renamed from: i  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47905i = new org.bouncycastle.asn1.q("2.5.29.18").z();

    /* renamed from: j  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47906j = new org.bouncycastle.asn1.q("2.5.29.19").z();

    /* renamed from: k  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47907k = new org.bouncycastle.asn1.q("2.5.29.20").z();

    /* renamed from: l  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47908l = new org.bouncycastle.asn1.q("2.5.29.21").z();

    /* renamed from: m  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47909m = new org.bouncycastle.asn1.q("2.5.29.23").z();

    /* renamed from: n  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47910n = new org.bouncycastle.asn1.q("2.5.29.24").z();

    /* renamed from: o  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47911o = new org.bouncycastle.asn1.q("2.5.29.27").z();

    /* renamed from: p  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47912p = new org.bouncycastle.asn1.q("2.5.29.28").z();

    /* renamed from: q  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47913q = new org.bouncycastle.asn1.q("2.5.29.29").z();

    /* renamed from: r  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47914r = new org.bouncycastle.asn1.q("2.5.29.30").z();

    /* renamed from: s  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47915s = new org.bouncycastle.asn1.q("2.5.29.31").z();

    /* renamed from: t  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47916t = new org.bouncycastle.asn1.q("2.5.29.32").z();

    /* renamed from: u  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47917u = new org.bouncycastle.asn1.q("2.5.29.33").z();

    /* renamed from: v  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47918v = new org.bouncycastle.asn1.q("2.5.29.35").z();

    /* renamed from: w  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47919w = new org.bouncycastle.asn1.q("2.5.29.36").z();

    /* renamed from: x  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47920x = new org.bouncycastle.asn1.q("2.5.29.37").z();

    /* renamed from: y  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47921y = new org.bouncycastle.asn1.q("2.5.29.46").z();

    /* renamed from: z  reason: collision with root package name */
    public static final org.bouncycastle.asn1.q f47922z = new org.bouncycastle.asn1.q("2.5.29.54").z();
    public static final org.bouncycastle.asn1.q A = new org.bouncycastle.asn1.q("1.3.6.1.5.5.7.1.1").z();
    public static final org.bouncycastle.asn1.q B = new org.bouncycastle.asn1.q("1.3.6.1.5.5.7.1.11").z();
    public static final org.bouncycastle.asn1.q C = new org.bouncycastle.asn1.q("1.3.6.1.5.5.7.1.12").z();
    public static final org.bouncycastle.asn1.q D = new org.bouncycastle.asn1.q("1.3.6.1.5.5.7.1.2").z();
    public static final org.bouncycastle.asn1.q E = new org.bouncycastle.asn1.q("1.3.6.1.5.5.7.1.3").z();
    public static final org.bouncycastle.asn1.q F = new org.bouncycastle.asn1.q("1.3.6.1.5.5.7.1.4").z();
    public static final org.bouncycastle.asn1.q G = new org.bouncycastle.asn1.q("2.5.29.56").z();
    public static final org.bouncycastle.asn1.q H = new org.bouncycastle.asn1.q("2.5.29.55").z();
    public static final org.bouncycastle.asn1.q I = new org.bouncycastle.asn1.q("2.5.29.60").z();

    private k(org.bouncycastle.asn1.w wVar) {
        ol.c v10;
        if (wVar.size() == 2) {
            this.f47923a = org.bouncycastle.asn1.q.x(wVar.v(0));
            this.f47924b = false;
            v10 = wVar.v(1);
        } else if (wVar.size() == 3) {
            this.f47923a = org.bouncycastle.asn1.q.x(wVar.v(0));
            this.f47924b = org.bouncycastle.asn1.d.s(wVar.v(1)).v();
            v10 = wVar.v(2);
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
        }
        this.f47925c = org.bouncycastle.asn1.r.s(v10);
    }

    private static org.bouncycastle.asn1.t h(k kVar) {
        try {
            return org.bouncycastle.asn1.t.o(kVar.j().u());
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't convert extension: " + e10);
        }
    }

    public static k k(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f47923a);
        if (this.f47924b) {
            eVar.a(org.bouncycastle.asn1.d.u(true));
        }
        eVar.a(this.f47925c);
        return new o1(eVar);
    }

    @Override // ol.d
    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!kVar.i().n(i()) || !kVar.j().n(j()) || kVar.m() != m()) {
            return false;
        }
        return true;
    }

    @Override // ol.d
    public int hashCode() {
        if (m()) {
            return j().hashCode() ^ i().hashCode();
        }
        return ~(j().hashCode() ^ i().hashCode());
    }

    public org.bouncycastle.asn1.q i() {
        return this.f47923a;
    }

    public org.bouncycastle.asn1.r j() {
        return this.f47925c;
    }

    public ol.c l() {
        return h(this);
    }

    public boolean m() {
        return this.f47924b;
    }
}
