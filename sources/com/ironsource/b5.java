package com.ironsource;

import com.ironsource.ge;
import java.util.ArrayList;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class b5 {

    /* renamed from: a  reason: collision with root package name */
    private final ge.a f23472a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<String> f23473b = new ArrayList<>(new z4().a());

    /* renamed from: c  reason: collision with root package name */
    private final ie f23474c = new ie();

    public b5(ge.a aVar) {
        this.f23472a = aVar;
    }

    public final JSONObject a() {
        ge.a aVar = this.f23472a;
        JSONObject a10 = aVar != null ? this.f23474c.a(this.f23473b, aVar) : null;
        if (a10 == null) {
            a10 = this.f23474c.a(this.f23473b);
            kotlin.jvm.internal.r.f(a10, "mGlobalDataReader.getDataByKeys(mAuctionKeyList)");
        }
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
