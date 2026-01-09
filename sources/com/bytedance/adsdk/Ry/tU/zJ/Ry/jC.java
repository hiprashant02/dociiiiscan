package com.bytedance.adsdk.Ry.tU.zJ.Ry;

import com.bytedance.adsdk.Ry.tU.tU.Ry.pjf;
import java.util.Deque;
/* loaded from: classes.dex */
public class jC extends KN {
    @Override // com.bytedance.adsdk.Ry.tU.zJ.Ry.KN
    public int Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque, com.bytedance.adsdk.Ry.tU.zJ.Ry ry) {
        if (!com.bytedance.adsdk.Ry.tU.QlQ.Ry.LbE(Ry(i10, str))) {
            return ry.Ry(str, i10, deque);
        }
        int i11 = i10 + 1;
        String str2 = new String(new char[]{Ry(i10, str), Ry(i11, str)});
        if (com.bytedance.adsdk.Ry.tU.LbE.zJ.Ry(str2) != null) {
            deque.push(new pjf(com.bytedance.adsdk.Ry.tU.LbE.zJ.Ry(str2)));
            return i10 + 2;
        }
        String valueOf = String.valueOf(Ry(i10, str));
        if (com.bytedance.adsdk.Ry.tU.LbE.zJ.Ry(valueOf) != null) {
            deque.push(new pjf(com.bytedance.adsdk.Ry.tU.LbE.zJ.Ry(valueOf)));
            return i11;
        }
        throw new IllegalArgumentException("Unrecognized:" + valueOf + "examine:" + str.substring(0, i10));
    }
}
