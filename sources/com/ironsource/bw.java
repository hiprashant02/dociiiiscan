package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public abstract class bw {

    /* renamed from: d  reason: collision with root package name */
    public static final a f23765d = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final w2 f23766a;

    /* renamed from: b  reason: collision with root package name */
    private final w1 f23767b;

    /* renamed from: c  reason: collision with root package name */
    private final yo f23768c;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final bw a(w2 adTools, w1 adUnitData) {
            kotlin.jvm.internal.r.g(adTools, "adTools");
            kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
            if (adUnitData.t()) {
                return new p5(adTools, adUnitData);
            }
            return new go(adTools, adUnitData);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements yo {
        b() {
        }
    }

    public bw(w2 adTools, w1 adUnitData) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        this.f23766a = adTools;
        this.f23767b = adUnitData;
        this.f23768c = new b();
    }

    private final a0 a(m5 m5Var, j5 j5Var, d0 d0Var, h0 h0Var) {
        String c10;
        String str;
        w1 w1Var = this.f23767b;
        String c11 = m5Var.c();
        kotlin.jvm.internal.r.f(c11, "item.instanceName");
        NetworkSettings a10 = w1Var.a(c11);
        if (a10 == null) {
            c10 = m5Var.c();
            kotlin.jvm.internal.r.f(c10, "item.instanceName");
            str = "Could not find matching provider settings for auction response item";
        } else if (h0Var != null) {
            com.ironsource.mediationsdk.c.b().b(a10, this.f23767b.b().a(), this.f23767b.b().b());
            int f10 = this.f23766a.f();
            w1 w1Var2 = this.f23767b;
            return d0Var.a(new b0(w1Var2, a10, j5Var, new c3(a10, w1Var2.b(a10), this.f23767b.b().a()), m5Var, f10), h0Var);
        } else {
            c10 = m5Var.c();
            kotlin.jvm.internal.r.f(c10, "item.instanceName");
            str = "Could not find matching adInstancePayload for auction response item";
        }
        a(str, c10);
        return null;
    }

    public abstract void a(d0 d0Var, cw cwVar);

    public final dw a(List<? extends m5> waterfallItems, Map<String, h0> adInstancePayloads, j5 auctionData, d0 adInstanceFactory) {
        kotlin.jvm.internal.r.g(waterfallItems, "waterfallItems");
        kotlin.jvm.internal.r.g(adInstancePayloads, "adInstancePayloads");
        kotlin.jvm.internal.r.g(auctionData, "auctionData");
        kotlin.jvm.internal.r.g(adInstanceFactory, "adInstanceFactory");
        IronLog ironLog = IronLog.INTERNAL;
        w2 w2Var = this.f23766a;
        ironLog.verbose(o1.a(w2Var, "waterfall.size() = " + waterfallItems.size(), (String) null, 2, (Object) null));
        ArrayList arrayList = new ArrayList();
        int size = waterfallItems.size();
        for (int i10 = 0; i10 < size; i10++) {
            m5 m5Var = waterfallItems.get(i10);
            a0 a10 = a(m5Var, auctionData, adInstanceFactory, adInstancePayloads.get(m5Var.c()));
            if (a10 != null && a10.g() != null) {
                arrayList.add(a10);
            }
        }
        dw dwVar = new dw(arrayList);
        IronLog.INTERNAL.verbose(o1.a(this.f23766a, "updateWaterfall() - next waterfall is " + dwVar + ".toWaterfallString()", (String) null, 2, (Object) null));
        return dwVar;
    }

    public yo a() {
        return this.f23768c;
    }

    private final void a(String str, String str2) {
        String str3 = str + " - item = " + str2;
        IronLog.INTERNAL.error(o1.a(this.f23766a, str3, (String) null, 2, (Object) null));
        this.f23766a.e().h().h(str3);
    }
}
