package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.a8;
import com.ironsource.al;
import com.ironsource.bl;
import com.ironsource.br;
import com.ironsource.cg;
import com.ironsource.dr;
import com.ironsource.eg;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eo;
import com.ironsource.eq;
import com.ironsource.er;
import com.ironsource.m5;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.nc;
import com.ironsource.nm;
import com.ironsource.o5;
import com.ironsource.o9;
import com.ironsource.qk;
import com.ironsource.rs;
import com.ironsource.s4;
import com.ironsource.w7;
import com.ironsource.z7;
import com.ironsource.zb;
import com.ironsource.zq;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class q extends m implements al, er, s4, eg, eo, com.ironsource.p {
    private long A;
    private Boolean B;
    private final Object C;
    private nc D;
    private final long E;
    private final cg.a F;
    private final cg G;

    /* renamed from: e  reason: collision with root package name */
    private bl f25887e;

    /* renamed from: f  reason: collision with root package name */
    private ConcurrentHashMap<String, m5> f25888f;

    /* renamed from: g  reason: collision with root package name */
    private ConcurrentHashMap<String, h.a> f25889g;

    /* renamed from: h  reason: collision with root package name */
    private m5 f25890h;

    /* renamed from: i  reason: collision with root package name */
    private h f25891i;

    /* renamed from: j  reason: collision with root package name */
    private com.ironsource.mediationsdk.e f25892j;

    /* renamed from: k  reason: collision with root package name */
    private JSONObject f25893k;

    /* renamed from: l  reason: collision with root package name */
    private dr f25894l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f25895m;

    /* renamed from: n  reason: collision with root package name */
    private long f25896n;

    /* renamed from: o  reason: collision with root package name */
    private String f25897o;

    /* renamed from: p  reason: collision with root package name */
    private int f25898p;

    /* renamed from: q  reason: collision with root package name */
    private NetworkStateReceiver f25899q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f25900r;

    /* renamed from: s  reason: collision with root package name */
    private final ConcurrentHashMap<String, r> f25901s;

    /* renamed from: t  reason: collision with root package name */
    private rs f25902t;

    /* renamed from: u  reason: collision with root package name */
    private int f25903u;

    /* renamed from: v  reason: collision with root package name */
    private String f25904v;

    /* renamed from: w  reason: collision with root package name */
    private int f25905w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f25906x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f25907y;

    /* renamed from: z  reason: collision with root package name */
    private e f25908z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NetworkSettings f25909a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ zq f25910b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25911c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f25912d;

        a(NetworkSettings networkSettings, zq zqVar, String str, String str2) {
            this.f25909a = networkSettings;
            this.f25910b = zqVar;
            this.f25911c = str;
            this.f25912d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.a(this.f25909a, this.f25910b, this.f25911c, this.f25912d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            q.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.d("makeAuction()");
            q.this.f25896n = new Date().getTime();
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            q.this.b(hashMap, arrayList, sb2, arrayList2);
            q.this.a(hashMap, arrayList, sb2, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class d implements z7.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Map f25916a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ StringBuilder f25917b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f25918c;

        d(Map map, StringBuilder sb2, List list) {
            this.f25916a = map;
            this.f25917b = sb2;
            this.f25918c = list;
        }

        @Override // com.ironsource.z7.b
        public void a(List<a8> list, long j10, List<String> list2) {
            q.this.c((int) IronSourceConstants.RV_COLLECT_TOKENS_COMPLETED, qk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}}));
            for (a8 a8Var : list) {
                r rVar = (r) q.this.f25901s.get(a8Var.c());
                if (a8Var.a() != null) {
                    this.f25916a.put(a8Var.c(), a8Var.a());
                    StringBuilder sb2 = this.f25917b;
                    sb2.append(a8Var.d());
                    sb2.append(a8Var.c());
                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    if (rVar != null) {
                        rVar.a(1021, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(a8Var.e())}});
                    }
                } else if (rVar != null) {
                    rVar.a(1022, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(a8Var.e())}, new Object[]{"reason", a8Var.b()}});
                }
            }
            for (String str : list2) {
                r rVar2 = (r) q.this.f25901s.get(str);
                if (rVar2 != null) {
                    rVar2.a(1023, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}});
                }
            }
            q.this.a(this.f25916a, this.f25918c, this.f25917b.toString());
        }

        @Override // com.ironsource.z7.b
        public void onFailure(String str) {
            q.this.c((int) IronSourceConstants.RV_COLLECT_TOKENS_FAILED, qk.a(new Object[][]{new Object[]{"reason", str}}));
            q.this.a(this.f25916a, this.f25918c, this.f25917b.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public enum e {
        RV_STATE_INITIATING,
        RV_STATE_AUCTION_IN_PROGRESS,
        RV_STATE_NOT_LOADED,
        RV_STATE_LOADING_SMASHES,
        RV_STATE_READY_TO_SHOW
    }

    public q(List<NetworkSettings> list, zq zqVar, String str, String str2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        boolean z10;
        this.f25897o = "";
        this.f25900r = false;
        this.f25903u = 1;
        this.C = new Object();
        this.F = nm.M().m();
        this.G = nm.S().B();
        long time = new Date().getTime();
        c(IronSourceConstants.RV_MANAGER_INIT_STARTED, qk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.LWS_RV_MANAGER_NAME}}));
        a(e.RV_STATE_INITIATING);
        this.B = null;
        this.f25905w = zqVar.g();
        this.f25906x = zqVar.j();
        this.f25904v = "";
        this.f25893k = null;
        o5 k10 = zqVar.k();
        this.f25907y = false;
        this.f25887e = new bl(zqVar.k().f(), zqVar.k().i());
        this.f25888f = new ConcurrentHashMap<>();
        this.f25889g = new ConcurrentHashMap<>();
        this.A = new Date().getTime();
        if (k10.g() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f25895m = z10;
        if (z10) {
            this.f25892j = new com.ironsource.mediationsdk.e(IronSource.AD_UNIT.REWARDED_VIDEO, k10, this);
        }
        this.f25894l = new dr(k10, this);
        ConcurrentHashMap<String, r> concurrentHashMap = new ConcurrentHashMap<>();
        this.f25901s = concurrentHashMap;
        a(list, zqVar, str, str2);
        this.f25891i = new h(list, k10.c());
        rs rsVar = new rs();
        this.f25902t = rsVar;
        rsVar.a(new ArrayList(concurrentHashMap.values()));
        this.D = new nc(zqVar.c(), this);
        this.E = zqVar.l();
        c(IronSourceConstants.RV_MANAGER_INIT_ENDED, qk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - time)}}));
        a(k10.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i10, Map<String, Object> map) {
        a(i10, map, false, false);
    }

    private List<m5> g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (r rVar : this.f25901s.values()) {
            if (!rVar.p() && !this.f25902t.b(rVar) && this.f25887e.b(rVar)) {
                copyOnWriteArrayList.add(new m5(rVar.c()));
            }
        }
        return copyOnWriteArrayList;
    }

    private void h() {
        a(e.RV_STATE_NOT_LOADED);
        if (!this.f25907y) {
            b(false);
        }
        this.f25894l.a();
    }

    private void i() {
        if (this.f25887e.c().isEmpty()) {
            d("loadSmashes -  waterfall is empty");
            a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, qk.a(new Object[][]{new Object[]{"errorCode", 80004}, new Object[]{"reason", "waterfall is empty"}}));
            h();
            return;
        }
        a(e.RV_STATE_LOADING_SMASHES);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f25887e.c().size() && i10 < this.f25905w; i11++) {
            r rVar = this.f25887e.c().get(i11);
            if (rVar.h()) {
                if (this.f25906x && rVar.p()) {
                    if (i10 == 0) {
                        String str = "Advanced Loading: Starting to load bidder " + rVar.c() + ". No other instances will be loaded at the same time.";
                        d(str);
                        IronSourceUtils.sendAutomationLog(str);
                        g(rVar);
                        return;
                    }
                    String str2 = "Advanced Loading: Won't start loading bidder " + rVar.c() + " as a non bidder is being loaded";
                    d(str2);
                    IronSourceUtils.sendAutomationLog(str2);
                    return;
                }
                g(rVar);
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        synchronized (this.C) {
            e eVar = this.f25908z;
            e eVar2 = e.RV_STATE_AUCTION_IN_PROGRESS;
            if (eVar != eVar2) {
                a(eVar2);
                AsyncTask.execute(new c());
            }
        }
    }

    private void k() {
        List<m5> g10 = g();
        a(g10, "fallback_" + System.currentTimeMillis(), this.f25893k);
    }

    @Override // com.ironsource.al
    public void d(r rVar) {
        this.f25887e.a(rVar);
        this.f25903u++;
        a(rVar, "onRewardedVideoAdOpened");
        if (this.f25895m) {
            m5 m5Var = this.f25888f.get(rVar.c());
            if (m5Var != null) {
                bl blVar = this.f25887e;
                blVar.a(blVar.d(), m5Var.a(this.f25904v), m5Var.d());
                this.f25892j.a(m5Var, rVar.g(), this.f25890h, this.f25904v);
                this.f25889g.put(rVar.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
                a(m5Var, this.f25904v);
            } else {
                String c10 = rVar.c();
                c("onRewardedVideoAdOpened showing instance " + c10 + " missing from waterfall");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Showing missing ");
                sb2.append(this.f25908z);
                a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, qk.a(new Object[][]{new Object[]{"errorCode", 1011}, new Object[]{"reason", sb2.toString()}, new Object[]{IronSourceConstants.EVENTS_EXT1, c10}}));
            }
        }
        eq.a().c(this.f25887e.a(rVar.u()));
        b(false);
        this.f25894l.c();
    }

    @Override // com.ironsource.al
    public void e(r rVar) {
        synchronized (this.C) {
            a(rVar, "onLoadSuccess mState=" + this.f25908z);
            if (rVar.u() == this.f25887e.d() && this.f25908z != e.RV_STATE_AUCTION_IN_PROGRESS) {
                this.f25889g.put(rVar.c(), h.a.ISAuctionPerformanceLoadedSuccessfully);
                e eVar = this.f25908z;
                e eVar2 = e.RV_STATE_LOADING_SMASHES;
                if (eVar == eVar2) {
                    a(e.RV_STATE_READY_TO_SHOW);
                    a(1003, qk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - this.f25896n)}}));
                    this.D.a(0L);
                    if (this.f25895m) {
                        m5 m5Var = this.f25888f.get(rVar.c());
                        if (m5Var != null) {
                            bl blVar = this.f25887e;
                            blVar.a(blVar.d(), m5Var.a(""), m5Var.d());
                            this.f25892j.a(m5Var, rVar.g(), this.f25890h);
                            this.f25892j.a(this.f25887e.c(), this.f25888f, rVar.g(), this.f25890h, m5Var);
                        } else {
                            String c10 = rVar.c();
                            c("onLoadSuccess winner instance " + c10 + " missing from waterfall. auctionId: " + rVar.u() + " and the current id is " + this.f25887e.d());
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Loaded missing ");
                            sb2.append(eVar2);
                            a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, qk.a(new Object[][]{new Object[]{"errorCode", 1010}, new Object[]{"reason", sb2.toString()}, new Object[]{IronSourceConstants.EVENTS_EXT1, c10}}));
                        }
                    }
                    b(true);
                }
                return;
            }
            d("onLoadSuccess was invoked with auctionId: " + rVar.u() + " and the current id is " + this.f25887e.d());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("onLoadSuccess wrong auction ID ");
            sb3.append(this.f25908z);
            rVar.a(IronSourceConstants.RV_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 2}, new Object[]{"reason", sb3.toString()}});
        }
    }

    @Override // com.ironsource.al
    public void f(r rVar) {
        a(rVar, "onRewardedVideoAdEnded");
        eq.a().b();
    }

    private String a(m5 m5Var) {
        r rVar = this.f25901s.get(m5Var.c());
        String num = rVar != null ? Integer.toString(rVar.g()) : TextUtils.isEmpty(m5Var.k()) ? "1" : "2";
        return num + m5Var.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "LWSProgRvManager: " + str, 0);
    }

    private void g(r rVar) {
        String k10 = this.f25888f.get(rVar.c()).k();
        JSONObject a10 = this.f25888f.get(rVar.c()).a();
        rVar.c(k10);
        rVar.a(k10, a10);
    }

    @Override // com.ironsource.er
    public void b() {
        d("onLoadTriggered: RV load was triggered in " + this.f25908z + " state");
        a(0L);
    }

    @Override // com.ironsource.al
    public void c(r rVar) {
        CopyOnWriteArrayList<r> copyOnWriteArrayList = new CopyOnWriteArrayList();
        synchronized (this.C) {
            a(rVar, "onLoadError mState=" + this.f25908z);
            if (rVar.u() == this.f25887e.d() && this.f25908z != e.RV_STATE_AUCTION_IN_PROGRESS) {
                this.f25889g.put(rVar.c(), h.a.ISAuctionPerformanceFailedToLoad);
                e eVar = this.f25908z;
                if (eVar == e.RV_STATE_LOADING_SMASHES || eVar == e.RV_STATE_READY_TO_SHOW) {
                    Iterator<r> it2 = this.f25887e.c().iterator();
                    boolean z10 = false;
                    boolean z11 = false;
                    while (it2.hasNext()) {
                        r next = it2.next();
                        if (next.h()) {
                            if (this.f25906x && next.p()) {
                                if (!z10 && !z11) {
                                    String str = "Advanced Loading: Starting to load bidder " + next.c() + ". No other instances will be loaded at the same time.";
                                    d(str);
                                    IronSourceUtils.sendAutomationLog(str);
                                }
                                String str2 = "Advanced Loading: Won't start loading bidder " + next.c() + " as " + (z10 ? "a non bidder is being loaded" : "a non bidder was already loaded successfully");
                                d(str2);
                                IronSourceUtils.sendAutomationLog(str2);
                            }
                            if (this.f25888f.get(next.c()) != null) {
                                copyOnWriteArrayList.add(next);
                                if (!this.f25906x || !rVar.p() || next.p() || copyOnWriteArrayList.size() >= this.f25905w) {
                                    break;
                                }
                                z10 = true;
                            } else {
                                continue;
                            }
                        } else if (next.z()) {
                            z10 = true;
                        } else if (next.A()) {
                            z11 = true;
                        }
                    }
                    if (copyOnWriteArrayList.size() == 0 && !z11 && !z10) {
                        d("onLoadError(): No other available smashes");
                        if (!this.f25907y) {
                            b(false);
                        }
                        a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, qk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW)}, new Object[]{"reason", "Mediation No fill"}}));
                        a(e.RV_STATE_NOT_LOADED);
                        this.f25894l.a();
                    }
                    for (r rVar2 : copyOnWriteArrayList) {
                        g(rVar2);
                    }
                    return;
                }
                return;
            }
            d("onLoadError was invoked with auctionId:" + rVar.u() + " and the current id is " + this.f25887e.d());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("loadError wrong auction ID ");
            sb2.append(this.f25908z);
            rVar.a(IronSourceConstants.RV_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 4}, new Object[]{"reason", sb2.toString()}});
        }
    }

    private void b(int i10) {
        a(i10, (Map<String, Object>) null, false, false);
    }

    private void c(r rVar, Placement placement) {
        d("showVideo()");
        this.f25902t.a(rVar);
        if (this.f25902t.b(rVar)) {
            rVar.B();
            IronSourceUtils.sendAutomationLog(rVar.c() + " rewarded video is now session capped");
        }
        cg.a aVar = this.F;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        String placementName = placement.getPlacementName();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        aVar.a(applicationContext, placementName, ad_unit);
        if (this.G.b(ContextProvider.getInstance().getApplicationContext(), placement, ad_unit)) {
            a(IronSourceConstants.RV_CAP_PLACEMENT);
        }
        this.D.a();
        rVar.a(placement);
    }

    @Override // com.ironsource.p
    public void a() {
        a(e.RV_STATE_NOT_LOADED);
        a(false, qk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_RV_EXPIRED_ADS)}, new Object[]{"reason", "loaded ads are expired"}}));
        a(0L);
    }

    @Override // com.ironsource.eg
    public boolean d() {
        if ((!this.f25900r || IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) && this.f25908z == e.RV_STATE_READY_TO_SHOW && !this.f25907y) {
            Iterator<r> it2 = this.f25887e.c().iterator();
            while (it2.hasNext()) {
                if (it2.next().A()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void a(int i10) {
        a(i10, (Map<String, Object>) null, true, true);
    }

    private void b(int i10, Map<String, Object> map) {
        a(i10, map, true, true);
    }

    private void c(String str) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "LWSProgRvManager: " + str, 3);
    }

    private boolean c(int i10) {
        return i10 == 1003 || i10 == 1302 || i10 == 1301 || i10 == 1303;
    }

    @Override // com.ironsource.s4
    public void a(int i10, String str, int i11, String str2, long j10) {
        String str3 = "Auction failed | moving to fallback waterfall (error " + i10 + " - " + str + ")";
        d(str3);
        IronSourceUtils.sendAutomationLog("RV: " + str3);
        this.f25898p = i11;
        this.f25897o = str2;
        this.f25893k = null;
        k();
        a(1301, TextUtils.isEmpty(str) ? qk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(i10)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}}) : qk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(i10)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}}));
        i();
    }

    private void a(int i10, Map<String, Object> map) {
        a(i10, map, false, true);
    }

    private boolean c(boolean z10) {
        Boolean bool = this.B;
        if (bool == null) {
            return false;
        }
        return (z10 && !bool.booleanValue() && d()) || (!z10 && this.B.booleanValue());
    }

    @Override // com.ironsource.al
    public void b(r rVar) {
        String str;
        r next;
        a(rVar, "onRewardedVideoAdClosed, mediation state: " + this.f25908z.name());
        eq.a().b(this.f25887e.a(rVar.u()));
        this.f25907y = false;
        boolean z10 = this.f25908z == e.RV_STATE_READY_TO_SHOW;
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            Iterator<r> it2 = this.f25887e.c().iterator();
            while (it2.hasNext()) {
                if (it2.next().y()) {
                    sb2.append(next.c() + AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER);
                }
            }
        }
        Object[][] objArr = new Object[1];
        Object[] objArr2 = new Object[2];
        objArr2[0] = IronSourceConstants.EVENTS_EXT1;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("otherRVAvailable = ");
        if (sb2.length() > 0) {
            str = "true|" + ((Object) sb2);
        } else {
            str = TelemetryEventStrings.Value.FALSE;
        }
        sb3.append(str);
        objArr2[1] = sb3.toString();
        objArr[0] = objArr2;
        rVar.b(1203, objArr);
        if (rVar.equals(this.f25887e.f())) {
            this.f25887e.a((r) null);
            if (this.f25908z != e.RV_STATE_READY_TO_SHOW) {
                b(false);
            }
        }
    }

    private void a(int i10, Map<String, Object> map, boolean z10, boolean z11) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 2);
        if (z11 && !TextUtils.isEmpty(this.f25887e.d())) {
            hashMap.put("auctionId", this.f25887e.d());
        }
        JSONObject jSONObject = this.f25893k;
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap.put("genericParams", this.f25893k);
        }
        if (z10 && !TextUtils.isEmpty(this.f25904v)) {
            hashMap.put("placement", this.f25904v);
        }
        if (c(i10)) {
            br.i().a(hashMap, this.f25898p, this.f25897o);
        }
        hashMap.put("sessionDepth", Integer.valueOf(this.f25903u));
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    hashMap.putAll(map);
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                logger.log(ironSourceTag, "LWSProgRvManager: RV sendMediationEvent " + Log.getStackTraceString(e10), 3);
            }
        }
        br.i().a(new zb(i10, new JSONObject(hashMap)));
    }

    @Override // com.ironsource.al
    public void b(r rVar, Placement placement) {
        a(rVar, "onRewardedVideoAdClicked");
        eq.a().a(placement, this.f25887e.a(rVar.u()));
    }

    private void a(long j10) {
        Map<String, Object> a10;
        if (this.f25902t.a()) {
            d("all smashes are capped");
            a10 = qk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceConstants.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED)}, new Object[]{"reason", "all smashes are capped"}});
        } else {
            a(IronSource.AD_UNIT.REWARDED_VIDEO);
            if (this.f25895m) {
                if (!this.f25889g.isEmpty()) {
                    this.f25891i.a(this.f25889g);
                    this.f25889g.clear();
                }
                new Timer().schedule(new b(), j10);
                return;
            }
            d("auction fallback flow starting");
            k();
            if (!this.f25887e.c().isEmpty()) {
                b(1000);
                i();
                return;
            }
            d("loadSmashes -  waterfall is empty");
            a10 = qk.a(new Object[][]{new Object[]{"errorCode", 80004}, new Object[]{"reason", "waterfall is empty"}});
        }
        a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, a10);
        h();
    }

    private void b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb2, List<w7> list2) {
        for (r rVar : this.f25901s.values()) {
            if (!this.f25902t.b(rVar) && this.f25887e.b(rVar)) {
                if (rVar.p()) {
                    list2.add(new w7(rVar.g(), rVar.c(), null, rVar, null, null));
                } else {
                    list.add(rVar.c());
                    sb2.append(rVar.g() + rVar.c() + SchemaConstants.SEPARATOR_COMMA);
                }
            }
        }
    }

    @Override // com.ironsource.eg
    public void a(Activity activity, Placement placement) {
        synchronized (this.C) {
            if (placement == null) {
                a("showRewardedVideo error: empty default placement");
                IronSourceError ironSourceError = new IronSourceError(1021, "showRewardedVideo error: empty default placement");
                eq a10 = eq.a();
                bl blVar = this.f25887e;
                a10.a(ironSourceError, blVar.a(blVar.d()));
                a(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, qk.a(new Object[][]{new Object[]{"errorCode", 1021}, new Object[]{"reason", "showRewardedVideo error: empty default placement"}}), false, true);
                return;
            }
            this.f25904v = placement.getPlacementName();
            b("showRewardedVideo(" + placement + ")");
            r rVar = null;
            b(IronSourceConstants.RV_API_SHOW_CALLED, activity != null ? qk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW}}) : null);
            if (this.f25907y) {
                a("showRewardedVideo error: can't show ad while an ad is already showing");
                IronSourceError ironSourceError2 = new IronSourceError(1022, "showRewardedVideo error: can't show ad while an ad is already showing");
                eq a11 = eq.a();
                bl blVar2 = this.f25887e;
                a11.a(ironSourceError2, blVar2.a(blVar2.d()));
                b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, qk.a(new Object[][]{new Object[]{"errorCode", 1022}, new Object[]{"reason", "showRewardedVideo error: can't show ad while an ad is already showing"}}));
            } else if (this.f25908z != e.RV_STATE_READY_TO_SHOW) {
                a("showRewardedVideo error: show called while no ads are available");
                IronSourceError ironSourceError3 = new IronSourceError(1023, "showRewardedVideo error: show called while no ads are available");
                eq a12 = eq.a();
                bl blVar3 = this.f25887e;
                a12.a(ironSourceError3, blVar3.a(blVar3.d()));
                b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, qk.a(new Object[][]{new Object[]{"errorCode", 1023}, new Object[]{"reason", "showRewardedVideo error: show called while no ads are available"}}));
            } else if (this.G.b(ContextProvider.getInstance().getApplicationContext(), placement, IronSource.AD_UNIT.REWARDED_VIDEO)) {
                String str = "showRewardedVideo error: placement " + this.f25904v + " is capped";
                a(str);
                IronSourceError ironSourceError4 = new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, str);
                eq a13 = eq.a();
                bl blVar4 = this.f25887e;
                a13.a(ironSourceError4, blVar4.a(blVar4.d()));
                b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, qk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_PLACEMENT_CAPPED)}, new Object[]{"reason", str}}));
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                Iterator<r> it2 = this.f25887e.c().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    r next = it2.next();
                    if (next.A()) {
                        this.f25907y = true;
                        next.b(true);
                        a(e.RV_STATE_NOT_LOADED);
                        rVar = next;
                        break;
                    }
                    if (next.e() != null) {
                        stringBuffer.append(next.c() + ":" + next.e() + SchemaConstants.SEPARATOR_COMMA);
                    }
                    next.b(false);
                }
                if (rVar != null) {
                    c(rVar, placement);
                    return;
                }
                d("showRewardedVideo(): No ads to show");
                eq a14 = eq.a();
                IronSourceError buildNoAdsToShowError = ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                bl blVar5 = this.f25887e;
                a14.a(buildNoAdsToShowError, blVar5.a(blVar5.d()));
                HashMap hashMap = new HashMap();
                hashMap.put("errorCode", Integer.valueOf((int) IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW));
                hashMap.put("reason", "showRewardedVideo(): No ads to show");
                if (stringBuffer.length() != 0) {
                    hashMap.put(IronSourceConstants.EVENTS_EXT1, stringBuffer.toString());
                }
                b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, hashMap);
                this.f25894l.b();
            }
        }
    }

    private void b(boolean z10) {
        a(z10, (Map<String, Object>) null);
    }

    @Override // com.ironsource.eg
    public void a(Context context, boolean z10) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "LWSProgRvManager Should Track Network State: " + z10, 0);
        try {
            this.f25900r = z10;
            if (z10) {
                if (this.f25899q == null) {
                    this.f25899q = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f25899q, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f25899q != null) {
                context.getApplicationContext().unregisterReceiver(this.f25899q);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Got an error from receiver with message: " + e10.getMessage());
        }
    }

    @Override // com.ironsource.al
    public void a(IronSourceError ironSourceError, r rVar) {
        m5 m5Var;
        if (this.f25895m && (m5Var = this.f25888f.get(rVar.c())) != null) {
            bl blVar = this.f25887e;
            blVar.a(blVar.d(), m5Var.a(this.f25904v), m5Var.d());
        }
        a(rVar, "onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        this.f25907y = false;
        b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, qk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}}));
        eq.a().a(ironSourceError, this.f25887e.a(rVar.u()));
        this.f25889g.put(rVar.c(), h.a.ISAuctionPerformanceFailedToShow);
        if (this.f25908z != e.RV_STATE_READY_TO_SHOW) {
            b(false);
        }
        this.f25894l.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NetworkSettings networkSettings, zq zqVar, String str, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter a10 = com.ironsource.mediationsdk.c.b().a(networkSettings, networkSettings.getRewardedVideoSettings(), false);
        if (a10 != null) {
            r rVar = new r(str, str2, networkSettings, this, zqVar.h(), a10, this.f25903u);
            this.f25901s.put(rVar.c(), rVar);
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    private void a(e eVar) {
        d("current state=" + this.f25908z + ", new state=" + eVar);
        this.f25908z = eVar;
    }

    @Override // com.ironsource.al
    public void a(r rVar) {
        a(rVar, "onRewardedVideoAdStarted");
        eq.a().c();
    }

    @Override // com.ironsource.al
    public void a(r rVar, Placement placement) {
        a(rVar, "onRewardedVideoAdRewarded");
        eq.a().b(placement, this.f25887e.a(rVar.u()));
    }

    private void a(r rVar, String str) {
        String str2 = rVar.c() + " : " + str;
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "LWSProgRvManager: " + str2, 0);
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 3);
    }

    private void a(List<NetworkSettings> list, zq zqVar, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : list) {
            arrayList.add(new a(networkSettings, zqVar, str, str2));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(zqVar.f(), zqVar.o(), arrayList);
    }

    @Override // com.ironsource.s4
    public void a(List<m5> list, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str2) {
        d("makeAuction(): success");
        this.f25890h = m5Var;
        this.f25898p = i10;
        this.f25893k = jSONObject;
        this.f25897o = "";
        if (!TextUtils.isEmpty(str2)) {
            a(88002, qk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(i11)}, new Object[]{"reason", str2}}));
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        a(jSONObject2, ad_unit);
        if (this.f25779b.a(ad_unit)) {
            a(IronSourceConstants.RV_AD_UNIT_CAPPED, qk.a(new Object[][]{new Object[]{"auctionId", str}}));
            h();
            return;
        }
        a(list, str, this.f25893k);
        a(IronSourceConstants.RV_AUCTION_SUCCESS, qk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}}));
        i();
    }

    private void a(List<m5> list, String str, JSONObject jSONObject) {
        this.f25888f.clear();
        this.f25889g.clear();
        CopyOnWriteArrayList<r> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        StringBuilder sb2 = new StringBuilder();
        for (m5 m5Var : list) {
            sb2.append(a(m5Var) + SchemaConstants.SEPARATOR_COMMA);
            r rVar = this.f25901s.get(m5Var.c());
            if (rVar != null) {
                AbstractAdapter a10 = com.ironsource.mediationsdk.c.b().a(rVar.f26090b.h());
                if (a10 != null) {
                    r rVar2 = new r(rVar, this, a10, this.f25903u, str, jSONObject, this.f25898p, this.f25897o);
                    rVar2.a(true);
                    copyOnWriteArrayList.add(rVar2);
                    this.f25888f.put(rVar2.c(), m5Var);
                    this.f25889g.put(m5Var.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
                }
            } else {
                d("updateWaterfall() - could not find matching smash for auction response item " + m5Var.c());
            }
        }
        this.f25887e.a(copyOnWriteArrayList, str);
        if (this.f25887e.a()) {
            a(IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD, qk.a(new Object[][]{new Object[]{"reason", "waterfalls hold too many with size=" + this.f25887e.e()}}));
        }
        d("updateWaterfall() - next waterfall is " + sb2.toString());
        if (sb2.length() == 0) {
            d("Updated waterfall is empty");
        }
        a(IronSourceConstants.RV_AUCTION_RESPONSE_WATERFALL, qk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb2.toString()}}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, String str) {
        if (map.keySet().size() == 0 && list.size() == 0) {
            c(1301, qk.a(new Object[][]{new Object[]{"errorCode", 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}}));
            d("makeAuction() failed - No candidates available for auctioning");
            h();
            return;
        }
        d("makeAuction() - request waterfall is: " + str);
        b(1000);
        b(IronSourceConstants.RV_AUCTION_REQUEST);
        c(IronSourceConstants.RV_AUCTION_REQUEST_WATERFALL, qk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, str.toString()}}));
        this.f25892j.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f25891i, this.f25903u, this.f25780c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb2, List<w7> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb2.toString());
            return;
        }
        z7 z7Var = new z7();
        d dVar = new d(map, sb2, list);
        b(IronSourceConstants.RV_COLLECT_TOKENS);
        z7Var.a(list2, dVar, this.E, TimeUnit.MILLISECONDS);
    }

    @Override // com.ironsource.eo
    public void a(boolean z10) {
        if (this.f25900r) {
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            logger.log(ironSourceTag, "Network Availability Changed To: " + z10, 0);
            if (c(z10)) {
                b(z10);
            }
        }
    }

    private void a(boolean z10, Map<String, Object> map) {
        synchronized (this.C) {
            Boolean bool = this.B;
            if (bool == null || bool.booleanValue() != z10) {
                this.B = Boolean.valueOf(z10);
                long time = new Date().getTime() - this.A;
                this.A = new Date().getTime();
                if (map == null) {
                    map = new HashMap<>();
                }
                map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(time));
                a(z10 ? IronSourceConstants.RV_CALLBACK_AVAILABILITY_TRUE : IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, map);
                eq a10 = eq.a();
                bl blVar = this.f25887e;
                a10.a(z10, blVar.a(blVar.d()));
            }
        }
    }
}
