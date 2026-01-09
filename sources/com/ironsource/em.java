package com.ironsource;
/* loaded from: classes4.dex */
public final class em implements rc<dm> {

    /* renamed from: a  reason: collision with root package name */
    private final String f24172a;

    /* renamed from: b  reason: collision with root package name */
    private final zp f24173b;

    /* renamed from: c  reason: collision with root package name */
    private final e3 f24174c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f24175d;

    public em(String adm, zp providerName, e3 adapterConfigs, boolean z10) {
        kotlin.jvm.internal.r.g(adm, "adm");
        kotlin.jvm.internal.r.g(providerName, "providerName");
        kotlin.jvm.internal.r.g(adapterConfigs, "adapterConfigs");
        this.f24172a = adm;
        this.f24173b = providerName;
        this.f24174c = adapterConfigs;
        this.f24175d = z10;
    }

    @Override // com.ironsource.rc
    /* renamed from: b */
    public dm a() {
        vi a10 = this.f24174c.a(this.f24173b);
        new s0(this.f24172a, a10, this.f24175d).a();
        if (a10 != null) {
            return new dm(a10.c(), a10.b(), a10.e(), a10.a(), false, 16, null);
        }
        return null;
    }
}
