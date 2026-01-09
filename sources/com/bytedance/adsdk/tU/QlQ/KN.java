package com.bytedance.adsdk.tU.QlQ;

import android.graphics.PointF;
import android.util.JsonReader;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class KN {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.zJ.tU.tU Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu, int i10) {
        boolean z10;
        if (i10 == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        boolean z12 = false;
        String str = null;
        com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.KN kn2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 100:
                    if (nextName.equals("d")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 112:
                    if (nextName.equals("p")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    if (jsonReader.nextInt() == 3) {
                        z11 = true;
                        break;
                    } else {
                        z11 = false;
                        break;
                    }
                case 1:
                    yNVar = Ry.tU(jsonReader, isu);
                    break;
                case 2:
                    kn2 = LbE.zJ(jsonReader, isu);
                    break;
                case 3:
                    z12 = jsonReader.nextBoolean();
                    break;
                case 4:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.tU.zJ.tU.tU(str, yNVar, kn2, z11, z12);
    }
}
