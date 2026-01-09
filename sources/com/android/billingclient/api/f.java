package com.android.billingclient.api;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxItem;
import com.google.android.gms.internal.play_billing.zzai;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final String f8532a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f8533b;

    /* renamed from: c  reason: collision with root package name */
    private final String f8534c;

    /* renamed from: d  reason: collision with root package name */
    private final String f8535d;

    /* renamed from: e  reason: collision with root package name */
    private final String f8536e;

    /* renamed from: f  reason: collision with root package name */
    private final String f8537f;

    /* renamed from: g  reason: collision with root package name */
    private final String f8538g;

    /* renamed from: h  reason: collision with root package name */
    private final String f8539h;

    /* renamed from: i  reason: collision with root package name */
    private final String f8540i;

    /* renamed from: j  reason: collision with root package name */
    private final String f8541j;

    /* renamed from: k  reason: collision with root package name */
    private final String f8542k;

    /* renamed from: l  reason: collision with root package name */
    private final List f8543l;

    /* renamed from: m  reason: collision with root package name */
    private final List f8544m;

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f8545a;

        /* renamed from: b  reason: collision with root package name */
        private final int f8546b;

        a(JSONObject jSONObject) {
            this.f8545a = jSONObject.getInt("commitmentPaymentsCount");
            this.f8546b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }
    }

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f8547a;

        /* renamed from: b  reason: collision with root package name */
        private final long f8548b;

        /* renamed from: c  reason: collision with root package name */
        private final String f8549c;

        /* renamed from: d  reason: collision with root package name */
        private final String f8550d;

        /* renamed from: e  reason: collision with root package name */
        private final String f8551e;

        /* renamed from: f  reason: collision with root package name */
        private final String f8552f;

        /* renamed from: g  reason: collision with root package name */
        private final zzai f8553g;

        /* renamed from: h  reason: collision with root package name */
        private final Long f8554h;

        /* renamed from: i  reason: collision with root package name */
        private final x f8555i;

        /* renamed from: j  reason: collision with root package name */
        private final b0 f8556j;

        /* renamed from: k  reason: collision with root package name */
        private final y f8557k;

        /* renamed from: l  reason: collision with root package name */
        private final z f8558l;

        /* renamed from: m  reason: collision with root package name */
        private final a0 f8559m;

        b(JSONObject jSONObject) {
            Long l10;
            x xVar;
            b0 b0Var;
            y yVar;
            z zVar;
            this.f8547a = jSONObject.optString("formattedPrice");
            this.f8548b = jSONObject.optLong("priceAmountMicros");
            this.f8549c = jSONObject.optString("priceCurrencyCode");
            String optString = jSONObject.optString("offerIdToken");
            this.f8550d = true == optString.isEmpty() ? null : optString;
            String optString2 = jSONObject.optString("offerId");
            this.f8551e = true == optString2.isEmpty() ? null : optString2;
            String optString3 = jSONObject.optString("purchaseOptionId");
            this.f8552f = true == optString3.isEmpty() ? null : optString3;
            jSONObject.optInt("offerType");
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.getString(i10));
                }
            }
            this.f8553g = zzai.zzj(arrayList);
            if (jSONObject.has("fullPriceMicros")) {
                l10 = Long.valueOf(jSONObject.optLong("fullPriceMicros"));
            } else {
                l10 = null;
            }
            this.f8554h = l10;
            JSONObject optJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            if (optJSONObject == null) {
                xVar = null;
            } else {
                xVar = new x(optJSONObject);
            }
            this.f8555i = xVar;
            JSONObject optJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            if (optJSONObject2 == null) {
                b0Var = null;
            } else {
                b0Var = new b0(optJSONObject2);
            }
            this.f8556j = b0Var;
            JSONObject optJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            if (optJSONObject3 == null) {
                yVar = null;
            } else {
                yVar = new y(optJSONObject3);
            }
            this.f8557k = yVar;
            JSONObject optJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (optJSONObject4 == null) {
                zVar = null;
            } else {
                zVar = new z(optJSONObject4);
            }
            this.f8558l = zVar;
            JSONObject optJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f8559m = optJSONObject5 != null ? new a0(optJSONObject5) : null;
        }

        public String a() {
            return this.f8547a;
        }

        public long b() {
            return this.f8548b;
        }

        public final String c() {
            return this.f8550d;
        }
    }

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f8560a;

        /* renamed from: b  reason: collision with root package name */
        private final long f8561b;

        /* renamed from: c  reason: collision with root package name */
        private final String f8562c;

        /* renamed from: d  reason: collision with root package name */
        private final String f8563d;

        /* renamed from: e  reason: collision with root package name */
        private final int f8564e;

        /* renamed from: f  reason: collision with root package name */
        private final int f8565f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(JSONObject jSONObject) {
            this.f8563d = jSONObject.optString("billingPeriod");
            this.f8562c = jSONObject.optString("priceCurrencyCode");
            this.f8560a = jSONObject.optString("formattedPrice");
            this.f8561b = jSONObject.optLong("priceAmountMicros");
            this.f8565f = jSONObject.optInt("recurrenceMode");
            this.f8564e = jSONObject.optInt("billingCycleCount");
        }

        public String a() {
            return this.f8563d;
        }

        public String b() {
            return this.f8560a;
        }

        public long c() {
            return this.f8561b;
        }
    }

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final List f8566a;

        d(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                    if (optJSONObject != null) {
                        arrayList.add(new c(optJSONObject));
                    }
                }
            }
            this.f8566a = arrayList;
        }

        public List<c> a() {
            return this.f8566a;
        }
    }

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        private final String f8567a;

        /* renamed from: b  reason: collision with root package name */
        private final String f8568b;

        /* renamed from: c  reason: collision with root package name */
        private final String f8569c;

        /* renamed from: d  reason: collision with root package name */
        private final d f8570d;

        /* renamed from: e  reason: collision with root package name */
        private final List f8571e;

        /* renamed from: f  reason: collision with root package name */
        private final a f8572f;

        /* renamed from: g  reason: collision with root package name */
        private final c0 f8573g;

        e(JSONObject jSONObject) {
            a aVar;
            this.f8567a = jSONObject.optString("basePlanId");
            String optString = jSONObject.optString("offerId");
            this.f8568b = true == optString.isEmpty() ? null : optString;
            this.f8569c = jSONObject.getString("offerIdToken");
            this.f8570d = new d(jSONObject.getJSONArray("pricingPhases"));
            JSONObject optJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            if (optJSONObject == null) {
                aVar = null;
            } else {
                aVar = new a(optJSONObject);
            }
            this.f8572f = aVar;
            JSONObject optJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            this.f8573g = optJSONObject2 != null ? new c0(optJSONObject2) : null;
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.getString(i10));
                }
            }
            this.f8571e = arrayList;
        }

        public List<String> a() {
            return this.f8571e;
        }

        public String b() {
            return this.f8569c;
        }

        public d c() {
            return this.f8570d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(String str) {
        ArrayList arrayList;
        this.f8532a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f8533b = jSONObject;
        String optString = jSONObject.optString("productId");
        this.f8534c = optString;
        String optString2 = jSONObject.optString("type");
        this.f8535d = optString2;
        if (!TextUtils.isEmpty(optString)) {
            if (!TextUtils.isEmpty(optString2)) {
                this.f8536e = jSONObject.optString(b9.h.D0);
                this.f8537f = jSONObject.optString("name");
                this.f8538g = jSONObject.optString(BoxItem.FIELD_DESCRIPTION);
                this.f8540i = jSONObject.optString("packageDisplayName");
                this.f8541j = jSONObject.optString("iconUrl");
                this.f8539h = jSONObject.optString("skuDetailsToken");
                this.f8542k = jSONObject.optString("serializedDocid");
                JSONArray optJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
                if (optJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                        arrayList2.add(new e(optJSONArray.getJSONObject(i10)));
                    }
                    this.f8543l = arrayList2;
                } else {
                    if (!optString2.equals("subs") && !optString2.equals("play_pass_subs")) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                    }
                    this.f8543l = arrayList;
                }
                JSONObject optJSONObject = this.f8533b.optJSONObject("oneTimePurchaseOfferDetails");
                JSONArray optJSONArray2 = this.f8533b.optJSONArray("oneTimePurchaseOfferDetailsList");
                ArrayList arrayList3 = new ArrayList();
                if (optJSONArray2 != null) {
                    for (int i11 = 0; i11 < optJSONArray2.length(); i11++) {
                        arrayList3.add(new b(optJSONArray2.getJSONObject(i11)));
                    }
                    this.f8544m = arrayList3;
                    return;
                } else if (optJSONObject != null) {
                    arrayList3.add(new b(optJSONObject));
                    this.f8544m = arrayList3;
                    return;
                } else {
                    this.f8544m = null;
                    return;
                }
            }
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        throw new IllegalArgumentException("Product id cannot be empty.");
    }

    public b a() {
        List list = this.f8544m;
        if (list != null && !list.isEmpty()) {
            return (b) this.f8544m.get(0);
        }
        return null;
    }

    public String b() {
        return this.f8534c;
    }

    public String c() {
        return this.f8535d;
    }

    public List<e> d() {
        return this.f8543l;
    }

    public final String e() {
        return this.f8533b.optString("packageName");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        return TextUtils.equals(this.f8532a, ((f) obj).f8532a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String f() {
        return this.f8539h;
    }

    public String g() {
        return this.f8542k;
    }

    public int hashCode() {
        return this.f8532a.hashCode();
    }

    public String toString() {
        List list = this.f8543l;
        String obj = this.f8533b.toString();
        String valueOf = String.valueOf(list);
        return "ProductDetails{jsonString='" + this.f8532a + "', parsedJson=" + obj + ", productId='" + this.f8534c + "', productType='" + this.f8535d + "', title='" + this.f8536e + "', productDetailsToken='" + this.f8539h + "', subscriptionOfferDetails=" + valueOf + "}";
    }
}
