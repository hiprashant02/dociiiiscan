package com.google.common.primitives;

import java.util.Comparator;
/* loaded from: classes3.dex */
public final class UnsignedLongs {

    /* loaded from: classes3.dex */
    enum LexicographicalComparator implements Comparator<long[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedLongs.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(long[] jArr, long[] jArr2) {
            int min = Math.min(jArr.length, jArr2.length);
            for (int i10 = 0; i10 < min; i10++) {
                long j10 = jArr[i10];
                long j11 = jArr2[i10];
                if (j10 != j11) {
                    return UnsignedLongs.a(j10, j11);
                }
            }
            return jArr.length - jArr2.length;
        }
    }

    public static int a(long j10, long j11) {
        return Longs.a(b(j10), b(j11));
    }

    private static long b(long j10) {
        return j10 ^ Long.MIN_VALUE;
    }

    public static long c(long j10, long j11) {
        if (j11 < 0) {
            if (a(j10, j11) < 0) {
                return j10;
            }
            return j10 - j11;
        } else if (j10 >= 0) {
            return j10 % j11;
        } else {
            long j12 = j10 - ((((j10 >>> 1) / j11) << 1) * j11);
            if (a(j12, j11) < 0) {
                j11 = 0;
            }
            return j12 - j11;
        }
    }
}
