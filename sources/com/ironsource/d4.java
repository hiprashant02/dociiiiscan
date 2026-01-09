package com.ironsource;

import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class d4 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f23924a;

    /* renamed from: b  reason: collision with root package name */
    private final HashSet<String> f23925b;

    /* renamed from: c  reason: collision with root package name */
    private final String f23926c;

    /* renamed from: d  reason: collision with root package name */
    private final String f23927d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f23928e;

    /* renamed from: f  reason: collision with root package name */
    private final int f23929f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f23930g;

    public d4(JSONObject applicationCrashReporterSettings) {
        HashSet<String> hashSet;
        kotlin.jvm.internal.r.g(applicationCrashReporterSettings, "applicationCrashReporterSettings");
        this.f23924a = applicationCrashReporterSettings.optBoolean("enabled", false);
        List<String> b10 = nk.b(applicationCrashReporterSettings.optJSONArray(f4.f24317b));
        if (b10 != null) {
            hashSet = yj.z.g0(b10);
        } else {
            hashSet = null;
        }
        this.f23925b = hashSet;
        String optString = applicationCrashReporterSettings.optString(f4.f24318c);
        kotlin.jvm.internal.r.f(optString, "applicationCrashReporter…(CRASHREPORTER_URL_FIELD)");
        this.f23926c = optString;
        String optString2 = applicationCrashReporterSettings.optString(f4.f24319d);
        kotlin.jvm.internal.r.f(optString2, "applicationCrashReporter…SHREPORTER_KEYWORD_FIELD)");
        this.f23927d = optString2;
        this.f23928e = applicationCrashReporterSettings.optBoolean(f4.f24320e, false);
        this.f23929f = applicationCrashReporterSettings.optInt(f4.f24321f, 5000);
        this.f23930g = applicationCrashReporterSettings.optBoolean(f4.f24322g, false);
    }

    public final int a() {
        return this.f23929f;
    }

    public final HashSet<String> b() {
        return this.f23925b;
    }

    public final String c() {
        return this.f23927d;
    }

    public final String d() {
        return this.f23926c;
    }

    public final boolean e() {
        return this.f23928e;
    }

    public final boolean f() {
        return this.f23924a;
    }

    public final boolean g() {
        return this.f23930g;
    }
}
