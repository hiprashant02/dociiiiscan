package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import com.ironsource.b9;
import com.ironsource.sdk.utils.Logger;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationErrorResponse;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class y9 {

    /* renamed from: c  reason: collision with root package name */
    private static final String f28494c = "y9";

    /* renamed from: d  reason: collision with root package name */
    private static final String f28495d = "setSharedSignal";

    /* renamed from: e  reason: collision with root package name */
    private static final String f28496e = "getSharedSignal";

    /* renamed from: f  reason: collision with root package name */
    private static final String f28497f = "functionName";

    /* renamed from: g  reason: collision with root package name */
    private static final String f28498g = "functionParams";

    /* renamed from: h  reason: collision with root package name */
    private static final String f28499h = "success";

    /* renamed from: i  reason: collision with root package name */
    private static final String f28500i = "fail";

    /* renamed from: a  reason: collision with root package name */
    private final Context f28501a;

    /* renamed from: b  reason: collision with root package name */
    x9 f28502b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f28503a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f28504b;

        /* renamed from: c  reason: collision with root package name */
        String f28505c;

        /* renamed from: d  reason: collision with root package name */
        String f28506d;

        private a() {
        }

        public static a a(JSONObject jSONObject) {
            a aVar = new a();
            aVar.f28503a = jSONObject.optString("functionName");
            aVar.f28504b = jSONObject.optJSONObject("functionParams");
            aVar.f28505c = jSONObject.optString("success");
            aVar.f28506d = jSONObject.optString("fail");
            return aVar;
        }
    }

    public y9(Context context, x9 x9Var) {
        this.f28501a = context;
        this.f28502b = x9Var;
    }

    private a a(String str) {
        return a.a(new JSONObject(str));
    }

    private void b(Context context, a aVar, sk skVar) {
        gr grVar = new gr();
        JSONObject jSONObject = aVar.f28504b;
        this.f28502b.a(context, w9.a(jSONObject.optString(BoxEvent.FIELD_SOURCE)), jSONObject.optString(b9.h.W), jSONObject.optString("data"));
        skVar.a(true, aVar.f28505c, grVar);
    }

    private void a(Context context, a aVar, sk skVar) {
        gr grVar = new gr();
        JSONObject jSONObject = aVar.f28504b;
        grVar.b("data", this.f28502b.a(context, w9.a(jSONObject.optString(BoxEvent.FIELD_SOURCE)), jSONObject.optString(b9.h.W)));
        skVar.a(true, aVar.f28505c, grVar);
    }

    private void a(a aVar, sk skVar, Exception exc) {
        o9.d().a(exc);
        String message = exc.getMessage();
        String str = f28494c;
        Logger.i(str, aVar.f28503a + " exception " + message);
        gr grVar = new gr();
        if (TextUtils.isEmpty(message)) {
            message = MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR;
        }
        grVar.b("error", message);
        skVar.a(false, aVar.f28506d, grVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e A[Catch: Exception -> 0x0054, TRY_LEAVE, TryCatch #0 {Exception -> 0x0054, blocks: (B:3:0x0004, B:17:0x0030, B:18:0x0036, B:19:0x004d, B:20:0x004e, B:8:0x0016, B:11:0x0021), top: B:25:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r6, com.ironsource.sk r7) {
        /*
            r5 = this;
            com.ironsource.y9$a r0 = r5.a(r6)
            java.lang.String r1 = r0.f28503a     // Catch: java.lang.Exception -> L54
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L54
            r3 = 576059875(0x2255f9e3, float:2.8999172E-18)
            r4 = 1
            if (r2 == r3) goto L21
            r3 = 1486812399(0x589ef4ef, float:1.39819855E15)
            if (r2 == r3) goto L16
            goto L2b
        L16:
            java.lang.String r2 = "setSharedSignal"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L54
            if (r1 == 0) goto L2b
            r1 = 0
            goto L2c
        L21:
            java.lang.String r2 = "getSharedSignal"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L54
            if (r1 == 0) goto L2b
            r1 = r4
            goto L2c
        L2b:
            r1 = -1
        L2c:
            if (r1 == 0) goto L4e
            if (r1 != r4) goto L36
            android.content.Context r6 = r5.f28501a     // Catch: java.lang.Exception -> L54
            r5.a(r6, r0, r7)     // Catch: java.lang.Exception -> L54
            goto L58
        L36:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException     // Catch: java.lang.Exception -> L54
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L54
            r2.<init>()     // Catch: java.lang.Exception -> L54
            java.lang.String r3 = "unsupported API: "
            r2.append(r3)     // Catch: java.lang.Exception -> L54
            r2.append(r6)     // Catch: java.lang.Exception -> L54
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L54
            r1.<init>(r6)     // Catch: java.lang.Exception -> L54
            throw r1     // Catch: java.lang.Exception -> L54
        L4e:
            android.content.Context r6 = r5.f28501a     // Catch: java.lang.Exception -> L54
            r5.b(r6, r0, r7)     // Catch: java.lang.Exception -> L54
            goto L58
        L54:
            r6 = move-exception
            r5.a(r0, r7, r6)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.y9.a(java.lang.String, com.ironsource.sk):void");
    }
}
