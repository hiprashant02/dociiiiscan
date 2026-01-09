package gn;

import java.util.Hashtable;
/* loaded from: classes5.dex */
public abstract class e {

    /* renamed from: f  reason: collision with root package name */
    protected static final gn.d[] f44055f = new gn.d[0];

    /* renamed from: a  reason: collision with root package name */
    protected gn.c f44056a;

    /* renamed from: b  reason: collision with root package name */
    protected gn.d f44057b;

    /* renamed from: c  reason: collision with root package name */
    protected gn.d f44058c;

    /* renamed from: d  reason: collision with root package name */
    protected gn.d[] f44059d;

    /* renamed from: e  reason: collision with root package name */
    protected Hashtable f44060e;

    /* loaded from: classes5.dex */
    public static abstract class a extends e {
        protected a(gn.c cVar, gn.d dVar, gn.d dVar2) {
            super(cVar, dVar, dVar2);
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class b extends e {
        protected b(gn.c cVar, gn.d dVar, gn.d dVar2) {
            super(cVar, dVar, dVar2);
        }

        protected b(gn.c cVar, gn.d dVar, gn.d dVar2, gn.d[] dVarArr) {
            super(cVar, dVar, dVar2, dVarArr);
        }
    }

    /* loaded from: classes5.dex */
    public static class c extends a {
        /* JADX INFO: Access modifiers changed from: package-private */
        public c(gn.c cVar, gn.d dVar, gn.d dVar2) {
            super(cVar, dVar, dVar2);
        }

        @Override // gn.e
        public gn.d i() {
            int d10 = d();
            if (d10 != 5 && d10 != 6) {
                return this.f44058c;
            }
            gn.d dVar = this.f44057b;
            gn.d dVar2 = this.f44058c;
            if (!k() && !dVar.g()) {
                gn.d h10 = dVar2.a(dVar).h(dVar);
                if (6 == d10) {
                    gn.d dVar3 = this.f44059d[0];
                    if (!dVar3.f()) {
                        return h10.c(dVar3);
                    }
                    return h10;
                }
                return h10;
            }
            return dVar2;
        }
    }

    /* loaded from: classes5.dex */
    public static class d extends b {
        /* JADX INFO: Access modifiers changed from: package-private */
        public d(gn.c cVar, gn.d dVar, gn.d dVar2) {
            super(cVar, dVar, dVar2);
        }

        @Override // gn.e
        public gn.d j(int i10) {
            if (i10 == 1 && 4 == d()) {
                return p();
            }
            return super.j(i10);
        }

        protected gn.d o(gn.d dVar, gn.d dVar2) {
            gn.d g10 = c().g();
            if (!g10.g() && !dVar.f()) {
                if (dVar2 == null) {
                    dVar2 = dVar.j();
                }
                gn.d j10 = dVar2.j();
                gn.d i10 = g10.i();
                if (i10.b() < g10.b()) {
                    return j10.h(i10).i();
                }
                return j10.h(g10);
            }
            return g10;
        }

        protected gn.d p() {
            gn.d[] dVarArr = this.f44059d;
            gn.d dVar = dVarArr[1];
            if (dVar == null) {
                gn.d o10 = o(dVarArr[0], null);
                dVarArr[1] = o10;
                return o10;
            }
            return dVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(gn.c cVar, gn.d dVar, gn.d dVar2, gn.d[] dVarArr) {
            super(cVar, dVar, dVar2, dVarArr);
        }
    }

    protected e(gn.c cVar, gn.d dVar, gn.d dVar2) {
        this(cVar, dVar, dVar2, e(cVar));
    }

    protected static gn.d[] e(gn.c cVar) {
        int i10;
        if (cVar == null) {
            i10 = 0;
        } else {
            i10 = cVar.i();
        }
        if (i10 != 0 && i10 != 5) {
            gn.d f10 = cVar.f(gn.b.f44026b);
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return new gn.d[]{f10, f10, f10};
                }
                if (i10 == 4) {
                    return new gn.d[]{f10, cVar.g()};
                }
                if (i10 != 6) {
                    throw new IllegalArgumentException("unknown coordinate system");
                }
            }
            return new gn.d[]{f10};
        }
        return f44055f;
    }

    protected e a(gn.d dVar, gn.d dVar2) {
        return c().d(f().h(dVar), g().h(dVar2));
    }

    public boolean b(e eVar) {
        boolean z10;
        boolean z11;
        e eVar2;
        if (eVar == null) {
            return false;
        }
        gn.c c10 = c();
        gn.c c11 = eVar.c();
        if (c10 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c11 == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean k10 = k();
        boolean k11 = eVar.k();
        if (!k10 && !k11) {
            if (!z10 || !z11) {
                if (z10) {
                    eVar = eVar.m();
                } else {
                    if (z11) {
                        eVar2 = m();
                    } else if (!c10.e(c11)) {
                        return false;
                    } else {
                        e[] eVarArr = {this, c10.n(eVar)};
                        c10.o(eVarArr);
                        eVar2 = eVarArr[0];
                        eVar = eVarArr[1];
                    }
                    if (!eVar2.h().equals(eVar.h()) && eVar2.i().equals(eVar.i())) {
                        return true;
                    }
                }
            }
            eVar2 = this;
            return !eVar2.h().equals(eVar.h()) ? false : false;
        } else if (!k10 || !k11) {
            return false;
        } else {
            if (!z10 && !z11 && !c10.e(c11)) {
                return false;
            }
            return true;
        }
    }

    public gn.c c() {
        return this.f44056a;
    }

    protected int d() {
        gn.c cVar = this.f44056a;
        if (cVar == null) {
            return 0;
        }
        return cVar.i();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        return b((e) obj);
    }

    public final gn.d f() {
        return this.f44057b;
    }

    public final gn.d g() {
        return this.f44058c;
    }

    public gn.d h() {
        return this.f44057b;
    }

    public int hashCode() {
        int i10;
        gn.c c10 = c();
        if (c10 == null) {
            i10 = 0;
        } else {
            i10 = ~c10.hashCode();
        }
        if (!k()) {
            e m10 = m();
            return (i10 ^ (m10.h().hashCode() * 17)) ^ (m10.i().hashCode() * 257);
        }
        return i10;
    }

    public gn.d i() {
        return this.f44058c;
    }

    public gn.d j(int i10) {
        if (i10 >= 0) {
            gn.d[] dVarArr = this.f44059d;
            if (i10 < dVarArr.length) {
                return dVarArr[i10];
            }
        }
        return null;
    }

    public boolean k() {
        if (this.f44057b != null && this.f44058c != null) {
            gn.d[] dVarArr = this.f44059d;
            if (dVarArr.length <= 0 || !dVarArr[0].g()) {
                return false;
            }
        }
        return true;
    }

    public boolean l() {
        int d10 = d();
        if (d10 != 0 && d10 != 5 && !k() && !this.f44059d[0].f()) {
            return false;
        }
        return true;
    }

    public e m() {
        if (k()) {
            return this;
        }
        int d10 = d();
        if (d10 != 0 && d10 != 5) {
            gn.d j10 = j(0);
            if (j10.f()) {
                return this;
            }
            if (this.f44056a != null) {
                gn.d q10 = this.f44056a.q(org.bouncycastle.crypto.e.b());
                return n(j10.h(q10).e().h(q10));
            }
            throw new IllegalStateException("Detached points must be in affine coordinates");
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e n(gn.d dVar) {
        int d10 = d();
        if (d10 != 1) {
            if (d10 != 2 && d10 != 3 && d10 != 4) {
                if (d10 != 6) {
                    throw new IllegalStateException("not a projective coordinate system");
                }
            } else {
                gn.d j10 = dVar.j();
                return a(j10, j10.h(dVar));
            }
        }
        return a(dVar, dVar);
    }

    public String toString() {
        if (k()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(f());
        stringBuffer.append(',');
        stringBuffer.append(g());
        for (int i10 = 0; i10 < this.f44059d.length; i10++) {
            stringBuffer.append(',');
            stringBuffer.append(this.f44059d[i10]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    protected e(gn.c cVar, gn.d dVar, gn.d dVar2, gn.d[] dVarArr) {
        this.f44060e = null;
        this.f44056a = cVar;
        this.f44057b = dVar;
        this.f44058c = dVar2;
        this.f44059d = dVarArr;
    }
}
