package com.bytedance.adsdk.tU.QlQ;

import android.graphics.PointF;
import android.util.JsonReader;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class gM {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.zJ.tU.jOT Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        String str = null;
        com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.KN kn2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar = null;
        boolean z10 = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 112:
                    if (nextName.equals("p")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals("r")) {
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
                    yNVar = Ry.tU(jsonReader, isu);
                    break;
                case 1:
                    tUVar = LbE.Ry(jsonReader, isu);
                    break;
                case 2:
                    kn2 = LbE.zJ(jsonReader, isu);
                    break;
                case 3:
                    z10 = jsonReader.nextBoolean();
                    break;
                case 4:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.tU.zJ.tU.jOT(str, yNVar, kn2, tUVar, z10);
    }
}
