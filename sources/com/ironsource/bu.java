package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.ironsource.b9;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class bu {
    private final SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.unity3d.ad-mediation.testSuite", 0);
        kotlin.jvm.internal.r.f(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public final String b(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return a(context).getString("dataString", "");
    }

    private final String a(String str, String str2, String str3, String str4, String str5, Boolean bool, JSONObject jSONObject, boolean z10, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        Map j10;
        j10 = yj.m0.j(xj.u.a("deviceOS", "Android"), xj.u.a("appKey", str), xj.u.a("sdkVersion", str2), xj.u.a("bundleId", str3), xj.u.a("appName", str4), xj.u.a(b9.i.W, str5), xj.u.a("initResponse", jSONObject), xj.u.a("isRvManual", Boolean.valueOf(z10)), xj.u.a("generalProperties", jSONObject2), xj.u.a("adaptersVersion", jSONObject3), xj.u.a("metaData", jSONObject4), xj.u.a("gdprConsent", bool));
        String jSONObject5 = new JSONObject(j10).toString();
        kotlin.jvm.internal.r.f(jSONObject5, "JSONObject(\n            …ent))\n        .toString()");
        return jSONObject5;
    }

    private final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, List<String>> entry : mu.f26240a.d().entrySet()) {
            jSONObject.putOpt(entry.getKey(), new JSONArray((Collection) entry.getValue()));
        }
        return jSONObject;
    }

    private final void a(Context context, String str) {
        SharedPreferences.Editor edit = a(context).edit();
        kotlin.jvm.internal.r.f(edit, "getTestSuitePrefs(context).edit()");
        edit.putString("dataString", str);
        edit.apply();
    }

    public final void a(Context context, String appKey, JSONObject initResponse, String sdkVersion, String testSuiteControllerUrl, Boolean bool, boolean z10) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(appKey, "appKey");
        kotlin.jvm.internal.r.g(initResponse, "initResponse");
        kotlin.jvm.internal.r.g(sdkVersion, "sdkVersion");
        kotlin.jvm.internal.r.g(testSuiteControllerUrl, "testSuiteControllerUrl");
        mu muVar = mu.f26240a;
        a(context, a(appKey, sdkVersion, muVar.c(context), muVar.a(context), muVar.b(context), bool, initResponse, z10, muVar.b(), muVar.c(), a()));
        Intent intent = new Intent(context, TestSuiteActivity.class);
        intent.setFlags(805306368);
        intent.putExtra("controllerUrl", testSuiteControllerUrl);
        context.startActivity(intent);
    }
}
