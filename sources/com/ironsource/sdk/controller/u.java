package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.dv;
import com.ironsource.environment.StringUtils;
import com.ironsource.gr;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import com.ironsource.qn;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sk;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class u {

    /* renamed from: d  reason: collision with root package name */
    private static final String f27386d = "u";

    /* renamed from: e  reason: collision with root package name */
    private static final String f27387e = "updateToken";

    /* renamed from: f  reason: collision with root package name */
    private static final String f27388f = "getToken";

    /* renamed from: g  reason: collision with root package name */
    private static final String f27389g = "functionName";

    /* renamed from: h  reason: collision with root package name */
    private static final String f27390h = "functionParams";

    /* renamed from: i  reason: collision with root package name */
    private static final String f27391i = "success";

    /* renamed from: j  reason: collision with root package name */
    private static final String f27392j = "fail";

    /* renamed from: b  reason: collision with root package name */
    private Context f27394b;

    /* renamed from: a  reason: collision with root package name */
    private qn f27393a = new qn();

    /* renamed from: c  reason: collision with root package name */
    private dv f27395c = new dv();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f27396a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f27397b;

        /* renamed from: c  reason: collision with root package name */
        String f27398c;

        /* renamed from: d  reason: collision with root package name */
        String f27399d;

        private b() {
        }
    }

    public u(Context context) {
        this.f27394b = context;
    }

    private b a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f27396a = jSONObject.optString("functionName");
        bVar.f27397b = jSONObject.optJSONObject("functionParams");
        bVar.f27398c = jSONObject.optString("success");
        bVar.f27399d = jSONObject.optString("fail");
        return bVar;
    }

    private void a(b bVar, sk skVar) {
        try {
            JSONObject a10 = this.f27395c.a();
            Iterator<String> keys = a10.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = a10.get(next);
                if (obj instanceof String) {
                    a10.put(next, StringUtils.encodeURI((String) obj));
                }
            }
            skVar.a(true, bVar.f27398c, a10);
        } catch (Exception e10) {
            o9.d().a(e10);
            skVar.a(false, bVar.f27399d, e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, sk skVar) {
        b a10 = a(str);
        if (f27387e.equals(a10.f27396a)) {
            a(a10.f27397b, a10, skVar);
        } else if (f27388f.equals(a10.f27396a)) {
            a(a10, skVar);
        } else {
            String str2 = f27386d;
            Logger.i(str2, "unhandled API request " + str);
        }
    }

    public void a(JSONObject jSONObject, b bVar, sk skVar) {
        gr grVar = new gr();
        try {
            this.f27393a.a(jSONObject);
            skVar.a(true, bVar.f27398c, grVar);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            String str = f27386d;
            Logger.i(str, "updateToken exception " + e10.getMessage());
            skVar.a(false, bVar.f27399d, grVar);
        }
    }
}
