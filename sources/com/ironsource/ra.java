package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public interface ra {

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, Object> f26934a;

        public a(String providerName) {
            Map<String, Object> k10;
            kotlin.jvm.internal.r.g(providerName, "providerName");
            k10 = yj.m0.k(xj.u.a(IronSourceConstants.EVENTS_PROVIDER, providerName), xj.u.a(IronSourceConstants.EVENTS_DEMAND_ONLY, 1));
            this.f26934a = k10;
        }

        public final Map<String, Object> a() {
            Map<String, Object> x10;
            x10 = yj.m0.x(this.f26934a);
            return x10;
        }

        public final void a(String key, Object value) {
            kotlin.jvm.internal.r.g(key, "key");
            kotlin.jvm.internal.r.g(value, "value");
            this.f26934a.put(key, value);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements ra {

        /* renamed from: a  reason: collision with root package name */
        private final sf f26935a;

        /* renamed from: b  reason: collision with root package name */
        private final a f26936b;

        public b(sf eventManager, a eventBaseData) {
            kotlin.jvm.internal.r.g(eventManager, "eventManager");
            kotlin.jvm.internal.r.g(eventBaseData, "eventBaseData");
            this.f26935a = eventManager;
            this.f26936b = eventBaseData;
        }

        @Override // com.ironsource.ra
        public void a(int i10, as asVar) {
            Map t10;
            Map<String, Object> a10 = this.f26936b.a();
            if (asVar != null) {
                a10.put(IronSourceConstants.EVENTS_EXT1, asVar.toString());
            }
            t10 = yj.m0.t(a10);
            this.f26935a.a(new zb(i10, new JSONObject(t10)));
        }

        @Override // com.ironsource.ra
        public void a(int i10, String instanceId) {
            Map t10;
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            Map<String, Object> a10 = this.f26936b.a();
            a10.put("spId", instanceId);
            t10 = yj.m0.t(a10);
            this.f26935a.a(new zb(i10, new JSONObject(t10)));
        }
    }

    void a(int i10, as asVar);

    void a(int i10, String str);
}
