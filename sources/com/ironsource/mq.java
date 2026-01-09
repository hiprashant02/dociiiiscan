package com.ironsource;
/* loaded from: classes4.dex */
public final class mq implements vi {

    /* renamed from: a  reason: collision with root package name */
    private final c3 f26142a;

    /* renamed from: b  reason: collision with root package name */
    private final zq f26143b;

    public mq(c3 adapterConfig, zq adFormatConfigurations) {
        kotlin.jvm.internal.r.g(adapterConfig, "adapterConfig");
        kotlin.jvm.internal.r.g(adFormatConfigurations, "adFormatConfigurations");
        this.f26142a = adapterConfig;
        this.f26143b = adFormatConfigurations;
    }

    @Override // com.ironsource.d3
    public boolean a() {
        return !this.f26142a.j();
    }

    @Override // com.ironsource.d3
    public String b() {
        String a10 = this.f26142a.a();
        kotlin.jvm.internal.r.f(a10, "adapterConfig.adSourceNameForEvents");
        return a10;
    }

    @Override // com.ironsource.d3
    public xi c() {
        return xi.f28379b.a(this.f26142a.d());
    }

    @Override // com.ironsource.d3
    public boolean d() {
        return true;
    }

    @Override // com.ironsource.u
    public long e() {
        return this.f26143b.i();
    }

    @Override // com.ironsource.d3
    public String f() {
        String f10 = this.f26142a.f();
        kotlin.jvm.internal.r.f(f10, "adapterConfig.providerName");
        return f10;
    }
}
