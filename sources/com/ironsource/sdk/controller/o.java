package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.gr;
import com.ironsource.io;
import com.ironsource.o9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sk;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class o {

    /* renamed from: c  reason: collision with root package name */
    private static final String f27337c = "o";

    /* renamed from: d  reason: collision with root package name */
    private static final String f27338d = "activate";

    /* renamed from: e  reason: collision with root package name */
    private static final String f27339e = "startSession";

    /* renamed from: f  reason: collision with root package name */
    private static final String f27340f = "finishSession";

    /* renamed from: g  reason: collision with root package name */
    private static final String f27341g = "impressionOccurred";

    /* renamed from: h  reason: collision with root package name */
    private static final String f27342h = "getOmidData";

    /* renamed from: i  reason: collision with root package name */
    private static final String f27343i = "omidFunction";

    /* renamed from: j  reason: collision with root package name */
    private static final String f27344j = "omidParams";

    /* renamed from: k  reason: collision with root package name */
    private static final String f27345k = "success";

    /* renamed from: l  reason: collision with root package name */
    private static final String f27346l = "fail";

    /* renamed from: m  reason: collision with root package name */
    private static final String f27347m = "%s | unsupported OMID API";

    /* renamed from: a  reason: collision with root package name */
    private final Context f27348a;

    /* renamed from: b  reason: collision with root package name */
    private final io f27349b = new io();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f27350a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f27351b;

        /* renamed from: c  reason: collision with root package name */
        String f27352c;

        /* renamed from: d  reason: collision with root package name */
        String f27353d;

        private b() {
        }
    }

    public o(Context context) {
        this.f27348a = context;
    }

    private b a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f27350a = jSONObject.optString(f27343i);
        bVar.f27351b = jSONObject.optJSONObject(f27344j);
        bVar.f27352c = jSONObject.optString("success");
        bVar.f27353d = jSONObject.optString("fail");
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, sk skVar) {
        char c10;
        b a10 = a(str);
        gr grVar = new gr();
        JSONObject jSONObject = a10.f27351b;
        if (jSONObject != null) {
            String optString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(optString)) {
                grVar.b("adViewId", optString);
            }
        }
        try {
            String str2 = a10.f27350a;
            switch (str2.hashCode()) {
                case -1655974669:
                    if (str2.equals(f27338d)) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -984459207:
                    if (str2.equals(f27342h)) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 70701699:
                    if (str2.equals(f27340f)) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1208109646:
                    if (str2.equals(f27341g)) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1850541012:
                    if (str2.equals(f27339e)) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            if (c10 != 0) {
                if (c10 == 1) {
                    this.f27349b.d(a10.f27351b);
                } else if (c10 == 2) {
                    this.f27349b.b(a10.f27351b);
                } else if (c10 == 3) {
                    this.f27349b.c(a10.f27351b);
                } else if (c10 != 4) {
                    throw new IllegalArgumentException(String.format(f27347m, a10.f27350a));
                }
                skVar.a(true, a10.f27352c, grVar);
            }
            this.f27349b.a(this.f27348a);
            grVar = this.f27349b.a();
            skVar.a(true, a10.f27352c, grVar);
        } catch (Exception e10) {
            o9.d().a(e10);
            grVar.b("errMsg", e10.getMessage());
            Logger.i(f27337c, "OMIDJSAdapter " + a10.f27350a + " Exception: " + e10.getMessage());
            skVar.a(false, a10.f27353d, grVar);
        }
    }
}
