package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class d5 implements yo {

    /* renamed from: a */
    private final w2 f23931a;

    /* renamed from: b */
    private final com.ironsource.mediationsdk.e f23932b;

    /* renamed from: c */
    private boolean f23933c;

    public d5(w2 adTools, com.ironsource.mediationsdk.e auctionHandler) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(auctionHandler, "auctionHandler");
        this.f23931a = adTools;
        this.f23932b = auctionHandler;
    }

    @Override // com.ironsource.yo
    public void a(a0 instance, String str, rk publisherDataHolder) {
        kotlin.jvm.internal.r.g(instance, "instance");
        kotlin.jvm.internal.r.g(publisherDataHolder, "publisherDataHolder");
        this.f23932b.a(instance.h(), instance.q(), instance.l(), str);
        a(publisherDataHolder, instance.h(), str);
    }

    public static final void a(d5 this$0, ImpressionDataListener listener, ImpressionData impressionData) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(listener, "$listener");
        IronLog ironLog = IronLog.CALLBACK;
        w2 w2Var = this$0.f23931a;
        ironLog.verbose(o1.a(w2Var, "onImpressionSuccess " + listener.getClass().getSimpleName() + ": " + impressionData, (String) null, 2, (Object) null));
        listener.onImpressionSuccess(impressionData);
    }

    private final void a(rk rkVar, m5 m5Var, String str) {
        if (m5Var == null) {
            IronLog.INTERNAL.error(o1.a(this.f23931a, "reportImpressionDataToPublisher - no auctionResponseItem or listener", (String) null, 2, (Object) null));
            this.f23931a.e().h().g("reportImpressionDataToPublisher - no auctionResponseItem or listener");
            return;
        }
        ImpressionData a10 = m5Var.a(str);
        if (a10 != null) {
            for (ImpressionDataListener impressionDataListener : new HashSet(rkVar.a())) {
                this.f23931a.e(new ex(this, impressionDataListener, a10));
            }
        }
    }

    @Override // com.ironsource.yo
    public void a(List<? extends a0> waterfallInstances, a0 winnerInstance) {
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
        kotlin.jvm.internal.r.g(winnerInstance, "winnerInstance");
        if (this.f23933c) {
            return;
        }
        this.f23933c = true;
        m5 h10 = winnerInstance.h();
        this.f23932b.a(h10, winnerInstance.q(), winnerInstance.l());
        ArrayList<String> arrayList = new ArrayList<>();
        ConcurrentHashMap<String, m5> concurrentHashMap = new ConcurrentHashMap<>();
        for (a0 a0Var : waterfallInstances) {
            arrayList.add(a0Var.o());
            concurrentHashMap.put(a0Var.o(), a0Var.h());
        }
        this.f23932b.a(arrayList, concurrentHashMap, winnerInstance.q(), winnerInstance.l(), h10);
    }
}
