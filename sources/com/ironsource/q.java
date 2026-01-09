package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f26744a;

    public q(JSONObject adFormatAuctionSettings) {
        Boolean bool;
        kotlin.jvm.internal.r.g(adFormatAuctionSettings, "adFormatAuctionSettings");
        if (adFormatAuctionSettings.has("isLoadWhileShow")) {
            bool = Boolean.valueOf(adFormatAuctionSettings.optBoolean("isLoadWhileShow"));
        } else {
            bool = null;
        }
        this.f26744a = bool;
    }

    public final Boolean a() {
        return this.f26744a;
    }
}
