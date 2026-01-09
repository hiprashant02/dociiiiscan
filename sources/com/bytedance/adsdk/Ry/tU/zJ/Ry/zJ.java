package com.bytedance.adsdk.Ry.tU.zJ.Ry;

import com.bytedance.adsdk.Ry.tU.tU.Ry.kp;
import java.util.Deque;
/* loaded from: classes.dex */
public class zJ extends KN {
    @Override // com.bytedance.adsdk.Ry.tU.zJ.Ry.KN
    public int Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque, com.bytedance.adsdk.Ry.tU.zJ.Ry ry) {
        if (!com.bytedance.adsdk.Ry.tU.QlQ.Ry.tU(Ry(i10, str))) {
            return ry.Ry(str, i10, deque);
        }
        return Ry(str, i10, deque);
    }

    private int Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque) {
        int i11;
        int i12 = 0;
        while (true) {
            i11 = i12 + i10;
            char Ry = Ry(i11, str);
            if (!com.bytedance.adsdk.Ry.tU.QlQ.Ry.tU(Ry) && !com.bytedance.adsdk.Ry.tU.QlQ.Ry.zJ(Ry) && '.' != Ry && '[' != Ry && ']' != Ry && '_' != Ry && '-' != Ry) {
                break;
            }
            i12++;
        }
        String substring = str.substring(i10, i11);
        if (com.bytedance.adsdk.Ry.tU.LbE.Ry.Ry(substring) != null) {
            deque.push(new com.bytedance.adsdk.Ry.tU.tU.Ry.ISU(substring));
        } else {
            deque.push(new kp(substring));
        }
        return i11;
    }
}
