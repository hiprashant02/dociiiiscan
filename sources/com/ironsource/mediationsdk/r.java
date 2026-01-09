package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.al;
import com.ironsource.bi;
import com.ironsource.br;
import com.ironsource.c3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.nk;
import com.ironsource.nm;
import com.ironsource.o9;
import com.ironsource.y7;
import com.ironsource.zb;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class r extends y implements RewardedVideoSmashListener, y7 {

    /* renamed from: h  reason: collision with root package name */
    private b f25926h;

    /* renamed from: i  reason: collision with root package name */
    private al f25927i;

    /* renamed from: j  reason: collision with root package name */
    private Timer f25928j;

    /* renamed from: k  reason: collision with root package name */
    private int f25929k;

    /* renamed from: l  reason: collision with root package name */
    private String f25930l;

    /* renamed from: m  reason: collision with root package name */
    private String f25931m;

    /* renamed from: n  reason: collision with root package name */
    private Placement f25932n;

    /* renamed from: o  reason: collision with root package name */
    private long f25933o;

    /* renamed from: p  reason: collision with root package name */
    private String f25934p;

    /* renamed from: q  reason: collision with root package name */
    private JSONObject f25935q;

    /* renamed from: r  reason: collision with root package name */
    private int f25936r;

    /* renamed from: s  reason: collision with root package name */
    private String f25937s;

    /* renamed from: t  reason: collision with root package name */
    private final Object f25938t;

    /* renamed from: u  reason: collision with root package name */
    private final Object f25939u;

    /* renamed from: v  reason: collision with root package name */
    private long f25940v;

    /* renamed from: w  reason: collision with root package name */
    private final bi.a f25941w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i10;
            boolean z10;
            b bVar = r.this.f25926h;
            b bVar2 = b.LOAD_IN_PROGRESS;
            String str = "Rewarded Video - load instance time out";
            if (bVar != bVar2 && r.this.f25926h != b.INIT_IN_PROGRESS) {
                i10 = 510;
                z10 = false;
            } else {
                if (r.this.f25926h == bVar2) {
                    i10 = 1025;
                } else {
                    i10 = IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT;
                    str = "Rewarded Video - init instance time out";
                }
                r.this.a(b.NOT_LOADED);
                z10 = true;
            }
            r.this.a(str);
            if (z10) {
                r.this.a(1200, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i10)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(r.this.v())}});
                r.this.a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i10)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(r.this.v())}});
                r.this.f25927i.c(r.this);
                return;
            }
            r.this.a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_LOAD_FAILED_TIMEOUT)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(r.this.v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, r.this.f25926h.name()}});
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes4.dex */
    public enum b {
        NO_INIT,
        INIT_IN_PROGRESS,
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS,
        ENDED
    }

    public r(r rVar, al alVar, AbstractAdapter abstractAdapter, int i10, String str, JSONObject jSONObject, int i11, String str2) {
        this(rVar.f25930l, rVar.f25931m, rVar.f26090b.h(), alVar, rVar.f25929k, abstractAdapter, i10);
        this.f25934p = str;
        this.f25935q = jSONObject;
        this.f25936r = i11;
        this.f25937s = str2;
    }

    private void C() {
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (!TextUtils.isEmpty(pluginType)) {
                this.f26089a.setPluginData(pluginType);
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            a("setCustomParams() " + th2.getMessage());
        }
    }

    private void D() {
        synchronized (this.f25939u) {
            Timer timer = new Timer();
            this.f25928j = timer;
            timer.schedule(new a(), this.f25929k * 1000);
        }
    }

    private void E() {
        synchronized (this.f25939u) {
            Timer timer = this.f25928j;
            if (timer != null) {
                timer.cancel();
                this.f25928j = null;
            }
        }
    }

    private void t() {
        a("isBidder = " + p() + ", shouldEarlyInit = " + s());
        a(b.INIT_IN_PROGRESS);
        C();
        try {
            this.f26089a.initRewardedVideoWithCallback(this.f25930l, this.f25931m, this.f26092d, this);
        } catch (Throwable th2) {
            o9.d().a(th2);
            b("initForBidding exception: " + th2.getLocalizedMessage());
            onRewardedVideoInitFailed(new IronSourceError(IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION, th2.getLocalizedMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long v() {
        return new Date().getTime() - this.f25933o;
    }

    public boolean A() {
        if (this.f25926h != b.LOADED) {
            return false;
        }
        try {
            return this.f26089a.isRewardedVideoAvailable(this.f26092d);
        } catch (Throwable th2) {
            o9.d().a(th2);
            b("isReadyToShow exception: " + th2.getLocalizedMessage());
            a(IronSourceConstants.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_isReadyException)}, new Object[]{"reason", th2.getLocalizedMessage()}});
            return false;
        }
    }

    public void B() {
        a(IronSourceConstants.RV_CAP_SESSION);
    }

    @Override // com.ironsource.y7
    public void collectBiddingData(AdData adData, BiddingDataCallback biddingDataCallback) {
        JSONObject jSONObject;
        a(1020);
        if (adData != null) {
            jSONObject = nk.a(adData.getAdUnitData());
        } else {
            jSONObject = null;
        }
        try {
            this.f26089a.collectRewardedVideoBiddingData(this.f26092d, jSONObject, biddingDataCallback);
        } catch (Throwable th2) {
            o9.d().a(th2);
            b("collectBiddingData exception: " + th2.getLocalizedMessage());
            IronLog.INTERNAL.error(th2.toString());
        }
    }

    @Override // com.ironsource.mediationsdk.y
    public IronSource.AD_UNIT d() {
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    @Override // com.ironsource.mediationsdk.y
    public String k() {
        return "LWSProgRvSmash";
    }

    @Override // com.ironsource.mediationsdk.y
    public int l() {
        return 2;
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        a("onRewardedVideoAdClicked");
        this.f25927i.b(this, this.f25932n);
        b(1006);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        a("onRewardedVideoAdClosed");
        synchronized (this.f25938t) {
            if (this.f25926h != b.SHOW_IN_PROGRESS) {
                b(1203);
                Object[] objArr = {"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_adClosed)};
                a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{objArr, new Object[]{"reason", "adClosed: " + this.f25926h}});
                return;
            }
            a(b.ENDED);
            this.f25940v = new Date().getTime();
            this.f25927i.b(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
        a("onRewardedVideoAdEnded");
        this.f25927i.f(this);
        b(IronSourceConstants.RV_INSTANCE_ENDED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        a("onRewardedVideoAdOpened");
        this.f25927i.d(this);
        b(1005);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        a("onRewardedVideoAdRewarded");
        long time = new Date().getTime();
        this.f25927i.a(this, this.f25932n);
        Map<String, Object> m10 = m();
        Placement placement = this.f25932n;
        if (placement != null) {
            m10.put("placement", placement.getPlacementName());
            m10.put(IronSourceConstants.EVENTS_REWARD_NAME, this.f25932n.getRewardName());
            m10.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.f25932n.getRewardAmount()));
        }
        if (!TextUtils.isEmpty(p.m().l())) {
            m10.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, p.m().l());
        }
        if (p.m().s() != null) {
            for (String str : p.m().s().keySet()) {
                m10.put("custom_" + str, p.m().s().get(str));
            }
        }
        if (!TextUtils.isEmpty(this.f25934p)) {
            m10.put("auctionId", this.f25934p);
        }
        JSONObject jSONObject = this.f25935q;
        if (jSONObject != null && jSONObject.length() > 0) {
            m10.put("genericParams", this.f25935q);
        }
        if (c(1010)) {
            br.i().a(m10, this.f25936r, this.f25937s);
        }
        m10.put("sessionDepth", Integer.valueOf(this.f26094f));
        zb zbVar = new zb(1010, new JSONObject(m10));
        zbVar.a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.getTransId(zbVar.d(), c()));
        long j10 = this.f25940v;
        if (j10 != 0) {
            long j11 = time - j10;
            a("onRewardedVideoAdRewarded timeAfterClosed=" + j11);
            zbVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j11));
        }
        br.i().a(zbVar);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        b(1202, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        synchronized (this.f25938t) {
            if (this.f25926h != b.SHOW_IN_PROGRESS) {
                Object[] objArr = {"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_showFailed)};
                a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{objArr, new Object[]{"reason", "showFailed: " + this.f25926h}});
                return;
            }
            a(b.ENDED);
            this.f25927i.a(ironSourceError, this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
        a("onRewardedVideoAdStarted");
        this.f25927i.a(this);
        b(IronSourceConstants.RV_INSTANCE_STARTED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        a("onRewardedVideoAdVisible");
        b(1206);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z10) {
        boolean z11;
        int i10;
        b bVar;
        a("onRewardedVideoAvailabilityChanged available=" + z10 + " state=" + this.f25926h.name());
        synchronized (this.f25938t) {
            if (this.f25926h == b.LOAD_IN_PROGRESS) {
                if (z10) {
                    bVar = b.LOADED;
                } else {
                    bVar = b.NOT_LOADED;
                }
                a(bVar);
                z11 = false;
            } else {
                z11 = true;
            }
        }
        if (z11) {
            if (z10) {
                a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_TRUE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f25926h.name()}});
                return;
            } else {
                a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, this.f25926h.name()}});
                return;
            }
        }
        E();
        if (z10) {
            i10 = 1002;
        } else {
            i10 = 1200;
        }
        a(i10, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
        if (z10) {
            this.f25927i.e(this);
        } else {
            this.f25927i.c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoInitFailed error=" + ironSourceError.getErrorMessage());
        E();
        a(1200, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
        a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
        synchronized (this.f25938t) {
            if (this.f25926h != b.INIT_IN_PROGRESS) {
                Object[] objArr = {"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_initFailed)};
                a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{objArr, new Object[]{"reason", "initFailed: " + this.f25926h}});
                return;
            }
            a(b.NO_INIT);
            this.f25927i.c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
        a("onRewardedVideoInitSuccess");
        synchronized (this.f25938t) {
            if (this.f25926h != b.INIT_IN_PROGRESS) {
                Object[] objArr = {"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_initSuccess)};
                a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{objArr, new Object[]{"reason", "initSuccess: " + this.f25926h}});
                return;
            }
            a(b.NOT_LOADED);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        if (ironSourceError.getErrorCode() == 1058) {
            a(1213, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
            return;
        }
        if (ironSourceError.getErrorCode() == 1057) {
            this.f26095g = Long.valueOf(System.currentTimeMillis());
        }
        a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
    }

    public String u() {
        return this.f25934p;
    }

    public LoadWhileShowSupportState w() {
        try {
            return this.f26089a.getLoadWhileShowSupportState(this.f26092d);
        } catch (Throwable th2) {
            o9.d().a(th2);
            b("Exception while calling adapter.getLoadWhileShowSupportState() - " + th2.getLocalizedMessage());
            return LoadWhileShowSupportState.NONE;
        }
    }

    public Placement x() {
        return this.f25932n;
    }

    public boolean y() {
        if (this.f25926h == b.LOADED) {
            return true;
        }
        return false;
    }

    public boolean z() {
        b bVar = this.f25926h;
        if (bVar != b.INIT_IN_PROGRESS && bVar != b.LOAD_IN_PROGRESS) {
            return false;
        }
        return true;
    }

    public r(String str, String str2, NetworkSettings networkSettings, al alVar, int i10, AbstractAdapter abstractAdapter, int i11) {
        super(new c3(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), abstractAdapter);
        this.f25938t = new Object();
        this.f25939u = new Object();
        this.f25941w = nm.M().e();
        this.f25930l = str;
        this.f25931m = str2;
        this.f25927i = alVar;
        this.f25928j = null;
        this.f25929k = i10;
        this.f26094f = i11;
        this.f25926h = b.NO_INIT;
        this.f25940v = 0L;
        if (r()) {
            t();
        }
    }

    private void b(int i10) {
        b(i10, null);
    }

    private boolean c(int i10) {
        return i10 == 1001 || i10 == 1002 || i10 == 1200 || i10 == 1212 || i10 == 1213 || i10 == 1005 || i10 == 1203 || i10 == 1201 || i10 == 1202 || i10 == 1006 || i10 == 1010;
    }

    public void a(int i10) {
        a(i10, null, false);
    }

    public void a(int i10, Object[][] objArr) {
        a(i10, objArr, false);
    }

    public void b(int i10, Object[][] objArr) {
        a(i10, objArr, true);
    }

    private void a(int i10, Object[][] objArr, boolean z10) {
        Placement placement;
        Map<String, Object> m10 = m();
        if (!TextUtils.isEmpty(this.f25934p)) {
            m10.put("auctionId", this.f25934p);
        }
        JSONObject jSONObject = this.f25935q;
        if (jSONObject != null && jSONObject.length() > 0) {
            m10.put("genericParams", this.f25935q);
        }
        if (z10 && (placement = this.f25932n) != null && !TextUtils.isEmpty(placement.getPlacementName())) {
            m10.put("placement", this.f25932n.getPlacementName());
        }
        if (c(i10)) {
            br.i().a(m10, this.f25936r, this.f25937s);
        }
        m10.put("sessionDepth", Integer.valueOf(this.f26094f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m10.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, c() + " smash: RV sendProviderEvent " + Log.getStackTraceString(e10), 3);
            }
        }
        br.i().a(new zb(i10, new JSONObject(m10)));
        if (i10 == 1203) {
            this.f25941w.b(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
    }

    public void b(boolean z10) {
        Object[][] objArr = new Object[1];
        Object[] objArr2 = new Object[2];
        objArr2[0] = "status";
        objArr2[1] = z10 ? "true" : TelemetryEventStrings.Value.FALSE;
        objArr[0] = objArr2;
        b(IronSourceConstants.RV_INSTANCE_SHOW_CHANCE, objArr);
    }

    public void a(Placement placement) {
        E();
        a("showVideo()");
        this.f25932n = placement;
        a(b.SHOW_IN_PROGRESS);
        b(1201);
        try {
            this.f26089a.showRewardedVideo(this.f26092d, this);
        } catch (Throwable th2) {
            o9.d().a(th2);
            b("showVideo exception: " + th2.getLocalizedMessage());
            onRewardedVideoAdShowFailed(new IronSourceError(IronSourceError.ERROR_RV_SHOW_EXCEPTION, th2.getLocalizedMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        a("current state=" + this.f25926h + ", new state=" + bVar);
        synchronized (this.f25938t) {
            this.f25926h = bVar;
        }
    }

    public void a(String str, JSONObject jSONObject) {
        b bVar;
        b bVar2;
        a("loadVideo() auctionId: " + this.f25934p + " state: " + this.f25926h);
        this.f26095g = null;
        a(false);
        synchronized (this.f25938t) {
            bVar = this.f25926h;
            bVar2 = b.LOAD_IN_PROGRESS;
            if (bVar != bVar2 && bVar != b.SHOW_IN_PROGRESS) {
                a(bVar2);
            }
        }
        if (bVar == bVar2) {
            a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_loadInProgress)}, new Object[]{"reason", "load during load"}});
        } else if (bVar == b.SHOW_IN_PROGRESS) {
            a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceConstants.errorCode_showInProgress)}, new Object[]{"reason", "load during show"}});
        } else {
            D();
            this.f25933o = new Date().getTime();
            a(1001);
            try {
                if (p()) {
                    this.f26089a.loadRewardedVideoForBidding(this.f26092d, jSONObject, str, this);
                    return;
                }
                C();
                this.f26089a.initAndLoadRewardedVideo(this.f25930l, this.f25931m, this.f26092d, jSONObject, this);
            } catch (Throwable th2) {
                o9.d().a(th2);
                b("loadVideo exception: " + th2.getLocalizedMessage());
                a(IronSourceConstants.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf(p() ? IronSourceConstants.errorCode_loadException : IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th2.getLocalizedMessage()}});
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
    }
}
