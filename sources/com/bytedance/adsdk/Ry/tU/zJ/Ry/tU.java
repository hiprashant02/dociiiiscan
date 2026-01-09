package com.bytedance.adsdk.Ry.tU.zJ.Ry;

import com.bytedance.adsdk.Ry.tU.tU.Ry.ri;
import java.util.Deque;
/* loaded from: classes.dex */
public class tU extends KN {
    @Override // com.bytedance.adsdk.Ry.tU.zJ.Ry.KN
    public int Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque, com.bytedance.adsdk.Ry.tU.zJ.Ry ry) {
        if ('\'' != Ry(i10, str)) {
            return ry.Ry(str, i10, deque);
        }
        int i11 = i10 + 1;
        int length = str.length();
        int i12 = i11;
        while (i12 < length && Ry(i12, str) != '\'') {
            i12++;
        }
        if (Ry(i12, str) == '\'') {
            deque.push(new ri(str.substring(i11, i12)));
            return i12 + 1;
        }
        throw new com.bytedance.adsdk.Ry.Ry.Ry("String expression not surrounded by '", str.substring(i11 - 1));
    }
}
