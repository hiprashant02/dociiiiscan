package com.google.common.primitives;

import java.util.Comparator;
/* loaded from: classes3.dex */
public final class Booleans {

    /* loaded from: classes3.dex */
    private enum BooleanComparator implements Comparator<Boolean> {
        TRUE_FIRST(1, "Booleans.trueFirst()"),
        FALSE_FIRST(-1, "Booleans.falseFirst()");
        
        private final String toString;
        private final int trueValue;

        BooleanComparator(int i10, String str) {
            this.trueValue = i10;
            this.toString = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.toString;
        }

        @Override // java.util.Comparator
        public int compare(Boolean bool, Boolean bool2) {
            return (bool2.booleanValue() ? this.trueValue : 0) - (bool.booleanValue() ? this.trueValue : 0);
        }
    }

    /* loaded from: classes3.dex */
    private enum LexicographicalComparator implements Comparator<boolean[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Booleans.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(boolean[] zArr, boolean[] zArr2) {
            int min = Math.min(zArr.length, zArr2.length);
            for (int i10 = 0; i10 < min; i10++) {
                int a10 = Booleans.a(zArr[i10], zArr2[i10]);
                if (a10 != 0) {
                    return a10;
                }
            }
            return zArr.length - zArr2.length;
        }
    }

    public static int a(boolean z10, boolean z11) {
        if (z10 == z11) {
            return 0;
        }
        if (z10) {
            return 1;
        }
        return -1;
    }
}
