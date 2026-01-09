package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class mc {

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f25341a;

    public mc(JSONObject jSONObject) {
        this.f25341a = jSONObject;
    }

    public final Boolean a(String key) {
        Object obj;
        kotlin.jvm.internal.r.g(key, "key");
        JSONObject jSONObject = this.f25341a;
        if (jSONObject != null) {
            obj = jSONObject.opt(key);
        } else {
            obj = null;
        }
        if (!(obj instanceof Boolean)) {
            return null;
        }
        return (Boolean) obj;
    }

    public final Integer b(String key) {
        Object obj;
        kotlin.jvm.internal.r.g(key, "key");
        JSONObject jSONObject = this.f25341a;
        if (jSONObject != null) {
            obj = jSONObject.opt(key);
        } else {
            obj = null;
        }
        if (!(obj instanceof Integer)) {
            return null;
        }
        return (Integer) obj;
    }

    public final String c(String key) {
        Object obj;
        kotlin.jvm.internal.r.g(key, "key");
        JSONObject jSONObject = this.f25341a;
        if (jSONObject != null) {
            obj = jSONObject.opt(key);
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }
}
