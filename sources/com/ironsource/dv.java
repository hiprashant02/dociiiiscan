package com.ironsource;

import android.content.Context;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class dv {

    /* renamed from: a  reason: collision with root package name */
    private final String[] f24036a = cv.f23908a.a();

    /* renamed from: b  reason: collision with root package name */
    private final ie f24037b = new ie();

    public final JSONObject a() {
        JSONObject a10 = this.f24037b.a(this.f24036a);
        kotlin.jvm.internal.r.f(a10, "mGlobalDataReader.getDataByKeys(mTokenKeyList)");
        return a(a10);
    }

    public final JSONObject a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        JSONObject a10 = this.f24037b.a(context, this.f24036a);
        kotlin.jvm.internal.r.f(a10, "mGlobalDataReader.getDat…s(context, mTokenKeyList)");
        return a(a10);
    }

    private final JSONObject a(JSONObject jSONObject) {
        JSONObject b10 = je.b(jSONObject.optJSONObject(ge.f24559u));
        if (b10 != null) {
            jSONObject.put(ge.f24559u, b10);
        }
        return jSONObject;
    }
}
