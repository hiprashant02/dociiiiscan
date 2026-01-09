package com.ironsource;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class mn {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, JSONObject> f26129a;

    public mn() {
        this(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ mn a(mn mnVar, ConcurrentHashMap concurrentHashMap, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            concurrentHashMap = mnVar.f26129a;
        }
        return mnVar.a(concurrentHashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mn) && kotlin.jvm.internal.r.b(this.f26129a, ((mn) obj).f26129a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f26129a.hashCode();
    }

    public String toString() {
        return "NetworkDataStore(networkDataMap=" + this.f26129a + ')';
    }

    public mn(ConcurrentHashMap<String, JSONObject> networkDataMap) {
        kotlin.jvm.internal.r.g(networkDataMap, "networkDataMap");
        this.f26129a = networkDataMap;
    }

    public final mn a(ConcurrentHashMap<String, JSONObject> networkDataMap) {
        kotlin.jvm.internal.r.g(networkDataMap, "networkDataMap");
        return new mn(networkDataMap);
    }

    public /* synthetic */ mn(ConcurrentHashMap concurrentHashMap, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? new ConcurrentHashMap() : concurrentHashMap);
    }

    private final ConcurrentHashMap<String, JSONObject> a() {
        return this.f26129a;
    }

    public final void a(AbstractAdapter adapter) {
        kotlin.jvm.internal.r.g(adapter, "adapter");
        Set<Map.Entry<String, JSONObject>> entrySet = this.f26129a.entrySet();
        kotlin.jvm.internal.r.f(entrySet, "networkDataMap.entries");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if (com.ironsource.mediationsdk.c.a((String) ((Map.Entry) obj).getKey(), adapter)) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            Object key = entry.getKey();
            kotlin.jvm.internal.r.f(key, "it.key");
            Object value = entry.getValue();
            kotlin.jvm.internal.r.f(value, "it.value");
            adapter.setNetworkData(new com.ironsource.mediationsdk.v((String) key, (JSONObject) value));
        }
    }

    public final void a(AdapterBaseWrapper adapterBaseWrapper) {
        Set<Map.Entry<String, JSONObject>> entrySet = this.f26129a.entrySet();
        kotlin.jvm.internal.r.f(entrySet, "networkDataMap.entries");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if (com.ironsource.mediationsdk.c.a((String) ((Map.Entry) obj).getKey(), adapterBaseWrapper)) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper != null ? adapterBaseWrapper.getAdapterBaseInterface() : null;
            kotlin.jvm.internal.r.e(adapterBaseInterface, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface");
            Object key = entry.getKey();
            kotlin.jvm.internal.r.f(key, "it.key");
            Object value = entry.getValue();
            kotlin.jvm.internal.r.f(value, "it.value");
            ((AdapterNetworkDataInterface) adapterBaseInterface).setNetworkData(new com.ironsource.mediationsdk.v((String) key, (JSONObject) value));
        }
    }

    public final void a(com.ironsource.mediationsdk.v networkData) {
        kotlin.jvm.internal.r.g(networkData, "networkData");
        if (!this.f26129a.containsKey(networkData.a())) {
            this.f26129a.put(networkData.a(), networkData.allData());
            return;
        }
        try {
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = this.f26129a;
            String a10 = networkData.a();
            JSONObject jSONObject = this.f26129a.get(networkData.a());
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            JSONObject deepMergeJSONObjects = IronSourceUtils.deepMergeJSONObjects(jSONObject, networkData.allData());
            kotlin.jvm.internal.r.f(deepMergeJSONObjects, "deepMergeJSONObjects(\n  …), networkData.allData())");
            concurrentHashMap.put(a10, deepMergeJSONObjects);
        } catch (Exception e10) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("error while merging network data: " + e10.getMessage());
        }
    }
}
