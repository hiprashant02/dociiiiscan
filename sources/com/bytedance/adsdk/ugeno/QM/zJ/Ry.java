package com.bytedance.adsdk.ugeno.QM.zJ;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.QM.LbE.zJ;
/* loaded from: classes.dex */
public abstract class Ry extends zJ {
    private int LbE;

    public Ry(Context context) {
        super(context);
        this.LbE = -16777216;
    }

    private String QM(String str) {
        String ISU = ISU(str);
        if (TextUtils.isEmpty(ISU)) {
            return "";
        }
        return "local://".concat(String.valueOf(ISU));
    }

    public abstract String ISU(String str);

    @Override // com.bytedance.adsdk.ugeno.QM.LbE.zJ, com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        super.Ry(str, str2);
        str.hashCode();
        if (str.equals("textColor")) {
            this.LbE = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.QM.LbE.zJ, com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        ((zJ) this).Ry = QM(((zJ) this).Ry);
        super.tU();
        ((com.bytedance.adsdk.ugeno.QM.LbE.Ry) this.jC).setColorFilter(this.LbE);
        ((com.bytedance.adsdk.ugeno.QM.LbE.Ry) this.jC).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }
}
