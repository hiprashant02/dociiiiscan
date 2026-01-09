package com.android.billingclient.api;

import com.android.billingclient.api.f;
import com.box.androidsdk.content.models.BoxItem;
import com.ironsource.b9;
import org.json.JSONObject;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f8516a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8517b;

    /* renamed from: c  reason: collision with root package name */
    private final String f8518c;

    /* renamed from: d  reason: collision with root package name */
    private final String f8519d;

    /* renamed from: e  reason: collision with root package name */
    private final String f8520e;

    /* renamed from: f  reason: collision with root package name */
    private final f.c f8521f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0(JSONObject jSONObject) {
        f.c cVar;
        this.f8516a = jSONObject.getString("productId");
        this.f8517b = jSONObject.optString(b9.h.D0);
        this.f8518c = jSONObject.optString("name");
        this.f8519d = jSONObject.optString(BoxItem.FIELD_DESCRIPTION);
        this.f8520e = jSONObject.optString("basePlanId");
        JSONObject optJSONObject = jSONObject.optJSONObject("pricingPhase");
        if (optJSONObject == null) {
            cVar = null;
        } else {
            cVar = new f.c(optJSONObject);
        }
        this.f8521f = cVar;
    }
}
