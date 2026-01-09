package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.c4;
import com.ironsource.gr;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sk;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class q {

    /* renamed from: b  reason: collision with root package name */
    private static final String f27364b = "q";

    /* renamed from: c  reason: collision with root package name */
    private static final String f27365c = "getPermissions";

    /* renamed from: d  reason: collision with root package name */
    private static final String f27366d = "isPermissionGranted";

    /* renamed from: e  reason: collision with root package name */
    private static final String f27367e = "permissions";

    /* renamed from: f  reason: collision with root package name */
    private static final String f27368f = "permission";

    /* renamed from: g  reason: collision with root package name */
    private static final String f27369g = "status";

    /* renamed from: h  reason: collision with root package name */
    private static final String f27370h = "functionName";

    /* renamed from: i  reason: collision with root package name */
    private static final String f27371i = "functionParams";

    /* renamed from: j  reason: collision with root package name */
    private static final String f27372j = "success";

    /* renamed from: k  reason: collision with root package name */
    private static final String f27373k = "fail";

    /* renamed from: l  reason: collision with root package name */
    private static final String f27374l = "unhandledPermission";

    /* renamed from: a  reason: collision with root package name */
    private Context f27375a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f27376a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f27377b;

        /* renamed from: c  reason: collision with root package name */
        String f27378c;

        /* renamed from: d  reason: collision with root package name */
        String f27379d;

        private b() {
        }
    }

    public q(Context context) {
        this.f27375a = context;
    }

    private b a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f27376a = jSONObject.optString("functionName");
        bVar.f27377b = jSONObject.optJSONObject("functionParams");
        bVar.f27378c = jSONObject.optString("success");
        bVar.f27379d = jSONObject.optString("fail");
        return bVar;
    }

    public void b(JSONObject jSONObject, b bVar, sk skVar) {
        String str;
        boolean z10;
        gr grVar = new gr();
        try {
            String string = jSONObject.getString(f27368f);
            grVar.b(f27368f, string);
            if (c4.d(this.f27375a, string)) {
                grVar.b("status", String.valueOf(c4.c(this.f27375a, string)));
                str = bVar.f27378c;
                z10 = true;
            } else {
                grVar.b("status", f27374l);
                str = bVar.f27379d;
                z10 = false;
            }
            skVar.a(z10, str, grVar);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            grVar.b("errMsg", e10.getMessage());
            skVar.a(false, bVar.f27379d, grVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, sk skVar) {
        b a10 = a(str);
        if (f27365c.equals(a10.f27376a)) {
            a(a10.f27377b, a10, skVar);
        } else if (f27366d.equals(a10.f27376a)) {
            b(a10.f27377b, a10, skVar);
        } else {
            String str2 = f27364b;
            Logger.i(str2, "PermissionsJSAdapter unhandled API request " + str);
        }
    }

    public void a(JSONObject jSONObject, b bVar, sk skVar) {
        gr grVar = new gr();
        try {
            grVar.a("permissions", c4.a(this.f27375a, jSONObject.getJSONArray("permissions")));
            skVar.a(true, bVar.f27378c, grVar);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            String str = f27364b;
            Logger.i(str, "PermissionsJSAdapter getPermissions JSON Exception when getting permissions parameter " + e10.getMessage());
            grVar.b("errMsg", e10.getMessage());
            skVar.a(false, bVar.f27379d, grVar);
        }
    }
}
