package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
import dh.a;
/* loaded from: classes.dex */
public class tU {
    public static com.bytedance.adsdk.tU.zJ.Ry.jOT Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        jsonReader.beginObject();
        com.bytedance.adsdk.tU.zJ.Ry.jOT jot = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals(a.f41463a)) {
                jsonReader.skipValue();
            } else {
                jot = tU(jsonReader, isu);
            }
        }
        jsonReader.endObject();
        if (jot == null) {
            return new com.bytedance.adsdk.tU.zJ.Ry.jOT(null, null, null, null);
        }
        return jot;
    }

    private static com.bytedance.adsdk.tU.zJ.Ry.jOT tU(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        jsonReader.beginObject();
        com.bytedance.adsdk.tU.zJ.Ry.Ry ry = null;
        com.bytedance.adsdk.tU.zJ.Ry.Ry ry2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 116:
                    if (nextName.equals("t")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 3261:
                    if (nextName.equals("fc")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 3664:
                    if (nextName.equals("sc")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 3684:
                    if (nextName.equals("sw")) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    tUVar2 = LbE.Ry(jsonReader, isu);
                    break;
                case 1:
                    ry = LbE.ISU(jsonReader, isu);
                    break;
                case 2:
                    ry2 = LbE.ISU(jsonReader, isu);
                    break;
                case 3:
                    tUVar = LbE.Ry(jsonReader, isu);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.tU.zJ.Ry.jOT(ry, ry2, tUVar, tUVar2);
    }
}
