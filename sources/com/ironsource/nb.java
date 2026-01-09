package com.ironsource;

import com.ironsource.mediationsdk.d;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class nb implements mm<String, d.a> {
    @Override // com.ironsource.mm
    public d.a a(String input) {
        kotlin.jvm.internal.r.g(input, "input");
        d.a a10 = com.ironsource.mediationsdk.d.b().a(new JSONObject(input));
        kotlin.jvm.internal.r.f(a10, "getInstance().getAuction…sponse(JSONObject(input))");
        return a10;
    }
}
