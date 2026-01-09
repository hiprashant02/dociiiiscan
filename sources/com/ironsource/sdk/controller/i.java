package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.b9;
import com.ironsource.gr;
import com.ironsource.nm;
import com.ironsource.of;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.sk;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class i {

    /* renamed from: c  reason: collision with root package name */
    private static final String f27282c = "i";

    /* renamed from: d  reason: collision with root package name */
    private static final String f27283d = "getDeviceData";

    /* renamed from: e  reason: collision with root package name */
    private static final String f27284e = "deviceDataFunction";

    /* renamed from: f  reason: collision with root package name */
    private static final String f27285f = "deviceDataParams";

    /* renamed from: g  reason: collision with root package name */
    private static final String f27286g = "success";

    /* renamed from: h  reason: collision with root package name */
    private static final String f27287h = "fail";

    /* renamed from: a  reason: collision with root package name */
    private Context f27288a;

    /* renamed from: b  reason: collision with root package name */
    private final of f27289b = nm.S().f();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f27290a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f27291b;

        /* renamed from: c  reason: collision with root package name */
        String f27292c;

        /* renamed from: d  reason: collision with root package name */
        String f27293d;

        private b() {
        }
    }

    public i(Context context) {
        this.f27288a = context;
    }

    private gr a() {
        gr grVar = new gr();
        grVar.b(SDKUtils.encodeString(b9.i.f23677i0), SDKUtils.encodeString(String.valueOf(this.f27289b.c())));
        grVar.b(SDKUtils.encodeString(b9.i.f23679j0), SDKUtils.encodeString(String.valueOf(this.f27289b.h(this.f27288a))));
        grVar.b(SDKUtils.encodeString(b9.i.f23681k0), SDKUtils.encodeString(String.valueOf(this.f27289b.J(this.f27288a))));
        grVar.b(SDKUtils.encodeString(b9.i.f23683l0), SDKUtils.encodeString(String.valueOf(this.f27289b.l(this.f27288a))));
        grVar.b(SDKUtils.encodeString(b9.i.f23685m0), SDKUtils.encodeString(String.valueOf(this.f27289b.c(this.f27288a))));
        grVar.b(SDKUtils.encodeString(b9.i.f23687n0), SDKUtils.encodeString(String.valueOf(this.f27289b.d(this.f27288a))));
        return grVar;
    }

    private b a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f27290a = jSONObject.optString(f27284e);
        bVar.f27291b = jSONObject.optJSONObject(f27285f);
        bVar.f27292c = jSONObject.optString("success");
        bVar.f27293d = jSONObject.optString("fail");
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, sk skVar) {
        b a10 = a(str);
        if (f27283d.equals(a10.f27290a)) {
            skVar.a(true, a10.f27292c, a());
            return;
        }
        String str2 = f27282c;
        Logger.i(str2, "unhandled API request " + str);
    }
}
