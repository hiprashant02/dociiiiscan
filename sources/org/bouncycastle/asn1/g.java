package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class g extends t {

    /* renamed from: f  reason: collision with root package name */
    static final g0 f49750f = new a(g.class, 8);

    /* renamed from: a  reason: collision with root package name */
    q f49751a;

    /* renamed from: b  reason: collision with root package name */
    m f49752b;

    /* renamed from: c  reason: collision with root package name */
    t f49753c;

    /* renamed from: d  reason: collision with root package name */
    int f49754d;

    /* renamed from: e  reason: collision with root package name */
    t f49755e;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t c(w wVar) {
            return wVar.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(q qVar, m mVar, t tVar, int i10, t tVar2) {
        this.f49751a = qVar;
        this.f49752b = mVar;
        this.f49753c = tVar;
        this.f49754d = s(i10);
        this.f49755e = t(i10, tVar2);
    }

    private static int s(int i10) {
        if (i10 >= 0 && i10 <= 2) {
            return i10;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i10);
    }

    private static t t(int i10, t tVar) {
        g0 g0Var;
        if (i10 != 1) {
            if (i10 != 2) {
                return tVar;
            }
            g0Var = c.f49722b;
        } else {
            g0Var = r.f49814b;
        }
        return g0Var.a(tVar);
    }

    private static t u(b0 b0Var) {
        int C = b0Var.C();
        int D = b0Var.D();
        if (128 == C) {
            if (D != 0) {
                if (D != 1) {
                    if (D == 2) {
                        return c.u(b0Var, false);
                    }
                    throw new IllegalArgumentException("invalid tag: " + ol.g.a(C, D));
                }
                return r.t(b0Var, false);
            }
            return b0Var.x().d();
        }
        throw new IllegalArgumentException("invalid tag: " + ol.g.a(C, D));
    }

    private static t v(w wVar, int i10) {
        if (wVar.size() > i10) {
            return wVar.v(i10).d();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (this == tVar) {
            return true;
        }
        if (!(tVar instanceof g)) {
            return false;
        }
        g gVar = (g) tVar;
        if (oo.f.a(this.f49751a, gVar.f49751a) && oo.f.a(this.f49752b, gVar.f49752b) && oo.f.a(this.f49753c, gVar.f49753c) && this.f49754d == gVar.f49754d && this.f49755e.n(gVar.f49755e)) {
            return true;
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return (((oo.f.b(this.f49751a) ^ oo.f.b(this.f49752b)) ^ oo.f.b(this.f49753c)) ^ this.f49754d) ^ this.f49755e.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.s(z10, 40);
        r().i(sVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return r().m(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        return new c1(this.f49751a, this.f49752b, this.f49753c, this.f49754d, this.f49755e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t q() {
        return new z1(this.f49751a, this.f49752b, this.f49753c, this.f49754d, this.f49755e);
    }

    abstract w r();

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(w wVar) {
        int i10 = 0;
        t v10 = v(wVar, 0);
        if (v10 instanceof q) {
            this.f49751a = (q) v10;
            v10 = v(wVar, 1);
            i10 = 1;
        }
        if (v10 instanceof m) {
            this.f49752b = (m) v10;
            i10++;
            v10 = v(wVar, i10);
        }
        if (!(v10 instanceof b0)) {
            this.f49753c = v10;
            i10++;
            v10 = v(wVar, i10);
        }
        if (wVar.size() != i10 + 1) {
            throw new IllegalArgumentException("input sequence too large");
        }
        if (!(v10 instanceof b0)) {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
        b0 b0Var = (b0) v10;
        this.f49754d = s(b0Var.D());
        this.f49755e = u(b0Var);
    }
}
