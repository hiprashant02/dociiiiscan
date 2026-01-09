package com.bytedance.adsdk.tU.zJ.Ry;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class zJ extends fzd<com.bytedance.adsdk.tU.zJ.tU.LbE, com.bytedance.adsdk.tU.zJ.tU.LbE> {
    public zJ(List<com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE>> list) {
        super(Ry(list));
    }

    private static List<com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE>> Ry(List<com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE>> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.set(i10, Ry(list.get(i10)));
        }
        return list;
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.fzd, com.bytedance.adsdk.tU.zJ.Ry.yN
    public /* bridge */ /* synthetic */ boolean tU() {
        return super.tU();
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.fzd
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.fzd, com.bytedance.adsdk.tU.zJ.Ry.yN
    public /* bridge */ /* synthetic */ List zJ() {
        return super.zJ();
    }

    private static com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE> Ry(com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE> ry) {
        com.bytedance.adsdk.tU.zJ.tU.LbE lbE = ry.Ry;
        com.bytedance.adsdk.tU.zJ.tU.LbE lbE2 = ry.tU;
        if (lbE == null || lbE2 == null || lbE.Ry().length == lbE2.Ry().length) {
            return ry;
        }
        float[] Ry = Ry(lbE.Ry(), lbE2.Ry());
        return ry.Ry(lbE.Ry(Ry), lbE2.Ry(Ry));
    }

    static float[] Ry(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f10 = Float.NaN;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr3[i11];
            if (f11 != f10) {
                fArr3[i10] = f11;
                i10++;
                f10 = fArr3[i11];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i10);
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public com.bytedance.adsdk.tU.Ry.tU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE, com.bytedance.adsdk.tU.zJ.tU.LbE> Ry() {
        return new com.bytedance.adsdk.tU.Ry.tU.QlQ(this.Ry);
    }
}
