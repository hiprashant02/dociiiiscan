package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class ri {

    /* renamed from: a  reason: collision with root package name */
    public static final ri f26941a = new ri();

    private ri() {
    }

    public static final JSONObject a() {
        new bk().b(ContextProvider.getInstance().getApplicationContext());
        JSONObject put = new JSONObject().put("data", IronSourceAES.encode(mb.b().c(), new qi().a().toString()));
        kotlin.jvm.internal.r.f(put, "InitProvider()\n        .…ATA_KEY, encryptedData) }");
        return put;
    }
}
