package com.bytedance.adsdk.tU.zJ.tU;

import java.util.Arrays;
/* loaded from: classes.dex */
public class LbE {
    private final float[] Ry;
    private final int[] tU;

    public LbE(float[] fArr, int[] iArr) {
        this.Ry = fArr;
        this.tU = iArr;
    }

    public float[] Ry() {
        return this.Ry;
    }

    public int[] tU() {
        return this.tU;
    }

    public int zJ() {
        return this.tU.length;
    }

    public void Ry(LbE lbE, LbE lbE2, float f10) {
        if (lbE.tU.length == lbE2.tU.length) {
            for (int i10 = 0; i10 < lbE.tU.length; i10++) {
                this.Ry[i10] = com.bytedance.adsdk.tU.KN.QlQ.Ry(lbE.Ry[i10], lbE2.Ry[i10], f10);
                this.tU[i10] = com.bytedance.adsdk.tU.KN.tU.Ry(f10, lbE.tU[i10], lbE2.tU[i10]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + lbE.tU.length + " vs " + lbE2.tU.length + ")");
    }

    public LbE Ry(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = Ry(fArr[i10]);
        }
        return new LbE(fArr, iArr);
    }

    private int Ry(float f10) {
        int binarySearch = Arrays.binarySearch(this.Ry, f10);
        if (binarySearch >= 0) {
            return this.tU[binarySearch];
        }
        int i10 = -(binarySearch + 1);
        if (i10 == 0) {
            return this.tU[0];
        }
        int[] iArr = this.tU;
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.Ry;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return com.bytedance.adsdk.tU.KN.tU.Ry((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }
}
