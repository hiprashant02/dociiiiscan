package com.ironsource;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.ironsource.mediationsdk.logger.IronLog;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class zg {

    /* renamed from: a  reason: collision with root package name */
    private xg f28642a;

    /* renamed from: c  reason: collision with root package name */
    private WebView f28644c;

    /* renamed from: d  reason: collision with root package name */
    private String f28645d;

    /* renamed from: e  reason: collision with root package name */
    private String f28646e = zg.class.getSimpleName();

    /* renamed from: f  reason: collision with root package name */
    private String[] f28647f = {"handleGetViewVisibility"};

    /* renamed from: g  reason: collision with root package name */
    private final String[] f28648g = {vg.f28083h, vg.f28084i, vg.f28082g, "handleGetViewVisibility", vg.f28085j};

    /* renamed from: b  reason: collision with root package name */
    private tv f28643b = new tv();

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28649a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28650b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f28651c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ JSONObject f28652d;

        a(String str, String str2, String str3, JSONObject jSONObject) {
            this.f28649a = str;
            this.f28650b = str2;
            this.f28651c = str3;
            this.f28652d = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!zg.this.b(this.f28649a)) {
                    String str = "ISNAdViewLogic | handleMessageFromController | cannot handle command: " + this.f28649a;
                    Log.e(zg.this.f28646e, str);
                    zg.this.a(this.f28650b, str);
                } else if (this.f28649a.equalsIgnoreCase("handleGetViewVisibility")) {
                    zg.this.e(this.f28651c);
                } else if (this.f28649a.equalsIgnoreCase(vg.f28085j) || this.f28649a.equalsIgnoreCase(vg.f28084i)) {
                    zg.this.a(this.f28652d.getString("params"), this.f28651c, this.f28650b);
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                String str2 = "ISNAdViewLogic | handleMessageFromController | Error while trying handle message: " + this.f28649a;
                Log.e(zg.this.f28646e, str2);
                zg.this.a(this.f28650b, str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28654a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28655b;

        b(String str, String str2) {
            this.f28654a = str;
            this.f28655b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                zg.this.f28644c.evaluateJavascript(this.f28654a, null);
            } catch (Throwable th2) {
                o9.d().a(th2);
                String str = zg.this.f28646e;
                Log.e(str, "injectJavaScriptIntoWebView | Error while trying inject JS into external adUnit: " + this.f28655b + "Android API level: " + Build.VERSION.SDK_INT);
            }
        }
    }

    private void d() {
        if (this.f28642a == null || this.f28643b == null) {
            return;
        }
        a(vg.f28076a, a());
    }

    private boolean h(String str) {
        for (String str2 : this.f28647f) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private boolean i(String str) {
        return str.equalsIgnoreCase(vg.f28086k);
    }

    public String c() {
        return this.f28645d;
    }

    public void e() {
        if (this.f28642a == null || this.f28643b == null) {
            return;
        }
        a(vg.f28077b, a());
    }

    public void f(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adViewId", this.f28645d);
            a(str, jSONObject);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void g(String str) {
        this.f28645d = str;
    }

    private String a(String str) {
        return String.format(vg.f28096u, str);
    }

    private void d(String str) {
        ig.f24794a.d(new b("javascript:try{" + str + "}catch(e){console.log(\"JS exception: \" + JSON.stringify(e));}", str));
    }

    public void b() {
        this.f28642a = null;
        this.f28643b = null;
    }

    public void c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("method");
            if (TextUtils.isEmpty(optString) || !h(optString)) {
                a(jSONObject.optString(vg.f28097v, vg.f28078c), jSONObject);
            } else if (optString.equalsIgnoreCase("handleGetViewVisibility")) {
                a(jSONObject, (String) null, (String) null);
            }
        } catch (JSONException e10) {
            o9.d().a(e10);
            String str2 = this.f28646e;
            Log.e(str2, "ISNAdViewLogic | receiveMessageFromExternal | Error while trying handle message: " + str);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void e(String str) {
        JSONObject a10 = this.f28643b.a();
        a10.put("adViewId", this.f28645d);
        a(str, a10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        for (String str2 : this.f28648g) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(vg.f28094s, this.f28643b.a());
            jSONObject.put(vg.f28091p, jSONObject2);
            jSONObject.put("adViewId", c());
            return jSONObject;
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return new JSONObject();
        }
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", jSONObject.getString("id"));
            jSONObject2.put("data", this.f28643b.a());
        } catch (Exception e10) {
            o9.d().a(e10);
            String str = this.f28646e;
            Log.e(str, "Error while trying execute method buildVisibilityMessageForAdUnit | params: " + jSONObject);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject2;
    }

    public void a(WebView webView) {
        this.f28644c = webView;
    }

    public void a(xg xgVar) {
        this.f28642a = xgVar;
    }

    public void a(String str, int i10, boolean z10) {
        this.f28643b.a(str, i10, z10);
        if (i(str)) {
            d();
        }
    }

    public void a(String str, String str2) {
        xg xgVar = this.f28642a;
        if (xgVar != null) {
            xgVar.a(str, str2, this.f28645d);
        }
    }

    public void a(String str, String str2, String str3) {
        if (this.f28644c == null) {
            String str4 = "No external adUnit attached to ISNAdView while trying to send message: " + str;
            Log.e(this.f28646e, str4);
            this.f28642a.a(str3, str4, this.f28645d);
            return;
        }
        try {
            new JSONObject(str);
        } catch (JSONException e10) {
            o9.d().a(e10);
            str = "\"" + str + "\"";
        }
        d(a(str));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adViewId", this.f28645d);
        a(str2, jSONObject);
    }

    public void a(String str, JSONObject jSONObject) {
        xg xgVar = this.f28642a;
        if (xgVar != null) {
            xgVar.a(str, jSONObject);
        }
    }

    void a(String str, JSONObject jSONObject, String str2, String str3) {
        if (this.f28642a == null) {
            mh.a(fr.f24400t, new hh().a(cc.f23852y, "mDelegate is null").a());
        } else {
            ig.f24794a.d(new a(str, str3, str2, jSONObject));
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) {
        a(a(jSONObject).toString(), str, str2);
    }
}
