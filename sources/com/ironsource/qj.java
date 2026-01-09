package com.ironsource;
/* loaded from: classes4.dex */
public final class qj implements vi {

    /* renamed from: a  reason: collision with root package name */
    private final c3 f26874a;

    /* renamed from: b  reason: collision with root package name */
    private final nj f26875b;

    public qj(c3 adapterConfig, nj adFormatConfigurations) {
        kotlin.jvm.internal.r.g(adapterConfig, "adapterConfig");
        kotlin.jvm.internal.r.g(adFormatConfigurations, "adFormatConfigurations");
        this.f26874a = adapterConfig;
        this.f26875b = adFormatConfigurations;
    }

    @Override // com.ironsource.d3
    public boolean a() {
        return !this.f26874a.j();
    }

    @Override // com.ironsource.d3
    public String b() {
        String a10 = this.f26874a.a();
        kotlin.jvm.internal.r.f(a10, "adapterConfig.adSourceNameForEvents");
        return a10;
    }

    @Override // com.ironsource.d3
    public xi c() {
        return xi.f28379b.a(this.f26874a.d());
    }

    @Override // com.ironsource.d3
    public boolean d() {
        return true;
    }

    @Override // com.ironsource.u
    public long e() {
        return this.f26875b.e();
    }

    @Override // com.ironsource.d3
    public String f() {
        String f10 = this.f26874a.f();
        kotlin.jvm.internal.r.f(f10, "adapterConfig.providerName");
        return f10;
    }
}
