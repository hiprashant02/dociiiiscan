package com.bytedance.adsdk.Ry.tU.zJ.Ry;

import java.util.Deque;
/* loaded from: classes.dex */
public class QlQ extends KN {
    @Override // com.bytedance.adsdk.Ry.tU.zJ.Ry.KN
    public int Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque, com.bytedance.adsdk.Ry.tU.zJ.Ry ry) {
        char Ry;
        int i11 = i10;
        while (true) {
            Ry = Ry(i11, str);
            if (!com.bytedance.adsdk.Ry.tU.QlQ.Ry.tU(Ry) && !com.bytedance.adsdk.Ry.tU.QlQ.Ry.zJ(Ry)) {
                break;
            }
            i11++;
        }
        if (Ry != '(') {
            return ry.Ry(str, i10, deque);
        }
        deque.push(new com.bytedance.adsdk.Ry.tU.tU.Ry.BOt(str.substring(i10, i11)));
        return i11 + 1;
    }
}
