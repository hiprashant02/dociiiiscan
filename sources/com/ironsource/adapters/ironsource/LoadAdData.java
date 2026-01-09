package com.ironsource.adapters.ironsource;

import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class LoadAdData {
    private final JSONObject localAdData;

    public LoadAdData() {
        this(null, 1, null);
    }

    public final String adUnitId() {
        boolean z10;
        String it2 = this.localAdData.optString("adUnitId");
        r.f(it2, "it");
        if (it2.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return null;
        }
        return it2;
    }

    public final boolean isMultipleAdObjectsFlow() {
        return this.localAdData.optBoolean("isMultipleAdUnits", false);
    }

    public LoadAdData(JSONObject jSONObject) {
        this.localAdData = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public /* synthetic */ LoadAdData(JSONObject jSONObject, int i10, j jVar) {
        this((i10 & 1) != 0 ? null : jSONObject);
    }
}
