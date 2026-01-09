package com.lowagie.text.pdf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PdfOutline.java */
/* loaded from: classes4.dex */
public class i2 extends d1 {

    /* renamed from: k  reason: collision with root package name */
    private u1 f29669k;

    /* renamed from: l  reason: collision with root package name */
    private int f29670l;

    /* renamed from: m  reason: collision with root package name */
    private i2 f29671m;

    /* renamed from: n  reason: collision with root package name */
    private c1 f29672n;

    /* renamed from: o  reason: collision with root package name */
    private m0 f29673o;

    /* renamed from: p  reason: collision with root package name */
    protected List<i2> f29674p;

    /* renamed from: q  reason: collision with root package name */
    protected q3 f29675q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f29676r;

    /* renamed from: s  reason: collision with root package name */
    private sj.a f29677s;

    /* renamed from: t  reason: collision with root package name */
    private int f29678t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i2(q3 q3Var) {
        super(d1.f29426g);
        this.f29670l = 0;
        this.f29674p = new ArrayList();
        this.f29678t = 0;
        this.f29676r = true;
        this.f29671m = null;
        this.f29675q = q3Var;
    }

    public void I(i2 i2Var) {
        this.f29674p.add(i2Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int J() {
        return this.f29670l;
    }

    public List<i2> K() {
        return this.f29674p;
    }

    public u1 L() {
        return this.f29669k;
    }

    void M(i2 i2Var, String str, boolean z10) {
        this.f29676r = z10;
        this.f29671m = i2Var;
        this.f29675q = i2Var.f29675q;
        D(a2.f29263vb, new i3(str, "UnicodeBig"));
        i2Var.I(this);
        c1 c1Var = this.f29672n;
        if (c1Var != null && !c1Var.K()) {
            R(this.f29675q.M());
        }
    }

    public boolean N() {
        return this.f29676r;
    }

    public int O() {
        i2 i2Var = this.f29671m;
        if (i2Var == null) {
            return 0;
        }
        return i2Var.O() + 1;
    }

    public i2 P() {
        return this.f29671m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(int i10) {
        this.f29670l = i10;
    }

    public boolean R(u1 u1Var) {
        c1 c1Var = this.f29672n;
        if (c1Var == null) {
            return false;
        }
        return c1Var.J(u1Var);
    }

    public void S(u1 u1Var) {
        this.f29669k = u1Var;
    }

    @Override // com.lowagie.text.pdf.d1, com.lowagie.text.pdf.h2
    public void p(q3 q3Var, OutputStream outputStream) {
        sj.a aVar = this.f29677s;
        int i10 = 0;
        if (aVar != null && !aVar.equals(sj.a.f52498m)) {
            D(a2.f29230t0, new p0(new float[]{this.f29677s.f() / 255.0f, this.f29677s.d() / 255.0f, this.f29677s.c() / 255.0f}));
        }
        int i11 = this.f29678t;
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        if ((i11 & 2) != 0) {
            i10 |= 1;
        }
        if (i10 != 0) {
            D(a2.B4, new d2(i10));
        }
        i2 i2Var = this.f29671m;
        if (i2Var != null) {
            D(a2.H8, i2Var.L());
        }
        c1 c1Var = this.f29672n;
        if (c1Var != null && c1Var.K()) {
            D(a2.E3, this.f29672n);
        }
        m0 m0Var = this.f29673o;
        if (m0Var != null) {
            D(a2.f29059f, m0Var);
        }
        int i12 = this.f29670l;
        if (i12 != 0) {
            D(a2.f29011b3, new d2(i12));
        }
        super.p(q3Var, outputStream);
    }

    public i2(i2 i2Var, c1 c1Var, com.lowagie.text.c0 c0Var, boolean z10) {
        this.f29670l = 0;
        this.f29674p = new ArrayList();
        this.f29678t = 0;
        StringBuilder sb2 = new StringBuilder();
        Iterator<com.lowagie.text.j> it2 = c0Var.h().iterator();
        while (it2.hasNext()) {
            sb2.append(((com.lowagie.text.f) it2.next()).i());
        }
        this.f29672n = c1Var;
        M(i2Var, sb2.toString(), z10);
    }
}
