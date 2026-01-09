package com.microsoft.identity.common.java.telemetry.adapter;

import com.ironsource.ms;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.microsoft.identity.common.java.telemetry.observers.ITelemetryAggregatedObserver;
import com.microsoft.identity.common.java.telemetry.rules.TelemetryAggregationRules;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class TelemetryAggregationAdapter implements ITelemetryAdapter<List<Map<String, String>>> {
    private static final String END = "end";
    private static final String START = "start";
    private ITelemetryAggregatedObserver mObserver;

    public TelemetryAggregationAdapter(@NonNull ITelemetryAggregatedObserver iTelemetryAggregatedObserver) {
        if (iTelemetryAggregatedObserver != null) {
            this.mObserver = iTelemetryAggregatedObserver;
            return;
        }
        throw new NullPointerException("observer is marked non-null but is null");
    }

    private void calculateEventResponseTime(@NonNull Map<String, String> map, @NonNull Map<String, String> map2) {
        String str;
        if (map != null) {
            if (map2 != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key.contains(START) && (str = map.get(key.replace(START, END))) != null) {
                        map2.put(key.replace(START, ms.f26185n), String.valueOf(Long.parseLong(str) - Long.parseLong(entry.getValue())));
                    }
                }
                return;
            }
            throw new NullPointerException("aggregatedData is marked non-null but is null");
        }
        throw new NullPointerException("responseTimeMap is marked non-null but is null");
    }

    private void trackEventResponseTime(@NonNull Map<String, String> map, @NonNull Map<String, String> map2) {
        if (map != null) {
            if (map2 != null) {
                String str = map2.get(TelemetryEventStrings.Key.EVENT_NAME);
                String str2 = map2.get(TelemetryEventStrings.Key.EVENT_TYPE);
                if (str != null && str.contains(START)) {
                    map.put(str2 + "_start_time", map2.get(TelemetryEventStrings.Key.OCCUR_TIME));
                }
                if (str != null && str.contains(END)) {
                    map.put(str2 + "_end_time", map2.get(TelemetryEventStrings.Key.OCCUR_TIME));
                    return;
                }
                return;
            }
            throw new NullPointerException("event is marked non-null but is null");
        }
        throw new NullPointerException("responseTimeMap is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, String> aggregateEvent(@NonNull List<Map<String, String>> list) {
        String str;
        if (list != null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            for (Map<String, String> map : list) {
                String str2 = map.get(TelemetryEventStrings.Key.EVENT_NAME);
                String str3 = map.get(TelemetryEventStrings.Key.EVENT_TYPE);
                if (StringUtil.isNullOrEmpty(str2)) {
                    hashMap.putAll(applyAggregationRule(map));
                } else {
                    if (str2.contains(START)) {
                        String str4 = str3 + "_count";
                        String str5 = hashMap.get(str4);
                        if (str5 == null) {
                            str5 = "0";
                        }
                        hashMap.put(str4, String.valueOf(Integer.parseInt(str5) + 1));
                    }
                    boolean containsKey = map.containsKey(TelemetryEventStrings.Key.IS_SUCCESSFUL);
                    String str6 = TelemetryEventStrings.Value.FALSE;
                    if (containsKey) {
                        str = map.get(TelemetryEventStrings.Key.IS_SUCCESSFUL);
                    } else {
                        str = TelemetryEventStrings.Value.FALSE;
                    }
                    String str7 = str3 + TelemetryEventStrings.Key.IS_SUCCESSFUL;
                    if (!StringUtil.isNullOrEmpty(str)) {
                        str6 = str;
                    }
                    hashMap.put(str7, str6);
                    trackEventResponseTime(hashMap2, map);
                    hashMap.putAll(applyAggregationRule(map));
                }
            }
            calculateEventResponseTime(hashMap2, hashMap);
            return hashMap;
        }
        throw new NullPointerException("rawData is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, String> applyAggregationRule(@NonNull Map<String, String> map) {
        if (map != null) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!StringUtil.isNullOrEmpty(entry.getValue()) && !TelemetryAggregationRules.getInstance().isRedundant(entry.getKey())) {
                    hashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return hashMap;
        }
        throw new NullPointerException("properties is marked non-null but is null");
    }

    public ITelemetryAggregatedObserver getObserver() {
        return this.mObserver;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.microsoft.identity.common.java.telemetry.adapter.ITelemetryAdapter
    public void process(@NonNull List<Map<String, String>> list) {
        if (list != null) {
            this.mObserver.onReceived(aggregateEvent(list));
            return;
        }
        throw new NullPointerException("rawData is marked non-null but is null");
    }
}
