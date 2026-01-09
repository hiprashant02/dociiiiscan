package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class h {

    /* renamed from: c  reason: collision with root package name */
    public static final int f25683c = -1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f25684d = 0;

    /* renamed from: a  reason: collision with root package name */
    private ConcurrentHashMap<String, ArrayList<a>> f25685a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private int f25686b;

    /* loaded from: classes4.dex */
    public enum a {
        ISAuctionPerformanceDidntAttemptToLoad,
        ISAuctionPerformanceFailedToLoad,
        ISAuctionPerformanceLoadedSuccessfully,
        ISAuctionPerformanceFailedToShow,
        ISAuctionPerformanceShowedSuccessfully,
        ISAuctionPerformanceNotPartOfWaterfall
    }

    public h(List<NetworkSettings> list, int i10) {
        this.f25686b = i10;
        for (NetworkSettings networkSettings : list) {
            this.f25685a.put(networkSettings.getProviderName(), new ArrayList<>());
        }
    }

    public String a(String str) {
        ArrayList<a> arrayList = this.f25685a.get(str);
        String str2 = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<a> it2 = arrayList.iterator();
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                sb2.append(str2);
                sb2.append(it2.next().ordinal());
                str2 = sb2.toString();
                if (!it2.hasNext()) {
                    break;
                }
                str2 = str2 + SchemaConstants.SEPARATOR_COMMA;
                sb2 = new StringBuilder();
            }
        }
        return str2;
    }

    public void a(ConcurrentHashMap<String, a> concurrentHashMap) {
        if (this.f25686b == 0) {
            return;
        }
        for (String str : this.f25685a.keySet()) {
            a aVar = a.ISAuctionPerformanceNotPartOfWaterfall;
            if (concurrentHashMap.containsKey(str)) {
                aVar = concurrentHashMap.get(str);
            }
            ArrayList<a> arrayList = this.f25685a.get(str);
            if (this.f25686b != -1 && arrayList.size() == this.f25686b) {
                arrayList.remove(0);
            }
            arrayList.add(aVar);
        }
    }
}
