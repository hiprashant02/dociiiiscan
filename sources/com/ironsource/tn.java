package com.ironsource;
/* loaded from: classes4.dex */
public final class tn {

    /* renamed from: a  reason: collision with root package name */
    private final dt f27824a;

    /* renamed from: b  reason: collision with root package name */
    private final String f27825b;

    /* renamed from: c  reason: collision with root package name */
    private final jg f27826c;

    /* renamed from: d  reason: collision with root package name */
    private final String f27827d;

    public tn(dt recordType, String advertiserBundleId, jg adProvider, String adInstanceId) {
        kotlin.jvm.internal.r.g(recordType, "recordType");
        kotlin.jvm.internal.r.g(advertiserBundleId, "advertiserBundleId");
        kotlin.jvm.internal.r.g(adProvider, "adProvider");
        kotlin.jvm.internal.r.g(adInstanceId, "adInstanceId");
        this.f27824a = recordType;
        this.f27825b = advertiserBundleId;
        this.f27826c = adProvider;
        this.f27827d = adInstanceId;
    }

    public final g3 a(mm<tn, g3> mapper) {
        kotlin.jvm.internal.r.g(mapper, "mapper");
        return mapper.a(this);
    }

    public final jg b() {
        return this.f27826c;
    }

    public final String c() {
        return this.f27825b;
    }

    public final dt d() {
        return this.f27824a;
    }

    public final String a() {
        return this.f27827d;
    }
}
