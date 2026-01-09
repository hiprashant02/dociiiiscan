package com.lowagie.text.pdf;

import java.util.ArrayList;
import java.util.HashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PdfReaderInstance.java */
/* loaded from: classes4.dex */
public class x2 {

    /* renamed from: h  reason: collision with root package name */
    static final y1 f30089h = new y1("[1 0 0 1 0 0]");

    /* renamed from: i  reason: collision with root package name */
    static final d2 f30090i = new d2(1);

    /* renamed from: a  reason: collision with root package name */
    int[] f30091a;

    /* renamed from: b  reason: collision with root package name */
    w2 f30092b;

    /* renamed from: c  reason: collision with root package name */
    t3 f30093c;

    /* renamed from: e  reason: collision with root package name */
    q3 f30095e;

    /* renamed from: d  reason: collision with root package name */
    HashMap<Integer, s1> f30094d = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    HashMap<Integer, ?> f30096f = new HashMap<>();

    /* renamed from: g  reason: collision with root package name */
    ArrayList<Integer> f30097g = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public x2(w2 w2Var, q3 q3Var) {
        this.f30092b = w2Var;
        this.f30095e = q3Var;
        this.f30093c = w2Var.A1();
        this.f30091a = new int[w2Var.G1()];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h3 a(int i10, int i11) {
        byte[] bArr;
        d1 R0 = this.f30092b.R0(i10);
        h2 v12 = w2.v1(R0.s(a2.Z2));
        d1 d1Var = new d1();
        if (v12 != null) {
            if (v12.l()) {
                d1Var.E((h0) v12);
                bArr = null;
            } else {
                bArr = this.f30092b.G0(i10, this.f30093c);
            }
        } else {
            bArr = new byte[0];
        }
        a2 a2Var = a2.K9;
        d1Var.D(a2Var, w2.v1(R0.s(a2Var)));
        d1Var.D(a2.Tb, a2.Xc);
        d1Var.D(a2.Xa, a2.f29161n5);
        s1 s1Var = this.f30094d.get(Integer.valueOf(i10));
        d1Var.D(a2.X, new y2(s1Var.g1()));
        p0 m12 = s1Var.m1();
        if (m12 == null) {
            d1Var.D(a2.f29091h7, f30089h);
        } else {
            d1Var.D(a2.f29091h7, m12);
        }
        d1Var.D(a2.f29173o5, f30090i);
        if (bArr == null) {
            return new h0((h0) v12, d1Var);
        }
        h0 h0Var = new h0(this.f30092b, bArr, i11);
        h0Var.E(d1Var);
        return h0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s1 b(int i10) {
        if (this.f30092b.L1()) {
            if (i10 >= 1 && i10 <= this.f30092b.C0()) {
                Integer valueOf = Integer.valueOf(i10);
                s1 s1Var = this.f30094d.get(valueOf);
                if (s1Var == null) {
                    s1 s1Var2 = new s1(this, this.f30095e, i10);
                    this.f30094d.put(valueOf, s1Var2);
                    return s1Var2;
                }
                return s1Var;
            }
            throw new IllegalArgumentException(p003if.a.b("invalid.page.number.1", i10));
        }
        throw new IllegalArgumentException(p003if.a.a("pdfreader.not.opened.with.owner.password"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i10, int i11) {
        int[] iArr = this.f30091a;
        if (iArr[i10] == 0) {
            iArr[i10] = this.f30095e.V();
            this.f30097g.add(Integer.valueOf(i10));
        }
        return this.f30091a[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w2 d() {
        return this.f30092b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t3 e() {
        return this.f30093c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h2 f(int i10) {
        return w2.v1(this.f30092b.R0(i10).s(a2.K9));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        try {
            this.f30093c.n();
            for (s1 s1Var : this.f30094d.values()) {
                q3 q3Var = this.f30095e;
                q3Var.E(s1Var.h1(q3Var.L()), s1Var.k1());
            }
            h();
        } finally {
            try {
                this.f30092b.close();
                this.f30093c.close();
            } catch (Exception unused) {
            }
        }
    }

    void h() {
        while (!this.f30097g.isEmpty()) {
            ArrayList<Integer> arrayList = this.f30097g;
            this.f30097g = new ArrayList<>();
            for (Integer num : arrayList) {
                if (!this.f30096f.containsKey(num)) {
                    this.f30096f.put(num, null);
                    int intValue = num.intValue();
                    this.f30095e.C(this.f30092b.u1(intValue), this.f30091a[intValue]);
                }
            }
        }
    }
}
