package com.ironsource;
/* loaded from: classes4.dex */
public final class f2 {

    /* renamed from: a  reason: collision with root package name */
    private final dt f24304a;

    /* renamed from: b  reason: collision with root package name */
    private final String f24305b;

    /* renamed from: c  reason: collision with root package name */
    private final String f24306c;

    /* renamed from: d  reason: collision with root package name */
    private final jg f24307d;

    /* renamed from: e  reason: collision with root package name */
    private final String f24308e;

    public f2(dt recordType, String advertiserBundleId, String networkInstanceId, jg adProvider, String adInstanceId) {
        kotlin.jvm.internal.r.g(recordType, "recordType");
        kotlin.jvm.internal.r.g(advertiserBundleId, "advertiserBundleId");
        kotlin.jvm.internal.r.g(networkInstanceId, "networkInstanceId");
        kotlin.jvm.internal.r.g(adProvider, "adProvider");
        kotlin.jvm.internal.r.g(adInstanceId, "adInstanceId");
        this.f24304a = recordType;
        this.f24305b = advertiserBundleId;
        this.f24306c = networkInstanceId;
        this.f24307d = adProvider;
        this.f24308e = adInstanceId;
    }

    public final tn a(mm<f2, tn> mapper) {
        kotlin.jvm.internal.r.g(mapper, "mapper");
        return mapper.a(this);
    }

    public final jg b() {
        return this.f24307d;
    }

    public final String c() {
        return this.f24305b;
    }

    public final String d() {
        return this.f24306c;
    }

    public final dt e() {
        return this.f24304a;
    }

    public final String a() {
        return this.f24308e;
    }
}
