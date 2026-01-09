package com.bytedance.adsdk.Ry.tU.zJ.Ry;

import com.bytedance.adsdk.Ry.tU.tU.Ry.eJ;
import java.util.Deque;
/* loaded from: classes.dex */
public class LbE extends KN {
    @Override // com.bytedance.adsdk.Ry.tU.zJ.Ry.KN
    public int Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque, com.bytedance.adsdk.Ry.tU.zJ.Ry ry) {
        if ('(' != Ry(i10, str)) {
            return ry.Ry(str, i10, deque);
        }
        deque.push(new eJ(com.bytedance.adsdk.Ry.tU.LbE.LbE.LEFT_PAREN));
        return i10 + 1;
    }
}
