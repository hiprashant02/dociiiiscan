package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
/* loaded from: classes.dex */
public class ACI implements cD<Integer> {
    public static final ACI Ry = new ACI();

    private ACI() {
    }

    @Override // com.bytedance.adsdk.tU.QlQ.cD
    /* renamed from: Ry */
    public Integer tU(JsonReader jsonReader, float f10) {
        return Integer.valueOf(Math.round(vv.tU(jsonReader) * f10));
    }
}
