package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.c3;
import com.ironsource.h7;
import com.ironsource.ib;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.nk;
import com.ironsource.o9;
import com.ironsource.pj;
import com.ironsource.rt;
import com.ironsource.wp;
import com.ironsource.y7;
import com.ironsource.zb;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class x extends y implements BannerSmashListener, rt.a, y7 {

    /* renamed from: h  reason: collision with root package name */
    private k f26066h;

    /* renamed from: i  reason: collision with root package name */
    private rt f26067i;

    /* renamed from: j  reason: collision with root package name */
    private a f26068j;

    /* renamed from: k  reason: collision with root package name */
    private wp f26069k;

    /* renamed from: l  reason: collision with root package name */
    private IronSourceBannerLayout f26070l;

    /* renamed from: m  reason: collision with root package name */
    private String f26071m;

    /* renamed from: n  reason: collision with root package name */
    private JSONObject f26072n;

    /* renamed from: o  reason: collision with root package name */
    private int f26073o;

    /* renamed from: p  reason: collision with root package name */
    private String f26074p;

    /* renamed from: q  reason: collision with root package name */
    private h7 f26075q;

    /* renamed from: r  reason: collision with root package name */
    private final Object f26076r;

    /* renamed from: s  reason: collision with root package name */
    private ib f26077s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f26078t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f26079u;

    /* renamed from: v  reason: collision with root package name */
    private JSONObject f26080v;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes4.dex */
    public enum a {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        LOAD_FAILED,
        DESTROYED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(k kVar, wp wpVar, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i10, String str, JSONObject jSONObject, int i11, String str2, boolean z10) {
        super(new c3(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.f26076r = new Object();
        this.f26068j = a.NONE;
        this.f26066h = kVar;
        this.f26067i = new rt(kVar.e());
        this.f26069k = wpVar;
        this.f26094f = i10;
        this.f26071m = str;
        this.f26073o = i11;
        this.f26074p = str2;
        this.f26072n = jSONObject;
        this.f26078t = z10;
        this.f26080v = null;
        if (r()) {
            u();
        }
    }

    private void A() {
        IronLog.INTERNAL.verbose();
        a(a.INIT_IN_PROGRESS);
        F();
        try {
            if (this.f26089a != null) {
                if (p()) {
                    this.f26089a.initBannerForBidding(this.f26066h.a(), this.f26066h.i(), this.f26092d, this);
                } else {
                    this.f26089a.initBanners(this.f26066h.a(), this.f26066h.i(), this.f26092d, this);
                }
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Exception while trying to init banner from " + this.f26089a.getProviderName() + ", exception =  " + th2.getLocalizedMessage());
            onBannerInitFailed(new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION, th2.getLocalizedMessage()));
            a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th2.getLocalizedMessage()}});
        }
    }

    private boolean B() {
        boolean z10;
        synchronized (this.f26076r) {
            if (this.f26068j == a.DESTROYED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    private boolean C() {
        boolean z10;
        synchronized (this.f26076r) {
            if (this.f26068j == a.LOADED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    private void F() {
        if (this.f26089a == null) {
            return;
        }
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (!TextUtils.isEmpty(pluginType)) {
                this.f26089a.setPluginData(pluginType);
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Exception while trying to set custom params from " + this.f26089a.getProviderName() + ", exception =  " + th2.getLocalizedMessage());
            a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_internal)}, new Object[]{"reason", th2.getLocalizedMessage()}});
        }
    }

    private boolean b(int i10) {
        if (i10 != 3005 && i10 != 3002 && i10 != 3012 && i10 != 3015 && i10 != 3008 && i10 != 3305 && i10 != 3300 && i10 != 3306 && i10 != 3307 && i10 != 3302 && i10 != 3303 && i10 != 3304 && i10 != 3009) {
            return false;
        }
        return true;
    }

    private void u() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("isBidder = " + p() + ", shouldEarlyInit = " + s());
        this.f26079u = true;
        A();
    }

    public void D() {
        this.f26089a.onBannerViewBound(this.f26090b.h().getBannerSettings());
    }

    public void E() {
        this.f26089a.onBannerViewWillBind(this.f26090b.h().getBannerSettings());
    }

    @Override // com.ironsource.rt.a
    public void a() {
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        a aVar = a.INIT_IN_PROGRESS;
        a aVar2 = a.LOAD_FAILED;
        if (a(aVar, aVar2)) {
            ironLog.verbose("init timed out");
            ironSourceError = new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT, "Timed out");
        } else if (!a(a.LOADING, aVar2)) {
            ironLog.error("unexpected state - " + this.f26068j);
            return;
        } else {
            ironLog.verbose("load timed out");
            ironSourceError = new IronSourceError(608, "Timed out");
        }
        a(ironSourceError);
    }

    @Override // com.ironsource.y7
    public void collectBiddingData(AdData adData, BiddingDataCallback biddingDataCallback) {
        JSONObject jSONObject;
        a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN);
        if (adData != null) {
            jSONObject = nk.a(adData.getAdUnitData());
        } else {
            jSONObject = null;
        }
        try {
            this.f26089a.collectBannerBiddingData(this.f26092d, jSONObject, biddingDataCallback);
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Exception while trying to collectBannerBiddingData from " + this.f26089a.getProviderName() + ", exception =  " + th2.getLocalizedMessage());
        }
    }

    @Override // com.ironsource.mediationsdk.y
    public IronSource.AD_UNIT d() {
        return IronSource.AD_UNIT.BANNER;
    }

    @Override // com.ironsource.mediationsdk.y
    public String k() {
        return "ProgBannerSmash";
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.INTERNAL.verbose(f());
        a(3008);
        wp wpVar = this.f26069k;
        if (wpVar != null) {
            wpVar.b(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose(f());
        a(3304);
        wp wpVar = this.f26069k;
        if (wpVar != null) {
            wpVar.c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(y() + "error = " + ironSourceError);
        this.f26067i.e();
        if (a(a.LOADING, a.LOAD_FAILED)) {
            a(ironSourceError);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        int i10;
        int i11;
        IronLog.INTERNAL.verbose(f());
        this.f26067i.e();
        if (a(a.LOADING, a.LOADED)) {
            if (this.f26078t) {
                i11 = IronSourceConstants.BN_INSTANCE_RELOAD_SUCCESS;
            } else {
                i11 = 3005;
            }
            a(i11, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.f26077s))}});
            wp wpVar = this.f26069k;
            if (wpVar != null) {
                wpVar.a(this, view, layoutParams);
                return;
            }
            return;
        }
        if (this.f26078t) {
            i10 = IronSourceConstants.BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS;
        } else {
            i10 = IronSourceConstants.BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS;
        }
        a(i10);
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
        IronLog.INTERNAL.verbose(f());
        a(IronSourceConstants.BN_INSTANCE_DISMISS_SCREEN);
        wp wpVar = this.f26069k;
        if (wpVar != null) {
            wpVar.e(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
        IronLog.INTERNAL.verbose(f());
        a(IronSourceConstants.BN_INSTANCE_PRESENT_SCREEN);
        wp wpVar = this.f26069k;
        if (wpVar != null) {
            wpVar.d(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        if (C()) {
            a(3009);
            wp wpVar = this.f26069k;
            if (wpVar != null) {
                wpVar.a(this);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.f26068j);
        a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 1}, new Object[]{"reason", "Wrong State - " + this.f26068j}, new Object[]{IronSourceConstants.EVENTS_EXT1, c()}});
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(y() + "error = " + ironSourceError);
        this.f26067i.e();
        if (a(a.INIT_IN_PROGRESS, a.NONE)) {
            wp wpVar = this.f26069k;
            if (wpVar != null) {
                wpVar.a(ironSourceError, this, false);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.f26068j);
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
        String str;
        IronLog.INTERNAL.verbose(f());
        if (a(a.INIT_IN_PROGRESS, a.READY_TO_LOAD)) {
            if (this.f26079u) {
                this.f26079u = false;
            } else if (!p()) {
                if (!l.c(this.f26070l)) {
                    if (this.f26070l == null) {
                        str = "banner is null";
                    } else {
                        str = "banner is destroyed";
                    }
                    this.f26069k.a(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, str), this, false);
                    return;
                }
                a((String) null, this.f26080v);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.y
    public void q() {
        this.f26067i.d();
        super.q();
    }

    public void t() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        a(3305);
        a(a.DESTROYED);
        AbstractAdapter abstractAdapter = this.f26089a;
        if (abstractAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            abstractAdapter.destroyBanner(this.f26090b.h().getBannerSettings());
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("Exception while trying to destroy banner from " + this.f26089a.getProviderName() + ", exception =  " + th2.getLocalizedMessage());
            a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_destroy)}, new Object[]{"reason", th2.getLocalizedMessage()}});
        }
    }

    public String v() {
        if (!TextUtils.isEmpty(this.f26090b.h().getAdSourceNameForEvents())) {
            return this.f26090b.h().getAdSourceNameForEvents();
        }
        return i();
    }

    public AbstractAdapter w() {
        return this.f26089a;
    }

    public String x() {
        return this.f26071m;
    }

    public String y() {
        return String.format("%s - ", f());
    }

    public String z() {
        return this.f26090b.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(k kVar, wp wpVar, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i10, boolean z10) {
        this(kVar, wpVar, networkSettings, abstractAdapter, i10, "", null, 0, "", z10);
    }

    public void a(int i10) {
        a(i10, (Object[][]) null);
    }

    public void a(int i10, Object[][] objArr) {
        Map<String, Object> m10 = m();
        if (B()) {
            m10.put("reason", "banner is destroyed");
        } else {
            IronSourceBannerLayout ironSourceBannerLayout = this.f26070l;
            if (ironSourceBannerLayout != null) {
                l.a(m10, ironSourceBannerLayout.getSize());
            }
        }
        if (!TextUtils.isEmpty(this.f26071m)) {
            m10.put("auctionId", this.f26071m);
        }
        JSONObject jSONObject = this.f26072n;
        if (jSONObject != null && jSONObject.length() > 0) {
            m10.put("genericParams", this.f26072n);
        }
        h7 h7Var = this.f26075q;
        if (h7Var != null) {
            m10.put("placement", h7Var.getPlacementName());
        }
        if (b(i10)) {
            pj.i().a(m10, this.f26073o, this.f26074p);
        }
        m10.put("sessionDepth", Integer.valueOf(this.f26094f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m10.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(c() + " smash: BN sendMediationEvent " + Log.getStackTraceString(e10));
            }
        }
        pj.i().a(new zb(i10, new JSONObject(m10)));
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, h7 h7Var, String str, JSONObject jSONObject) {
        wp wpVar;
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        this.f26075q = h7Var;
        this.f26080v = jSONObject;
        if (!l.c(ironSourceBannerLayout)) {
            String str2 = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            ironLog.verbose(str2);
            wpVar = this.f26069k;
            ironSourceError = new IronSourceError(610, str2);
        } else if (this.f26089a != null) {
            this.f26070l = ironSourceBannerLayout;
            this.f26067i.a((rt.a) this);
            try {
                if (p()) {
                    a(str, this.f26080v);
                } else {
                    A();
                }
                return;
            } catch (Throwable th2) {
                o9.d().a(th2);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("exception = " + th2.getLocalizedMessage());
                onBannerAdLoadFailed(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, th2.getLocalizedMessage()));
                return;
            }
        } else {
            ironLog.verbose("mAdapter is null");
            wpVar = this.f26069k;
            ironSourceError = new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER, "mAdapter is null");
        }
        wpVar.a(ironSourceError, this, false);
    }

    private void a(IronSourceError ironSourceError) {
        boolean z10 = ironSourceError.getErrorCode() == 606;
        boolean z11 = this.f26078t;
        if (z10) {
            a(z11 ? IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL : 3306, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.f26077s))}});
        } else {
            a(z11 ? IronSourceConstants.BN_INSTANCE_RELOAD_ERROR : 3300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.f26077s))}});
        }
        wp wpVar = this.f26069k;
        if (wpVar != null) {
            wpVar.a(ironSourceError, this, z10);
        }
    }

    private void a(a aVar) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(y() + "state = " + aVar.name());
        synchronized (this.f26076r) {
            this.f26068j = aVar;
        }
    }

    private void a(String str, JSONObject jSONObject) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        if (!a(a.READY_TO_LOAD, a.LOADING)) {
            ironLog.error("wrong state - state = " + this.f26068j);
            return;
        }
        this.f26077s = new ib();
        a(this.f26078t ? IronSourceConstants.BN_INSTANCE_RELOAD : 3002);
        if (this.f26089a != null) {
            try {
                if (p()) {
                    this.f26089a.loadBannerForBidding(this.f26092d, this.f26080v, str, this.f26070l, this);
                } else {
                    this.f26089a.loadBanner(this.f26092d, this.f26080v, this.f26070l, this);
                }
            } catch (Throwable th2) {
                o9.d().a(th2);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("Exception while trying to load banner from " + this.f26089a.getProviderName() + ", exception =  " + th2.getLocalizedMessage());
                onBannerAdLoadFailed(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, th2.getLocalizedMessage()));
                a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_loadException)}, new Object[]{"reason", th2.getLocalizedMessage()}});
            }
        }
    }

    private boolean a(a aVar, a aVar2) {
        boolean z10;
        synchronized (this.f26076r) {
            if (this.f26068j == aVar) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose(y() + "set state from '" + this.f26068j + "' to '" + aVar2 + "'");
                this.f26068j = aVar2;
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }
}
