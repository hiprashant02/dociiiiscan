package com.lowagie.text.pdf;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PdfNameTree.java */
/* loaded from: classes4.dex */
public class b2 {
    private static void a(d1 d1Var, HashMap<String, h2> hashMap) {
        p0 p0Var = (p0) w2.v1(d1Var.s(a2.H7));
        int i10 = 0;
        if (p0Var != null) {
            while (i10 < p0Var.I()) {
                int i11 = i10 + 1;
                hashMap.put(h1.d(((i3) w2.v1(p0Var.E(i10))).d(), null), p0Var.E(i11));
                i10 = i11 + 1;
            }
            return;
        }
        p0 p0Var2 = (p0) w2.v1(d1Var.s(a2.I6));
        if (p0Var2 != null) {
            while (i10 < p0Var2.I()) {
                a((d1) w2.v1(p0Var2.E(i10)), hashMap);
                i10++;
            }
        }
    }

    public static HashMap<String, h2> b(d1 d1Var) {
        HashMap<String, h2> hashMap = new HashMap<>();
        if (d1Var != null) {
            a(d1Var, hashMap);
        }
        return hashMap;
    }

    public static d1 c(Map<String, ? extends h2> map, q3 q3Var) {
        if (map.isEmpty()) {
            return null;
        }
        int i10 = 0;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        Arrays.sort(strArr);
        int i11 = 64;
        if (strArr.length <= 64) {
            d1 d1Var = new d1();
            p0 p0Var = new p0();
            int length = strArr.length;
            while (i10 < length) {
                String str = strArr[i10];
                p0Var.s(new i3(str, null));
                p0Var.s(map.get(str));
                i10++;
            }
            d1Var.D(a2.H7, p0Var);
            return d1Var;
        }
        int length2 = ((strArr.length + 64) - 1) / 64;
        u1[] u1VarArr = new u1[length2];
        for (int i12 = 0; i12 < length2; i12++) {
            int i13 = i12 * 64;
            int min = Math.min(i13 + 64, strArr.length);
            d1 d1Var2 = new d1();
            p0 p0Var2 = new p0();
            p0Var2.s(new i3(strArr[i13], null));
            p0Var2.s(new i3(strArr[min - 1], null));
            d1Var2.D(a2.W6, p0Var2);
            p0 p0Var3 = new p0();
            while (i13 < min) {
                p0Var3.s(new i3(strArr[i13], null));
                p0Var3.s(map.get(strArr[i13]));
                i13++;
            }
            d1Var2.D(a2.H7, p0Var3);
            u1VarArr[i12] = q3Var.B(d1Var2).a();
        }
        int i14 = 64;
        while (length2 > i11) {
            i14 *= i11;
            int length3 = ((strArr.length + i14) - 1) / i14;
            int i15 = i10;
            while (i15 < length3) {
                int i16 = i15 * 64;
                int min2 = Math.min(i16 + 64, length2);
                d1 d1Var3 = new d1();
                p0 p0Var4 = new p0();
                p0Var4.s(new i3(strArr[i15 * i14], null));
                int i17 = i15 + 1;
                p0Var4.s(new i3(strArr[Math.min(i17 * i14, strArr.length) - 1], null));
                d1Var3.D(a2.W6, p0Var4);
                p0 p0Var5 = new p0();
                while (i16 < min2) {
                    p0Var5.s(u1VarArr[i16]);
                    i16++;
                }
                d1Var3.D(a2.I6, p0Var5);
                u1VarArr[i15] = q3Var.B(d1Var3).a();
                i15 = i17;
                i10 = 0;
                i11 = 64;
            }
            length2 = length3;
        }
        p0 p0Var6 = new p0();
        while (i10 < length2) {
            p0Var6.s(u1VarArr[i10]);
            i10++;
        }
        d1 d1Var4 = new d1();
        d1Var4.D(a2.I6, p0Var6);
        return d1Var4;
    }
}
