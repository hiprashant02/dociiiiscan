package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class hq {

    /* renamed from: a  reason: collision with root package name */
    private final String f24708a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f24709b;

    public hq(JSONObject features, String nameKey, String amountKey) {
        String str;
        kotlin.jvm.internal.r.g(features, "features");
        kotlin.jvm.internal.r.g(nameKey, "nameKey");
        kotlin.jvm.internal.r.g(amountKey, "amountKey");
        if (features.has(nameKey)) {
            str = features.getString(nameKey);
        } else {
            str = null;
        }
        this.f24708a = str;
        this.f24709b = features.has(amountKey) ? Integer.valueOf(features.getInt(amountKey)) : null;
    }

    public final Integer a() {
        return this.f24709b;
    }

    public final String b() {
        return this.f24708a;
    }
}
