package com.ironsource.mediationsdk.logger;

import com.ironsource.da;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.o9;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
class c {

    /* renamed from: a  reason: collision with root package name */
    private IronSourceLogger.IronSourceTag f25774a;

    /* renamed from: b  reason: collision with root package name */
    private String f25775b;

    /* renamed from: c  reason: collision with root package name */
    private String f25776c;

    /* renamed from: d  reason: collision with root package name */
    private int f25777d;

    public c(IronSourceLogger.IronSourceTag ironSourceTag, String str, String str2, int i10) {
        this.f25774a = ironSourceTag;
        this.f25775b = str;
        this.f25776c = str2;
        this.f25777d = i10;
    }

    public int a() {
        return this.f25777d;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(da.a.f23979d, this.f25775b);
            jSONObject.put("tag", this.f25774a);
            jSONObject.put("level", this.f25777d);
            jSONObject.put("message", this.f25776c);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject;
    }
}
