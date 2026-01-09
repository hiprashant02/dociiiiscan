package com.android.billingclient.api;

import org.json.JSONObject;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f8464a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8465b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(JSONObject jSONObject) {
        this.f8464a = jSONObject.getString("rentalPeriod");
        String optString = jSONObject.optString("rentalExpirationPeriod");
        this.f8465b = true == optString.isEmpty() ? null : optString;
    }
}
