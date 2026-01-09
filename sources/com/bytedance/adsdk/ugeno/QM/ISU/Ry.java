package com.bytedance.adsdk.ugeno.QM.ISU;

import android.content.Context;
/* loaded from: classes.dex */
public abstract class Ry extends com.bytedance.adsdk.ugeno.tU.Ry<com.bytedance.adsdk.ugeno.QM.tU.Ry> {
    public Ry(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        super.Ry(str, str2);
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -411339735:
                if (str.equals("onVideoProgress")) {
                    c10 = 0;
                    break;
                }
                break;
            case 1139576207:
                if (str.equals("onVideoFinish")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1302043440:
                if (str.equals("onVideoPlay")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1479592233:
                if (str.equals("onVideoResume")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1708332410:
                if (str.equals("onVideoPause")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                tU(str, str2);
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry, com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
    }
}
