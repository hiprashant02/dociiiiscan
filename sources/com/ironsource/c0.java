package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class c0 implements d2 {

    /* renamed from: a  reason: collision with root package name */
    private final w2 f23776a;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f23777b;

    /* renamed from: c  reason: collision with root package name */
    private final BaseAdAdapter<?, ?> f23778c;

    public c0(w2 adTools, b0 instanceData, BaseAdAdapter<?, ?> baseAdAdapter) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(instanceData, "instanceData");
        this.f23776a = adTools;
        this.f23777b = instanceData;
        this.f23778c = baseAdAdapter;
    }

    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    @Override // com.ironsource.d2
    public Map<String, Object> a(b2 event) {
        String str;
        kotlin.jvm.internal.r.g(event, "event");
        HashMap hashMap = new HashMap();
        try {
            BaseAdAdapter<?, ?> baseAdAdapter = this.f23778c;
            String str2 = "";
            if (baseAdAdapter == null) {
                str = "";
            } else {
                ?? networkAdapter = baseAdAdapter.getNetworkAdapter();
                kotlin.jvm.internal.r.d(networkAdapter);
                str = networkAdapter.getAdapterVersion();
            }
            kotlin.jvm.internal.r.f(str, "if (adapter != null) ada…!!.adapterVersion else \"\"");
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, str);
            BaseAdAdapter<?, ?> baseAdAdapter2 = this.f23778c;
            if (baseAdAdapter2 != null) {
                ?? networkAdapter2 = baseAdAdapter2.getNetworkAdapter();
                kotlin.jvm.internal.r.d(networkAdapter2);
                str2 = networkAdapter2.getNetworkSDKVersion();
            }
            kotlin.jvm.internal.r.d(str2);
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, str2);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(o1.a(this.f23776a, "could not get adapter version for event data " + this.f23777b.w(), (String) null, 2, (Object) null));
        }
        String i10 = this.f23777b.j().i();
        kotlin.jvm.internal.r.f(i10, "instanceData.adapterConfig.subProviderId");
        hashMap.put("spId", i10);
        String a10 = this.f23777b.j().a();
        kotlin.jvm.internal.r.f(a10, "instanceData.adapterConfig.adSourceNameForEvents");
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, a10);
        hashMap.put("instanceType", Integer.valueOf(this.f23777b.s()));
        String serverData = this.f23777b.n().k();
        w2 w2Var = this.f23776a;
        kotlin.jvm.internal.r.f(serverData, "serverData");
        String e11 = w2Var.e(serverData);
        if (!TextUtils.isEmpty(e11)) {
            hashMap.put("dynamicDemandSource", e11);
        }
        hashMap.put("sessionDepth", Integer.valueOf(this.f23777b.v()));
        if (!TextUtils.isEmpty(this.f23777b.u().getCustomNetwork())) {
            String customNetwork = this.f23777b.u().getCustomNetwork();
            kotlin.jvm.internal.r.f(customNetwork, "instanceData.providerSettings.customNetwork");
            hashMap.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, customNetwork);
        }
        return hashMap;
    }
}
