package hn;

import java.math.BigInteger;
/* loaded from: classes5.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    static final a f44672a = new g(BigInteger.valueOf(2));

    /* renamed from: b  reason: collision with root package name */
    static final a f44673b = new g(BigInteger.valueOf(3));

    public static f a(int[] iArr) {
        if (iArr[0] == 0) {
            for (int i10 = 1; i10 < iArr.length; i10++) {
                if (iArr[i10] <= iArr[i10 - 1]) {
                    throw new IllegalArgumentException("Polynomial exponents must be monotonically increasing");
                }
            }
            return new d(f44672a, new c(iArr));
        }
        throw new IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
    }

    public static a b(BigInteger bigInteger) {
        int bitLength = bigInteger.bitLength();
        if (bigInteger.signum() > 0 && bitLength >= 2) {
            if (bitLength < 3) {
                int d10 = oo.b.d(bigInteger);
                if (d10 != 2) {
                    if (d10 == 3) {
                        return f44673b;
                    }
                } else {
                    return f44672a;
                }
            }
            return new g(bigInteger);
        }
        throw new IllegalArgumentException("'characteristic' must be >= 2");
    }
}
