package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.a5;
import com.ironsource.bi;
import com.ironsource.c3;
import com.ironsource.c5;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.ib;
import com.ironsource.m5;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.demandOnly.a;
import com.ironsource.mediationsdk.demandOnly.b;
import com.ironsource.mediationsdk.demandOnly.m;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.nb;
import com.ironsource.nm;
import com.ironsource.o9;
import com.ironsource.pj;
import com.ironsource.zb;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class d extends m implements BannerSmashListener, a5 {

    /* renamed from: n  reason: collision with root package name */
    private ib f25506n;

    /* renamed from: o  reason: collision with root package name */
    private ib f25507o;

    /* renamed from: p  reason: collision with root package name */
    private String f25508p;

    /* renamed from: q  reason: collision with root package name */
    private String f25509q;

    /* renamed from: r  reason: collision with root package name */
    private c5 f25510r;

    /* renamed from: s  reason: collision with root package name */
    private com.ironsource.mediationsdk.e f25511s;

    /* renamed from: t  reason: collision with root package name */
    private ISDemandOnlyBannerLayout f25512t;

    /* renamed from: u  reason: collision with root package name */
    private final bi f25513u;

    /* renamed from: v  reason: collision with root package name */
    private final bi.a f25514v;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ironsource.mediationsdk.i f25515a;

        a(com.ironsource.mediationsdk.i iVar) {
            this.f25515a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a(83500, (Object[][]) null);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("auction waterfallString = " + this.f25515a.q());
            d.this.a(83510, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f25515a.q()}});
            d.this.f25511s.a(ContextProvider.getInstance().getApplicationContext(), this.f25515a, d.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("load timed out state=" + d.this.k());
            d.this.a(new IronSourceError(608, "load timed out"));
        }
    }

    public d(String str, String str2, NetworkSettings networkSettings, long j10, AbstractAdapter abstractAdapter, com.ironsource.mediationsdk.e eVar) {
        super(new c3(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.f25513u = nm.S().k();
        this.f25514v = nm.M().e();
        this.f25638f = j10;
        this.f25508p = str;
        this.f25509q = str2;
        this.f25510r = new c5();
        this.f25633a.initBannerForBidding(str, str2, this.f25635c, this);
        this.f25511s = eVar;
    }

    private void c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (!a(m.a.LOAD_IN_PROGRESS)) {
            return;
        }
        if (str == null) {
            ironLog.verbose("serverData is null");
            a(new IronSourceError(618, "No available ad to load"));
            return;
        }
        a(83302, (Object[][]) null);
        this.f25507o = new ib();
        this.f25633a.initBannerForBidding(this.f25508p, this.f25509q, this.f25635c, this);
        this.f25633a.loadBannerForDemandOnlyForBidding(this.f25635c, str, this.f25512t, this);
    }

    private boolean t() {
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.f25512t;
        if (iSDemandOnlyBannerLayout != null && !iSDemandOnlyBannerLayout.isDestroyed()) {
            return false;
        }
        return true;
    }

    private void u() {
        IronLog.INTERNAL.verbose();
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(q()));
    }

    private void v() {
        this.f25639g = null;
        this.f25640h = null;
        this.f25510r = new c5();
    }

    private void w() {
        IronLog.INTERNAL.verbose();
        a(new b());
    }

    @Override // com.ironsource.mediationsdk.demandOnly.m
    public Map<String, Object> j() {
        String str;
        HashMap hashMap = new HashMap();
        try {
            if (t()) {
                hashMap.put("reason", "banner is destroyed");
            } else {
                com.ironsource.mediationsdk.l.a(hashMap, this.f25512t.getSize());
            }
            AbstractAdapter abstractAdapter = this.f25633a;
            String str2 = "";
            if (abstractAdapter == null) {
                str = "";
            } else {
                str = abstractAdapter.getVersion();
            }
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, str);
            AbstractAdapter abstractAdapter2 = this.f25633a;
            if (abstractAdapter2 != null) {
                str2 = abstractAdapter2.getCoreSDKVersion();
            }
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, str2);
            hashMap.put("spId", this.f25634b.i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f25634b.a());
            hashMap.put(IronSourceConstants.EVENTS_DEMAND_ONLY, 1);
            if (o()) {
                hashMap.put("isOneFlow", 1);
            }
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            hashMap.put("instanceType", Integer.valueOf(this.f25634b.d()));
            if (!TextUtils.isEmpty(this.f25639g)) {
                hashMap.put("auctionId", this.f25639g);
            }
            JSONObject jSONObject = this.f25640h;
            if (jSONObject != null && jSONObject.length() > 0) {
                hashMap.put("genericParams", this.f25640h);
            }
            if (!TextUtils.isEmpty(this.f25642j)) {
                hashMap.put("dynamicDemandSource", this.f25642j);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Instance: " + h() + TokenAuthenticationScheme.SCHEME_DELIMITER + e10.getMessage());
        }
        return hashMap;
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash - " + s());
        a(3008, (Object[][]) null);
        if (!t()) {
            this.f25512t.getListener().a(l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash - " + s());
        a(3304, (Object[][]) null);
        if (!t()) {
            this.f25512t.getListener().b(l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash - " + s());
        a(83300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.f25507o))}});
        a(ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash = " + s());
        bi biVar = this.f25513u;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        int a10 = biVar.a(ad_unit);
        a(b.c.f25496d, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(a10)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.f25507o))}});
        if (!a(m.a.LOAD_IN_PROGRESS, m.a.LOADED)) {
            return;
        }
        p();
        if (!t()) {
            this.f25512t.a(view, layoutParams);
        }
        a(3005, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(a10)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.f25506n))}});
        this.f25514v.b(ad_unit);
        a(this.f25510r.c(), IronSourceUtils.getCurrentMethodName());
        if (!t()) {
            this.f25512t.getListener().c(l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        if (a(m.a.LOADED, m.a.SHOW_IN_PROGRESS)) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("smash - " + s());
            a(3009, (Object[][]) null);
            a(this.f25510r.a(), IronSourceUtils.getCurrentMethodName());
            if (!t()) {
                this.f25512t.getListener().d(l());
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash - " + s() + TokenAuthenticationScheme.SCHEME_DELIMITER + ironSourceError.toString());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash - " + s());
    }

    com.ironsource.mediationsdk.i q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(h());
        com.ironsource.mediationsdk.i iVar = new com.ironsource.mediationsdk.i(IronSource.AD_UNIT.BANNER);
        iVar.a(arrayList);
        iVar.d("" + i() + h());
        iVar.c(l());
        iVar.b(IronSourceUtils.isEncryptedResponse());
        iVar.a(true);
        iVar.c(true);
        iVar.a(this.f25512t.getSize());
        return iVar;
    }

    public void r() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        a(new m.a[]{m.a.LOADED, m.a.LOAD_IN_PROGRESS, m.a.SHOW_IN_PROGRESS}, m.a.NOT_LOADED);
        if (t()) {
            ironLog.error("Banner is null or already destroyed and can't be used anymore");
            return;
        }
        p();
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.f25512t;
        if (iSDemandOnlyBannerLayout != null) {
            iSDemandOnlyBannerLayout.a();
        }
        this.f25512t = null;
        AbstractAdapter abstractAdapter = this.f25633a;
        if (abstractAdapter == null) {
            ironLog.error("can't destroy adapter. mAdapter == null");
        } else {
            abstractAdapter.destroyBanner(this.f25635c);
        }
        a(3305, (Object[][]) null);
        ironLog.verbose("banner layout was destroyed. bannerId: " + l());
    }

    public String s() {
        if (this.f25634b.h().isMultipleInstances()) {
            return this.f25634b.h().getProviderTypeForReflection();
        }
        return this.f25634b.h().getProviderName();
    }

    @Override // com.ironsource.s4
    public void a(int i10, String str, int i11, String str2, long j10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("Auction failed. error " + i10 + " - " + str);
        this.f25639g = null;
        this.f25640h = null;
        a(b.c.f25499g, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i10)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}, new Object[]{IronSourceConstants.EVENTS_EXT1, k()}});
        if (a(m.a.LOAD_IN_PROGRESS)) {
            a(new IronSourceError(621, "No available ad to load"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, Object[][] objArr) {
        Map<String, Object> j10 = j();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    if (objArr2[1] != null) {
                        j10.put(objArr2[0].toString(), objArr2[1]);
                    }
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
        pj.i().a(new zb(i10, new JSONObject(j10)));
    }

    @Override // com.ironsource.a5
    public void a(d.a aVar, int i10, long j10, int i11, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        this.f25639g = aVar.a();
        this.f25640h = aVar.f();
        a.C0408a c0408a = new a.C0408a(aVar.h());
        if (!TextUtils.isEmpty(str)) {
            a(88002, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i11)}, new Object[]{"reason", str}});
        }
        a(b.c.f25500h, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}});
        a(b.c.f25502j, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, c0408a.b()}});
        if (a(m.a.LOAD_IN_PROGRESS)) {
            if (c0408a.isEmpty()) {
                IronSourceError ironSourceError = new IronSourceError(3306, "There is no available ad to load");
                ironLog.error("loadBanner - empty waterfall");
                a(ironSourceError);
                return;
            }
            m5 m5Var = c0408a.get(0);
            this.f25510r.a(m5Var.b());
            this.f25510r.c(m5Var.h());
            this.f25510r.b(m5Var.g());
            String k10 = m5Var.k();
            b(k10);
            c(k10);
        }
    }

    public void a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("state=" + k());
        if (iSDemandOnlyBannerLayout == null) {
            a(b.c.f25497e, new Object[][]{new Object[]{"reason", "bannerLayout is null | state: " + k()}});
            return;
        }
        m.a[] aVarArr = {m.a.NOT_LOADED, m.a.LOADED};
        m.a aVar = m.a.LOAD_IN_PROGRESS;
        m.a a10 = a(aVarArr, aVar);
        if (a10 == aVar || a10 == m.a.SHOW_IN_PROGRESS) {
            if (iSDemandOnlyBannerLayout.isDestroyed()) {
                a(b.c.f25497e, new Object[][]{new Object[]{"reason", "bannerLayout is destroyed | state: " + k()}});
                return;
            }
            String str = "banner layout in blocking state | state: " + k();
            iSDemandOnlyBannerLayout.getListener().a(l(), new IronSourceError(619, str));
            a(b.c.f25497e, new Object[][]{new Object[]{"reason", str}});
            return;
        }
        v();
        a(3002, (Object[][]) null);
        if (!o()) {
            ironLog.verbose("can't load banner when isOneFlow = false");
            a(new IronSourceError(1063, "Missing configuration settings"));
            return;
        }
        this.f25512t = iSDemandOnlyBannerLayout;
        this.f25506n = new ib();
        w();
        if (this.f25511s.a()) {
            u();
            return;
        }
        ironLog.verbose("can't load the banner the auction isn't enabled");
        a(new IronSourceError(1063, "Missing server configuration"));
    }

    public void a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, o oVar) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("state=" + k());
        if (iSDemandOnlyBannerLayout == null) {
            a(b.c.f25497e, new Object[][]{new Object[]{"reason", "bannerLayout is null | state: " + k()}});
            return;
        }
        m.a[] aVarArr = {m.a.NOT_LOADED, m.a.LOADED};
        m.a aVar = m.a.LOAD_IN_PROGRESS;
        m.a a10 = a(aVarArr, aVar);
        if (a10 == aVar || a10 == m.a.SHOW_IN_PROGRESS) {
            if (iSDemandOnlyBannerLayout.isDestroyed()) {
                a(b.c.f25497e, new Object[][]{new Object[]{"reason", "bannerLayout is destroyed | state: " + k()}});
                return;
            }
            String str = "banner layout in blocking state | state: " + k();
            iSDemandOnlyBannerLayout.getListener().a(l(), new IronSourceError(619, str));
            a(b.c.f25497e, new Object[][]{new Object[]{"reason", str}});
            return;
        }
        v();
        a(3002, (Object[][]) null);
        if (iSDemandOnlyBannerLayout.isDestroyed()) {
            a(new IronSourceError(610, "bannerLayout is destroyed"));
            return;
        }
        this.f25512t = iSDemandOnlyBannerLayout;
        if (!n()) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadBannerForBidder in IAB flow must be called by bidder instances");
            a(3300, (Object[][]) null);
            a(buildLoadFailedError);
            return;
        }
        try {
            d.a aVar2 = (d.a) oVar.a(new nb());
            m5 a11 = new a.C0408a(aVar2.h()).a(h());
            if (a11 == null) {
                IronSourceError buildLoadFailedError2 = ErrorBuilder.buildLoadFailedError("loadBannerForBidder invalid enriched ADM");
                a(3300, (Object[][]) null);
                a(buildLoadFailedError2);
                return;
            }
            String k10 = a11.k();
            if (k10 == null) {
                ironLog.error("serverData is null");
                a(new IronSourceError(618, "No available ad to load"));
                return;
            }
            b(k10);
            a(aVar2.a());
            a(aVar2.f());
            a(83302, (Object[][]) null);
            this.f25510r.a(a11.b());
            this.f25506n = new ib();
            w();
            this.f25633a.initBannerForBidding(this.f25508p, this.f25509q, this.f25635c, this);
            this.f25633a.loadBannerForDemandOnlyForBidding(this.f25635c, k10, iSDemandOnlyBannerLayout, this);
        } catch (Exception e10) {
            o9.d().a(e10);
            a(ErrorBuilder.buildLoadFailedError("loadBannerForBidder: Exception= " + e10.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("error = " + ironSourceError.getErrorMessage() + " smash - " + s());
        if (a(m.a.LOAD_IN_PROGRESS, m.a.NOT_LOADED)) {
            p();
            a(ironSourceError, ib.a(this.f25506n));
            a(this.f25510r.b(), IronSourceUtils.getCurrentMethodName());
            if (t()) {
                return;
            }
            this.f25512t.getListener().a(l(), ironSourceError);
        }
    }

    private void a(IronSourceError ironSourceError, long j10) {
        if (ironSourceError.getErrorCode() == 606) {
            a(3306, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}});
        } else {
            a(3300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}});
        }
    }

    private void a(List<String> list, String str) {
        a(list, h(), i(), this.f25642j, str);
    }

    @Override // com.ironsource.s4
    public void a(List<m5> list, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str2) {
        IronLog.INTERNAL.error("onAuctionSuccess - Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
    }
}
