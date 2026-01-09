package gn;

import com.ironsource.mediationsdk.logger.IronSourceError;
import gn.d;
import gn.e;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oo.b;
import oo.h;
/* loaded from: classes5.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    protected hn.a f44031a;

    /* renamed from: b  reason: collision with root package name */
    protected gn.d f44032b;

    /* renamed from: c  reason: collision with root package name */
    protected gn.d f44033c;

    /* renamed from: d  reason: collision with root package name */
    protected BigInteger f44034d;

    /* renamed from: e  reason: collision with root package name */
    protected BigInteger f44035e;

    /* renamed from: f  reason: collision with root package name */
    protected int f44036f = 0;

    /* loaded from: classes5.dex */
    public static abstract class a extends c {

        /* renamed from: g  reason: collision with root package name */
        private BigInteger[] f44037g;

        protected a(int i10, int i11, int i12, int i13) {
            super(r(i10, i11, i12, i13));
            this.f44037g = null;
        }

        private static hn.a r(int i10, int i11, int i12, int i13) {
            if (i11 != 0) {
                if (i12 == 0) {
                    if (i13 == 0) {
                        return hn.b.a(new int[]{0, i11, i10});
                    }
                    throw new IllegalArgumentException("k3 must be 0 if k2 == 0");
                } else if (i12 > i11) {
                    if (i13 > i12) {
                        return hn.b.a(new int[]{0, i11, i12, i13, i10});
                    }
                    throw new IllegalArgumentException("k3 must be > k2");
                } else {
                    throw new IllegalArgumentException("k2 must be > k1");
                }
            }
            throw new IllegalArgumentException("k1 must be > 0");
        }

        private static BigInteger s(SecureRandom secureRandom, int i10) {
            BigInteger b10;
            do {
                b10 = oo.b.b(i10, secureRandom);
            } while (b10.signum() <= 0);
            return b10;
        }

        @Override // gn.c
        public e c(BigInteger bigInteger, BigInteger bigInteger2) {
            gn.d f10 = f(bigInteger);
            gn.d f11 = f(bigInteger2);
            int i10 = i();
            if (i10 == 5 || i10 == 6) {
                if (f10.g()) {
                    if (!f11.j().equals(h())) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    f11 = f11.c(f10).a(f10);
                }
            }
            return d(f10, f11);
        }

        @Override // gn.c
        public gn.d q(SecureRandom secureRandom) {
            int k10 = k();
            return f(s(secureRandom, k10)).h(f(s(secureRandom, k10)));
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class b extends c {
        protected b(BigInteger bigInteger) {
            super(hn.b.b(bigInteger));
        }

        private static BigInteger r(SecureRandom secureRandom, BigInteger bigInteger) {
            while (true) {
                BigInteger b10 = oo.b.b(bigInteger.bitLength(), secureRandom);
                if (b10.signum() > 0 && b10.compareTo(bigInteger) < 0) {
                    return b10;
                }
            }
        }

        @Override // gn.c
        public gn.d q(SecureRandom secureRandom) {
            BigInteger b10 = j().b();
            return f(r(secureRandom, b10)).h(f(r(secureRandom, b10)));
        }
    }

    /* renamed from: gn.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0556c extends a {

        /* renamed from: h  reason: collision with root package name */
        private int f44038h;

        /* renamed from: i  reason: collision with root package name */
        private int f44039i;

        /* renamed from: j  reason: collision with root package name */
        private int f44040j;

        /* renamed from: k  reason: collision with root package name */
        private int f44041k;

        /* renamed from: l  reason: collision with root package name */
        private e.c f44042l;

        public C0556c(int i10, int i11, int i12, int i13, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(i10, i11, i12, i13);
            this.f44038h = i10;
            this.f44039i = i11;
            this.f44040j = i12;
            this.f44041k = i13;
            this.f44034d = bigInteger3;
            this.f44035e = bigInteger4;
            this.f44042l = new e.c(this, null, null);
            this.f44032b = f(bigInteger);
            this.f44033c = f(bigInteger2);
            this.f44036f = 6;
        }

        @Override // gn.c
        protected e d(gn.d dVar, gn.d dVar2) {
            return new e.c(this, dVar, dVar2);
        }

        @Override // gn.c
        public gn.d f(BigInteger bigInteger) {
            return new d.c(this.f44038h, this.f44039i, this.f44040j, this.f44041k, bigInteger);
        }

        @Override // gn.c
        public int k() {
            return this.f44038h;
        }

        @Override // gn.c
        public e l() {
            return this.f44042l;
        }
    }

    /* loaded from: classes5.dex */
    public static class d extends b {

        /* renamed from: j  reason: collision with root package name */
        private static final Set<BigInteger> f44043j = Collections.synchronizedSet(new HashSet());

        /* renamed from: k  reason: collision with root package name */
        private static final b.a f44044k = new b.a();

        /* renamed from: g  reason: collision with root package name */
        BigInteger f44045g;

        /* renamed from: h  reason: collision with root package name */
        BigInteger f44046h;

        /* renamed from: i  reason: collision with root package name */
        e.d f44047i;

        public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            this(bigInteger, bigInteger2, bigInteger3, bigInteger4, bigInteger5, false);
        }

        @Override // gn.c
        protected e d(gn.d dVar, gn.d dVar2) {
            return new e.d(this, dVar, dVar2);
        }

        @Override // gn.c
        public gn.d f(BigInteger bigInteger) {
            return new d.C0557d(this.f44045g, this.f44046h, bigInteger);
        }

        @Override // gn.c
        public e l() {
            return this.f44047i;
        }

        @Override // gn.c
        public e n(e eVar) {
            int i10;
            if (this != eVar.c() && i() == 2 && !eVar.k() && ((i10 = eVar.c().i()) == 2 || i10 == 3 || i10 == 4)) {
                return new e.d(this, f(eVar.f44057b.k()), f(eVar.f44058c.k()), new gn.d[]{f(eVar.f44059d[0].k())});
            }
            return super.n(eVar);
        }

        public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, boolean z10) {
            super(bigInteger);
            if (z10) {
                this.f44045g = bigInteger;
                f44043j.add(bigInteger);
            } else {
                if (!f44043j.contains(bigInteger)) {
                    b.a aVar = f44044k;
                    if (!aVar.b(bigInteger)) {
                        int a10 = h.a("org.bouncycastle.ec.fp_max_size", IronSourceError.ERROR_RV_ALL_SMASHES_SESSION_CAPPED);
                        int a11 = h.a("org.bouncycastle.ec.fp_certainty", 100);
                        int bitLength = bigInteger.bitLength();
                        if (a10 < bitLength) {
                            throw new IllegalArgumentException("Fp q value out of range");
                        }
                        if (fn.a.b(bigInteger) || !fn.a.e(bigInteger, org.bouncycastle.crypto.e.b(), c.m(bitLength, a11))) {
                            throw new IllegalArgumentException("Fp q value not prime");
                        }
                        aVar.a(bigInteger);
                    }
                }
                this.f44045g = bigInteger;
            }
            this.f44046h = d.C0557d.l(bigInteger);
            this.f44047i = new e.d(this, null, null);
            this.f44032b = f(bigInteger2);
            this.f44033c = f(bigInteger3);
            this.f44034d = bigInteger4;
            this.f44035e = bigInteger5;
            this.f44036f = 4;
        }
    }

    protected c(hn.a aVar) {
        this.f44031a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(int i10, int i11) {
        if (i10 >= 1536) {
            if (i11 <= 100) {
                return 3;
            }
            if (i11 <= 128) {
                return 4;
            }
            return 4 + (((i11 - 128) + 1) / 2);
        } else if (i10 >= 1024) {
            if (i11 <= 100) {
                return 4;
            }
            if (i11 <= 112) {
                return 5;
            }
            return (((i11 - 112) + 1) / 2) + 5;
        } else if (i10 >= 512) {
            if (i11 <= 80) {
                return 5;
            }
            if (i11 <= 100) {
                return 7;
            }
            return 7 + (((i11 - 100) + 1) / 2);
        } else if (i11 <= 80) {
            return 40;
        } else {
            return 40 + (((i11 - 80) + 1) / 2);
        }
    }

    protected void b(e[] eVarArr, int i10, int i11) {
        if (eVarArr != null) {
            if (i10 >= 0 && i11 >= 0 && i10 <= eVarArr.length - i11) {
                for (int i12 = 0; i12 < i11; i12++) {
                    e eVar = eVarArr[i10 + i12];
                    if (eVar != null && this != eVar.c()) {
                        throw new IllegalArgumentException("'points' entries must be null or on this curve");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        throw new IllegalArgumentException("'points' cannot be null");
    }

    public e c(BigInteger bigInteger, BigInteger bigInteger2) {
        return d(f(bigInteger), f(bigInteger2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract e d(gn.d dVar, gn.d dVar2);

    public boolean e(c cVar) {
        if (this != cVar && (cVar == null || !j().equals(cVar.j()) || !g().k().equals(cVar.g().k()) || !h().k().equals(cVar.h().k()))) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj && (!(obj instanceof c) || !e((c) obj))) {
            return false;
        }
        return true;
    }

    public abstract gn.d f(BigInteger bigInteger);

    public gn.d g() {
        return this.f44032b;
    }

    public gn.d h() {
        return this.f44033c;
    }

    public int hashCode() {
        return (j().hashCode() ^ oo.d.b(g().k().hashCode(), 8)) ^ oo.d.b(h().k().hashCode(), 16);
    }

    public int i() {
        return this.f44036f;
    }

    public hn.a j() {
        return this.f44031a;
    }

    public abstract int k();

    public abstract e l();

    public e n(e eVar) {
        if (this == eVar.c()) {
            return eVar;
        }
        if (eVar.k()) {
            return l();
        }
        e m10 = eVar.m();
        return c(m10.h().k(), m10.i().k());
    }

    public void o(e[] eVarArr) {
        p(eVarArr, 0, eVarArr.length, null);
    }

    public void p(e[] eVarArr, int i10, int i11, gn.d dVar) {
        b(eVarArr, i10, i11);
        int i12 = i();
        if (i12 != 0 && i12 != 5) {
            gn.d[] dVarArr = new gn.d[i11];
            int[] iArr = new int[i11];
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = i10 + i14;
                e eVar = eVarArr[i15];
                if (eVar != null && (dVar != null || !eVar.l())) {
                    dVarArr[i13] = eVar.j(0);
                    iArr[i13] = i15;
                    i13++;
                }
            }
            if (i13 == 0) {
                return;
            }
            gn.a.e(dVarArr, 0, i13, dVar);
            for (int i16 = 0; i16 < i13; i16++) {
                int i17 = iArr[i16];
                eVarArr[i17] = eVarArr[i17].n(dVarArr[i16]);
            }
        } else if (dVar != null) {
            throw new IllegalArgumentException("'iso' not valid for affine coordinates");
        }
    }

    public abstract gn.d q(SecureRandom secureRandom);
}
