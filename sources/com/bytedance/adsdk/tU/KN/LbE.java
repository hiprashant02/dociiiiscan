package com.bytedance.adsdk.tU.KN;
/* loaded from: classes.dex */
public class LbE {
    private float Ry;
    private int tU;

    public void Ry(float f10) {
        float f11 = this.Ry + f10;
        this.Ry = f11;
        int i10 = this.tU + 1;
        this.tU = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.Ry = f11 / 2.0f;
            this.tU = i10 / 2;
        }
    }
}
