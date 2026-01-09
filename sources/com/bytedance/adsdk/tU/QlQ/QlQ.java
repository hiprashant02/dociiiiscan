package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
/* loaded from: classes.dex */
class QlQ {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.zJ.tU.Ry Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        com.bytedance.adsdk.tU.zJ.tU.Ry ry = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("ef")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.tU.zJ.tU.Ry tU = tU(jsonReader, isu);
                    if (tU != null) {
                        ry = tU;
                    }
                }
                jsonReader.endArray();
            }
        }
        return ry;
    }

    private static com.bytedance.adsdk.tU.zJ.tU.Ry tU(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        jsonReader.beginObject();
        com.bytedance.adsdk.tU.zJ.tU.Ry ry = null;
        while (true) {
            boolean z10 = false;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.hashCode();
                if (!nextName.equals("v")) {
                    if (!nextName.equals("ty")) {
                        jsonReader.skipValue();
                    } else if (jsonReader.nextInt() == 0) {
                        z10 = true;
                    }
                } else if (z10) {
                    ry = new com.bytedance.adsdk.tU.zJ.tU.Ry(LbE.Ry(jsonReader, isu));
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            return ry;
        }
    }
}
