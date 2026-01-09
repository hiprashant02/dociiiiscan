package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
@Deprecated
/* loaded from: classes.dex */
public class SkuDetails {

    /* renamed from: a  reason: collision with root package name */
    private final String f8457a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f8458b;

    public String a() {
        return this.f8458b.optString("productId");
    }

    public String b() {
        return this.f8458b.optString("type");
    }

    public int c() {
        return this.f8458b.optInt("offer_type");
    }

    public String d() {
        return this.f8458b.optString("offer_id");
    }

    public String e() {
        String optString = this.f8458b.optString("offerIdToken");
        if (optString.isEmpty()) {
            return this.f8458b.optString("offer_id_token");
        }
        return optString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuDetails)) {
            return false;
        }
        return TextUtils.equals(this.f8457a, ((SkuDetails) obj).f8457a);
    }

    public final String f() {
        return this.f8458b.optString("packageName");
    }

    public String g() {
        return this.f8458b.optString("serializedDocid");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String h() {
        return this.f8458b.optString("skuDetailsToken");
    }

    public int hashCode() {
        return this.f8457a.hashCode();
    }

    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f8457a));
    }
}
