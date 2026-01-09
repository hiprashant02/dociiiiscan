package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public class Purchase {

    /* renamed from: a  reason: collision with root package name */
    private final String f8454a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8455b;

    /* renamed from: c  reason: collision with root package name */
    private final JSONObject f8456c;

    public Purchase(String str, String str2) {
        this.f8454a = str;
        this.f8455b = str2;
        this.f8456c = new JSONObject(str);
    }

    private final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        if (this.f8456c.has("productIds")) {
            JSONArray optJSONArray = this.f8456c.optJSONArray("productIds");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.optString(i10));
                }
            }
        } else if (this.f8456c.has("productId")) {
            arrayList.add(this.f8456c.optString("productId"));
        }
        return arrayList;
    }

    public String a() {
        return this.f8454a;
    }

    public List<String> b() {
        return h();
    }

    public int c() {
        if (this.f8456c.optInt("purchaseState", 1) != 4) {
            return 1;
        }
        return 2;
    }

    public String d() {
        JSONObject jSONObject = this.f8456c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public String e() {
        return this.f8455b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        if (TextUtils.equals(this.f8454a, purchase.a()) && TextUtils.equals(this.f8455b, purchase.e())) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.f8456c.optBoolean("acknowledged", true);
    }

    public boolean g() {
        return this.f8456c.optBoolean("autoRenewing");
    }

    public int hashCode() {
        return this.f8454a.hashCode();
    }

    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f8454a));
    }
}
