package com.bytedance.sdk.component.KN.Ry.LbE.tU;
/* loaded from: classes.dex */
public class Ry {
    private int Ry;
    private int tU;

    Ry(int i10, int i11, long j10) {
        if (i11 >= i10) {
            this.Ry = i10;
            this.tU = i11;
            return;
        }
        throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
    }

    public static Ry LbE() {
        return new Ry(1, 100, -1L);
    }

    public static Ry QlQ() {
        return new Ry(3, 100, 172800000L);
    }

    public static Ry zJ() {
        return new Ry(1, 100, 172800000L);
    }

    public int Ry() {
        return this.Ry;
    }

    public int tU() {
        return this.tU;
    }
}
