package com.ironsource;
/* loaded from: classes4.dex */
public final class z6 implements vi {

    /* renamed from: a  reason: collision with root package name */
    private final c3 f28614a;

    /* renamed from: b  reason: collision with root package name */
    private final u6 f28615b;

    public z6(c3 adapterConfig, u6 adFormatConfigurations) {
        kotlin.jvm.internal.r.g(adapterConfig, "adapterConfig");
        kotlin.jvm.internal.r.g(adFormatConfigurations, "adFormatConfigurations");
        this.f28614a = adapterConfig;
        this.f28615b = adFormatConfigurations;
    }

    @Override // com.ironsource.d3
    public boolean a() {
        return !this.f28614a.j();
    }

    @Override // com.ironsource.d3
    public String b() {
        String a10 = this.f28614a.a();
        kotlin.jvm.internal.r.f(a10, "adapterConfig.adSourceNameForEvents");
        return a10;
    }

    @Override // com.ironsource.d3
    public xi c() {
        return xi.f28379b.a(this.f28614a.d());
    }

    @Override // com.ironsource.d3
    public boolean d() {
        return true;
    }

    @Override // com.ironsource.u
    public long e() {
        return this.f28615b.b();
    }

    @Override // com.ironsource.d3
    public String f() {
        String f10 = this.f28614a.f();
        kotlin.jvm.internal.r.f(f10, "adapterConfig.providerName");
        return f10;
    }
}
