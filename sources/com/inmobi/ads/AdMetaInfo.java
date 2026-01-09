package com.inmobi.ads;

import com.inmobi.media.C1136x0;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class AdMetaInfo {

    /* renamed from: a  reason: collision with root package name */
    public final String f21214a;

    /* renamed from: b  reason: collision with root package name */
    public final JSONObject f21215b;

    public AdMetaInfo(String creativeID, JSONObject jSONObject) {
        r.g(creativeID, "creativeID");
        this.f21214a = creativeID;
        this.f21215b = jSONObject;
    }

    public final double getBid() {
        JSONObject jSONObject = this.f21215b;
        if (jSONObject != null) {
            return jSONObject.optDouble(C1136x0.BUYER_PRICE);
        }
        return 0.0d;
    }

    public final JSONObject getBidInfo() {
        JSONObject jSONObject = this.f21215b;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public final String getBidKeyword() {
        JSONObject jSONObject = this.f21215b;
        if (jSONObject != null) {
            return jSONObject.optString("bidKeyword");
        }
        return null;
    }

    public final String getCreativeID() {
        return this.f21214a;
    }
}
