package com.ironsource;

import com.ironsource.b9;
import com.ironsource.dh;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class eh implements dh, dh.a {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f24143a = new JSONObject();

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f24144b = new JSONObject();

    /* renamed from: c  reason: collision with root package name */
    private JSONObject f24145c = new JSONObject();

    private final Object e(String str) {
        JSONObject jSONObject;
        if (this.f24145c.has(str)) {
            jSONObject = this.f24145c;
        } else if (this.f24144b.has(str)) {
            jSONObject = this.f24144b;
        } else if (this.f24143a.has(str)) {
            jSONObject = this.f24143a;
        } else {
            return null;
        }
        return jSONObject.get(str);
    }

    @Override // com.ironsource.dh
    public JSONObject a(String configKey) {
        kotlin.jvm.internal.r.g(configKey, "configKey");
        Object e10 = e(configKey);
        if (e10 instanceof JSONObject) {
            return (JSONObject) e10;
        }
        return null;
    }

    @Override // com.ironsource.dh
    public Integer b(String configKey) {
        kotlin.jvm.internal.r.g(configKey, "configKey");
        Object e10 = e(configKey);
        if (e10 instanceof Integer) {
            return (Integer) e10;
        }
        return null;
    }

    @Override // com.ironsource.dh
    public Boolean c(String configKey) {
        kotlin.jvm.internal.r.g(configKey, "configKey");
        Object e10 = e(configKey);
        if (e10 instanceof Boolean) {
            return (Boolean) e10;
        }
        return null;
    }

    @Override // com.ironsource.dh
    public String d(String configKey) {
        kotlin.jvm.internal.r.g(configKey, "configKey");
        Object e10 = e(configKey);
        if (e10 instanceof String) {
            return (String) e10;
        }
        return null;
    }

    @Override // com.ironsource.dh.a
    public void a(JSONObject controllerConfig) {
        kotlin.jvm.internal.r.g(controllerConfig, "controllerConfig");
        this.f24143a = controllerConfig;
        JSONObject optJSONObject = controllerConfig.optJSONObject(b9.a.f23501b);
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        this.f24144b = optJSONObject;
        JSONObject optJSONObject2 = this.f24143a.optJSONObject(b9.a.f23502c);
        if (optJSONObject2 == null) {
            optJSONObject2 = new JSONObject();
        }
        this.f24145c = optJSONObject2;
    }
}
