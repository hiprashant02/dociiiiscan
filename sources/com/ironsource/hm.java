package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class hm {

    /* renamed from: a  reason: collision with root package name */
    private final int f24695a;

    /* renamed from: b  reason: collision with root package name */
    private final int f24696b;

    /* renamed from: c  reason: collision with root package name */
    private final int f24697c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f24698d;

    public hm(JSONObject applicationLogger) {
        kotlin.jvm.internal.r.g(applicationLogger, "applicationLogger");
        this.f24695a = applicationLogger.optInt(im.f24804a, 3);
        this.f24696b = applicationLogger.optInt(im.f24805b, 3);
        this.f24697c = applicationLogger.optInt("console", 3);
        this.f24698d = applicationLogger.optBoolean(im.f24807d, false);
    }

    public final int a() {
        return this.f24697c;
    }

    public final int b() {
        return this.f24696b;
    }

    public final int c() {
        return this.f24695a;
    }

    public final boolean d() {
        return this.f24698d;
    }
}
