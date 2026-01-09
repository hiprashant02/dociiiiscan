package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class s2 extends com.ironsource.mediationsdk.h {

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, k0> f26978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(List<? extends NetworkSettings> providers, int i10) {
        super(providers, i10);
        int t10;
        kotlin.jvm.internal.r.g(providers, "providers");
        t10 = yj.s.t(providers, 10);
        LinkedHashMap linkedHashMap = new LinkedHashMap(ok.e.b(yj.j0.d(t10), 16));
        for (NetworkSettings networkSettings : providers) {
            xj.o a10 = xj.u.a(networkSettings.getProviderName(), new k0(i10));
            linkedHashMap.put(a10.c(), a10.d());
        }
        this.f26978e = linkedHashMap;
    }

    @Override // com.ironsource.mediationsdk.h
    public String a(String instanceName) {
        String d10;
        kotlin.jvm.internal.r.g(instanceName, "instanceName");
        k0 k0Var = this.f26978e.get(instanceName);
        return (k0Var == null || (d10 = k0Var.d()) == null) ? "" : d10;
    }

    public final void a(dw waterfallInstances) {
        int t10;
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
        List<a0> b10 = waterfallInstances.b();
        t10 = yj.s.t(b10, 10);
        Map<String, i0> linkedHashMap = new LinkedHashMap<>(ok.e.b(yj.j0.d(t10), 16));
        for (a0 a0Var : b10) {
            xj.o a10 = xj.u.a(a0Var.o(), a0Var.r());
            linkedHashMap.put(a10.c(), a10.d());
        }
        a(linkedHashMap);
    }

    private final void a(Map<String, i0> map) {
        for (Map.Entry<String, k0> entry : this.f26978e.entrySet()) {
            entry.getValue().a(map.get(entry.getKey()));
        }
    }
}
