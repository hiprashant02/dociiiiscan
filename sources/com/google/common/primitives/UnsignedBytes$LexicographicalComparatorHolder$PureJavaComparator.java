package com.google.common.primitives;

import java.util.Comparator;
/* loaded from: classes3.dex */
enum UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator implements Comparator<byte[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int min = Math.min(bArr.length, bArr2.length);
        for (int i10 = 0; i10 < min; i10++) {
            int a10 = c.a(bArr[i10], bArr2[i10]);
            if (a10 != 0) {
                return a10;
            }
        }
        return bArr.length - bArr2.length;
    }
}
