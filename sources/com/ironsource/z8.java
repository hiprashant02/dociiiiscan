package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterConsentInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class z8 {

    /* renamed from: a  reason: collision with root package name */
    private Boolean f28618a;

    /* renamed from: b  reason: collision with root package name */
    private final of f28619b = nm.f26352r.d().f();

    public final Boolean a() {
        return this.f28618a;
    }

    public final of b() {
        return this.f28619b;
    }

    private final Boolean a(NetworkSettings networkSettings) {
        return (networkSettings == null || networkSettings.isCustomNetwork()) ? this.f28618a : networkSettings.getApplicationSettings().has(a9.f23276a) ? Boolean.valueOf(networkSettings.getApplicationSettings().optBoolean(a9.f23276a)) : this.f28618a;
    }

    public final void a(int i10) {
        String b10;
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            String K = this.f28619b.K(ContextProvider.getInstance().getApplicationContext());
            mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, i10 + ';' + K);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            b10 = xj.f.b(e10);
            ironLog.error(b10);
        }
        br.i().a(new zb(42, mediationAdditionalData));
    }

    public final void a(int i10, ConcurrentHashMap<String, NetworkSettings> providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        String K = this.f28619b.K(ContextProvider.getInstance().getApplicationContext());
        IronLog ironLog = IronLog.API;
        ironLog.general("TCF Additional Consent: " + K);
        ironLog.general("CMP ID: " + i10);
        ironLog.general("Network Consent Reporting:");
        ironLog.general("----------------------------");
        Collection<NetworkSettings> values = providerSettings.values();
        kotlin.jvm.internal.r.f(values, "providerSettings.values");
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            boolean z10 = false;
            if (networkSettings.getProviderDefaultInstance() != null && !kotlin.jvm.internal.r.b(networkSettings.getProviderDefaultInstance(), IronSourceConstants.SUPERSONIC_CONFIG_NAME)) {
                JSONObject applicationSettings = networkSettings.getApplicationSettings();
                if (applicationSettings != null && applicationSettings.has(a9.f23276a)) {
                    z10 = true;
                }
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<NetworkSettings> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(((NetworkSettings) obj2).getProviderDefaultInstance())) {
                arrayList2.add(obj2);
            }
        }
        for (NetworkSettings networkSettings2 : arrayList2) {
            IronLog ironLog2 = IronLog.API;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(networkSettings2.getProviderDefaultInstance());
            sb2.append(": ");
            JSONObject applicationSettings2 = networkSettings2.getApplicationSettings();
            sb2.append(applicationSettings2 != null ? Boolean.valueOf(applicationSettings2.optBoolean(a9.f23276a)) : null);
            ironLog2.general(sb2.toString());
        }
    }

    public final void a(AbstractAdapter adapter, NetworkSettings networkSettings) {
        kotlin.jvm.internal.r.g(adapter, "adapter");
        try {
            Boolean a10 = a(networkSettings);
            if (a10 != null) {
                adapter.setNewConsent(a10.booleanValue());
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "error while setting consent of " + adapter.getProviderName() + ": " + th2.getLocalizedMessage();
            a(str);
            IronLog.INTERNAL.error(str);
        }
    }

    public final void a(AdapterBaseInterface adapter, NetworkSettings networkSettings) {
        kotlin.jvm.internal.r.g(adapter, "adapter");
        try {
            Boolean a10 = a(networkSettings);
            if (a10 == null || !(adapter instanceof AdapterConsentInterface)) {
                return;
            }
            ((AdapterConsentInterface) adapter).setConsent(a10.booleanValue());
        } catch (Throwable th2) {
            o9.d().a(th2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("error while setting consent of ");
            sb2.append(networkSettings != null ? networkSettings.getProviderName() : null);
            sb2.append(": ");
            sb2.append(th2.getLocalizedMessage());
            String sb3 = sb2.toString();
            a(sb3);
            IronLog.INTERNAL.error(sb3);
        }
    }

    private final void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("reason", str);
            }
            pj.i().a(new zb(IronSourceConstants.TROUBLESHOOTING_CONSENT_INTERNAL_ERROR, jSONObject));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public final void a(ConcurrentHashMap<String, AbstractAdapter> adapters, ConcurrentHashMap<String, AdapterBaseWrapper> networkAdapters) {
        xj.e0 e0Var;
        kotlin.jvm.internal.r.g(adapters, "adapters");
        kotlin.jvm.internal.r.g(networkAdapters, "networkAdapters");
        for (AbstractAdapter adapter : adapters.values()) {
            kotlin.jvm.internal.r.f(adapter, "adapter");
            a(adapter, (NetworkSettings) null);
        }
        for (AdapterBaseWrapper adapterBaseWrapper : networkAdapters.values()) {
            AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
            if (adapterBaseInterface != null) {
                a(adapterBaseInterface, adapterBaseWrapper.getSettings());
                e0Var = xj.e0.f54843a;
            } else {
                e0Var = null;
            }
            if (e0Var == null) {
                IronLog.INTERNAL.error("adapter is null");
            }
        }
    }

    public final void a(boolean z10) {
        this.f28618a = Boolean.valueOf(z10);
    }
}
