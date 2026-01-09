package com.google.common.primitives;

import java.util.Comparator;
/* loaded from: classes3.dex */
enum Doubles$LexicographicalComparator implements Comparator<double[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Doubles.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(double[] dArr, double[] dArr2) {
        int min = Math.min(dArr.length, dArr2.length);
        for (int i10 = 0; i10 < min; i10++) {
            int compare = Double.compare(dArr[i10], dArr2[i10]);
            if (compare != 0) {
                return compare;
            }
        }
        return dArr.length - dArr2.length;
    }
}
