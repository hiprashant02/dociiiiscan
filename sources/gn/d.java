package gn;

import java.math.BigInteger;
/* loaded from: classes5.dex */
public abstract class d implements gn.b {

    /* loaded from: classes5.dex */
    public static abstract class a extends d {
    }

    /* loaded from: classes5.dex */
    public static abstract class b extends d {
    }

    /* loaded from: classes5.dex */
    public static class c extends a {

        /* renamed from: g  reason: collision with root package name */
        private int f44048g;

        /* renamed from: h  reason: collision with root package name */
        private int f44049h;

        /* renamed from: i  reason: collision with root package name */
        private int[] f44050i;

        /* renamed from: j  reason: collision with root package name */
        f f44051j;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(int i10, int i11, int i12, int i13, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i10) {
                throw new IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i12 == 0 && i13 == 0) {
                this.f44048g = 2;
                this.f44050i = new int[]{i11};
            } else if (i12 >= i13) {
                throw new IllegalArgumentException("k2 must be smaller than k3");
            } else {
                if (i12 <= 0) {
                    throw new IllegalArgumentException("k2 must be larger than 0");
                }
                this.f44048g = 3;
                this.f44050i = new int[]{i11, i12, i13};
            }
            this.f44049h = i10;
            this.f44051j = new f(bigInteger);
        }

        @Override // gn.d
        public d a(d dVar) {
            f fVar = (f) this.f44051j.clone();
            fVar.e(((c) dVar).f44051j, 0);
            return new c(this.f44049h, this.f44050i, fVar);
        }

        @Override // gn.d
        public int b() {
            return this.f44051j.j();
        }

        @Override // gn.d
        public d c(d dVar) {
            return h(dVar.e());
        }

        @Override // gn.d
        public int d() {
            return this.f44049h;
        }

        @Override // gn.d
        public d e() {
            int i10 = this.f44049h;
            int[] iArr = this.f44050i;
            return new c(i10, iArr, this.f44051j.u(i10, iArr));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f44049h == cVar.f44049h && this.f44048g == cVar.f44048g && oo.a.c(this.f44050i, cVar.f44050i) && this.f44051j.equals(cVar.f44051j)) {
                return true;
            }
            return false;
        }

        @Override // gn.d
        public boolean f() {
            return this.f44051j.s();
        }

        @Override // gn.d
        public boolean g() {
            return this.f44051j.t();
        }

        @Override // gn.d
        public d h(d dVar) {
            int i10 = this.f44049h;
            int[] iArr = this.f44050i;
            return new c(i10, iArr, this.f44051j.v(((c) dVar).f44051j, i10, iArr));
        }

        public int hashCode() {
            return (this.f44051j.hashCode() ^ this.f44049h) ^ oo.a.s(this.f44050i);
        }

        @Override // gn.d
        public d j() {
            int i10 = this.f44049h;
            int[] iArr = this.f44050i;
            return new c(i10, iArr, this.f44051j.w(i10, iArr));
        }

        @Override // gn.d
        public BigInteger k() {
            return this.f44051j.I();
        }

        c(int i10, int[] iArr, f fVar) {
            this.f44049h = i10;
            this.f44048g = iArr.length == 1 ? 2 : 3;
            this.f44050i = iArr;
            this.f44051j = fVar;
        }

        @Override // gn.d
        public d i() {
            return this;
        }
    }

    /* renamed from: gn.d$d  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0557d extends b {

        /* renamed from: g  reason: collision with root package name */
        BigInteger f44052g;

        /* renamed from: h  reason: collision with root package name */
        BigInteger f44053h;

        /* renamed from: i  reason: collision with root package name */
        BigInteger f44054i;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0557d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 != null && bigInteger3.signum() >= 0 && bigInteger3.compareTo(bigInteger) < 0) {
                this.f44052g = bigInteger;
                this.f44053h = bigInteger2;
                this.f44054i = bigInteger3;
                return;
            }
            throw new IllegalArgumentException("x value invalid in Fp field element");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static BigInteger l(BigInteger bigInteger) {
            int bitLength = bigInteger.bitLength();
            if (bitLength >= 96 && bigInteger.shiftRight(bitLength - 64).longValue() == -1) {
                return gn.b.f44026b.shiftLeft(bitLength).subtract(bigInteger);
            }
            return null;
        }

        @Override // gn.d
        public d a(d dVar) {
            return new C0557d(this.f44052g, this.f44053h, m(this.f44054i, dVar.k()));
        }

        @Override // gn.d
        public d c(d dVar) {
            return new C0557d(this.f44052g, this.f44053h, o(this.f44054i, n(dVar.k())));
        }

        @Override // gn.d
        public int d() {
            return this.f44052g.bitLength();
        }

        @Override // gn.d
        public d e() {
            return new C0557d(this.f44052g, this.f44053h, n(this.f44054i));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0557d)) {
                return false;
            }
            C0557d c0557d = (C0557d) obj;
            if (this.f44052g.equals(c0557d.f44052g) && this.f44054i.equals(c0557d.f44054i)) {
                return true;
            }
            return false;
        }

        @Override // gn.d
        public d h(d dVar) {
            return new C0557d(this.f44052g, this.f44053h, o(this.f44054i, dVar.k()));
        }

        public int hashCode() {
            return this.f44052g.hashCode() ^ this.f44054i.hashCode();
        }

        @Override // gn.d
        public d i() {
            if (this.f44054i.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f44052g;
            return new C0557d(bigInteger, this.f44053h, bigInteger.subtract(this.f44054i));
        }

        @Override // gn.d
        public d j() {
            BigInteger bigInteger = this.f44052g;
            BigInteger bigInteger2 = this.f44053h;
            BigInteger bigInteger3 = this.f44054i;
            return new C0557d(bigInteger, bigInteger2, o(bigInteger3, bigInteger3));
        }

        @Override // gn.d
        public BigInteger k() {
            return this.f44054i;
        }

        protected BigInteger m(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger add = bigInteger.add(bigInteger2);
            if (add.compareTo(this.f44052g) >= 0) {
                return add.subtract(this.f44052g);
            }
            return add;
        }

        protected BigInteger n(BigInteger bigInteger) {
            return oo.b.e(this.f44052g, bigInteger);
        }

        protected BigInteger o(BigInteger bigInteger, BigInteger bigInteger2) {
            return p(bigInteger.multiply(bigInteger2));
        }

        protected BigInteger p(BigInteger bigInteger) {
            boolean z10;
            if (this.f44053h != null) {
                if (bigInteger.signum() < 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    bigInteger = bigInteger.abs();
                }
                int bitLength = this.f44052g.bitLength();
                boolean equals = this.f44053h.equals(gn.b.f44026b);
                while (bigInteger.bitLength() > bitLength + 1) {
                    BigInteger shiftRight = bigInteger.shiftRight(bitLength);
                    BigInteger subtract = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
                    if (!equals) {
                        shiftRight = shiftRight.multiply(this.f44053h);
                    }
                    bigInteger = shiftRight.add(subtract);
                }
                while (bigInteger.compareTo(this.f44052g) >= 0) {
                    bigInteger = bigInteger.subtract(this.f44052g);
                }
                if (z10 && bigInteger.signum() != 0) {
                    return this.f44052g.subtract(bigInteger);
                }
                return bigInteger;
            }
            return bigInteger.mod(this.f44052g);
        }
    }

    public abstract d a(d dVar);

    public int b() {
        return k().bitLength();
    }

    public abstract d c(d dVar);

    public abstract int d();

    public abstract d e();

    public boolean f() {
        if (b() == 1) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (k().signum() == 0) {
            return true;
        }
        return false;
    }

    public abstract d h(d dVar);

    public abstract d i();

    public abstract d j();

    public abstract BigInteger k();

    public String toString() {
        return k().toString(16);
    }
}
