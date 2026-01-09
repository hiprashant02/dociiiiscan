package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
/* loaded from: classes.dex */
public class jOT {
    private com.bytedance.adsdk.tU.zJ.Ry.tU LbE;
    private com.bytedance.adsdk.tU.zJ.Ry.tU QlQ;
    private com.bytedance.adsdk.tU.zJ.Ry.Ry Ry;
    private com.bytedance.adsdk.tU.zJ.Ry.tU tU;
    private com.bytedance.adsdk.tU.zJ.Ry.tU zJ;

    private void tU(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        jsonReader.beginObject();
        String str = "";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("v")) {
                if (!nextName.equals("nm")) {
                    jsonReader.skipValue();
                } else {
                    str = jsonReader.nextString();
                }
            } else {
                str.hashCode();
                char c10 = 65535;
                switch (str.hashCode()) {
                    case 353103893:
                        if (str.equals("Distance")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case 397447147:
                        if (str.equals("Opacity")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case 1041377119:
                        if (str.equals("Direction")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case 1379387491:
                        if (str.equals("Shadow Color")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case 1383710113:
                        if (str.equals("Softness")) {
                            c10 = 4;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        this.LbE = LbE.Ry(jsonReader, isu);
                        continue;
                    case 1:
                        this.tU = LbE.Ry(jsonReader, isu, false);
                        continue;
                    case 2:
                        this.zJ = LbE.Ry(jsonReader, isu, false);
                        continue;
                    case 3:
                        this.Ry = LbE.ISU(jsonReader, isu);
                        continue;
                    case 4:
                        this.QlQ = LbE.Ry(jsonReader, isu);
                        continue;
                    default:
                        jsonReader.skipValue();
                        continue;
                }
            }
        }
        jsonReader.endObject();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BOt Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar3;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar4;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("ef")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    tU(jsonReader, isu);
                }
                jsonReader.endArray();
            }
        }
        com.bytedance.adsdk.tU.zJ.Ry.Ry ry = this.Ry;
        if (ry != null && (tUVar = this.tU) != null && (tUVar2 = this.zJ) != null && (tUVar3 = this.LbE) != null && (tUVar4 = this.QlQ) != null) {
            return new BOt(ry, tUVar, tUVar2, tUVar3, tUVar4);
        }
        return null;
    }
}
