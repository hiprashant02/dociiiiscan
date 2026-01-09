package com.lowagie.text.pdf;
/* compiled from: PdfDestination.java */
/* loaded from: classes4.dex */
public class c1 extends p0 {

    /* renamed from: e  reason: collision with root package name */
    private boolean f29377e;

    public c1(int i10, float f10) {
        super(new d2(f10));
        this.f29377e = false;
        if (i10 == 3) {
            v(a2.T4);
        } else if (i10 == 6) {
            v(a2.W4);
        } else if (i10 != 7) {
            v(a2.S4);
        } else {
            v(a2.X4);
        }
    }

    public boolean J(u1 u1Var) {
        if (!this.f29377e) {
            v(u1Var);
            this.f29377e = true;
            return true;
        }
        return false;
    }

    public boolean K() {
        return this.f29377e;
    }

    public c1(int i10, float f10, float f11, float f12) {
        super(a2.f29021bd);
        this.f29377e = false;
        if (f10 < 0.0f) {
            s(c2.f29378d);
        } else {
            s(new d2(f10));
        }
        if (f11 < 0.0f) {
            s(c2.f29378d);
        } else {
            s(new d2(f11));
        }
        s(new d2(f12));
    }
}
