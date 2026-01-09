package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.pj;
import com.ironsource.zb;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class v implements AdapterNetworkData {

    /* renamed from: a  reason: collision with root package name */
    private final String f26017a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f26018b;

    public v(String networkName, JSONObject data) {
        kotlin.jvm.internal.r.g(networkName, "networkName");
        kotlin.jvm.internal.r.g(data, "data");
        this.f26017a = networkName;
        this.f26018b = new JSONObject(data.toString());
    }

    public final String a() {
        return this.f26017a;
    }

    @Override // com.ironsource.mediationsdk.AdapterNetworkData
    public JSONObject allData() {
        return this.f26018b;
    }

    public final void b() {
        qk.d c10;
        List k10;
        String S;
        Iterator<String> keys = this.f26018b.keys();
        kotlin.jvm.internal.r.f(keys, "networkData.keys()");
        c10 = qk.j.c(keys);
        k10 = qk.l.k(c10);
        S = yj.z.S(k10, SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null);
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        pj.i().a(new zb(57, mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, this.f26017a + " - " + S)));
    }

    @Override // com.ironsource.mediationsdk.AdapterNetworkData
    public <T> T dataByKeyIgnoreCase(String desiredKey, Class<T> valueType) {
        qk.d c10;
        T t10;
        boolean x10;
        kotlin.jvm.internal.r.g(desiredKey, "desiredKey");
        kotlin.jvm.internal.r.g(valueType, "valueType");
        Iterator<String> keys = allData().keys();
        kotlin.jvm.internal.r.f(keys, "allData()\n          .keys()");
        c10 = qk.j.c(keys);
        Iterator<T> it2 = c10.iterator();
        while (true) {
            if (it2.hasNext()) {
                t10 = it2.next();
                x10 = kotlin.text.u.x((String) t10, desiredKey, true);
                if (x10) {
                    break;
                }
            } else {
                t10 = null;
                break;
            }
        }
        String str = (String) t10;
        if (str == null) {
            return null;
        }
        Object opt = allData().opt(str);
        if (!valueType.isInstance(opt)) {
            opt = null;
        }
        if (opt == null) {
            return null;
        }
        return valueType.cast(opt);
    }

    @Override // com.ironsource.mediationsdk.AdapterNetworkData
    public JSONObject networkDataByAdUnit(IronSource.AD_UNIT adUnit) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        JSONObject optJSONObject = this.f26018b.optJSONObject(adUnit.toString());
        if (optJSONObject == null) {
            return new JSONObject();
        }
        return optJSONObject;
    }

    public String toString() {
        return "NetworkData(networkName=" + this.f26017a + ", networkData=" + this.f26018b + ')';
    }

    private final void a(Collection<? extends AbstractAdapter> collection) {
        List H;
        H = yj.z.H(collection);
        ArrayList<AbstractAdapter> arrayList = new ArrayList();
        for (Object obj : H) {
            if (c.a(this.f26017a, (AbstractAdapter) obj)) {
                arrayList.add(obj);
            }
        }
        for (AbstractAdapter abstractAdapter : arrayList) {
            abstractAdapter.setNetworkData(this);
        }
    }

    private final void b(Collection<? extends AdapterBaseWrapper> collection) {
        List H;
        int t10;
        H = yj.z.H(collection);
        ArrayList<AdapterBaseWrapper> arrayList = new ArrayList();
        for (Object obj : H) {
            if (c.a(this.f26017a, (AdapterBaseWrapper) obj)) {
                arrayList.add(obj);
            }
        }
        t10 = yj.s.t(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(t10);
        for (AdapterBaseWrapper adapterBaseWrapper : arrayList) {
            arrayList2.add(adapterBaseWrapper.getAdapterBaseInterface());
        }
        ArrayList<AdapterNetworkDataInterface> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (obj2 instanceof AdapterNetworkDataInterface) {
                arrayList3.add(obj2);
            }
        }
        for (AdapterNetworkDataInterface adapterNetworkDataInterface : arrayList3) {
            adapterNetworkDataInterface.setNetworkData(this);
        }
    }

    public final void a(Collection<? extends AbstractAdapter> adapters, Collection<? extends AdapterBaseWrapper> networkAdapters) {
        kotlin.jvm.internal.r.g(adapters, "adapters");
        kotlin.jvm.internal.r.g(networkAdapters, "networkAdapters");
        try {
            a(adapters);
            b(networkAdapters);
        } catch (Exception e10) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("error while setting network data: " + e10.getMessage());
        }
    }
}
