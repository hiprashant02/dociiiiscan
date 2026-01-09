package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.ch;
import com.ironsource.gr;
import com.ironsource.nw;
import com.ironsource.o9;
import com.ironsource.sk;
import com.ironsource.xg;
import com.ironsource.yv;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class a implements xg {

    /* renamed from: d  reason: collision with root package name */
    private static final String f27134d = "loadWithUrl";

    /* renamed from: e  reason: collision with root package name */
    private static final String f27135e = "sendMessage";

    /* renamed from: f  reason: collision with root package name */
    public static final String f27136f = "removeAdView";

    /* renamed from: g  reason: collision with root package name */
    public static final String f27137g = "webviewAction";

    /* renamed from: h  reason: collision with root package name */
    public static final String f27138h = "handleGetViewVisibility";

    /* renamed from: i  reason: collision with root package name */
    private static final String f27139i = "functionName";

    /* renamed from: j  reason: collision with root package name */
    private static final String f27140j = "functionParams";

    /* renamed from: k  reason: collision with root package name */
    private static final String f27141k = "success";

    /* renamed from: l  reason: collision with root package name */
    private static final String f27142l = "fail";

    /* renamed from: m  reason: collision with root package name */
    public static final String f27143m = "errMsg";

    /* renamed from: n  reason: collision with root package name */
    private static final String f27144n = "%s | unsupported AdViews API";

    /* renamed from: a  reason: collision with root package name */
    private nw f27145a;

    /* renamed from: b  reason: collision with root package name */
    private ch f27146b = ch.a();

    /* renamed from: c  reason: collision with root package name */
    private Context f27147c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f27148a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f27149b;

        /* renamed from: c  reason: collision with root package name */
        String f27150c;

        /* renamed from: d  reason: collision with root package name */
        String f27151d;

        private b() {
        }
    }

    public a(Context context) {
        this.f27147c = context;
    }

    private b a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f27148a = jSONObject.optString("functionName");
        bVar.f27149b = jSONObject.optJSONObject("functionParams");
        bVar.f27150c = jSONObject.optString("success");
        bVar.f27151d = jSONObject.optString("fail");
        return bVar;
    }

    public void a(nw nwVar) {
        this.f27145a = nwVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, sk skVar) {
        char c10;
        b a10 = a(str);
        gr grVar = new gr();
        try {
            String str2 = a10.f27148a;
            switch (str2.hashCode()) {
                case -1384357108:
                    if (str2.equals(f27136f)) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 691453791:
                    if (str2.equals("sendMessage")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 842351363:
                    if (str2.equals("loadWithUrl")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1182065477:
                    if (str2.equals("handleGetViewVisibility")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1491535759:
                    if (str2.equals(f27137g)) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            if (c10 == 0) {
                this.f27146b.a(this, a10.f27149b, this.f27147c, a10.f27150c, a10.f27151d);
            } else if (c10 == 1) {
                this.f27146b.d(a10.f27149b, a10.f27150c, a10.f27151d);
            } else if (c10 == 2) {
                this.f27146b.c(a10.f27149b, a10.f27150c, a10.f27151d);
            } else if (c10 == 3) {
                this.f27146b.a(a10.f27149b, a10.f27150c, a10.f27151d);
            } else if (c10 != 4) {
                throw new IllegalArgumentException(String.format(f27144n, a10.f27148a));
            } else {
                this.f27146b.b(a10.f27149b, a10.f27150c, a10.f27151d);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            grVar.b("errMsg", e10.getMessage());
            String c11 = this.f27146b.c(a10.f27149b);
            if (!TextUtils.isEmpty(c11)) {
                grVar.b("adViewId", c11);
            }
            skVar.a(false, a10.f27151d, grVar);
        }
    }

    @Override // com.ironsource.xg
    public void a(String str, String str2, String str3) {
        a(str, yv.a(str2, str3));
    }

    @Override // com.ironsource.xg
    public void a(String str, JSONObject jSONObject) {
        if (this.f27145a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f27145a.a(str, jSONObject);
    }
}
