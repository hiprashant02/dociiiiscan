package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class tr {

    /* renamed from: a  reason: collision with root package name */
    private final ms f27839a;

    /* renamed from: b  reason: collision with root package name */
    private final aq f27840b;

    /* renamed from: c  reason: collision with root package name */
    private final cq f27841c;

    /* renamed from: d  reason: collision with root package name */
    private final t8 f27842d;

    /* renamed from: e  reason: collision with root package name */
    private final mc f27843e;

    public tr(ms fullResponse) {
        kotlin.jvm.internal.r.g(fullResponse, "fullResponse");
        this.f27839a = fullResponse;
        JSONObject optJSONObject = fullResponse.i().optJSONObject(ur.f27972a);
        this.f27840b = new aq(optJSONObject == null ? new JSONObject() : optJSONObject);
        JSONObject optJSONObject2 = fullResponse.i().optJSONObject(ur.f27973b);
        this.f27841c = new cq(optJSONObject2 == null ? new JSONObject() : optJSONObject2);
        JSONObject optJSONObject3 = fullResponse.i().optJSONObject("configurations");
        this.f27842d = new t8(optJSONObject3 == null ? new JSONObject() : optJSONObject3);
        JSONObject optJSONObject4 = fullResponse.i().optJSONObject(ur.f27975d);
        this.f27843e = new mc(optJSONObject4 == null ? new JSONObject() : optJSONObject4);
    }

    public final t8 a() {
        return this.f27842d;
    }

    public final mc b() {
        return this.f27843e;
    }

    public final ms c() {
        return this.f27839a;
    }

    public final aq d() {
        return this.f27840b;
    }

    public final cq e() {
        return this.f27841c;
    }
}
