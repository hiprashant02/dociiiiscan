package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.ri;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public interface vv<T> {

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(int i10, String str);

        void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar);
    }

    /* loaded from: classes.dex */
    public interface tU {
        void Ry(int i10, String str);

        void Ry(ri.tU tUVar);
    }

    com.bytedance.sdk.component.adexpress.Ry.zJ.Ry Ry();

    com.bytedance.sdk.openadsdk.LbE.QlQ Ry(JSONObject jSONObject, String str, boolean z10);

    JSONObject Ry(JSONObject jSONObject);

    void Ry(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.eJ eJVar, int i10, Ry ry);

    void Ry(String str);

    void Ry(String str, List<FilterWord> list, String str2, String str3, String str4);

    void Ry(JSONObject jSONObject, tU tUVar);

    void Ry(JSONObject jSONObject, String str);

    com.bytedance.sdk.openadsdk.LbE.QlQ tU(JSONObject jSONObject);
}
