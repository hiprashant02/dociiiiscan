package com.lowagie.text.pdf;

import java.util.Arrays;
import java.util.Map;
/* compiled from: PdfNumberTree.java */
/* loaded from: classes4.dex */
public class e2 {
    public static d1 a(Map<Integer, ? extends h2> map, q3 q3Var) {
        if (map.isEmpty()) {
            return null;
        }
        Integer[] numArr = (Integer[]) map.keySet().toArray(new Integer[map.size()]);
        Arrays.sort(numArr);
        if (numArr.length <= 64) {
            d1 d1Var = new d1();
            p0 p0Var = new p0();
            for (Integer num : numArr) {
                p0Var.s(new d2(num.intValue()));
                p0Var.s(map.get(num));
            }
            d1Var.D(a2.V7, p0Var);
            return d1Var;
        }
        int length = ((numArr.length + 64) - 1) / 64;
        u1[] u1VarArr = new u1[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 64;
            int min = Math.min(i11 + 64, numArr.length);
            d1 d1Var2 = new d1();
            p0 p0Var2 = new p0();
            p0Var2.s(new d2(numArr[i11].intValue()));
            p0Var2.s(new d2(numArr[min - 1].intValue()));
            d1Var2.D(a2.W6, p0Var2);
            p0 p0Var3 = new p0();
            while (i11 < min) {
                p0Var3.s(new d2(numArr[i11].intValue()));
                p0Var3.s(map.get(numArr[i11]));
                i11++;
            }
            d1Var2.D(a2.V7, p0Var3);
            u1VarArr[i10] = q3Var.B(d1Var2).a();
        }
        int i12 = 64;
        while (length > 64) {
            i12 *= 64;
            int length2 = ((numArr.length + i12) - 1) / i12;
            int i13 = 0;
            while (i13 < length2) {
                int i14 = i13 * 64;
                int min2 = Math.min(i14 + 64, length);
                d1 d1Var3 = new d1();
                p0 p0Var4 = new p0();
                p0Var4.s(new d2(numArr[i13 * i12].intValue()));
                int i15 = i13 + 1;
                p0Var4.s(new d2(numArr[Math.min(i15 * i12, numArr.length) - 1].intValue()));
                d1Var3.D(a2.W6, p0Var4);
                p0 p0Var5 = new p0();
                while (i14 < min2) {
                    p0Var5.s(u1VarArr[i14]);
                    i14++;
                }
                d1Var3.D(a2.I6, p0Var5);
                u1VarArr[i13] = q3Var.B(d1Var3).a();
                i13 = i15;
            }
            length = length2;
        }
        p0 p0Var6 = new p0();
        for (int i16 = 0; i16 < length; i16++) {
            p0Var6.s(u1VarArr[i16]);
        }
        d1 d1Var4 = new d1();
        d1Var4.D(a2.I6, p0Var6);
        return d1Var4;
    }
}
