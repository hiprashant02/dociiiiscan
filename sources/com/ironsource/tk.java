package com.ironsource;

import com.ironsource.b9;
import com.ironsource.mediationsdk.logger.IronLog;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class tk {

    /* renamed from: a  reason: collision with root package name */
    private String f27818a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f27819b;

    /* renamed from: c  reason: collision with root package name */
    private String f27820c;

    /* renamed from: d  reason: collision with root package name */
    private String f27821d;

    public tk(JSONObject jSONObject) {
        this.f27818a = jSONObject.optString(b9.f.f23573b);
        this.f27819b = jSONObject.optJSONObject(b9.f.f23574c);
        this.f27820c = jSONObject.optString("success");
        this.f27821d = jSONObject.optString(b9.f.f23576e);
    }

    public String a() {
        return this.f27821d;
    }

    public String b() {
        return this.f27818a;
    }

    public JSONObject c() {
        return this.f27819b;
    }

    public String d() {
        return this.f27820c;
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(b9.f.f23573b, this.f27818a);
            jSONObject.put(b9.f.f23574c, this.f27819b);
            jSONObject.put("success", this.f27820c);
            jSONObject.put(b9.f.f23576e, this.f27821d);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject;
    }
}
