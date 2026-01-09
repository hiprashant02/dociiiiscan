package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public final class g {

    /* renamed from: c  reason: collision with root package name */
    private static final String f27271c = "com.ironsource.sdk.controller.g";

    /* renamed from: d  reason: collision with root package name */
    private static final String f27272d = "functionName";

    /* renamed from: e  reason: collision with root package name */
    private static final String f27273e = "params";

    /* renamed from: f  reason: collision with root package name */
    private static final String f27274f = "hash";

    /* renamed from: a  reason: collision with root package name */
    private final b f27275a;

    /* renamed from: b  reason: collision with root package name */
    private final s f27276b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(b bVar, s sVar) {
        this.f27275a = bVar;
        this.f27276b = sVar;
    }

    private String a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("functionName", SDKUtils.encodeString(str));
            jSONObject.put("params", SDKUtils.encodeString(str2));
            jSONObject.put(f27274f, SDKUtils.encodeString(str3));
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject.toString();
    }

    private void b(String str, String str2, String str3) {
        this.f27275a.a(a(str, str2, str3));
    }

    @JavascriptInterface
    public void messageHandler(String str, String str2, String str3) {
        try {
            String str4 = f27271c;
            Logger.i(str4, "messageHandler(" + str + TokenAuthenticationScheme.SCHEME_DELIMITER + str3 + ")");
            if (this.f27276b.a(str, str2, str3)) {
                a(str, str2);
            } else {
                b(str, str2, str3);
            }
        } catch (Exception e10) {
            a(e10);
        }
    }

    private void a(Exception exc) {
        if (!(exc instanceof NoSuchMethodException)) {
            a(exc.getLocalizedMessage());
            return;
        }
        IronLog.INTERNAL.error(exc.toString());
        String str = f27271c;
        Logger.i(str, "messageHandler failed with exception " + exc.getMessage());
    }

    private void a(String str) {
        this.f27275a.b(str);
    }

    private void a(String str, String str2) {
        this.f27275a.a(str, str2);
    }
}
