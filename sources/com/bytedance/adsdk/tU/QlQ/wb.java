package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
import com.bytedance.adsdk.tU.zJ.tU.vv;
/* loaded from: classes.dex */
class wb {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.zJ.tU.vv Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        String str = null;
        vv.Ry ry = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar3 = null;
        boolean z10 = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals("e")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 109:
                    if (nextName.equals("m")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    tUVar2 = LbE.Ry(jsonReader, isu, false);
                    break;
                case 1:
                    ry = vv.Ry.Ry(jsonReader.nextInt());
                    break;
                case 2:
                    tUVar3 = LbE.Ry(jsonReader, isu, false);
                    break;
                case 3:
                    tUVar = LbE.Ry(jsonReader, isu, false);
                    break;
                case 4:
                    z10 = jsonReader.nextBoolean();
                    break;
                case 5:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.tU.zJ.tU.vv(str, ry, tUVar, tUVar2, tUVar3, z10);
    }
}
