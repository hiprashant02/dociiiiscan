package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    private final w1 f24613a;

    /* renamed from: b  reason: collision with root package name */
    private final NetworkSettings f24614b;

    /* renamed from: c  reason: collision with root package name */
    private final xj.j f24615c;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<BaseAdAdapter<?, ?>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w2 f24616a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h0 f24617b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w2 w2Var, h0 h0Var) {
            super(0);
            this.f24616a = w2Var;
            this.f24617b = h0Var;
        }

        @Override // jk.a
        /* renamed from: a */
        public final BaseAdAdapter<?, ?> invoke() {
            return this.f24616a.a(this.f24617b.e(), this.f24617b.a(), this.f24617b.d());
        }
    }

    public h0(w2 adTools, w1 adUnitData, NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        this.f24613a = adUnitData;
        this.f24614b = providerSettings;
        this.f24615c = xj.k.a(new a(adTools, this));
    }

    public final IronSource.AD_UNIT a() {
        return this.f24613a.b().a();
    }

    public final BaseAdAdapter<?, ?> b() {
        return (BaseAdAdapter) this.f24615c.getValue();
    }

    public final String c() {
        String providerName = this.f24614b.getProviderName();
        kotlin.jvm.internal.r.f(providerName, "providerSettings.providerName");
        return providerName;
    }

    public final UUID d() {
        return this.f24613a.b().b();
    }

    public final NetworkSettings e() {
        return this.f24614b;
    }
}
