package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class kV {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.zJ.tU.AC Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        String str = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.AC ac2 = null;
        boolean z10 = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 99:
                    if (nextName.equals("c")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3710:
                    if (nextName.equals("tr")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    tUVar = LbE.Ry(jsonReader, isu, false);
                    break;
                case 1:
                    tUVar2 = LbE.Ry(jsonReader, isu, false);
                    break;
                case 2:
                    z10 = jsonReader.nextBoolean();
                    break;
                case 3:
                    str = jsonReader.nextString();
                    break;
                case 4:
                    ac2 = zJ.Ry(jsonReader, isu);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.tU.zJ.tU.AC(str, tUVar, tUVar2, ac2, z10);
    }
}
