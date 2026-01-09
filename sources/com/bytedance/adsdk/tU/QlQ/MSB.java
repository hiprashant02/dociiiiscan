package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
import android.util.JsonToken;
/* loaded from: classes.dex */
public class MSB implements cD<com.bytedance.adsdk.tU.ISU.zJ> {
    public static final MSB Ry = new MSB();

    private MSB() {
    }

    @Override // com.bytedance.adsdk.tU.QlQ.cD
    /* renamed from: Ry */
    public com.bytedance.adsdk.tU.ISU.zJ tU(JsonReader jsonReader, float f10) {
        boolean z10;
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            jsonReader.beginArray();
        }
        float nextDouble = (float) jsonReader.nextDouble();
        float nextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z10) {
            jsonReader.endArray();
        }
        return new com.bytedance.adsdk.tU.ISU.zJ((nextDouble / 100.0f) * f10, (nextDouble2 / 100.0f) * f10);
    }
}
