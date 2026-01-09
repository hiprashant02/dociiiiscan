package com.bytedance.adsdk.Ry.tU.zJ.Ry;

import com.bytedance.adsdk.Ry.tU.tU.Ry.kj;
import java.util.Deque;
/* loaded from: classes.dex */
public class ISU extends KN {
    private boolean Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque) {
        if ('-' == Ry(i10, str)) {
            if (deque.peek() == null || com.bytedance.adsdk.Ry.tU.LbE.zJ.Ry(deque.peek().Ry())) {
                if (com.bytedance.adsdk.Ry.tU.QlQ.Ry.zJ(Ry(i10 + 1, str))) {
                    return true;
                }
                throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i10));
            }
            return false;
        }
        return com.bytedance.adsdk.Ry.tU.QlQ.Ry.zJ(Ry(i10, str));
    }

    @Override // com.bytedance.adsdk.Ry.tU.zJ.Ry.KN
    public int Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque, com.bytedance.adsdk.Ry.tU.zJ.Ry ry) {
        char Ry;
        if (!Ry(str, i10, deque)) {
            return ry.Ry(str, i10, deque);
        }
        int i11 = Ry(i10, str) == '-' ? i10 + 1 : i10;
        boolean z10 = false;
        while (true) {
            Ry = Ry(i11, str);
            if (com.bytedance.adsdk.Ry.tU.QlQ.Ry.zJ(Ry) || (!z10 && Ry == '.')) {
                i11++;
                if (Ry == '.') {
                    z10 = true;
                }
            }
        }
        if (Ry != '.') {
            deque.push(new kj(str.substring(i10, i11)));
            return i11;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i10, i11));
    }
}
