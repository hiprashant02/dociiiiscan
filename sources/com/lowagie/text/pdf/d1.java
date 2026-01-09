package com.lowagie.text.pdf;

import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: PdfDictionary.java */
/* loaded from: classes4.dex */
public class d1 extends h2 {

    /* renamed from: f  reason: collision with root package name */
    public static final a2 f29425f = a2.f29050e5;

    /* renamed from: g  reason: collision with root package name */
    public static final a2 f29426g = a2.f29236t8;

    /* renamed from: h  reason: collision with root package name */
    public static final a2 f29427h = a2.f29308z8;

    /* renamed from: i  reason: collision with root package name */
    public static final a2 f29428i = a2.D8;

    /* renamed from: j  reason: collision with root package name */
    public static final a2 f29429j = a2.C0;

    /* renamed from: d  reason: collision with root package name */
    private a2 f29430d;

    /* renamed from: e  reason: collision with root package name */
    protected Map<a2, h2> f29431e;

    public d1() {
        super(6);
        this.f29430d = null;
        this.f29431e = new HashMap();
    }

    public Set<a2> A() {
        return this.f29431e.keySet();
    }

    public void B(d1 d1Var) {
        this.f29431e.putAll(d1Var.f29431e);
    }

    public void C(d1 d1Var) {
        for (a2 a2Var : d1Var.f29431e.keySet()) {
            if (!this.f29431e.containsKey(a2Var)) {
                this.f29431e.put(a2Var, d1Var.f29431e.get(a2Var));
            }
        }
    }

    public void D(a2 a2Var, h2 h2Var) {
        if (h2Var != null && !h2Var.j()) {
            this.f29431e.put(a2Var, h2Var);
        } else {
            this.f29431e.remove(a2Var);
        }
    }

    public void E(d1 d1Var) {
        this.f29431e.putAll(d1Var.f29431e);
    }

    public void F(a2 a2Var, h2 h2Var) {
        if (h2Var == null) {
            return;
        }
        D(a2Var, h2Var);
    }

    public void G(a2 a2Var) {
        this.f29431e.remove(a2Var);
    }

    public int H() {
        return this.f29431e.size();
    }

    @Override // com.lowagie.text.pdf.h2
    public void p(q3 q3Var, OutputStream outputStream) {
        outputStream.write(60);
        outputStream.write(60);
        for (a2 a2Var : this.f29431e.keySet()) {
            h2 h2Var = this.f29431e.get(a2Var);
            a2Var.p(q3Var, outputStream);
            int q10 = h2Var.q();
            if (q10 != 5 && q10 != 6 && q10 != 4 && q10 != 3) {
                outputStream.write(32);
            }
            h2Var.p(q3Var, outputStream);
        }
        outputStream.write(62);
        outputStream.write(62);
    }

    public boolean r(a2 a2Var) {
        return this.f29431e.containsKey(a2Var);
    }

    public h2 s(a2 a2Var) {
        return this.f29431e.get(a2Var);
    }

    public p0 t(a2 a2Var) {
        h2 z10 = z(a2Var);
        if (z10 != null && z10.f()) {
            return (p0) z10;
        }
        return null;
    }

    @Override // com.lowagie.text.pdf.h2
    public String toString() {
        a2 a2Var = a2.Tb;
        if (s(a2Var) == null) {
            return "Dictionary";
        }
        return "Dictionary of type: " + s(a2Var);
    }

    public d1 u(a2 a2Var) {
        h2 z10 = z(a2Var);
        if (z10 != null && z10.g()) {
            return (d1) z10;
        }
        return null;
    }

    public u1 v(a2 a2Var) {
        h2 s10 = s(a2Var);
        if (s10 != null && s10.h()) {
            return (u1) s10;
        }
        return null;
    }

    public a2 w(a2 a2Var) {
        h2 z10 = z(a2Var);
        if (z10 != null && z10.i()) {
            return (a2) z10;
        }
        return null;
    }

    public d2 x(a2 a2Var) {
        h2 z10 = z(a2Var);
        if (z10 != null && z10.k()) {
            return (d2) z10;
        }
        return null;
    }

    public i3 y(a2 a2Var) {
        h2 z10 = z(a2Var);
        if (z10 != null && z10.m()) {
            return (i3) z10;
        }
        return null;
    }

    public h2 z(a2 a2Var) {
        return w2.m1(s(a2Var));
    }

    public d1(a2 a2Var) {
        this();
        this.f29430d = a2Var;
        D(a2.Tb, a2Var);
    }
}
