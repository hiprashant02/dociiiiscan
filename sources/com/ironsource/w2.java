package com.ironsource;

import com.ironsource.bi;
import com.ironsource.e2;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes4.dex */
public class w2 extends o1 {

    /* renamed from: g  reason: collision with root package name */
    private final o1 f28197g;

    /* renamed from: h  reason: collision with root package name */
    private final s2 f28198h;

    /* renamed from: i  reason: collision with root package name */
    private g5 f28199i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(o1 adTools, w1 adUnitData, e2.b level) {
        super(adTools, level);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(level, "level");
        this.f28197g = adTools;
        s2 a10 = wt.a(adUnitData, adUnitData.e().c());
        kotlin.jvm.internal.r.f(a10, "getAdUnitPerformance(\n  …auctionSavedHistoryLimit)");
        this.f28198h = a10;
    }

    public final BaseAdAdapter<?, ?> a(b0 instanceData) {
        kotlin.jvm.internal.r.g(instanceData, "instanceData");
        return com.ironsource.mediationsdk.c.b().a(instanceData.u(), instanceData.h(), instanceData.i().b().b());
    }

    public final void c(ir task) {
        kotlin.jvm.internal.r.g(task, "task");
        xt.a(xt.f28402a, task, 0L, 2, null);
    }

    public final String e(String serverData) {
        kotlin.jvm.internal.r.g(serverData, "serverData");
        String c10 = com.ironsource.mediationsdk.d.b().c(serverData);
        kotlin.jvm.internal.r.f(c10, "getInstance().getDynamic…romServerData(serverData)");
        return c10;
    }

    public final s2 h() {
        return this.f28198h;
    }

    public final g5 i() {
        return this.f28199i;
    }

    public final String j() {
        return com.ironsource.mediationsdk.p.m().l();
    }

    public final Map<String, String> k() {
        return com.ironsource.mediationsdk.p.m().s();
    }

    public final IronSourceSegment l() {
        return wt.a();
    }

    public final bi.a m() {
        return nm.f26352r.a().e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(w2 adUnitTools, e2.b level) {
        super(adUnitTools, level);
        kotlin.jvm.internal.r.g(adUnitTools, "adUnitTools");
        kotlin.jvm.internal.r.g(level, "level");
        this.f28197g = adUnitTools.f28197g;
        this.f28198h = adUnitTools.f28198h;
        this.f28199i = adUnitTools.f28199i;
    }

    public final BaseAdAdapter<?, ?> a(NetworkSettings providerSettings, IronSource.AD_UNIT adFormat, UUID adId) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(adId, "adId");
        return com.ironsource.mediationsdk.c.b().a(providerSettings, adFormat, adId);
    }

    public final String a(long j10, String instanceName) {
        kotlin.jvm.internal.r.g(instanceName, "instanceName");
        String transId = IronSourceUtils.getTransId(j10, instanceName);
        kotlin.jvm.internal.r.f(transId, "getTransId(timeStamp, instanceName)");
        return transId;
    }

    public final void a(g5 g5Var) {
        this.f28199i = g5Var;
    }
}
