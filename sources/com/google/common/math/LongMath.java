package com.google.common.math;

import com.google.common.primitives.UnsignedLongs;
import com.ironsource.mediationsdk.l;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import okhttp3.internal.connection.RealConnection;
/* loaded from: classes3.dex */
public final class LongMath {

    /* renamed from: a  reason: collision with root package name */
    static final byte[] f18402a = {19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};

    /* renamed from: b  reason: collision with root package name */
    static final long[] f18403b = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, RealConnection.IDLE_CONNECTION_HEALTHY_NS, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};

    /* renamed from: c  reason: collision with root package name */
    static final long[] f18404c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, 3162277660L, 31622776601L, 316227766016L, 3162277660168L, 31622776601683L, 316227766016837L, 3162277660168379L, 31622776601683793L, 316227766016837933L, 3162277660168379331L};

    /* renamed from: d  reason: collision with root package name */
    static final long[] f18405d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};

    /* renamed from: e  reason: collision with root package name */
    static final int[] f18406e = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3810779, 121977, 16175, 4337, 1733, 887, 534, 361, 265, 206, 169, 143, 125, 111, 101, 94, 88, 83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};

    /* renamed from: f  reason: collision with root package name */
    static final int[] f18407f = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 2642246, 86251, 11724, 3218, 1313, 684, 419, 287, Sdk$SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 169, 139, 119, 105, 95, 87, 81, 76, 73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 61};

    /* renamed from: g  reason: collision with root package name */
    private static final long[][] f18408g = {new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{Long.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    private static abstract class MillerRabinTester {
        public static final MillerRabinTester SMALL = new AnonymousClass1("SMALL", 0);
        public static final MillerRabinTester LARGE = new AnonymousClass2(l.f25739b, 1);
        private static final /* synthetic */ MillerRabinTester[] $VALUES = $values();

        /* renamed from: com.google.common.math.LongMath$MillerRabinTester$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends MillerRabinTester {
            AnonymousClass1(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            long mulMod(long j10, long j11, long j12) {
                return (j10 * j11) % j12;
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            long squareMod(long j10, long j11) {
                return (j10 * j10) % j11;
            }
        }

        /* renamed from: com.google.common.math.LongMath$MillerRabinTester$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends MillerRabinTester {
            AnonymousClass2(String str, int i10) {
                super(str, i10);
            }

            private long plusMod(long j10, long j11, long j12) {
                int i10 = (j10 > (j12 - j11) ? 1 : (j10 == (j12 - j11) ? 0 : -1));
                long j13 = j10 + j11;
                if (i10 >= 0) {
                    return j13 - j12;
                }
                return j13;
            }

            private long times2ToThe32Mod(long j10, long j11) {
                int i10 = 32;
                do {
                    int min = Math.min(i10, Long.numberOfLeadingZeros(j10));
                    j10 = UnsignedLongs.c(j10 << min, j11);
                    i10 -= min;
                } while (i10 > 0);
                return j10;
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            long mulMod(long j10, long j11, long j12) {
                long j13 = j10 >>> 32;
                long j14 = j11 >>> 32;
                long j15 = j10 & 4294967295L;
                long j16 = j11 & 4294967295L;
                long times2ToThe32Mod = times2ToThe32Mod(j13 * j14, j12) + (j13 * j16);
                if (times2ToThe32Mod < 0) {
                    times2ToThe32Mod = UnsignedLongs.c(times2ToThe32Mod, j12);
                }
                return plusMod(times2ToThe32Mod(times2ToThe32Mod + (j14 * j15), j12), UnsignedLongs.c(j15 * j16, j12), j12);
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            long squareMod(long j10, long j11) {
                long j12 = j10 >>> 32;
                long j13 = j10 & 4294967295L;
                long times2ToThe32Mod = times2ToThe32Mod(j12 * j12, j11);
                long j14 = j12 * j13 * 2;
                if (j14 < 0) {
                    j14 = UnsignedLongs.c(j14, j11);
                }
                return plusMod(times2ToThe32Mod(times2ToThe32Mod + j14, j11), UnsignedLongs.c(j13 * j13, j11), j11);
            }
        }

        private static /* synthetic */ MillerRabinTester[] $values() {
            return new MillerRabinTester[]{SMALL, LARGE};
        }

        private MillerRabinTester(String str, int i10) {
        }

        private long powMod(long j10, long j11, long j12) {
            long j13 = 1;
            while (j11 != 0) {
                if ((j11 & 1) != 0) {
                    j13 = mulMod(j13, j10, j12);
                }
                j10 = squareMod(j10, j12);
                j11 >>= 1;
            }
            return j13;
        }

        static boolean test(long j10, long j11) {
            MillerRabinTester millerRabinTester;
            if (j11 <= 3037000499L) {
                millerRabinTester = SMALL;
            } else {
                millerRabinTester = LARGE;
            }
            return millerRabinTester.testWitness(j10, j11);
        }

        private boolean testWitness(long j10, long j11) {
            long j12 = j11 - 1;
            int numberOfTrailingZeros = Long.numberOfTrailingZeros(j12);
            long j13 = j12 >> numberOfTrailingZeros;
            long j14 = j10 % j11;
            if (j14 == 0) {
                return true;
            }
            long powMod = powMod(j14, j13, j11);
            if (powMod == 1) {
                return true;
            }
            int i10 = 0;
            while (powMod != j12) {
                i10++;
                if (i10 == numberOfTrailingZeros) {
                    return false;
                }
                powMod = squareMod(powMod, j11);
            }
            return true;
        }

        public static MillerRabinTester valueOf(String str) {
            return (MillerRabinTester) Enum.valueOf(MillerRabinTester.class, str);
        }

        public static MillerRabinTester[] values() {
            return (MillerRabinTester[]) $VALUES.clone();
        }

        abstract long mulMod(long j10, long j11, long j12);

        abstract long squareMod(long j10, long j11);
    }

    public static long a(long j10, long j11) {
        boolean z10;
        long j12 = j10 + j11;
        boolean z11 = true;
        if ((j10 ^ j11) < 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((j10 ^ j12) < 0) {
            z11 = false;
        }
        b.a(z10 | z11, "checkedAdd", j10, j11);
        return j12;
    }
}
