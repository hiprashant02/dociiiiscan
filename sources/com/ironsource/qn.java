package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.b9;
import com.ironsource.fh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class qn {

    /* renamed from: b  reason: collision with root package name */
    private final of f26879b = nm.S().f();

    /* renamed from: a  reason: collision with root package name */
    ke f26878a = new ke();

    public void a() {
        JSONObject jSONObject = new JSONObject(IronSourceQaProperties.getInstance().getParameters());
        if (jSONObject.length() > 0) {
            this.f26878a.a("debug", jSONObject);
        }
    }

    public void b() {
        String controllerConfig = SDKUtils.getControllerConfig();
        if (TextUtils.isEmpty(controllerConfig)) {
            return;
        }
        try {
            this.f26878a.a(ge.f24523i, new JSONObject(controllerConfig).opt(b9.a.f23516q));
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void c() {
        this.f26878a.a("uxt", Boolean.valueOf(IronSourceStorageUtils.isUxt()));
    }

    public void d() {
        this.f26878a.a(ge.U, "8.8.0");
    }

    public void e() {
        HashMap hashMap = new HashMap();
        hashMap.put(ge.D, io.f24812f);
        hashMap.put(ge.C, io.f24811e);
        this.f26878a.a(hashMap);
    }

    public void a(Context context) {
        if (context instanceof Activity) {
            this.f26878a.a(ge.f24538n, Boolean.valueOf(this.f26879b.a((Activity) context)));
        }
    }

    public void b(Context context) {
        this.f26878a.a("gpi", Boolean.valueOf(ep.d(context)));
    }

    public void a(fh.c cVar) {
        this.f26878a.a(ge.f24564v1, Integer.valueOf(cVar.ordinal()));
    }

    public void a(List<String> list) {
        this.f26878a.a(ge.f24573y1, list);
    }

    public void a(Map<String, JSONObject> map) {
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            this.f26878a.a(entry.getKey(), (Object) entry.getValue());
        }
    }

    public void a(JSONObject jSONObject) {
        this.f26878a.a(ge.f24532l, jSONObject);
    }

    public void a(boolean z10) {
        this.f26878a.a(ge.P0, Boolean.valueOf(z10));
    }
}
