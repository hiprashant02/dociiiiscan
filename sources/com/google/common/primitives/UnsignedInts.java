package com.google.common.primitives;

import java.util.Comparator;
/* loaded from: classes3.dex */
public final class UnsignedInts {

    /* loaded from: classes3.dex */
    enum LexicographicalComparator implements Comparator<int[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedInts.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(int[] iArr, int[] iArr2) {
            int min = Math.min(iArr.length, iArr2.length);
            for (int i10 = 0; i10 < min; i10++) {
                int i11 = iArr[i10];
                int i12 = iArr2[i10];
                if (i11 != i12) {
                    return UnsignedInts.a(i11, i12);
                }
            }
            return iArr.length - iArr2.length;
        }
    }

    public static int a(int i10, int i11) {
        return Ints.a(b(i10), b(i11));
    }

    static int b(int i10) {
        return i10 ^ Integer.MIN_VALUE;
    }
}
