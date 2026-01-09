package com.ironsource;

import com.ironsource.b9;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class ts {

    /* renamed from: a  reason: collision with root package name */
    private us f27844a;

    public ts(JSONObject config) {
        kotlin.jvm.internal.r.g(config, "config");
        this.f27844a = us.f27984b.a(config.optInt(b9.a.f23519t, us.CurrentlyLoadedAds.b()));
    }

    public final us a() {
        return this.f27844a;
    }
}
