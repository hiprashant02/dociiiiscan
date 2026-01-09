package com.ironsource;

import android.content.Context;
import com.ironsource.b9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ch implements b3 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f23860b = "ch";

    /* renamed from: c  reason: collision with root package name */
    private static ch f23861c;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, wh> f23862a = Collections.synchronizedMap(new HashMap());

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ bh f23863a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f23864b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f23865c;

        a(bh bhVar, Context context, String str) {
            this.f23863a = bhVar;
            this.f23864b = context;
            this.f23865c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ch.this.f23862a.put(this.f23865c, new wg(this.f23863a, this.f23864b));
        }
    }

    public static synchronized ch a() {
        ch chVar;
        synchronized (ch.class) {
            if (f23861c == null) {
                f23861c = new ch();
            }
            chVar = f23861c;
        }
        return chVar;
    }

    private ug b(JSONObject jSONObject) {
        ug ugVar = new ug();
        try {
            return a(jSONObject);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return ugVar;
        }
    }

    public String c(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("adViewId")) {
            return (jSONObject == null || !jSONObject.has("params")) ? "" : new JSONObject(jSONObject.getString("params")).getString("adViewId");
        }
        return jSONObject.getString("adViewId");
    }

    public void d(JSONObject jSONObject, String str, String str2) {
        String string = new JSONObject(jSONObject.getString("params")).getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f23860b, "sendMessageToAd fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        } else if (!this.f23862a.containsKey(string)) {
            Logger.i(f23860b, "sendMessageToAd fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        } else {
            wh whVar = this.f23862a.get(string);
            if (whVar != null) {
                whVar.c(jSONObject, str, str2);
            }
        }
    }

    private ug a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(b9.h.O));
            String obj = jSONObject2.get("height").toString();
            String obj2 = jSONObject2.get("width").toString();
            return new ug(Integer.parseInt(obj2), Integer.parseInt(obj), jSONObject2.get("label").toString());
        } catch (Exception e10) {
            o9.d().a(e10);
            return new ug();
        }
    }

    private boolean d(JSONObject jSONObject) {
        return jSONObject.optBoolean(b9.h.f23645s0);
    }

    public void b(JSONObject jSONObject, String str, String str2) {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f23860b, "performWebViewAction fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        } else if (!this.f23862a.containsKey(string)) {
            Logger.i(f23860b, "performWebViewAction fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        } else {
            wh whVar = this.f23862a.get(string);
            String string2 = jSONObject.getString(b9.h.f23651v0);
            if (whVar != null) {
                whVar.a(string2, str, str2);
            }
        }
    }

    public void c(JSONObject jSONObject, String str, String str2) {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f23860b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        } else if (!this.f23862a.containsKey(string)) {
            Logger.i(f23860b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        } else {
            wh whVar = this.f23862a.get(string);
            this.f23862a.remove(string);
            if (whVar != null) {
                whVar.a(str, str2);
            }
        }
    }

    @Override // com.ironsource.b3
    public wh a(String str) {
        if (str.isEmpty() || !this.f23862a.containsKey(str)) {
            return null;
        }
        return this.f23862a.get(str);
    }

    public void a(xg xgVar, JSONObject jSONObject, Context context, String str, String str2) {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f23860b, "loadWithUrl fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        ug b10 = b(jSONObject);
        if (this.f23862a.containsKey(string)) {
            Logger.i(f23860b, "sendMessageToAd fail - collection already contain adViewId");
            throw new Exception("collection already contain adViewId");
        }
        bh bhVar = new bh(xgVar, context, string, b10);
        bhVar.e(IronSourceStorageUtils.getNetworkStorageDir(context));
        bhVar.b(jSONObject, str, str2);
        if (d(jSONObject)) {
            ig.f24794a.d(new a(bhVar, context, string));
        } else {
            this.f23862a.put(string, bhVar);
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f23860b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        } else if (!this.f23862a.containsKey(string)) {
            Logger.i(f23860b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        } else {
            wh whVar = this.f23862a.get(string);
            if (whVar != null) {
                whVar.a(jSONObject, str, str2);
            }
        }
    }
}
