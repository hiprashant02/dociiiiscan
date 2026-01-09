package com.lowagie.text.pdf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PdfArray.java */
/* loaded from: classes4.dex */
public class p0 extends h2 {

    /* renamed from: d  reason: collision with root package name */
    protected List<h2> f29829d;

    public p0() {
        super(5);
        this.f29829d = new ArrayList();
    }

    public d2 A(int i10) {
        h2 C = C(i10);
        if (C != null && C.k()) {
            return (d2) C;
        }
        return null;
    }

    public i3 B(int i10) {
        h2 C = C(i10);
        if (C != null && C.m()) {
            return (i3) C;
        }
        return null;
    }

    public h2 C(int i10) {
        return w2.m1(E(i10));
    }

    public List<h2> D() {
        return new ArrayList(this.f29829d);
    }

    public h2 E(int i10) {
        return this.f29829d.get(i10);
    }

    public boolean F() {
        return this.f29829d.isEmpty();
    }

    public h2 G(int i10) {
        return this.f29829d.remove(i10);
    }

    public h2 H(int i10, h2 h2Var) {
        return this.f29829d.set(i10, h2Var);
    }

    public int I() {
        return this.f29829d.size();
    }

    @Override // com.lowagie.text.pdf.h2
    public void p(q3 q3Var, OutputStream outputStream) {
        outputStream.write(91);
        Iterator<h2> it2 = this.f29829d.iterator();
        if (it2.hasNext()) {
            h2 next = it2.next();
            if (next == null) {
                next = c2.f29378d;
            }
            next.p(q3Var, outputStream);
        }
        while (it2.hasNext()) {
            h2 next2 = it2.next();
            if (next2 == null) {
                next2 = c2.f29378d;
            }
            int q10 = next2.q();
            if (q10 != 5 && q10 != 6 && q10 != 4 && q10 != 3) {
                outputStream.write(32);
            }
            next2.p(q3Var, outputStream);
        }
        outputStream.write(93);
    }

    public void r(int i10, h2 h2Var) {
        this.f29829d.add(i10, h2Var);
    }

    public boolean s(h2 h2Var) {
        return this.f29829d.add(h2Var);
    }

    public boolean t(float[] fArr) {
        for (float f10 : fArr) {
            this.f29829d.add(new d2(f10));
        }
        return true;
    }

    @Override // com.lowagie.text.pdf.h2
    public String toString() {
        return this.f29829d.toString();
    }

    public boolean u(int[] iArr) {
        for (int i10 : iArr) {
            this.f29829d.add(new d2(i10));
        }
        return true;
    }

    public void v(h2 h2Var) {
        this.f29829d.add(0, h2Var);
    }

    public boolean w(h2 h2Var) {
        return this.f29829d.contains(h2Var);
    }

    public d1 x(int i10) {
        h2 C = C(i10);
        if (C != null && C.g()) {
            return (d1) C;
        }
        return null;
    }

    public u1 y(int i10) {
        h2 E = E(i10);
        if (E != null && E.h()) {
            return (u1) E;
        }
        return null;
    }

    public a2 z(int i10) {
        h2 C = C(i10);
        if (C != null && C.i()) {
            return (a2) C;
        }
        return null;
    }

    public p0(h2 h2Var) {
        this();
        this.f29829d.add(h2Var);
    }

    public p0(float[] fArr) {
        this();
        t(fArr);
    }

    public p0(int[] iArr) {
        this();
        u(iArr);
    }

    public p0(List<? extends h2> list) {
        this();
        if (list != null) {
            this.f29829d.addAll(list);
        }
    }

    public p0(p0 p0Var) {
        this(p0Var.D());
    }
}
