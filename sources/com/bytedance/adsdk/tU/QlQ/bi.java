package com.bytedance.adsdk.tU.QlQ;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
/* loaded from: classes.dex */
public class bi implements cD<PointF> {
    public static final bi Ry = new bi();

    private bi() {
    }

    @Override // com.bytedance.adsdk.tU.QlQ.cD
    /* renamed from: Ry */
    public PointF tU(JsonReader jsonReader, float f10) {
        JsonToken peek = jsonReader.peek();
        if (peek == JsonToken.BEGIN_ARRAY) {
            return vv.tU(jsonReader, f10);
        }
        if (peek == JsonToken.BEGIN_OBJECT) {
            return vv.tU(jsonReader, f10);
        }
        if (peek == JsonToken.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f10, ((float) jsonReader.nextDouble()) * f10);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(String.valueOf(peek)));
    }
}
