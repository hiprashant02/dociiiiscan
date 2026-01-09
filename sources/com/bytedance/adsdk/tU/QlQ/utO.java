package com.bytedance.adsdk.tU.QlQ;

import android.util.JsonReader;
import android.util.JsonToken;
/* loaded from: classes.dex */
class utO {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.Ry.tU.QM Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        boolean z10;
        if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new com.bytedance.adsdk.tU.Ry.tU.QM(isu, ri.Ry(jsonReader, isu, com.bytedance.adsdk.tU.KN.KN.Ry(), VgX.Ry, z10, false));
    }
}
