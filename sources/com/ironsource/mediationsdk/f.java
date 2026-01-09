package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.h5;
import com.ironsource.mediationsdk.e;
import com.ironsource.o5;
import com.ironsource.s4;
import java.net.URL;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class f implements g {

    /* renamed from: a  reason: collision with root package name */
    private final o5 f25681a;

    /* renamed from: b  reason: collision with root package name */
    private final String f25682b;

    public f(o5 settings, String sessionId) {
        kotlin.jvm.internal.r.g(settings, "settings");
        kotlin.jvm.internal.r.g(sessionId, "sessionId");
        this.f25681a = settings;
        this.f25682b = sessionId;
    }

    @Override // com.ironsource.mediationsdk.g
    public e.a a(Context context, i auctionRequestParams, s4 auctionListener) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(auctionRequestParams, "auctionRequestParams");
        kotlin.jvm.internal.r.g(auctionListener, "auctionListener");
        JSONObject a10 = a(context, auctionRequestParams);
        String a11 = this.f25681a.a(auctionRequestParams.r());
        return auctionRequestParams.r() ? new h5(auctionListener, new URL(a11), a10, auctionRequestParams.s(), this.f25681a.g(), this.f25681a.m(), this.f25681a.n(), this.f25681a.o(), this.f25681a.d()) : new e.a(auctionListener, new URL(a11), a10, auctionRequestParams.s(), this.f25681a.g(), this.f25681a.m(), this.f25681a.n(), this.f25681a.o(), this.f25681a.d());
    }

    private final JSONObject a(Context context, i iVar) {
        JSONObject a10 = d.b().a(iVar);
        kotlin.jvm.internal.r.f(a10, "getInstance().enrichToke…low(auctionRequestParams)");
        return a10;
    }

    @Override // com.ironsource.mediationsdk.g
    public boolean a() {
        return this.f25681a.g() > 0;
    }
}
