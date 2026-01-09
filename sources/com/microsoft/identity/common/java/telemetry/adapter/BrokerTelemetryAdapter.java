package com.microsoft.identity.common.java.telemetry.adapter;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.microsoft.identity.common.java.telemetry.observers.IBrokerTelemetryObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class BrokerTelemetryAdapter extends TelemetryAggregationAdapter {
    public BrokerTelemetryAdapter(@NonNull IBrokerTelemetryObserver iBrokerTelemetryObserver) {
        super(iBrokerTelemetryObserver);
        if (iBrokerTelemetryObserver != null) {
            return;
        }
        throw new NullPointerException("observer is marked non-null but is null");
    }

    private List<Map<String, String>> countErrors(@NonNull List<Map<String, String>> list) {
        Map<String, String> applyAggregationRule;
        if (list != null) {
            HashMap hashMap = new HashMap();
            for (Map<String, String> map : list) {
                String str = map.get(TelemetryEventStrings.Key.ERROR_TAG);
                if (hashMap.containsKey(str)) {
                    applyAggregationRule = (Map) hashMap.get(str);
                } else {
                    applyAggregationRule = applyAggregationRule(map);
                }
                int i10 = 1;
                if (hashMap.containsKey(str)) {
                    i10 = 1 + Integer.parseInt(applyAggregationRule.get(TelemetryEventStrings.Key.ERROR_COUNT));
                } else {
                    hashMap.put(str, applyAggregationRule);
                }
                applyAggregationRule.put(TelemetryEventStrings.Key.ERROR_COUNT, String.valueOf(i10));
            }
            return new ArrayList(hashMap.values());
        }
        throw new NullPointerException("errorEvents is marked non-null but is null");
    }

    private List<Map<String, String>> filterErrorEvents(@NonNull List<Map<String, String>> list, @NonNull Map<String, String> map) {
        if (list != null) {
            if (map != null) {
                ArrayList arrayList = new ArrayList();
                for (Map<String, String> map2 : list) {
                    if (TelemetryEventStrings.EventType.ERROR_EVENT.equals(map2.get(TelemetryEventStrings.Key.EVENT_TYPE))) {
                        HashMap hashMap = new HashMap(map);
                        hashMap.putAll(map2);
                        hashMap.put(TelemetryEventStrings.Key.IS_ERROR_EVENT, "true");
                        arrayList.add(hashMap);
                    }
                }
                return arrayList;
            }
            throw new NullPointerException("aggregatedMap is marked non-null but is null");
        }
        throw new NullPointerException("rawData is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.telemetry.adapter.TelemetryAggregationAdapter, com.microsoft.identity.common.java.telemetry.adapter.ITelemetryAdapter
    public void process(@NonNull List<Map<String, String>> list) {
        if (list != null) {
            Map<String, String> aggregateEvent = aggregateEvent(list);
            for (Map<String, String> map : countErrors(filterErrorEvents(list, aggregateEvent))) {
                getObserver().onReceived(map);
            }
            getObserver().onReceived(aggregateEvent);
            return;
        }
        throw new NullPointerException("rawData is marked non-null but is null");
    }
}
