package com.bytedance.adsdk.tU.QlQ;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class Ry {
    public static com.bytedance.adsdk.tU.zJ.Ry.QlQ Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(utO.Ry(jsonReader, isu));
            }
            jsonReader.endArray();
            eJ.Ry(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.tU.ISU.Ry(vv.tU(jsonReader, com.bytedance.adsdk.tU.KN.KN.Ry())));
        }
        return new com.bytedance.adsdk.tU.zJ.Ry.QlQ(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> tU(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        jsonReader.beginObject();
        com.bytedance.adsdk.tU.zJ.Ry.QlQ qlQ = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2 = null;
        boolean z10 = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 107:
                    if (nextName.equals("k")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 120:
                    if (nextName.equals("x")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 121:
                    if (nextName.equals("y")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    qlQ = Ry(jsonReader, isu);
                    continue;
                case 1:
                    if (jsonReader.peek() == JsonToken.STRING) {
                        z10 = true;
                        break;
                    } else {
                        tUVar = LbE.Ry(jsonReader, isu);
                        continue;
                    }
                case 2:
                    if (jsonReader.peek() != JsonToken.STRING) {
                        tUVar2 = LbE.Ry(jsonReader, isu);
                        continue;
                    } else {
                        z10 = true;
                        break;
                    }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (z10) {
            isu.Ry("Lottie doesn't support expressions.");
        }
        if (qlQ != null) {
            return qlQ;
        }
        return new com.bytedance.adsdk.tU.zJ.Ry.QM(tUVar, tUVar2);
    }
}
