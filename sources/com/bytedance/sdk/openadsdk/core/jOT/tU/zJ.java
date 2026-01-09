package com.bytedance.sdk.openadsdk.core.jOT.tU;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class zJ extends com.bytedance.adsdk.ugeno.tU.zJ<com.bytedance.sdk.openadsdk.core.widget.QlQ> {
    protected String Ry;
    protected ImageView.ScaleType tU;

    public zJ(Context context) {
        super(context);
        this.tU = ImageView.ScaleType.FIT_CENTER;
    }

    private ImageView.ScaleType ISU(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    c10 = 1;
                    break;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    c10 = 2;
                    break;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    c10 = 3;
                    break;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    c10 = 4;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
                return ImageView.ScaleType.FIT_XY;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private void zJ() {
        if (TextUtils.isEmpty(this.Ry)) {
            return;
        }
        if (this.Ry.startsWith("local://")) {
            ((com.bytedance.sdk.openadsdk.core.widget.QlQ) this.jC).Ry(com.bytedance.adsdk.ugeno.ISU.LbE.Ry(this.QlQ, this.Ry.replace("local://", "")), false);
            return;
        }
        com.bytedance.adsdk.ugeno.LbE.Ry().tU().Ry(this.AC, this.Ry, (ImageView) this.jC);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    /* renamed from: Ry */
    public com.bytedance.sdk.openadsdk.core.widget.QlQ LbE() {
        com.bytedance.sdk.openadsdk.core.widget.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.widget.QlQ(this.QlQ);
        this.jC = qlQ;
        return qlQ;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
        zJ();
        ((com.bytedance.sdk.openadsdk.core.widget.QlQ) this.jC).setScaleType(this.tU);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        super.Ry(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        if (str.equals("scaleType")) {
            this.tU = ISU(str2);
        } else if (str.equals("src")) {
            this.Ry = str2;
        }
    }
}
