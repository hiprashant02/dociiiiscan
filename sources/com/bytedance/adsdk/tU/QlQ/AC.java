package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
/* loaded from: classes.dex */
public class AC implements cD<Float> {
    public static final AC Ry = new AC();

    private AC() {
    }

    @Override // com.bytedance.adsdk.tU.QlQ.cD
    /* renamed from: Ry */
    public Float tU(JsonReader jsonReader, float f10) {
        return Float.valueOf(vv.tU(jsonReader) * f10);
    }
}
