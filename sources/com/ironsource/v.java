package com.ironsource;
/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    private final dt f28009a;

    /* renamed from: b  reason: collision with root package name */
    private final String f28010b;

    /* renamed from: c  reason: collision with root package name */
    private final String f28011c;

    /* renamed from: d  reason: collision with root package name */
    private final String f28012d;

    /* renamed from: e  reason: collision with root package name */
    private final jg f28013e;

    /* renamed from: f  reason: collision with root package name */
    private final String f28014f;

    public v(dt recordType, String advertiserBundleId, String networkInstanceId, String adUnitId, jg adProvider, String adInstanceId) {
        kotlin.jvm.internal.r.g(recordType, "recordType");
        kotlin.jvm.internal.r.g(advertiserBundleId, "advertiserBundleId");
        kotlin.jvm.internal.r.g(networkInstanceId, "networkInstanceId");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        kotlin.jvm.internal.r.g(adProvider, "adProvider");
        kotlin.jvm.internal.r.g(adInstanceId, "adInstanceId");
        this.f28009a = recordType;
        this.f28010b = advertiserBundleId;
        this.f28011c = networkInstanceId;
        this.f28012d = adUnitId;
        this.f28013e = adProvider;
        this.f28014f = adInstanceId;
    }

    public final f2 a(mm<v, f2> mapper) {
        kotlin.jvm.internal.r.g(mapper, "mapper");
        return mapper.a(this);
    }

    public final jg b() {
        return this.f28013e;
    }

    public final String c() {
        return this.f28012d;
    }

    public final String d() {
        return this.f28010b;
    }

    public final String e() {
        return this.f28011c;
    }

    public final dt f() {
        return this.f28009a;
    }

    public final String a() {
        return this.f28014f;
    }
}
