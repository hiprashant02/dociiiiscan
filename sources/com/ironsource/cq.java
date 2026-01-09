package com.ironsource;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class cq {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, ao> f23884a;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<String, xj.o<? extends String, ? extends ao>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JSONObject f23885a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(JSONObject jSONObject) {
            super(1);
            this.f23885a = jSONObject;
        }

        @Override // jk.l
        /* renamed from: a */
        public final xj.o<String, ao> invoke(String networkName) {
            kotlin.jvm.internal.r.f(networkName, "networkName");
            JSONObject jSONObject = this.f23885a.getJSONObject(networkName);
            kotlin.jvm.internal.r.f(jSONObject, "providerSettings.getJSONObject(networkName)");
            return xj.u.a(networkName, new ao(networkName, jSONObject));
        }
    }

    public cq(JSONObject providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        Iterator<String> keys = providerSettings.keys();
        kotlin.jvm.internal.r.f(keys, "providerSettings\n          .keys()");
        Map<String, ao> u10 = yj.j0.u(qk.g.j(qk.g.c(keys), new a(providerSettings)));
        this.f23884a = u10;
        for (Map.Entry<String, ao> entry : u10.entrySet()) {
            entry.getKey();
            ao value = entry.getValue();
            if (b(value)) {
                value.b(a(value));
            }
        }
    }

    private final ao a(ao aoVar) {
        return this.f23884a.get(aoVar.h());
    }

    private final boolean b(ao aoVar) {
        boolean z10;
        if (!aoVar.o()) {
            return false;
        }
        if (aoVar.l().length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    public final Map<String, ao> a() {
        return this.f23884a;
    }
}
