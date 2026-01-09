package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class p5 extends bw {

    /* renamed from: e */
    private final w2 f26595e;

    /* renamed from: f */
    private final w1 f26596f;

    /* renamed from: g */
    private final q5 f26597g;

    /* renamed from: h */
    private final yo f26598h;

    /* renamed from: i */
    private final go f26599i;

    /* renamed from: j */
    private r5 f26600j;

    /* loaded from: classes4.dex */
    public static final class a implements r5 {

        /* renamed from: b */
        final /* synthetic */ d0 f26602b;

        /* renamed from: c */
        final /* synthetic */ cw f26603c;

        a(d0 d0Var, cw cwVar) {
            p5.this = r1;
            this.f26602b = d0Var;
            this.f26603c = cwVar;
        }

        @Override // com.ironsource.r5
        public void a(int i10, String errorReason) {
            kotlin.jvm.internal.r.g(errorReason, "errorReason");
            this.f26603c.a(i10, errorReason);
        }

        @Override // com.ironsource.r5
        public void a(int i10, String errorMessage, int i11, String auctionFallback, long j10) {
            kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
            kotlin.jvm.internal.r.g(auctionFallback, "auctionFallback");
            p5.this.f26595e.a(new yz(p5.this, this.f26602b, this.f26603c, i10, errorMessage, i11, auctionFallback, j10));
        }

        public static final void a(p5 this$0, d0 adInstanceFactory, cw waterfallFetcherListener, int i10, String errorMessage, int i11, String auctionFallback, long j10) {
            kotlin.jvm.internal.r.g(this$0, "this$0");
            kotlin.jvm.internal.r.g(adInstanceFactory, "$adInstanceFactory");
            kotlin.jvm.internal.r.g(waterfallFetcherListener, "$waterfallFetcherListener");
            kotlin.jvm.internal.r.g(errorMessage, "$errorMessage");
            kotlin.jvm.internal.r.g(auctionFallback, "$auctionFallback");
            this$0.f26600j = null;
            this$0.a(adInstanceFactory, waterfallFetcherListener, i10, errorMessage, i11, auctionFallback, j10);
        }

        public static final void a(p5 this$0, d0 adInstanceFactory, cw waterfallFetcherListener, List newWaterfall, Map adInstancePayloads, String auctionId, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str) {
            kotlin.jvm.internal.r.g(this$0, "this$0");
            kotlin.jvm.internal.r.g(adInstanceFactory, "$adInstanceFactory");
            kotlin.jvm.internal.r.g(waterfallFetcherListener, "$waterfallFetcherListener");
            kotlin.jvm.internal.r.g(newWaterfall, "$newWaterfall");
            kotlin.jvm.internal.r.g(adInstancePayloads, "$adInstancePayloads");
            kotlin.jvm.internal.r.g(auctionId, "$auctionId");
            this$0.f26600j = null;
            this$0.a(adInstanceFactory, waterfallFetcherListener, newWaterfall, adInstancePayloads, auctionId, m5Var, jSONObject, jSONObject2, i10, j10, i11, str);
        }

        @Override // com.ironsource.r5
        public void a(List<m5> newWaterfall, Map<String, h0> adInstancePayloads, String auctionId, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str) {
            kotlin.jvm.internal.r.g(newWaterfall, "newWaterfall");
            kotlin.jvm.internal.r.g(adInstancePayloads, "adInstancePayloads");
            kotlin.jvm.internal.r.g(auctionId, "auctionId");
            p5.this.f26595e.a(new xz(p5.this, this.f26602b, this.f26603c, newWaterfall, adInstancePayloads, auctionId, m5Var, jSONObject, jSONObject2, i10, j10, i11, str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(w2 adTools, w1 adUnitData) {
        super(adTools, adUnitData);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        this.f26595e = adTools;
        this.f26596f = adUnitData;
        q5 q5Var = new q5(adTools, adUnitData);
        this.f26597g = q5Var;
        this.f26598h = q5Var.b();
        this.f26599i = new go(adTools, adUnitData);
    }

    @Override // com.ironsource.bw
    public yo a() {
        return this.f26598h;
    }

    @Override // com.ironsource.bw
    public void a(d0 adInstanceFactory, cw waterfallFetcherListener) {
        kotlin.jvm.internal.r.g(adInstanceFactory, "adInstanceFactory");
        kotlin.jvm.internal.r.g(waterfallFetcherListener, "waterfallFetcherListener");
        a aVar = new a(adInstanceFactory, waterfallFetcherListener);
        this.f26597g.a(aVar);
        this.f26600j = aVar;
    }

    public final void a(d0 d0Var, cw cwVar, int i10, String str, int i11, String str2, long j10) {
        IronLog.INTERNAL.verbose(o1.a(this.f26595e, "Auction failed | moving to fallback waterfall (error " + i10 + " - " + str + ')', (String) null, 2, (Object) null));
        this.f26595e.e().b().a(j10, i10, str);
        this.f26599i.a(cwVar, i11, str2, d0Var);
    }

    public final void a(d0 d0Var, cw cwVar, List<m5> list, Map<String, h0> map, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str2) {
        IronLog.INTERNAL.verbose(o1.a(this.f26595e, (String) null, (String) null, 3, (Object) null));
        j5 j5Var = new j5(str, jSONObject, m5Var, i10, "");
        if (!TextUtils.isEmpty(str2)) {
            this.f26595e.e().h().a(i11, str2);
        }
        a(jSONObject2);
        dw a10 = a(list, map, j5Var, d0Var);
        this.f26595e.e().a(new u4(j5Var));
        this.f26595e.e().b().a(j10, this.f26596f.v());
        this.f26595e.e().b().c(a10.d());
        a(a10, cwVar);
    }

    private final void a(dw dwVar, cw cwVar) {
        this.f26595e.h().a(dwVar);
        cwVar.a(dwVar);
    }

    private final void a(JSONObject jSONObject) {
        int i10;
        if (jSONObject == null) {
            this.f26596f.b(false);
            IronLog ironLog = IronLog.INTERNAL;
            w2 w2Var = this.f26595e;
            ironLog.verbose(o1.a(w2Var, "loading configuration from auction response is null, using the following: " + this.f26596f.v(), (String) null, 2, (Object) null));
            return;
        }
        try {
            try {
                if (jSONObject.has(com.ironsource.mediationsdk.d.f25446x) && (i10 = jSONObject.getInt(com.ironsource.mediationsdk.d.f25446x)) > 0) {
                    this.f26596f.a(i10);
                }
                if (jSONObject.has(com.ironsource.mediationsdk.d.f25447y)) {
                    this.f26596f.a(jSONObject.getBoolean(com.ironsource.mediationsdk.d.f25447y));
                }
                this.f26596f.b(jSONObject.optBoolean(com.ironsource.mediationsdk.d.f25448z, false));
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("failed to update loading configuration for" + this.f26596f.b().a() + " Error: " + e10.getMessage());
                ironLog2.verbose(o1.a(this.f26595e, this.f26596f.v(), (String) null, 2, (Object) null));
            }
        } finally {
            IronLog.INTERNAL.verbose(o1.a(this.f26595e, this.f26596f.v(), (String) null, 2, (Object) null));
        }
    }
}
