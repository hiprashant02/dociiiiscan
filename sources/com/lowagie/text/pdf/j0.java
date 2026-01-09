package com.lowagie.text.pdf;

import java.util.HashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PageResources.java */
/* loaded from: classes4.dex */
public class j0 {

    /* renamed from: h  reason: collision with root package name */
    protected HashMap<a2, ?> f29692h;

    /* renamed from: i  reason: collision with root package name */
    protected d1 f29693i;

    /* renamed from: k  reason: collision with root package name */
    protected HashMap<a2, a2> f29695k;

    /* renamed from: a  reason: collision with root package name */
    protected d1 f29685a = new d1();

    /* renamed from: b  reason: collision with root package name */
    protected d1 f29686b = new d1();

    /* renamed from: c  reason: collision with root package name */
    protected d1 f29687c = new d1();

    /* renamed from: d  reason: collision with root package name */
    protected d1 f29688d = new d1();

    /* renamed from: e  reason: collision with root package name */
    protected d1 f29689e = new d1();

    /* renamed from: f  reason: collision with root package name */
    protected d1 f29690f = new d1();

    /* renamed from: g  reason: collision with root package name */
    protected d1 f29691g = new d1();

    /* renamed from: j  reason: collision with root package name */
    protected int[] f29694j = {0};

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2 a(a2 a2Var, u1 u1Var) {
        a2 k10 = k(a2Var);
        this.f29687c.D(k10, u1Var);
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(d1 d1Var) {
        this.f29687c.B(d1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(d1 d1Var) {
        this.f29687c.C(d1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2 d(a2 a2Var, u1 u1Var) {
        a2 k10 = k(a2Var);
        this.f29690f.D(k10, u1Var);
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2 e(a2 a2Var, u1 u1Var) {
        a2 k10 = k(a2Var);
        this.f29685a.D(k10, u1Var);
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2 f(a2 a2Var, u1 u1Var) {
        a2 k10 = k(a2Var);
        this.f29688d.D(k10, u1Var);
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2 g(a2 a2Var, u1 u1Var) {
        a2 k10 = k(a2Var);
        this.f29691g.D(k10, u1Var);
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2 h(a2 a2Var, u1 u1Var) {
        a2 k10 = k(a2Var);
        this.f29686b.D(k10, u1Var);
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d1 i() {
        a3 a3Var = new a3();
        d1 d1Var = this.f29693i;
        if (d1Var != null) {
            a3Var.E(d1Var);
        }
        a3Var.I(a2.f29050e5, this.f29685a);
        a3Var.I(a2.Xc, this.f29686b);
        a3Var.I(a2.M2, this.f29687c);
        a3Var.I(a2.M8, this.f29688d);
        a3Var.I(a2.f29202qa, this.f29689e);
        a3Var.I(a2.f29280x4, this.f29690f);
        a3Var.I(a2.f29189p9, this.f29691g);
        return a3Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(d1 d1Var, int[] iArr) {
        if (iArr != null) {
            this.f29694j = iArr;
        }
        this.f29692h = new HashMap<>();
        this.f29695k = new HashMap<>();
        if (d1Var == null) {
            return;
        }
        d1 d1Var2 = new d1();
        this.f29693i = d1Var2;
        d1Var2.B(d1Var);
        for (a2 a2Var : d1Var.A()) {
            h2 m12 = w2.m1(d1Var.s(a2Var));
            if (m12 != null && m12.g()) {
                d1 d1Var3 = (d1) m12;
                for (a2 a2Var2 : d1Var3.A()) {
                    this.f29692h.put(a2Var2, null);
                }
                d1 d1Var4 = new d1();
                d1Var4.B(d1Var3);
                this.f29693i.D(a2Var, d1Var4);
            }
        }
    }

    a2 k(a2 a2Var) {
        if (this.f29692h != null) {
            a2 a2Var2 = this.f29695k.get(a2Var);
            if (a2Var2 == null) {
                do {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Xi");
                    int[] iArr = this.f29694j;
                    int i10 = iArr[0];
                    iArr[0] = i10 + 1;
                    sb2.append(i10);
                    a2Var2 = new a2(sb2.toString());
                } while (this.f29692h.containsKey(a2Var2));
                this.f29695k.put(a2Var, a2Var2);
            }
            return a2Var2;
        }
        return a2Var;
    }
}
