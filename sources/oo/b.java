package oo;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Map;
import java.util.WeakHashMap;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final BigInteger f49688a = BigInteger.valueOf(0);

    /* renamed from: b  reason: collision with root package name */
    public static final BigInteger f49689b = BigInteger.valueOf(1);

    /* renamed from: c  reason: collision with root package name */
    public static final BigInteger f49690c = BigInteger.valueOf(2);

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f49691d = BigInteger.valueOf(3);

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f49692e = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* renamed from: f  reason: collision with root package name */
    private static final int f49693f = BigInteger.valueOf(743).bitLength();

    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<BigInteger, Boolean> f49694a = new WeakHashMap();

        /* renamed from: b  reason: collision with root package name */
        private final BigInteger[] f49695b = new BigInteger[8];

        /* renamed from: c  reason: collision with root package name */
        private int f49696c = 0;

        public synchronized void a(BigInteger bigInteger) {
            this.f49694a.put(bigInteger, Boolean.TRUE);
            BigInteger[] bigIntegerArr = this.f49695b;
            int i10 = this.f49696c;
            bigIntegerArr[i10] = bigInteger;
            this.f49696c = (i10 + 1) % bigIntegerArr.length;
        }

        public synchronized boolean b(BigInteger bigInteger) {
            return this.f49694a.containsKey(bigInteger);
        }
    }

    private static byte[] a(int i10, SecureRandom secureRandom) {
        if (i10 >= 1) {
            int i11 = (i10 + 7) / 8;
            byte[] bArr = new byte[i11];
            secureRandom.nextBytes(bArr);
            bArr[0] = (byte) (bArr[0] & ((byte) (LoaderCallbackInterface.INIT_FAILED >>> ((i11 * 8) - i10))));
            return bArr;
        }
        throw new IllegalArgumentException("bitLength must be at least 1");
    }

    public static BigInteger b(int i10, SecureRandom secureRandom) {
        return new BigInteger(1, a(i10, secureRandom));
    }

    public static BigInteger c(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger b10;
        int compareTo = bigInteger.compareTo(bigInteger2);
        if (compareTo >= 0) {
            if (compareTo <= 0) {
                return bigInteger;
            }
            throw new IllegalArgumentException("'min' may not be greater than 'max'");
        }
        if (bigInteger.bitLength() > bigInteger2.bitLength() / 2) {
            b10 = c(f49688a, bigInteger2.subtract(bigInteger), secureRandom);
        } else {
            for (int i10 = 0; i10 < 1000; i10++) {
                BigInteger b11 = b(bigInteger2.bitLength(), secureRandom);
                if (b11.compareTo(bigInteger) >= 0 && b11.compareTo(bigInteger2) <= 0) {
                    return b11;
                }
            }
            b10 = b(bigInteger2.subtract(bigInteger).bitLength() - 1, secureRandom);
        }
        return b10.add(bigInteger);
    }

    public static int d(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 31) {
            return bigInteger.intValue();
        }
        throw new ArithmeticException("BigInteger out of int range");
    }

    public static BigInteger e(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger.testBit(0)) {
            if (bigInteger.signum() == 1) {
                if (bigInteger2.signum() < 0 || bigInteger2.compareTo(bigInteger) >= 0) {
                    bigInteger2 = bigInteger2.mod(bigInteger);
                }
                int bitLength = bigInteger.bitLength();
                int[] d10 = in.d.d(bitLength, bigInteger);
                int[] d11 = in.d.d(bitLength, bigInteger2);
                int length = d10.length;
                int[] a10 = in.d.a(length);
                if (in.c.h(d10, d11, a10) != 0) {
                    return in.d.e(length, a10);
                }
                throw new ArithmeticException("BigInteger not invertible.");
            }
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        throw new IllegalArgumentException("'M' must be odd");
    }
}
