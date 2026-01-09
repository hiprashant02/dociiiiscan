package com.bytedance.adsdk.Ry.tU.zJ.Ry;

import java.util.Deque;
/* loaded from: classes.dex */
public abstract class KN {
    /* JADX INFO: Access modifiers changed from: protected */
    public char Ry(int i10, String str) {
        if (i10 >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i10);
    }

    public abstract int Ry(String str, int i10, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque, com.bytedance.adsdk.Ry.tU.zJ.Ry ry);

    /* JADX INFO: Access modifiers changed from: protected */
    public int tU(int i10, String str) {
        while (com.bytedance.adsdk.Ry.tU.QlQ.Ry.Ry(Ry(i10, str))) {
            i10++;
        }
        return i10;
    }
}
