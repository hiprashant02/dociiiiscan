package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
import android.util.JsonToken;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
class eJ {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> List<com.bytedance.adsdk.tU.ISU.Ry<T>> Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu, float f10, cD<T> cDVar, boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            isu.Ry("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(ri.Ry(jsonReader, isu, f10, cDVar, false, z10));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(ri.Ry(jsonReader, isu, f10, cDVar, true, z10));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(ri.Ry(jsonReader, isu, f10, cDVar, false, z10));
            }
        }
        jsonReader.endObject();
        Ry(arrayList);
        return arrayList;
    }

    public static <T> void Ry(List<? extends com.bytedance.adsdk.tU.ISU.Ry<T>> list) {
        int i10;
        T t10;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            com.bytedance.adsdk.tU.ISU.Ry<T> ry = list.get(i11);
            i11++;
            com.bytedance.adsdk.tU.ISU.Ry<T> ry2 = list.get(i11);
            ry.ISU = Float.valueOf(ry2.KN);
            if (ry.tU == null && (t10 = ry2.Ry) != null) {
                ry.tU = t10;
                if (ry instanceof com.bytedance.adsdk.tU.Ry.tU.QM) {
                    ((com.bytedance.adsdk.tU.Ry.tU.QM) ry).Ry();
                }
            }
        }
        com.bytedance.adsdk.tU.ISU.Ry<T> ry3 = list.get(i10);
        if ((ry3.Ry == null || ry3.tU == null) && list.size() > 1) {
            list.remove(ry3);
        }
    }
}
