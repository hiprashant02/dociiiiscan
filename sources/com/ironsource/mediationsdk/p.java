package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.ak;
import com.ironsource.as;
import com.ironsource.au;
import com.ironsource.bk;
import com.ironsource.bn;
import com.ironsource.br;
import com.ironsource.bs;
import com.ironsource.bu;
import com.ironsource.cf;
import com.ironsource.cg;
import com.ironsource.d8;
import com.ironsource.dn;
import com.ironsource.dv;
import com.ironsource.ee;
import com.ironsource.eg;
import com.ironsource.environment.ContextProvider;
import com.ironsource.eq;
import com.ironsource.ev;
import com.ironsource.fo;
import com.ironsource.fu;
import com.ironsource.g6;
import com.ironsource.gg;
import com.ironsource.gk;
import com.ironsource.h4;
import com.ironsource.h7;
import com.ironsource.i1;
import com.ironsource.ij;
import com.ironsource.jp;
import com.ironsource.k1;
import com.ironsource.k4;
import com.ironsource.lb;
import com.ironsource.le;
import com.ironsource.mb;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.s;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ms;
import com.ironsource.ng;
import com.ironsource.nj;
import com.ironsource.nm;
import com.ironsource.no;
import com.ironsource.o9;
import com.ironsource.oc;
import com.ironsource.of;
import com.ironsource.om;
import com.ironsource.pj;
import com.ironsource.pp;
import com.ironsource.qa;
import com.ironsource.r8;
import com.ironsource.ra;
import com.ironsource.ri;
import com.ironsource.rk;
import com.ironsource.s8;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sm;
import com.ironsource.tg;
import com.ironsource.ti;
import com.ironsource.tt;
import com.ironsource.u6;
import com.ironsource.wq;
import com.ironsource.xa;
import com.ironsource.yh;
import com.ironsource.z8;
import com.ironsource.zb;
import com.ironsource.zl;
import com.ironsource.zq;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class p implements ak, no, qa, qa.b, qa.c, qa.a {

    /* renamed from: t0  reason: collision with root package name */
    private static boolean f25836t0 = false;
    private Set<IronSource.AD_UNIT> A;
    private boolean B;
    private IronSourceSegment C;
    private final String D;
    private int E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private Boolean M;
    private IronSourceBannerLayout N;
    private String O;
    private Boolean P;
    private eg Q;
    private w R;
    private ij S;
    private wq T;
    private g6 U;
    private InitializationListener V;
    private fo W;
    private AtomicBoolean X;
    private boolean Y;
    private boolean Z;

    /* renamed from: a  reason: collision with root package name */
    private final String f25837a;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f25838a0;

    /* renamed from: b  reason: collision with root package name */
    private final String f25839b;

    /* renamed from: b0  reason: collision with root package name */
    private boolean f25840b0;

    /* renamed from: c  reason: collision with root package name */
    private final of f25841c;

    /* renamed from: c0  reason: collision with root package name */
    private boolean f25842c0;

    /* renamed from: d  reason: collision with root package name */
    private final of.a f25843d;

    /* renamed from: d0  reason: collision with root package name */
    private int f25844d0;

    /* renamed from: e  reason: collision with root package name */
    private final cg f25845e;

    /* renamed from: e0  reason: collision with root package name */
    private final ConcurrentHashMap<String, h.d> f25846e0;

    /* renamed from: f  reason: collision with root package name */
    private final cf f25847f;

    /* renamed from: f0  reason: collision with root package name */
    private final ConcurrentHashMap<String, h.b> f25848f0;

    /* renamed from: g  reason: collision with root package name */
    private final yh.a f25849g;

    /* renamed from: g0  reason: collision with root package name */
    private final ConcurrentHashMap<String, h.d> f25850g0;

    /* renamed from: h  reason: collision with root package name */
    private IronSourceLoggerManager f25851h;

    /* renamed from: h0  reason: collision with root package name */
    private com.ironsource.mediationsdk.demandOnly.f f25852h0;

    /* renamed from: i  reason: collision with root package name */
    private zl f25853i;

    /* renamed from: i0  reason: collision with root package name */
    private com.ironsource.mediationsdk.demandOnly.k f25854i0;

    /* renamed from: j  reason: collision with root package name */
    private com.ironsource.mediationsdk.logger.b f25855j;

    /* renamed from: j0  reason: collision with root package name */
    private com.ironsource.mediationsdk.demandOnly.c f25856j0;

    /* renamed from: k  reason: collision with root package name */
    private AtomicBoolean f25857k;

    /* renamed from: k0  reason: collision with root package name */
    private oc f25858k0;

    /* renamed from: l  reason: collision with root package name */
    private final Object f25859l;

    /* renamed from: l0  reason: collision with root package name */
    private bk f25860l0;

    /* renamed from: m  reason: collision with root package name */
    private ms f25861m;

    /* renamed from: m0  reason: collision with root package name */
    private le f25862m0;

    /* renamed from: n  reason: collision with root package name */
    private String f25863n;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f25864n0;

    /* renamed from: o  reason: collision with root package name */
    private String f25865o;

    /* renamed from: o0  reason: collision with root package name */
    private AdQualityBridge f25866o0;

    /* renamed from: p  reason: collision with root package name */
    private String f25867p;

    /* renamed from: p0  reason: collision with root package name */
    private final AtomicBoolean f25868p0;

    /* renamed from: q  reason: collision with root package name */
    private String f25869q;

    /* renamed from: q0  reason: collision with root package name */
    ISErrorListener f25870q0;

    /* renamed from: r  reason: collision with root package name */
    private Map<String, String> f25871r;

    /* renamed from: r0  reason: collision with root package name */
    ng<ISDemandOnlyInterstitialListener> f25872r0;

    /* renamed from: s  reason: collision with root package name */
    private String f25873s;

    /* renamed from: s0  reason: collision with root package name */
    ng<ISDemandOnlyRewardedVideoListener> f25874s0;

    /* renamed from: t  reason: collision with root package name */
    private AtomicBoolean f25875t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f25876u;

    /* renamed from: v  reason: collision with root package name */
    private List<IronSource.AD_UNIT> f25877v;

    /* renamed from: w  reason: collision with root package name */
    private String f25878w;

    /* renamed from: x  reason: collision with root package name */
    private Context f25879x;

    /* renamed from: y  reason: collision with root package name */
    private Boolean f25880y;

    /* renamed from: z  reason: collision with root package name */
    private Set<IronSource.AD_UNIT> f25881z;

    /* loaded from: classes4.dex */
    class a implements ISErrorListener {
        a() {
        }

        @Override // com.ironsource.mediationsdk.events.ISErrorListener
        public void onError(Throwable th2) {
            IronLog.INTERNAL.error(th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25883a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f25884b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f25885c;

        static {
            int[] iArr = new int[pp.b.values().length];
            f25885c = iArr;
            try {
                iArr[pp.b.CAPPED_PER_DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25885c[pp.b.CAPPED_PER_COUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25885c[pp.b.CAPPED_PER_PACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25885c[pp.b.NOT_CAPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[s.d.values().length];
            f25884b = iArr2;
            try {
                iArr2[s.d.INIT_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25884b[s.d.INIT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[IronSource.AD_UNIT.values().length];
            f25883a = iArr3;
            try {
                iArr3[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25883a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25883a[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25883a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        static volatile p f25886a = new p(null);

        private d() {
        }
    }

    private p() {
        this(nm.S().f(), nm.M().b(), nm.S().B(), nm.S().v(), nm.M().q());
    }

    private boolean A() {
        ms msVar = this.f25861m;
        if (msVar != null && msVar.j() != null && this.f25861m.j().a() != null && this.f25861m.j().a().size() > 0) {
            return true;
        }
        return false;
    }

    private synchronized boolean C() {
        return this.f25876u;
    }

    private boolean D() {
        ms msVar = this.f25861m;
        if (msVar != null && msVar.c() != null && this.f25861m.c().d() != null) {
            return true;
        }
        return false;
    }

    private boolean E() {
        if (D() && G()) {
            return true;
        }
        return false;
    }

    private boolean G() {
        ms msVar = this.f25861m;
        if (msVar != null && msVar.j() != null && this.f25861m.j().b() != null && this.f25861m.j().b().size() > 0) {
            return true;
        }
        return false;
    }

    private boolean H() {
        ms msVar = this.f25861m;
        if (msVar != null && msVar.c() != null && this.f25861m.c().e() != null) {
            return true;
        }
        return false;
    }

    private boolean I() {
        if (H() && J()) {
            return true;
        }
        return false;
    }

    private boolean J() {
        ms msVar = this.f25861m;
        if (msVar != null && msVar.j() != null && this.f25861m.j().c() != null && !this.f25861m.j().c().isEmpty()) {
            return true;
        }
        return false;
    }

    private boolean L() {
        ms msVar = this.f25861m;
        if (msVar != null && msVar.c() != null && this.f25861m.c().f() != null) {
            return true;
        }
        return false;
    }

    private boolean M() {
        if (L() && N()) {
            return true;
        }
        return false;
    }

    private boolean N() {
        ms msVar = this.f25861m;
        if (msVar != null && msVar.j() != null && this.f25861m.j().d() != null && this.f25861m.j().d().size() > 0) {
            return true;
        }
        return false;
    }

    private void T() {
        if (this.V != null && this.X.compareAndSet(false, true)) {
            IronLog.CALLBACK.verbose("onInitializationCompleted()");
            br.i().a(new zb(IronSourceConstants.TROUBLESHOOTING_INIT_COMPLETED, IronSourceUtils.getMediationAdditionalData(false)));
            this.V.onInitializationComplete();
        }
    }

    private void V() {
        ConcurrentHashMap<String, List<String>> c10 = rk.b().c();
        if (c10.containsKey(com.ironsource.mediationsdk.metadata.a.f25788c)) {
            String str = c10.get(com.ironsource.mediationsdk.metadata.a.f25788c).get(0);
            if (!TextUtils.isEmpty(str)) {
                xa.f28366a.b(!MetaDataUtils.getMetaDataBooleanValue(str));
            }
        }
    }

    private boolean W() {
        if (this.f25866o0 == null && this.f25868p0.get() && this.f25861m.c().a().a() && AdQualityBridge.adQualityAvailable()) {
            return true;
        }
        return false;
    }

    private void X() {
        if (this.H) {
            Z();
            return;
        }
        boolean h10 = this.f25861m.c().c().d().h();
        this.f25842c0 = h10;
        if (h10) {
            Y();
        } else {
            f0();
        }
    }

    private void Y() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a10 = a(this.f25861m.j().a());
        if (a10.size() > 0) {
            this.U = new g6(a10, this.f25861m.c().c(), IronSourceUtils.getUserIdForNetworks(), rk.b(), this.C);
            v();
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.BANNER, false);
    }

    private void Z() {
        this.f25851h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f25861m.j().a().size(); i10++) {
            String str = this.f25861m.j().a().get(i10);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f25861m.k().b(str));
            }
        }
        if (!arrayList.isEmpty()) {
            synchronized (this.f25848f0) {
                u6 c10 = this.f25861m.c().c();
                ra.a aVar = new ra.a("Mediation");
                if (c10.k()) {
                    aVar.a("isOneFlow", 1);
                }
                this.f25856j0 = new com.ironsource.mediationsdk.demandOnly.c(arrayList, c10, n(), o(), new ra.b(pj.i(), aVar));
            }
            for (h.b bVar : this.f25848f0.values()) {
                this.f25856j0.a(bVar.g(), bVar.c());
            }
            this.f25848f0.clear();
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.BANNER, false);
    }

    private int a(zq zqVar) {
        return !this.f25838a0 && !this.Y && zqVar.k().e() ? 2 : 1;
    }

    private void a0() {
        this.f25851h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Interstitial started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f25861m.j().b().size(); i10++) {
            String str = this.f25861m.j().b().get(i10);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f25861m.k().b(str));
            }
        }
        if (!arrayList.isEmpty()) {
            synchronized (this.f25846e0) {
                this.f25852h0 = a((List<NetworkSettings>) arrayList);
            }
            for (h.d dVar : this.f25846e0.values()) {
                this.f25852h0.a(dVar);
            }
            this.f25846e0.clear();
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.INTERSTITIAL, false);
    }

    private void b0() {
        this.f25851h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f25861m.j().d().size(); i10++) {
            String str = this.f25861m.j().d().get(i10);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f25861m.k().b(str));
            }
        }
        if (!arrayList.isEmpty()) {
            synchronized (this.f25850g0) {
                this.f25854i0 = b(arrayList);
            }
            if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
                return;
            }
            for (h.d dVar : this.f25850g0.values()) {
                this.f25854i0.a(dVar);
            }
            this.f25850g0.clear();
            return;
        }
        a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
    }

    private void c0() {
        if (this.G) {
            a0();
        } else {
            d0();
        }
    }

    private void d0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a10 = a(this.f25861m.j().b());
        if (a10.size() > 0) {
            ij ijVar = new ij(a10, this.f25861m.c().d(), IronSourceUtils.getUserIdForNetworks(), rk.b(), this.C);
            this.S = ijVar;
            Boolean bool = this.f25880y;
            if (bool != null) {
                ijVar.a(this.f25879x, bool.booleanValue());
            }
            if (this.f25840b0) {
                this.f25840b0 = false;
                this.S.A();
                return;
            }
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.INTERSTITIAL, false);
    }

    private void e0() {
        this.f25851h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in programmatic mode", 0);
        List<NetworkSettings> a10 = a(this.f25861m.j().d());
        if (a10.size() > 0) {
            q qVar = new q(a10, this.f25861m.c().f(), n(), IronSourceUtils.getUserIdForNetworks(), rk.b().a(), this.C);
            this.Q = qVar;
            Boolean bool = this.f25880y;
            if (bool != null) {
                qVar.a(this.f25879x, bool.booleanValue());
                return;
            }
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.f25844d0);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        b(IronSourceConstants.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
    }

    private void f0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a10 = a(this.f25861m.j().a());
        if (a10.size() > 0) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in programmatic mode", 0);
            this.R = new w(a10, new k(n(), IronSourceUtils.getUserIdForNetworks(), this.f25861m.c().c()), rk.b().a(), this.C);
            v();
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.BANNER, false);
    }

    private void g0() {
        if (this.F) {
            b0();
            return;
        }
        zq f10 = this.f25861m.c().f();
        this.f25838a0 = f10.k().h();
        this.f25844d0 = a(f10);
        if (!this.Y && !this.f25838a0) {
            e0();
        } else {
            h0();
        }
    }

    private void h0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a10 = a(this.f25861m.j().d());
        if (a10.size() > 0) {
            wq wqVar = new wq(a10, this.f25861m.c().f(), IronSourceUtils.getUserIdForNetworks(), this.Y, rk.b(), this.C);
            this.T = wqVar;
            Boolean bool = this.f25880y;
            if (bool != null) {
                wqVar.a(this.f25879x, bool.booleanValue());
            }
            if (this.Z && this.Y) {
                this.Z = false;
                this.T.A();
                return;
            }
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.f25844d0);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        b(IronSourceConstants.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
    }

    private InterstitialPlacement i() {
        nj d10 = this.f25861m.c().d();
        if (d10 != null) {
            return d10.a();
        }
        return null;
    }

    private Placement j() {
        zq f10 = this.f25861m.c().f();
        if (f10 != null) {
            return f10.a();
        }
        return null;
    }

    private h7 k(String str) {
        h7 a10;
        u6 c10 = this.f25861m.c().c();
        return c10 == null ? new lb() : (TextUtils.isEmpty(str) || (a10 = c10.a(str)) == null) ? c10.i() : a10;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.pp.b l(java.lang.String r5) {
        /*
            r4 = this;
            com.ironsource.ms r0 = r4.f25861m
            if (r0 == 0) goto L4c
            com.ironsource.s8 r0 = r0.c()
            if (r0 == 0) goto L4c
            com.ironsource.ms r0 = r4.f25861m
            com.ironsource.s8 r0 = r0.c()
            com.ironsource.nj r0 = r0.d()
            if (r0 != 0) goto L17
            goto L4c
        L17:
            com.ironsource.mediationsdk.model.InterstitialPlacement r5 = r4.m(r5)     // Catch: java.lang.Exception -> L30
            if (r5 != 0) goto L42
            com.ironsource.mediationsdk.model.InterstitialPlacement r5 = r4.i()     // Catch: java.lang.Exception -> L2e
            if (r5 != 0) goto L42
            java.lang.String r0 = "Default placement was not found"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r1 = r4.f25851h     // Catch: java.lang.Exception -> L2e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Exception -> L2e
            r3 = 3
            r1.log(r2, r0, r3)     // Catch: java.lang.Exception -> L2e
            goto L42
        L2e:
            r0 = move-exception
            goto L32
        L30:
            r0 = move-exception
            r5 = 0
        L32:
            com.ironsource.o9 r1 = com.ironsource.o9.d()
            r1.a(r0)
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r0 = r0.toString()
            r1.error(r0)
        L42:
            if (r5 != 0) goto L47
            com.ironsource.pp$b r5 = com.ironsource.pp.b.NOT_CAPPED
            return r5
        L47:
            com.ironsource.pp$b r5 = r4.a(r5)
            return r5
        L4c:
            com.ironsource.pp$b r5 = com.ironsource.pp.b.NOT_CAPPED
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.l(java.lang.String):com.ironsource.pp$b");
    }

    private InterstitialPlacement m(String str) {
        nj d10 = this.f25861m.c().d();
        if (d10 != null) {
            return d10.a(str);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.pp.b o(java.lang.String r5) {
        /*
            r4 = this;
            com.ironsource.ms r0 = r4.f25861m
            if (r0 == 0) goto L4c
            com.ironsource.s8 r0 = r0.c()
            if (r0 == 0) goto L4c
            com.ironsource.ms r0 = r4.f25861m
            com.ironsource.s8 r0 = r0.c()
            com.ironsource.zq r0 = r0.f()
            if (r0 != 0) goto L17
            goto L4c
        L17:
            com.ironsource.mediationsdk.model.Placement r5 = r4.p(r5)     // Catch: java.lang.Exception -> L30
            if (r5 != 0) goto L42
            com.ironsource.mediationsdk.model.Placement r5 = r4.j()     // Catch: java.lang.Exception -> L2e
            if (r5 != 0) goto L42
            java.lang.String r0 = "Default placement was not found"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r1 = r4.f25851h     // Catch: java.lang.Exception -> L2e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Exception -> L2e
            r3 = 3
            r1.log(r2, r0, r3)     // Catch: java.lang.Exception -> L2e
            goto L42
        L2e:
            r0 = move-exception
            goto L32
        L30:
            r0 = move-exception
            r5 = 0
        L32:
            com.ironsource.o9 r1 = com.ironsource.o9.d()
            r1.a(r0)
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r0 = r0.toString()
            r1.error(r0)
        L42:
            if (r5 != 0) goto L47
            com.ironsource.pp$b r5 = com.ironsource.pp.b.NOT_CAPPED
            return r5
        L47:
            com.ironsource.pp$b r5 = r4.a(r5)
            return r5
        L4c:
            com.ironsource.pp$b r5 = com.ironsource.pp.b.NOT_CAPPED
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.o(java.lang.String):com.ironsource.pp$b");
    }

    private Placement p(String str) {
        zq f10 = this.f25861m.c().f();
        if (f10 != null) {
            return f10.a(str);
        }
        return null;
    }

    private synchronized fo r() {
        return this.W;
    }

    private r8 v(String str) {
        IronSourceError ironSourceError;
        String str2;
        r8 r8Var = new r8();
        if (str != null) {
            if (a(str, 5, 10)) {
                str2 = u(str) ? "length should be between 5-10 characters" : "should contain only english characters and numbers";
                return r8Var;
            }
            ironSourceError = ErrorBuilder.buildInvalidCredentialsError("appKey", str, str2);
        } else {
            ironSourceError = new IronSourceError(506, "Init Fail - appKey is missing");
        }
        r8Var.a(ironSourceError);
        return r8Var;
    }

    private void w() {
        this.f25851h = IronSourceLoggerManager.getLogger(0);
        com.ironsource.mediationsdk.logger.b bVar = new com.ironsource.mediationsdk.logger.b(null, 1);
        this.f25855j = bVar;
        this.f25851h.addLogger(bVar);
        this.f25853i = new zl();
    }

    private boolean x() {
        try {
            Class<?> cls = Class.forName("com.ironsource.adqualitysdk.sdk.IronSourceAdQuality");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("AdQuality SDK exist: " + cls.getName());
            return true;
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog.INTERNAL.verbose("No AdQuality SDK found");
            return false;
        }
    }

    private boolean y() {
        ms msVar = this.f25861m;
        if (msVar != null && msVar.c() != null && this.f25861m.c().c() != null) {
            return true;
        }
        return false;
    }

    private boolean z() {
        if (y() && A()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B() {
        if (!this.F && !this.G && !this.H) {
            return false;
        }
        return true;
    }

    public boolean F() {
        boolean z10;
        boolean z11;
        int i10;
        try {
            if (this.G) {
                this.f25851h.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in demand only mode. Use isISDemandOnlyInterstitialReady instead", 3);
                return false;
            }
            ij ijVar = this.S;
            if (ijVar != null && ijVar.u()) {
                z11 = true;
            } else {
                z11 = false;
            }
            try {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
                if (z11) {
                    i10 = IronSourceConstants.IS_CHECK_READY_TRUE;
                } else {
                    i10 = IronSourceConstants.IS_CHECK_READY_FALSE;
                }
                pj.i().a(new zb(i10, mediationAdditionalData));
                this.f25851h.log(IronSourceLogger.IronSourceTag.API, "isInterstitialReady():" + z11, 1);
                return z11;
            } catch (Throwable th2) {
                z10 = z11;
                th = th2;
                o9.d().a(th);
                IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                ironSourceLoggerManager.log(ironSourceTag, "isInterstitialReady():" + z10, 1);
                this.f25851h.logException(ironSourceTag, "isInterstitialReady()", th);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            z10 = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002f, code lost:
        if (r3.u() != false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean K() {
        /*
            r9 = this;
            java.lang.String r0 = "isRewardedVideoAvailable():"
            r1 = 1
            r2 = 0
            boolean r3 = r9.F     // Catch: java.lang.Throwable -> L7e
            if (r3 == 0) goto L13
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r9.f25851h     // Catch: java.lang.Throwable -> L7e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L7e
            java.lang.String r5 = "Rewarded Video was initialized in demand only mode. Use isISDemandOnlyRewardedVideoAvailable instead"
            r6 = 3
            r3.log(r4, r5, r6)     // Catch: java.lang.Throwable -> L7e
            return r2
        L13:
            boolean r3 = r9.Y     // Catch: java.lang.Throwable -> L7e
            if (r3 != 0) goto L27
            boolean r3 = r9.f25838a0     // Catch: java.lang.Throwable -> L7e
            if (r3 == 0) goto L1c
            goto L27
        L1c:
            com.ironsource.eg r3 = r9.Q     // Catch: java.lang.Throwable -> L7e
            if (r3 == 0) goto L33
            boolean r3 = r3.d()     // Catch: java.lang.Throwable -> L7e
            if (r3 == 0) goto L33
            goto L31
        L27:
            com.ironsource.wq r3 = r9.T     // Catch: java.lang.Throwable -> L7e
            if (r3 == 0) goto L33
            boolean r3 = r3.u()     // Catch: java.lang.Throwable -> L7e
            if (r3 == 0) goto L33
        L31:
            r3 = r1
            goto L34
        L33:
            r3 = r2
        L34:
            org.json.JSONObject r4 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r2)     // Catch: java.lang.Throwable -> L79
            java.lang.Object[][] r5 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L79
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L79
            java.lang.String r7 = "programmatic"
            r6[r2] = r7     // Catch: java.lang.Throwable -> L79
            int r7 = r9.f25844d0     // Catch: java.lang.Throwable -> L79
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L79
            r6[r1] = r7     // Catch: java.lang.Throwable -> L79
            r5[r2] = r6     // Catch: java.lang.Throwable -> L79
            r9.a(r4, r5)     // Catch: java.lang.Throwable -> L79
            com.ironsource.zb r5 = new com.ironsource.zb     // Catch: java.lang.Throwable -> L79
            if (r3 == 0) goto L55
            r6 = 1101(0x44d, float:1.543E-42)
            goto L57
        L55:
            r6 = 1102(0x44e, float:1.544E-42)
        L57:
            r5.<init>(r6, r4)     // Catch: java.lang.Throwable -> L79
            com.ironsource.br r4 = com.ironsource.br.i()     // Catch: java.lang.Throwable -> L79
            r4.a(r5)     // Catch: java.lang.Throwable -> L79
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r9.f25851h     // Catch: java.lang.Throwable -> L79
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r5 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L79
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L79
            r6.<init>()     // Catch: java.lang.Throwable -> L79
            r6.append(r0)     // Catch: java.lang.Throwable -> L79
            r6.append(r3)     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L79
            r4.log(r5, r6, r1)     // Catch: java.lang.Throwable -> L79
            r2 = r3
            goto La4
        L79:
            r4 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L80
        L7e:
            r3 = move-exception
            r4 = r2
        L80:
            com.ironsource.o9 r5 = com.ironsource.o9.d()
            r5.a(r3)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r9.f25851h
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r6 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r0)
            r7.append(r4)
            java.lang.String r0 = r7.toString()
            r5.log(r6, r0, r1)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r0 = r9.f25851h
            java.lang.String r1 = "isRewardedVideoAvailable()"
            r0.logException(r6, r1, r3)
        La4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.K():boolean");
    }

    public boolean O() {
        return C();
    }

    public void P() {
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadInterstitial()", 1);
        try {
            if (this.G) {
                this.f25851h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", 3);
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", "Interstitial"));
            } else if (!this.J) {
                this.f25851h.log(ironSourceTag, "init() must be called before loadInterstitial()", 3);
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() must be called before loadInterstitial()", "Interstitial"));
            } else {
                s.d a10 = s.c().a();
                if (a10 == s.d.INIT_FAILED) {
                    this.f25851h.log(ironSourceTag, "init() had failed", 3);
                    n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                } else if (a10 == s.d.INIT_IN_PROGRESS) {
                    if (s.c().d()) {
                        this.f25851h.log(ironSourceTag, "init() had failed", 3);
                        n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                        return;
                    }
                    this.f25840b0 = true;
                } else if (!E()) {
                    this.f25851h.log(ironSourceTag, "No interstitial configurations found", 3);
                    n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                } else {
                    ij ijVar = this.S;
                    if (ijVar == null) {
                        this.f25840b0 = true;
                    } else {
                        ijVar.A();
                    }
                }
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, "loadInterstitial()", th2);
            n.a().b(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(510, th2.getMessage()));
        }
    }

    public void Q() {
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadRewardedVideo()", 1);
        try {
            if (this.F) {
                this.f25851h.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", 3);
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            } else if (!this.Y && !this.f25864n0) {
                this.f25851h.log(ironSourceTag, "Rewarded Video is not initiated with manual load", 3);
            } else if (!this.I) {
                this.f25851h.log(ironSourceTag, "init() must be called before loadRewardedVideo()", 3);
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() must be called before loadRewardedVideo()", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            } else {
                s.d a10 = s.c().a();
                if (a10 == s.d.INIT_FAILED) {
                    this.f25851h.log(ironSourceTag, "init() had failed", 3);
                    n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                } else if (a10 == s.d.INIT_IN_PROGRESS) {
                    if (s.c().d()) {
                        this.f25851h.log(ironSourceTag, "init() had failed", 3);
                        n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                        return;
                    }
                    this.Z = true;
                } else if (!M()) {
                    this.f25851h.log(ironSourceTag, "No rewarded video configurations found", 3);
                    n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                } else {
                    wq wqVar = this.T;
                    if (wqVar == null) {
                        this.Z = true;
                    } else {
                        wqVar.A();
                    }
                }
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, "loadRewardedVideo()", th2);
            n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, new IronSourceError(510, th2.getMessage()));
        }
    }

    public void R() {
        ij ijVar = this.S;
        if (ijVar != null) {
            ijVar.a((fu) null);
        }
        wq wqVar = this.T;
        if (wqVar != null) {
            wqVar.a((fu) null);
        }
        g6 g6Var = this.U;
        if (g6Var != null) {
            g6Var.a((fu) null);
        }
        this.f25864n0 = false;
    }

    public void S() {
        IronLog.API.info("removing all impression data listeners");
        rk.b().d();
        eg egVar = this.Q;
        if (egVar != null) {
            egVar.c();
        }
        w wVar = this.R;
        if (wVar != null) {
            wVar.c();
        }
    }

    public void U() {
        if (!f25836t0) {
            f25836t0 = true;
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
            try {
                mediationAdditionalData.put("status", TelemetryEventStrings.Value.FALSE);
                mediationAdditionalData.put("errorCode", 1);
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            br.i().a(new zb(114, mediationAdditionalData));
        }
    }

    public IronSourceBannerLayout b(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBanner()", 1);
        if (activity == null) {
            this.f25851h.log(ironSourceTag, "createBanner() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new IronSourceBannerLayout(activity, iSBannerSize);
    }

    @Override // com.ironsource.ak
    public void c() {
        this.f25851h.log(IronSourceLogger.IronSourceTag.API, "removeRewardedVideoListener()", 1);
        eq.a().a((LevelPlayRewardedVideoBaseListener) null);
    }

    @Override // com.ironsource.ak
    public void d() {
        this.f25851h.log(IronSourceLogger.IronSourceTag.API, "removeInterstitialListener()", 1);
        tg.a().a((LevelPlayInterstitialListener) null);
    }

    public String e() {
        String str;
        if (this.L) {
            s c10 = s.c();
            int i10 = b.f25884b[c10.a().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    str = "";
                } else if (!c10.d()) {
                    str = "init() not finished yet";
                }
            }
            str = "init() had failed";
        } else {
            str = "init() must be called first";
        }
        return (I() || !str.isEmpty()) ? str : "No Native Ad configurations found";
    }

    public bn f() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a10 = a(this.f25861m.j().c());
        if (a10.size() > 0) {
            return new bn(a10, this.f25861m.c().e(), IronSourceUtils.getUserIdForNetworks(), rk.b(), this.C);
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        a(IronSourceConstants.TROUBLESHOOTING_NT_INIT_FAILED, mediationAdditionalData);
        return null;
    }

    @Override // com.ironsource.ak
    public InterstitialPlacement g(String str) {
        InterstitialPlacement interstitialPlacement;
        try {
            interstitialPlacement = m(str);
            if (interstitialPlacement == null) {
                try {
                    this.f25851h.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    interstitialPlacement = i();
                } catch (Exception e10) {
                    e = e10;
                    o9.d().a(e);
                    return interstitialPlacement;
                }
            }
            IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, "getPlacementInfo(placement: " + str + "):" + interstitialPlacement, 1);
        } catch (Exception e11) {
            e = e11;
            interstitialPlacement = null;
        }
        return interstitialPlacement;
    }

    public ms h() {
        return this.f25861m;
    }

    public dn n(String str) {
        dn a10;
        sm e10 = this.f25861m.c().e();
        if (e10 == null) {
            return null;
        }
        return (TextUtils.isEmpty(str) || (a10 = e10.a(str)) == null) ? e10.e() : a10;
    }

    public String q() {
        return this.f25873s;
    }

    public Map<String, String> s() {
        return this.f25871r;
    }

    public IronSourceSegment t() {
        return this.C;
    }

    public String u() {
        return this.f25878w;
    }

    /* synthetic */ p(a aVar) {
        this();
    }

    private com.ironsource.mediationsdk.demandOnly.k b(List<NetworkSettings> list) {
        zq f10 = this.f25861m.c().f();
        ra.a aVar = new ra.a("Mediation");
        if (f10.d()) {
            aVar.a("isOneFlow", 1);
        }
        return new com.ironsource.mediationsdk.demandOnly.k(list, f10, com.ironsource.mediationsdk.c.b(), this.f25874s0, n(), o(), new ra.b(br.i(), aVar));
    }

    private void e(Activity activity) {
        ContextProvider.getInstance().updateActivity(activity);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("activity is updated to: " + activity.hashCode());
    }

    private ra k() {
        return new ra.b(br.i(), new ra.a("IronSource"));
    }

    public static p m() {
        return d.f25886a;
    }

    private boolean u(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    private void v() {
        if (this.M.booleanValue()) {
            IronLog.INTERNAL.verbose("load banner after init");
            this.M = Boolean.FALSE;
            a(this.N, this.O);
            this.N = null;
            this.O = null;
        }
    }

    @Override // com.ironsource.qa.a
    public ISDemandOnlyBannerLayout a(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBannerForDemandOnly()", 1);
        if (activity == null) {
            this.f25851h.log(ironSourceTag, "createBannerForDemandOnly() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new ISDemandOnlyBannerLayout(activity, iSBannerSize);
    }

    public void c(Activity activity) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "showInterstitial()", 1);
        try {
            if (this.G) {
                this.f25851h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                tg.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else if (!D()) {
                tg.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
            } else {
                InterstitialPlacement i10 = i();
                if (i10 != null) {
                    c(activity, i10.getPlacementName());
                } else {
                    tg.a().a(new IronSourceError(1020, "showInterstitial error: empty default placement in response"), (AdInfo) null);
                }
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, "showInterstitial()", e10);
            tg.a().a(new IronSourceError(510, e10.getMessage()), (AdInfo) null);
        }
    }

    public void d(Activity activity) {
        if (!L()) {
            eq.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            this.f25851h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", 3);
            return;
        }
        Placement j10 = j();
        if (j10 != null) {
            f(activity, j10.getPlacementName());
            return;
        }
        this.f25851h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo error: empty default placement in response", 3);
        eq.a().a(new IronSourceError(1021, "showRewardedVideo error: empty default placement in response"), (AdInfo) null);
    }

    public void f(Activity activity, String str) {
        String str2 = "showRewardedVideo(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.F) {
                this.f25851h.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", 3);
                eq.a().a(ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            } else if (L()) {
                e(activity, str);
            } else {
                eq.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, str2, e10);
            eq.a().a(new IronSourceError(510, e10.getMessage()), (AdInfo) null);
        }
    }

    Boolean g() {
        return this.P;
    }

    @Override // com.ironsource.ak
    public void h(String str) {
        try {
            IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            ironSourceLoggerManager.log(ironSourceTag, this.f25837a + ":setMediationType(mediationType:" + str + ")", 1);
            if (a(str, 1, 64) && u(str)) {
                this.f25873s = str;
                this.f25860l0.e(str);
            } else {
                this.f25851h.log(ironSourceTag, " mediationType value is invalid - should be alphanumeric and 1-64 chars in length", 1);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, this.f25837a + ":setMediationType(mediationType:" + str + ")", e10);
        }
    }

    @Override // com.ironsource.ak
    public Placement i(String str) {
        Placement placement;
        try {
            placement = p(str);
            if (placement == null) {
                try {
                    this.f25851h.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    placement = j();
                } catch (Exception e10) {
                    e = e10;
                    o9.d().a(e);
                    return placement;
                }
            }
            IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, "getPlacementInfo(placement: " + str + "):" + placement, 1);
        } catch (Exception e11) {
            e = e11;
            placement = null;
        }
        return placement;
    }

    @Override // com.ironsource.qa.c
    public synchronized boolean j(String str) {
        boolean z10;
        com.ironsource.mediationsdk.demandOnly.k kVar = this.f25854i0;
        if (kVar != null) {
            z10 = kVar.a(str);
        }
        return z10;
    }

    public String l() {
        return this.f25869q;
    }

    public String n() {
        return this.f25863n;
    }

    public String o() {
        return this.f25865o;
    }

    public List<IronSource.AD_UNIT> p() {
        ArrayList arrayList = new ArrayList();
        Set<IronSource.AD_UNIT> set = this.f25881z;
        if (set != null) {
            arrayList.addAll(set);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q(String str) {
        if (y()) {
            h7 h7Var = null;
            try {
                h7Var = this.f25861m.c().c().a(str);
                if (h7Var == null && (h7Var = this.f25861m.c().c().i()) == null) {
                    this.f25851h.log(IronSourceLogger.IronSourceTag.API, "Banner default placement was not found", 3);
                    return false;
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            if (h7Var == null) {
                return false;
            }
            return a(h7Var);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(String str) {
        if (this.G) {
            return false;
        }
        boolean z10 = l(str) != pp.b.NOT_CAPPED;
        if (z10) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.G, true, 1);
            try {
                mediationAdditionalData.put("placement", str);
                mediationAdditionalData.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            } catch (Exception e10) {
                o9.d().a(e10);
            }
            pj.i().a(new zb(IronSourceConstants.IS_CHECK_CAPPED_TRUE, mediationAdditionalData));
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
        if (r0 != 3) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean s(java.lang.String r4) {
        /*
            r3 = this;
            com.ironsource.pp$b r0 = r3.o(r4)
            if (r0 == 0) goto L17
            int[] r1 = com.ironsource.mediationsdk.p.b.f25885c
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L18
            r2 = 2
            if (r0 == r2) goto L18
            r2 = 3
            if (r0 == r2) goto L18
        L17:
            r1 = 0
        L18:
            r3.a(r1, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.s(java.lang.String):boolean");
    }

    public void t(String str) {
        IronLog ironLog = IronLog.API;
        ironLog.verbose("userId = " + str);
        this.f25865o = str;
        br.i().a(new zb(52, IronSourceUtils.getJsonForUserId(false)));
        AdQualityBridge adQualityBridge = this.f25866o0;
        if (adQualityBridge != null) {
            adQualityBridge.changeUserId(str);
        }
    }

    p(of ofVar, of.a aVar, cg cgVar, cf cfVar, yh.a aVar2) {
        this.f25837a = getClass().getName();
        this.f25839b = "!SDK-VERSION-STRING!:com.ironsource:mediationsdk:\u200b8.8.0";
        this.f25859l = new Object();
        this.f25861m = null;
        this.f25863n = null;
        this.f25865o = "";
        this.f25867p = null;
        this.f25869q = null;
        this.f25871r = null;
        this.f25873s = null;
        this.f25876u = false;
        this.f25880y = null;
        this.B = true;
        this.D = "sessionDepth";
        this.P = null;
        this.f25864n0 = false;
        this.f25841c = ofVar;
        this.f25843d = aVar;
        this.f25845e = cgVar;
        this.f25847f = cfVar;
        this.f25849g = aVar2;
        w();
        this.f25857k = new AtomicBoolean();
        this.f25881z = new HashSet();
        this.A = new HashSet();
        this.G = false;
        this.F = false;
        this.H = false;
        this.f25875t = new AtomicBoolean(true);
        this.X = new AtomicBoolean(false);
        this.f25868p0 = new AtomicBoolean(false);
        this.E = 0;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = false;
        this.f25878w = IronSourceUtils.getSessionId();
        this.M = Boolean.FALSE;
        this.f25840b0 = false;
        this.O = null;
        this.Q = null;
        this.V = null;
        this.W = null;
        this.R = null;
        this.Y = false;
        this.f25846e0 = new ConcurrentHashMap<>();
        this.f25850g0 = new ConcurrentHashMap<>();
        this.f25848f0 = new ConcurrentHashMap<>();
        this.f25852h0 = null;
        this.f25854i0 = null;
        this.f25856j0 = null;
        this.f25844d0 = 1;
        this.f25858k0 = new oc();
        bk bkVar = new bk();
        this.f25860l0 = bkVar;
        this.f25862m0 = new le(bkVar);
        this.f25870q0 = new a();
        this.f25866o0 = null;
        this.f25872r0 = new ng.a();
        this.f25874s0 = new ng.b();
    }

    private com.ironsource.mediationsdk.demandOnly.f a(List<NetworkSettings> list) {
        nj d10 = this.f25861m.c().d();
        ra.a aVar = new ra.a("Mediation");
        if (d10.j()) {
            aVar.a("isOneFlow", 1);
        }
        return new com.ironsource.mediationsdk.demandOnly.f(list, d10, com.ironsource.mediationsdk.c.b(), this.f25872r0, n(), o(), new ra.b(pj.i(), aVar));
    }

    private void d(Activity activity, String str) {
        try {
            InterstitialPlacement m10 = m(str);
            if (m10 == null) {
                m10 = i();
            }
            if (m10 == null) {
                this.f25851h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticInterstitial error: empty default placement in response", 3);
                tg.a().a(new IronSourceError(1020, "showProgrammaticInterstitial error: empty default placement in response"), (AdInfo) null);
                return;
            }
            if (activity != null) {
                e(activity);
            } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.f25851h.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showInterstitial when initializing SDK with context", 3);
                tg.a().a(new IronSourceError(510, "Activity must be provided in showInterstitial when initializing SDK with context"), (AdInfo) null);
                return;
            }
            this.S.a(activity, new Placement(m10));
        } catch (Exception e10) {
            o9.d().a(e10);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticInterstitial()", e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e(android.app.Activity r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 3
            r1 = 0
            com.ironsource.mediationsdk.model.Placement r8 = r6.p(r8)     // Catch: java.lang.Exception -> L2a
            if (r8 != 0) goto Lf
            com.ironsource.mediationsdk.model.Placement r8 = r6.j()     // Catch: java.lang.Exception -> Ld
            goto Lf
        Ld:
            r2 = move-exception
            goto L2c
        Lf:
            if (r8 != 0) goto L3d
            java.lang.String r2 = "showProgrammaticRewardedVideo error: empty default placement in response"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.f25851h     // Catch: java.lang.Exception -> Ld
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.INTERNAL     // Catch: java.lang.Exception -> Ld
            r3.log(r4, r2, r0)     // Catch: java.lang.Exception -> Ld
            com.ironsource.mediationsdk.logger.IronSourceError r3 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch: java.lang.Exception -> Ld
            r4 = 1021(0x3fd, float:1.431E-42)
            r3.<init>(r4, r2)     // Catch: java.lang.Exception -> Ld
            com.ironsource.eq r2 = com.ironsource.eq.a()     // Catch: java.lang.Exception -> Ld
            r2.a(r3, r1)     // Catch: java.lang.Exception -> Ld
            return
        L2a:
            r2 = move-exception
            r8 = r1
        L2c:
            com.ironsource.o9 r3 = com.ironsource.o9.d()
            r3.a(r2)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.f25851h
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r5 = "showProgrammaticRewardedVideo()"
            r3.logException(r4, r5, r2)
        L3d:
            if (r7 == 0) goto L43
            r6.e(r7)
            goto L64
        L43:
            com.ironsource.environment.ContextProvider r2 = com.ironsource.environment.ContextProvider.getInstance()
            android.app.Activity r2 = r2.getCurrentActiveActivity()
            if (r2 != 0) goto L64
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r7 = r6.f25851h
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r8 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r2 = "Activity must be provided in showRewardedVideo when initializing SDK with context"
            r7.log(r8, r2, r0)
            com.ironsource.eq r7 = com.ironsource.eq.a()
            java.lang.String r8 = "Rewarded Video"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r2, r8)
            r7.a(r8, r1)
            return
        L64:
            com.ironsource.wq r2 = r6.T
            if (r2 == 0) goto L74
            boolean r3 = r6.Y
            if (r3 != 0) goto L70
            boolean r3 = r6.f25838a0
            if (r3 == 0) goto L74
        L70:
            r2.a(r7, r8)
            goto L94
        L74:
            com.ironsource.eg r2 = r6.Q
            if (r2 == 0) goto L7c
            r2.a(r7, r8)
            goto L94
        L7c:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r7 = r6.f25851h
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r8 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r2 = "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet"
            r7.log(r8, r2, r0)
            com.ironsource.mediationsdk.logger.IronSourceError r7 = new com.ironsource.mediationsdk.logger.IronSourceError
            r8 = 1023(0x3ff, float:1.434E-42)
            r7.<init>(r8, r2)
            com.ironsource.eq r8 = com.ironsource.eq.a()
            r8.a(r7, r1)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.e(android.app.Activity, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ms b(Context context, String str, c cVar) {
        synchronized (this.f25859l) {
            ms msVar = this.f25861m;
            if (msVar != null) {
                return new ms(msVar);
            }
            ms a10 = a(context, str, cVar);
            if (a10 == null || !a10.p()) {
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
                a10 = a(context, n());
                if (a10 != null) {
                    IronSourceError buildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(n(), str);
                    IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
                    ironSourceLoggerManager.log(ironSourceTag, buildUsingCachedConfigurationError.toString() + ": " + a10.toString(), 1);
                    br.i().a(new zb(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, IronSourceUtils.getMediationAdditionalData(false)));
                }
            }
            if (a10 != null) {
                this.f25861m = a10;
                IronSourceUtils.saveLastResponse(context, a10.toString());
                b(this.f25861m, context);
                pj.i().c(true);
                br.i().c(true);
                jp.P.c(true);
            }
            return a10;
        }
    }

    public void c(Activity activity, String str) {
        String str2 = "showInterstitial(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.G) {
                this.f25851h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                tg.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else if (D()) {
                d(activity, str);
            } else {
                tg.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, str2, e10);
            tg.a().a(new IronSourceError(510, e10.getMessage()), (AdInfo) null);
        }
    }

    @Override // com.ironsource.qa.b
    public synchronized boolean f(String str) {
        boolean z10;
        com.ironsource.mediationsdk.demandOnly.f fVar = this.f25852h0;
        if (fVar != null) {
            z10 = fVar.b(str);
        }
        return z10;
    }

    private void d(Context context) {
        AtomicBoolean atomicBoolean = this.f25857k;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        tt.a().a(new ee(context));
        pj.i().a(context, this.C);
        br.i().a(context, this.C);
        jp.P.a(context, this.C);
    }

    public synchronized IronSourceError a(Context context, String str, boolean z10, InitializationListener initializationListener, fo foVar, IronSource.AD_UNIT... ad_unitArr) {
        IronLog.INTERNAL.verbose("GitHash: 16fd30e");
        com.ironsource.j.f24866a.a(context);
        if (!gk.a((Object) context, "Init Failed - provided context is null")) {
            d("Provided context is null");
            return new IronSourceError(2000, "Provided context is null");
        }
        this.f25849g.a(context);
        boolean z11 = context instanceof Activity;
        if (z11) {
            e((Activity) context);
        }
        if (initializationListener != null) {
            this.V = initializationListener;
        }
        if (!z10) {
            this.f25868p0.set(true);
        }
        AtomicBoolean atomicBoolean = this.f25875t;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(true, false)) {
            if (ad_unitArr != null) {
                a(z11, z10, foVar != null, ad_unitArr);
                if (C() && !z10) {
                    T();
                }
            } else {
                this.f25851h.log(IronSourceLogger.IronSourceTag.API, "Multiple calls to init without ad units are not allowed", 3);
            }
            as b10 = bs.f23761a.b();
            if (C()) {
                return new IronSourceError(IronSourceError.ERROR_INIT_ALREADY_FINISHED, "Already finished init");
            } else if (b10 == as.INIT_FAILED) {
                return new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_FAILED, "Legacy init failed");
            } else if (b10 == as.NOT_INIT) {
                return new IronSourceError(2020, "Already called new init");
            } else {
                if (foVar != null) {
                    a(foVar);
                }
                return new IronSourceError(IronSourceError.ERROR_OLD_API_INIT_IN_PROGRESS, "Old Api init in progress");
            }
        }
        bs.f23761a.a(foVar == null);
        if ((ad_unitArr == null || ad_unitArr.length == 0) && foVar == null) {
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                this.f25881z.add(ad_unit);
            }
            this.I = true;
            this.J = true;
            this.K = true;
            this.L = true;
        } else {
            for (IronSource.AD_UNIT ad_unit2 : ad_unitArr) {
                this.f25881z.add(ad_unit2);
                this.A.add(ad_unit2);
                if (ad_unit2.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                    this.J = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.BANNER)) {
                    this.K = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.NATIVE_AD)) {
                    this.L = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    this.I = true;
                }
            }
        }
        IronLog.API.info("init(appKey:" + str + ")");
        r8 v10 = v(str);
        if (v10.b()) {
            this.f25863n = str;
        }
        ms a10 = a(context, this.f25863n);
        if (a10 != null) {
            IronLog.INTERNAL.verbose("init cache exists");
            a(a10.c().b().e());
        } else {
            IronLog.INTERNAL.verbose("init cache does not exist");
        }
        ContextProvider.getInstance().updateAppContext(context.getApplicationContext());
        this.f25843d.a(context.getApplicationContext(), TimeUnit.HOURS.toMillis(xa.f28366a.d()));
        this.f25860l0.f(IronSourceUtils.getSDKVersion());
        this.f25860l0.a(gg.a());
        this.f25860l0.b(IronSourceUtils.isGooglePlayInstalled(context));
        this.f25860l0.a(k1.a());
        V();
        d(context);
        if (this.f25863n == null) {
            s.c().f();
            if (this.f25881z.contains(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                eq.a().a(false, (AdInfo) null);
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, v10.a().toString(), 1);
            return new IronSourceError(2010, "App key is null");
        }
        this.f25860l0.a(context);
        this.f25860l0.b(this.f25863n);
        this.f25860l0.g(this.f25878w);
        if (this.B) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z10);
            if (ad_unitArr != null) {
                for (IronSource.AD_UNIT ad_unit3 : ad_unitArr) {
                    try {
                        mediationAdditionalData.put(ad_unit3.toString(), true);
                    } catch (Exception e10) {
                        o9.d().a(e10);
                    }
                }
            }
            int i10 = this.E + 1;
            this.E = i10;
            a(z11, z10, i10, mediationAdditionalData, foVar != null);
            this.B = false;
        }
        return null;
    }

    @Override // com.ironsource.ak
    public String b(Context context) {
        String p10 = this.f25841c.p(context);
        return !TextUtils.isEmpty(p10) ? p10 : "";
    }

    public void c(Context context) {
        au auVar = au.f23379a;
        auVar.b();
        if (!C()) {
            auVar.a(IronSourceConstants.errorCode_TEST_SUITE_SDK_NOT_INITIALIZED);
            IronLog.API.error("TestSuite cannot be launched, SDK not initialized");
        } else if (!b(this.f25861m)) {
            auVar.a(IronSourceConstants.errorCode_TEST_SUITE_DISABLED);
            IronLog.API.error("TestSuite cannot be launched, Please contact your account manager to enable it");
        } else if (!IronSourceUtils.isNetworkConnected(context)) {
            auVar.a(IronSourceConstants.errorCode_TEST_SUITE_NO_NETWORK_CONNECTIVITY);
            IronLog.API.error("TestSuite cannot be launched, No network connectivity");
        } else {
            ij ijVar = this.S;
            if (ijVar != null) {
                ijVar.J();
            }
            wq wqVar = this.T;
            if (wqVar != null) {
                wqVar.J();
            }
            g6 g6Var = this.U;
            if (g6Var != null) {
                g6Var.J();
                this.U.T();
            }
            new bu().a(context, n(), this.f25861m.i(), IronSourceUtils.getSDKVersion(), this.f25861m.c().g().b(), g(), this.Y);
            this.f25864n0 = true;
            auVar.c();
        }
    }

    @Override // com.ironsource.ak
    public boolean e(String str) {
        try {
            IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, this.f25837a + ":setDynamicUserId(dynamicUserId:" + str + ")", 1);
            r8 r8Var = new r8();
            a(str, r8Var);
            if (!r8Var.b()) {
                IronSourceLoggerManager.getLogger().log(ironSourceTag, r8Var.a().toString(), 2);
                return false;
            }
            this.f25869q = str;
            br.i().a(new zb(52, IronSourceUtils.getJsonForUserId(true)));
            return true;
        } catch (Exception e10) {
            o9.d().a(e10);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, this.f25837a + ":setDynamicUserId(dynamicUserId:" + str + ")", e10);
            return false;
        }
    }

    private IronSourceError a(s.d dVar) {
        if (this.K) {
            if (this.H) {
                if (dVar == s.d.INIT_FAILED) {
                    return new IronSourceError(510, "ironSource initialization failed");
                }
                if (dVar == s.d.INIT_IN_PROGRESS && s.c().d()) {
                    return new IronSourceError(510, "ironSource initialization in progress");
                }
                return null;
            }
            return new IronSourceError(510, "ironSource SDK was not initialized using Demand Only mode");
        }
        return new IronSourceError(510, "ironSource SDK was not initialized");
    }

    @Override // com.ironsource.ak
    public void b() {
        this.f25871r = null;
    }

    @Override // com.ironsource.qa.a
    public void c(String str) {
        this.f25851h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            com.ironsource.mediationsdk.demandOnly.c cVar = this.f25856j0;
            if (cVar != null) {
                cVar.a(str);
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, "destroyISDemandOnlyBanner()", th2);
        }
    }

    @Override // com.ironsource.no
    public void d(String str) {
        try {
            IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, "onInitFailed(reason:" + str + ")", 1);
            IronSourceUtils.sendAutomationLog("Mediation init failed");
            if (this.f25853i != null) {
                for (IronSource.AD_UNIT ad_unit : this.f25881z) {
                    a(ad_unit, true);
                }
            }
            fo r10 = r();
            if (r10 != null) {
                r10.onInitFailed(new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_FAILED, "Legacy init failed"));
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private void b(int i10, JSONObject jSONObject) {
        br.i().a(new zb(i10, jSONObject));
    }

    private synchronized void c(boolean z10) {
        this.f25876u = z10;
    }

    public ms a(Context context, String str) {
        if (ti.a(context)) {
            d8 c10 = ti.c(context);
            String d10 = c10.d();
            String f10 = c10.f();
            String e10 = c10.e();
            if (d10.equals(str)) {
                ms msVar = new ms(context, d10, f10, e10);
                msVar.a(ms.a.CACHE);
                return msVar;
            }
        }
        return null;
    }

    private ms a(Context context, String str, c cVar) {
        ms msVar = null;
        if (!IronSourceUtils.isNetworkConnected(context)) {
            return null;
        }
        try {
            String b10 = b(context);
            if (TextUtils.isEmpty(b10)) {
                b10 = this.f25841c.M(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str2 = b10;
            IronSourceSegment ironSourceSegment = this.C;
            String sendPostRequest = HttpFunctions.sendPostRequest(ServerURL.buildInitURL(context, n(), str, str2, q(), this.Y, ironSourceSegment != null ? ironSourceSegment.getSegmentData() : null, B()), ri.a().toString(), cVar);
            if (sendPostRequest == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return null;
            }
            if (IronSourceUtils.isEncryptedResponse()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jSONObject = new JSONObject(sendPostRequest);
                String optString = jSONObject.optString(ms.f26185n, null);
                if (TextUtils.isEmpty(optString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return null;
                }
                sendPostRequest = a(optString, Boolean.valueOf(jSONObject.optBoolean("compression", false)));
                if (TextUtils.isEmpty(sendPostRequest)) {
                    ironLog.warning("encoded response invalid - return null");
                    U();
                    return null;
                }
            }
            ms msVar2 = new ms(context, n(), str, sendPostRequest);
            try {
                msVar2.a(ms.a.SERVER);
                if (msVar2.p()) {
                    return msVar2;
                }
                IronLog.INTERNAL.warning("response invalid - return null");
                return null;
            } catch (Exception e10) {
                e = e10;
                msVar = msVar2;
                o9.d().a(e);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.warning("exception = " + e);
                return msVar;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public void b(Activity activity) {
        IronLog ironLog = IronLog.API;
        ironLog.info("onResume()");
        try {
            if (!FeaturesManager.getInstance().getStopUseOnResumeAndPause()) {
                ContextProvider.getInstance().onResume(activity);
                return;
            }
            ironLog.info("onResume() is disabled");
        } catch (Throwable th2) {
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, "onResume()", th2);
            o9.d().a(th2);
        }
    }

    pp.b a(InterstitialPlacement interstitialPlacement) {
        return this.f25845e.a(ContextProvider.getInstance().getApplicationContext(), interstitialPlacement, IronSource.AD_UNIT.INTERSTITIAL);
    }

    @Override // com.ironsource.qa.c
    public synchronized void b(Activity activity, String str) {
        a(new h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.REWARDED_VIDEO).b(), this.f25874s0.a(str));
    }

    pp.b a(Placement placement) {
        return this.f25845e.a(ContextProvider.getInstance().getApplicationContext(), placement, IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    @Override // com.ironsource.qa.b
    public synchronized void b(Activity activity, String str, String str2) {
        a(new h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.INTERSTITIAL).a(true).a(str2).b(), this.f25872r0.a(str));
    }

    private void b(h4 h4Var, Context context, ms msVar) {
        br.i().a(h4Var.c(), context);
        br.i().b(h4Var.d(), context);
        br.i().b(h4Var.f());
        br.i().a(h4Var.e());
        br.i().c(h4Var.a());
        br.i().c(h4Var.i(), context);
        br.i().a(h4Var.h(), context);
        br.i().b(h4Var.j(), context);
        br.i().d(h4Var.g(), context);
        br.i().a(msVar.c().b().i());
        br.i().a(h4Var.k());
        br.i().d(h4Var.b());
    }

    @Override // com.ironsource.qa
    public String a(Context context) {
        String str;
        as asVar;
        String str2;
        ev j10;
        ra k10 = k();
        as asVar2 = null;
        try {
            asVar = bs.f23761a.a();
        } catch (Exception unused) {
            str = null;
        }
        try {
            k10.a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_IN_INIT_STATUS, asVar);
        } catch (Exception unused2) {
            str = null;
            asVar2 = asVar;
            k10.a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_ENRICH_TOKEN_ERROR, asVar2);
            asVar = asVar2;
            str2 = str;
            k10.a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_TOKEN_RETURNED, asVar);
            return str2;
        }
        if (context == null) {
            IronLog.API.error("bidding data cannot be retrieved, context required");
            k10.a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_WITHOUT_CONTEXT, (as) null);
            return null;
        } else if (asVar == as.NOT_INIT) {
            IronLog.API.error("bidding data cannot be retrieved, SDK not initialized");
            k10.a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_NO_INIT_RETURNED_NULL, (as) null);
            return null;
        } else {
            s.c().g();
            ms msVar = this.f25861m;
            boolean e10 = (msVar == null || (j10 = msVar.c().b().j()) == null) ? true : j10.e();
            this.f25860l0.b(context);
            JSONObject a10 = new dv().a(context);
            com.ironsource.mediationsdk.d.b().a(a10, true);
            str2 = e10 ? IronSourceAES.compressAndEncrypt(a10.toString()) : IronSourceAES.encrypt(a10.toString());
            if (TextUtils.isEmpty(str2)) {
                k10.a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL, asVar);
            }
            k10.a(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_TOKEN_RETURNED, asVar);
            return str2;
        }
    }

    private void b(IronSource.AD_UNIT ad_unit) {
        int i10 = b.f25883a[ad_unit.ordinal()];
        if (i10 == 1) {
            g0();
        } else if (i10 == 2) {
            c0();
        } else if (i10 != 3) {
        } else {
            X();
        }
    }

    String a(String str, pp.b bVar) {
        if (bVar == null) {
            return null;
        }
        int i10 = b.f25885c[bVar.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return "placement " + str + " is capped";
        }
        return null;
    }

    private String a(String str, Boolean bool) {
        return bool.booleanValue() ? IronSourceAES.decryptAndDecompress(mb.b().c(), str) : IronSourceAES.decode(mb.b().c(), str);
    }

    public void b(IronSourceBannerLayout ironSourceBannerLayout) {
        a(ironSourceBannerLayout, "");
    }

    HashSet<String> a(String str, String str2) {
        ms msVar = this.f25861m;
        return msVar == null ? new HashSet<>() : msVar.k().a(str, str2);
    }

    @Override // com.ironsource.ki
    public void b(ImpressionDataListener impressionDataListener) {
        if (gk.a((Object) impressionDataListener, "addImpressionDataListener - listener is null")) {
            rk.b().a(impressionDataListener);
            eg egVar = this.Q;
            if (egVar != null) {
                egVar.b(impressionDataListener);
            }
            w wVar = this.R;
            if (wVar != null) {
                wVar.b(impressionDataListener);
            }
            IronLog ironLog = IronLog.API;
            ironLog.info("add impression data listener to " + impressionDataListener.getClass().getSimpleName());
        }
    }

    public synchronized List<IronSource.AD_UNIT> a(Context context, String str, boolean z10, IronSource.AD_UNIT... ad_unitArr) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if ((ad_unitArr == null || ad_unitArr.length == 0) && z10) {
            if (this.I) {
                a(IronSource.AD_UNIT.REWARDED_VIDEO);
            } else {
                this.F = true;
                arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
            }
            if (this.J) {
                a(IronSource.AD_UNIT.INTERSTITIAL);
            } else {
                this.G = true;
                arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
            }
            if (this.K) {
                a(IronSource.AD_UNIT.BANNER);
            } else {
                this.H = true;
                arrayList.add(IronSource.AD_UNIT.BANNER);
            }
        } else {
            for (IronSource.AD_UNIT ad_unit : ad_unitArr) {
                if (ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                    if (this.J) {
                        a(ad_unit);
                    } else {
                        this.G = true;
                        if (!arrayList.contains(ad_unit)) {
                            arrayList.add(ad_unit);
                        }
                    }
                }
                if (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    if (this.I) {
                        a(ad_unit);
                    } else {
                        this.F = true;
                        if (!arrayList.contains(ad_unit)) {
                            arrayList.add(ad_unit);
                        }
                    }
                }
                if (ad_unit.equals(IronSource.AD_UNIT.BANNER)) {
                    if (this.K) {
                        a(ad_unit);
                    } else {
                        this.H = true;
                        if (!arrayList.contains(ad_unit)) {
                            arrayList.add(ad_unit);
                        }
                    }
                }
            }
        }
        if (context != null) {
            if (context instanceof Activity) {
                e((Activity) context);
            }
            ContextProvider.getInstance().updateAppContext(context.getApplicationContext());
        }
        return arrayList;
    }

    public void b(ms msVar, Context context) {
        a(msVar);
        a(msVar, context);
    }

    private List<NetworkSettings> a(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String str = arrayList.get(i10);
            if (!TextUtils.isEmpty(str)) {
                arrayList2.add(this.f25861m.k().b(str));
            }
        }
        return arrayList2;
    }

    @Override // com.ironsource.qa.b
    public void b(String str) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "showDemandOnlyInterstitial() instanceId=" + str, 1);
        ISDemandOnlyInterstitialListener a10 = this.f25872r0.a(str);
        try {
            if (!this.G) {
                IronLog.API.error("Interstitial was initialized in mediation mode. Use showInterstitial instead");
                a10.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was initialized in mediation mode. Use showInterstitial instead"));
                return;
            }
            com.ironsource.mediationsdk.demandOnly.f fVar = this.f25852h0;
            if (fVar != null) {
                fVar.a(str);
                return;
            }
            IronLog.API.error("Interstitial was not initiated");
            a10.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was not initiated"));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.API.error(e10.getMessage());
            if (a10 != null) {
                a10.onInterstitialAdShowFailed(str, ErrorBuilder.buildInitFailedError("showISDemandOnlyInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"));
            }
        }
    }

    @Override // com.ironsource.no
    public void a() {
        if (this.M.booleanValue()) {
            this.M = Boolean.FALSE;
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, "init() had failed"));
            this.N = null;
            this.O = null;
        }
        if (this.f25840b0) {
            this.f25840b0 = false;
            n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        if (this.Z) {
            this.Z = false;
            n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        synchronized (this.f25846e0) {
            for (h.d dVar : this.f25846e0.values()) {
                String c10 = dVar.c();
                this.f25872r0.a(c10).onInterstitialAdLoadFailed(c10, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            }
            this.f25846e0.clear();
        }
        synchronized (this.f25850g0) {
            for (h.d dVar2 : this.f25850g0.values()) {
                String c11 = dVar2.c();
                this.f25874s0.a(c11).onRewardedVideoAdLoadFailed(c11, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
            this.f25850g0.clear();
        }
        synchronized (this.f25848f0) {
            for (h.b bVar : this.f25848f0.values()) {
                ISDemandOnlyBannerLayout g10 = bVar.g();
                if (g10 != null) {
                    g10.getListener().a(bVar.c(), ErrorBuilder.buildInitFailedError("init() had failed", "Banner"));
                }
            }
            this.f25848f0.clear();
        }
    }

    public void b(String str, JSONObject jSONObject) {
        v vVar = new v(str, jSONObject);
        IronLog.API.verbose(vVar.toString());
        com.ironsource.mediationsdk.c.b().a(vVar);
    }

    private void a(int i10, JSONObject jSONObject) {
        pj.i().a(new zb(i10, jSONObject));
    }

    public void b(boolean z10) {
        this.P = Boolean.valueOf(z10);
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        logger.log(ironSourceTag, "setConsent : " + z10, 1);
        com.ironsource.mediationsdk.c.b().b(z10);
        this.f25860l0.a(z10);
        br.i().a(new zb(z10 ? 40 : 41, IronSourceUtils.getMediationAdditionalData(false)));
    }

    private boolean b(h.b bVar) {
        synchronized (this.f25848f0) {
            if (this.f25856j0 == null) {
                this.f25848f0.put(bVar.c(), bVar);
                return true;
            }
            return false;
        }
    }

    public void a(long j10, ms.a aVar) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(B());
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, j10);
            mediationAdditionalData.put("sessionDepth", this.E);
            mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, aVar.a());
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        br.i().a(new zb(IronSourceConstants.INIT_COMPLETE, mediationAdditionalData));
    }

    private boolean b(ms msVar) {
        return msVar != null && msVar.o();
    }

    public void a(Activity activity) {
        try {
            if (FeaturesManager.getInstance().getStopUseOnResumeAndPause()) {
                return;
            }
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, "onPause()", 1);
            ContextProvider.getInstance().onPause(activity);
        } catch (Throwable th2) {
            o9.d().a(th2);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, "onPause()", th2);
        }
    }

    private boolean b(List<IronSource.AD_UNIT> list, boolean z10, s8 s8Var) {
        IronSource.AD_UNIT[] values;
        IronLog.INTERNAL.verbose();
        try {
            this.f25855j.a(s8Var.b().g().d());
            this.f25877v = list;
            c(true);
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, "onInitSuccess()", 1);
            IronSourceUtils.sendAutomationLog("init success");
            if (z10) {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
                try {
                    mediationAdditionalData.put("revived", true);
                } catch (JSONException e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
                br.i().a(new zb(114, mediationAdditionalData));
            }
            int b10 = s8Var.b().e().b();
            if (b10 >= 0) {
                z8 z8Var = new z8();
                z8Var.a(b10);
                z8Var.a(b10, this.f25861m.k().d());
            }
            pj.i().h();
            br.i().h();
            com.ironsource.mediationsdk.c.b().b(n(), o());
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                if (this.f25881z.contains(ad_unit)) {
                    if (list.contains(ad_unit)) {
                        b(ad_unit);
                    } else {
                        a(ad_unit, false);
                    }
                }
            }
            if (x() && W()) {
                AdQualityBridge adQualityBridge = new AdQualityBridge(ContextProvider.getInstance().getApplicationContext(), n(), o(), new i1(), this.f25861m.c().b().g().a());
                this.f25866o0 = adQualityBridge;
                IronSourceSegment ironSourceSegment = this.C;
                if (ironSourceSegment != null) {
                    adQualityBridge.setSegment(ironSourceSegment);
                }
            }
            T();
            fo r10 = r();
            if (r10 != null) {
                r10.a(this.f25861m);
            }
            return true;
        } catch (Exception e11) {
            o9.d().a(e11);
            IronLog.INTERNAL.error(e11.toString());
            fo r11 = r();
            if (r11 != null) {
                r11.onInitFailed(new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "onInitSuccess() had failed"));
            }
            return false;
        }
    }

    @Override // com.ironsource.qa.a
    public synchronized void a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        h.b a10 = new h.c().b(str).a(activity).a(iSDemandOnlyBannerLayout).a(IronSource.AD_UNIT.BANNER).a();
        IronSourceError a11 = a10.a();
        if (a11 != null) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, a11.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().a(str, a11);
            }
            return;
        }
        IronSourceError a12 = a(s.c().a());
        if (a12 != null) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, a12.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().a(str, a12);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (a(a10)) {
            return;
        }
        if (!z()) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else if (b(a10)) {
        } else {
            this.f25856j0.a(iSDemandOnlyBannerLayout, str);
        }
    }

    @Override // com.ironsource.qa.a
    public synchronized void a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        h.b a10 = new h.c().b(str).a(activity).a(true).a(str2).a(iSDemandOnlyBannerLayout).a(IronSource.AD_UNIT.BANNER).a();
        IronSourceError a11 = a10.a();
        if (a11 != null) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, a11.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().a(str, a11);
            }
            return;
        }
        IronSourceError a12 = a(s.c().a());
        if (a12 != null) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, a12.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().a(str, a12);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (a(a10)) {
            return;
        }
        if (!z()) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else if (b(a10)) {
        } else {
            this.f25856j0.a(iSDemandOnlyBannerLayout, str, str2);
        }
    }

    @Override // com.ironsource.qa.b
    public synchronized void a(Activity activity, String str) {
        a(new h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.INTERSTITIAL).b(), this.f25872r0.a(str));
    }

    @Override // com.ironsource.qa.c
    public synchronized void a(Activity activity, String str, String str2) {
        a(new h.c().b(str).a(str2).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(true).a(IronSource.AD_UNIT.REWARDED_VIDEO).b(), this.f25874s0.a(str));
    }

    public synchronized void a(Context context, String str, boolean z10, InitializationListener initializationListener, IronSource.AD_UNIT... ad_unitArr) {
        if (a(context, str, z10, initializationListener, null, ad_unitArr) == null) {
            s.c().a(this);
            s.c().a(this.f25858k0);
            s.c().a(context, str, this.f25865o, ad_unitArr);
        }
    }

    @Override // com.ironsource.qa
    public synchronized void a(Context context, String str, IronSource.AD_UNIT... ad_unitArr) {
        List<IronSource.AD_UNIT> a10 = a(context, str, true, ad_unitArr);
        if (!a10.isEmpty()) {
            a(context, str, true, (InitializationListener) null, (IronSource.AD_UNIT[]) a10.toArray(new IronSource.AD_UNIT[a10.size()]));
        }
    }

    @Override // com.ironsource.ak
    public void a(Context context, boolean z10) {
        this.f25879x = context;
        this.f25880y = Boolean.valueOf(z10);
        ij ijVar = this.S;
        if (ijVar != null) {
            ijVar.a(context, z10);
        }
        if (this.f25838a0) {
            wq wqVar = this.T;
            if (wqVar != null) {
                wqVar.a(context, z10);
                return;
            }
            return;
        }
        eg egVar = this.Q;
        if (egVar != null) {
            egVar.a(context, z10);
        }
    }

    private synchronized void a(fo foVar) {
        this.W = foVar;
    }

    private void a(h4 h4Var, Context context, ms msVar) {
        pj.i().a(h4Var.c(), context);
        pj.i().b(h4Var.d(), context);
        pj.i().b(h4Var.f());
        pj.i().a(h4Var.e());
        pj.i().c(h4Var.a());
        pj.i().c(h4Var.i(), context);
        pj.i().a(h4Var.h(), context);
        pj.i().b(h4Var.j(), context);
        pj.i().d(h4Var.g(), context);
        pj.i().a(msVar.c().b().i());
        pj.i().a(h4Var.k());
        pj.i().d(h4Var.b());
    }

    private void a(k4 k4Var) {
        xa xaVar = xa.f28366a;
        xaVar.c(k4Var.g());
        xaVar.a(k4Var.f());
        xaVar.a(k4Var.j());
        this.f25847f.a(k4Var);
    }

    private void a(IronSource.AD_UNIT ad_unit) {
        String str = ad_unit + " ad unit has already been initialized";
        this.f25851h.log(IronSourceLogger.IronSourceTag.API, str, 3);
        IronSourceUtils.sendAutomationLog(str);
    }

    public void a(IronSource.AD_UNIT ad_unit, fu fuVar) {
        g6 g6Var;
        wq wqVar;
        ij ijVar;
        if (this.f25864n0) {
            if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL && (ijVar = this.S) != null) {
                ijVar.a(fuVar);
            }
            if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO && (wqVar = this.T) != null) {
                wqVar.a(fuVar);
            }
            if (ad_unit != IronSource.AD_UNIT.BANNER || (g6Var = this.U) == null) {
                return;
            }
            g6Var.a(fuVar);
        }
    }

    public void a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        if (ad_unit == null) {
            IronLog.API.error("AdUnit should not be null.");
            return;
        }
        IronLog ironLog = IronLog.API;
        Object[] objArr = new Object[2];
        objArr[0] = ad_unit.name();
        objArr[1] = waterfallConfiguration == null ? "NULL" : waterfallConfiguration.toString();
        ironLog.info(String.format("(%s, %s)", objArr));
        zb zbVar = new zb(53, IronSourceUtils.getMediationAdditionalData(false));
        zbVar.a(IronSourceConstants.EVENTS_EXT1, waterfallConfiguration == null ? "" : waterfallConfiguration.toJsonString());
        br.i().a(zbVar, ad_unit);
        this.f25860l0.a(ad_unit, waterfallConfiguration);
    }

    private void a(IronSource.AD_UNIT ad_unit, boolean z10) {
        ConcurrentHashMap concurrentHashMap;
        int i10 = b.f25883a[ad_unit.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                if (!this.H) {
                    if (this.M.booleanValue()) {
                        this.M = Boolean.FALSE;
                        n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD, "init() had failed"));
                        this.N = null;
                        this.O = null;
                        return;
                    }
                    return;
                }
                for (h.b bVar : this.f25848f0.values()) {
                    ISDemandOnlyBannerLayout g10 = bVar.g();
                    if (g10 != null) {
                        g10.getListener().a(bVar.c(), ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Banner"));
                    }
                }
                concurrentHashMap = this.f25848f0;
            } else if (!this.G) {
                if (this.f25840b0) {
                    this.f25840b0 = false;
                    n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
                return;
            } else {
                for (h.d dVar : this.f25846e0.values()) {
                    String c10 = dVar.c();
                    this.f25872r0.a(c10).onInterstitialAdLoadFailed(c10, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Interstitial"));
                }
                concurrentHashMap = this.f25846e0;
            }
        } else if (!this.F) {
            if (this.Y) {
                if (this.Z) {
                    this.Z = false;
                    n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                    return;
                }
                return;
            } else if (z10 || L() || this.A.contains(ad_unit)) {
                eq.a().a(false, (AdInfo) null);
                return;
            } else {
                return;
            }
        } else {
            for (h.d dVar2 : this.f25850g0.values()) {
                String c11 = dVar2.c();
                this.f25874s0.a(c11).onRewardedVideoAdLoadFailed(c11, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
            concurrentHashMap = this.f25850g0;
        }
        concurrentHashMap.clear();
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout) {
        g6 g6Var;
        this.f25851h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            if (!this.f25842c0 || (g6Var = this.U) == null) {
                w wVar = this.R;
                if (wVar != null) {
                    wVar.a(ironSourceBannerLayout);
                }
            } else {
                g6Var.a(ironSourceBannerLayout);
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            this.f25851h.logException(IronSourceLogger.IronSourceTag.API, "destroyBanner()", th2);
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placementName = " + str);
        if (this.H) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, "Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildInitFailedError("Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", "Banner"));
        } else if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("loadBanner can't be called - ");
            sb2.append(ironSourceBannerLayout == null ? "banner layout is null " : "banner layout is destroyed");
            String sb3 = sb2.toString();
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, sb3, 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError(sb3));
        } else if (!this.K) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadBanner()", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError("init() must be called before loadBanner()"));
        } else if (ironSourceBannerLayout.getSize().getDescription().equals(l.f25743f) && (ironSourceBannerLayout.getSize().getWidth() <= 0 || ironSourceBannerLayout.getSize().getHeight() <= 0)) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, "loadBanner: Unsupported banner size. Height and width must be bigger than 0", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.unsupportedBannerSize(""));
        } else {
            s.d a10 = s.c().a();
            if (a10 == s.d.INIT_FAILED) {
                this.f25851h.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(600, "Init() had failed"));
            } else if (a10 == s.d.INIT_IN_PROGRESS) {
                if (s.c().d()) {
                    this.f25851h.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                    n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "Init() had failed"));
                    return;
                }
                this.N = ironSourceBannerLayout;
                this.M = Boolean.TRUE;
                this.O = str;
            } else if (!z()) {
                this.f25851h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
                n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_NO_CONFIG, "the server response does not contain banner data"));
            } else {
                w wVar = this.R;
                if (wVar == null && this.U == null) {
                    this.N = ironSourceBannerLayout;
                    this.M = Boolean.TRUE;
                    this.O = str;
                } else if (this.f25842c0) {
                    this.U.a(ironSourceBannerLayout, new Placement(k(str)));
                } else {
                    wVar.a(ironSourceBannerLayout, k(str));
                }
            }
        }
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.C = ironSourceSegment;
        wq wqVar = this.T;
        if (wqVar != null) {
            wqVar.a(ironSourceSegment);
        }
        eg egVar = this.Q;
        if (egVar != null) {
            egVar.a(ironSourceSegment);
        }
        ij ijVar = this.S;
        if (ijVar != null) {
            ijVar.a(ironSourceSegment);
        }
        w wVar = this.R;
        if (wVar != null) {
            wVar.a(ironSourceSegment);
        }
        g6 g6Var = this.U;
        if (g6Var != null) {
            g6Var.a(ironSourceSegment);
        }
        AdQualityBridge adQualityBridge = this.f25866o0;
        if (adQualityBridge != null) {
            adQualityBridge.setSegment(ironSourceSegment);
        }
        pj.i().a(this.C);
        br.i().a(this.C);
        jp.P.a(this.C);
    }

    @Override // com.ironsource.qa.b
    public void a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        this.f25872r0.a((ng<ISDemandOnlyInterstitialListener>) iSDemandOnlyInterstitialListener);
    }

    @Override // com.ironsource.qa.c
    public void a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        this.f25874s0.a((ng<ISDemandOnlyRewardedVideoListener>) iSDemandOnlyRewardedVideoListener);
    }

    private synchronized void a(h.d dVar, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        String c10 = dVar.c();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + c10);
        if (!this.J) {
            ironLog.error("initISDemandOnly() must be called before loadISDemandOnlyInterstitial()");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(c10, new IronSourceError(510, "initISDemandOnly() must be called before loadISDemandOnlyInterstitial()"));
        } else if (!this.G) {
            ironLog.error("Interstitial was initialized in mediation mode. Use loadInterstitial instead");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(c10, new IronSourceError(510, "Interstitial was initialized in mediation mode. Use loadInterstitial instead"));
        } else {
            s.d a10 = s.c().a();
            if (a10 == s.d.INIT_FAILED) {
                ironLog.error("init() had failed");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(c10, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                return;
            }
            IronSourceError a11 = dVar.a();
            if (a11 != null) {
                if (a11.getErrorCode() == 1060) {
                    b(IronSourceConstants.TROUBLESHOOTING_DO_CALLED_IS_LOAD_WITH_NO_ACTIVITY, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                }
                ironLog.error(a11.toString());
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(c10, a11);
                return;
            }
            e(dVar.e());
            if (a10 == s.d.INIT_IN_PROGRESS) {
                if (s.c().d()) {
                    ironLog.error("init() had failed");
                    iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(c10, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                } else {
                    synchronized (this.f25846e0) {
                        this.f25846e0.put(dVar.c(), dVar);
                    }
                    if (!TextUtils.isEmpty(dVar.c())) {
                        a(83003, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                    }
                }
            } else if (!E()) {
                ironLog.error("No interstitial configurations found");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(c10, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
            } else {
                synchronized (this.f25846e0) {
                    com.ironsource.mediationsdk.demandOnly.f fVar = this.f25852h0;
                    if (fVar != null) {
                        fVar.a(dVar);
                        return;
                    }
                    this.f25846e0.put(dVar.c(), dVar);
                    if (!TextUtils.isEmpty(dVar.b())) {
                        a(83003, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                    }
                }
            }
        }
    }

    void a(h.d dVar, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        String c10 = dVar.c();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + c10);
        try {
            if (!this.I) {
                ironLog.error("initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(c10, new IronSourceError(510, "initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()"));
            } else if (!this.F) {
                ironLog.error("Rewarded video was initialized in mediation mode");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(c10, new IronSourceError(510, "Rewarded video was initialized in mediation mode"));
            } else {
                s.d a10 = s.c().a();
                if (a10 == s.d.INIT_FAILED) {
                    ironLog.error("init() had failed");
                    iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(c10, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                    return;
                }
                IronSourceError a11 = dVar.a();
                if (a11 != null) {
                    if (a11.getErrorCode() == 1060) {
                        b(81321, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                    }
                    ironLog.error(a11.toString());
                    iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(c10, a11);
                    return;
                }
                e(dVar.e());
                if (a10 == s.d.INIT_IN_PROGRESS) {
                    if (s.c().d()) {
                        ironLog.error("init() had failed");
                        iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(c10, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                        return;
                    }
                    synchronized (this.f25850g0) {
                        this.f25850g0.put(c10, dVar);
                    }
                    if (TextUtils.isEmpty(dVar.b())) {
                        return;
                    }
                    b(IronSourceConstants.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                } else if (!M()) {
                    ironLog.error("No rewarded video configurations found");
                    iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(c10, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                } else {
                    synchronized (this.f25850g0) {
                        com.ironsource.mediationsdk.demandOnly.k kVar = this.f25854i0;
                        if (kVar != null) {
                            kVar.a(dVar);
                            return;
                        }
                        this.f25850g0.put(c10, dVar);
                        if (!TextUtils.isEmpty(dVar.b())) {
                            b(IronSourceConstants.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog.API.error(th2.getMessage());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(c10, new IronSourceError(510, th2.getMessage()));
        }
    }

    @Override // com.ironsource.ki
    public void a(ImpressionDataListener impressionDataListener) {
        if (gk.a((Object) impressionDataListener, "removeImpressionDataListener - listener is null")) {
            rk.b().b(impressionDataListener);
            eg egVar = this.Q;
            if (egVar != null) {
                egVar.a(impressionDataListener);
            }
            w wVar = this.R;
            if (wVar != null) {
                wVar.a(impressionDataListener);
            }
            IronLog ironLog = IronLog.API;
            ironLog.info("remove impression data listener from " + impressionDataListener.getClass().getSimpleName());
        }
    }

    @Override // com.ironsource.jm
    public void a(LogListener logListener) {
        if (logListener == null) {
            this.f25851h.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:null)", 1);
            return;
        }
        this.f25855j.a(logListener);
        IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "setLogListener(LogListener:" + logListener.getClass().getSimpleName() + ")", 1);
    }

    public void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        IronLog.API.info();
        tg.a().a(levelPlayInterstitialListener);
    }

    public void a(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        IronLog.API.info();
        eq.a().a(levelPlayRewardedVideoListener);
    }

    public synchronized void a(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        String str;
        IronLog ironLog = IronLog.API;
        ironLog.info();
        if (!this.I) {
            if (levelPlayRewardedVideoManualListener == null) {
                this.Y = false;
                str = "Disabling rewarded video manual mode";
            } else {
                this.Y = true;
                str = "Enabling rewarded video manual mode";
            }
            ironLog.info(str);
        }
        eq.a().a(levelPlayRewardedVideoManualListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(SegmentListener segmentListener) {
        zl zlVar = this.f25853i;
        if (zlVar != null) {
            zlVar.a(segmentListener);
            s.c().a(this.f25853i);
        }
    }

    private void a(ms msVar) {
        this.f25855j.setDebugLevel(msVar.c().b().g().b());
        this.f25851h.setLoggerDebugLevel("console", msVar.c().b().g().a());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.ironsource.ms r8, android.content.Context r9) {
        /*
            r7 = this;
            boolean r0 = r7.L()
            r1 = 0
            if (r0 == 0) goto L18
            com.ironsource.s8 r0 = r8.c()
            com.ironsource.zq r0 = r0.f()
            com.ironsource.h4 r0 = r0.m()
            boolean r0 = r0.l()
            goto L19
        L18:
            r0 = r1
        L19:
            boolean r2 = r7.D()
            if (r2 == 0) goto L30
            com.ironsource.s8 r2 = r8.c()
            com.ironsource.nj r2 = r2.d()
            com.ironsource.h4 r2 = r2.i()
            boolean r2 = r2.l()
            goto L31
        L30:
            r2 = r1
        L31:
            boolean r3 = r7.y()
            if (r3 == 0) goto L48
            com.ironsource.s8 r3 = r8.c()
            com.ironsource.u6 r3 = r3.c()
            com.ironsource.h4 r3 = r3.g()
            boolean r3 = r3.l()
            goto L49
        L48:
            r3 = r1
        L49:
            boolean r4 = r7.H()
            if (r4 == 0) goto L60
            com.ironsource.s8 r4 = r8.c()
            com.ironsource.sm r4 = r4.e()
            com.ironsource.h4 r4 = r4.g()
            boolean r4 = r4.l()
            goto L61
        L60:
            r4 = r1
        L61:
            com.ironsource.s8 r5 = r8.c()
            com.ironsource.a4 r5 = r5.b()
            com.ironsource.kp r5 = r5.h()
            boolean r6 = r5.i()
            if (r0 == 0) goto L83
            com.ironsource.s8 r0 = r8.c()
            com.ironsource.zq r0 = r0.f()
            com.ironsource.h4 r0 = r0.m()
            r7.b(r0, r9, r8)
            goto L8a
        L83:
            com.ironsource.br r0 = com.ironsource.br.i()
            r0.b(r1)
        L8a:
            if (r2 == 0) goto L9c
            com.ironsource.s8 r0 = r8.c()
            com.ironsource.nj r0 = r0.d()
            com.ironsource.h4 r0 = r0.i()
        L98:
            r7.a(r0, r9, r8)
            goto Lc1
        L9c:
            if (r3 == 0) goto Lab
            com.ironsource.s8 r0 = r8.c()
            com.ironsource.u6 r0 = r0.c()
            com.ironsource.h4 r0 = r0.g()
            goto L98
        Lab:
            if (r4 == 0) goto Lba
            com.ironsource.s8 r0 = r8.c()
            com.ironsource.sm r0 = r0.e()
            com.ironsource.h4 r0 = r0.g()
            goto L98
        Lba:
            com.ironsource.pj r8 = com.ironsource.pj.i()
            r8.b(r1)
        Lc1:
            com.ironsource.jp r8 = com.ironsource.jp.P
            r8.b(r6)
            if (r6 == 0) goto Leb
            java.lang.String r0 = r5.j()
            r8.b(r0, r9)
            int[] r0 = r5.l()
            r8.c(r0, r9)
            int[] r0 = r5.k()
            r8.a(r0, r9)
            boolean r9 = r5.g()
            r8.a(r9)
            int r9 = r5.h()
            r8.d(r9)
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(com.ironsource.ms, android.content.Context):void");
    }

    @Override // com.ironsource.qa.c
    public synchronized void a(String str) {
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + str);
        ISDemandOnlyRewardedVideoListener a10 = this.f25874s0.a(str);
        try {
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.API.error(e10.getMessage());
            if (a10 != null) {
                a10.onRewardedVideoAdShowFailed(str, new IronSourceError(510, e10.getMessage()));
            }
        }
        if (!this.F) {
            ironLog.error("Rewarded video was initialized in mediation mode. Use showRewardedVideo instead");
            a10.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead"));
            return;
        }
        com.ironsource.mediationsdk.demandOnly.k kVar = this.f25854i0;
        if (kVar != null) {
            kVar.b(str);
            return;
        }
        ironLog.error("Rewarded video was not initiated");
        a10.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was not initiated"));
    }

    private void a(String str, r8 r8Var) {
        if (a(str, 1, 128)) {
            return;
        }
        r8Var.a(ErrorBuilder.buildInvalidKeyValueError(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, "dynamicUserId is invalid, should be between 1-128 chars in length."));
    }

    public void a(String str, List<String> list) {
        IronLog ironLog = IronLog.API;
        ironLog.verbose("key = " + str + ", values = " + list.toString());
        String checkMetaDataKeyValidity = MetaDataUtils.checkMetaDataKeyValidity(str);
        String checkMetaDataValueValidity = MetaDataUtils.checkMetaDataValueValidity(list);
        if (checkMetaDataKeyValidity.length() > 0) {
            ironLog.verbose(checkMetaDataKeyValidity);
        } else if (checkMetaDataValueValidity.length() > 0) {
            ironLog.verbose(checkMetaDataValueValidity);
        } else {
            MetaData formatMetaData = MetaDataUtils.formatMetaData(str, list);
            String metaDataKey = formatMetaData.getMetaDataKey();
            List<String> metaDataValue = formatMetaData.getMetaDataValue();
            if (!MetaDataUtils.isMediationOnlyKey(metaDataKey)) {
                com.ironsource.mediationsdk.c.b().a(metaDataKey, metaDataValue);
            } else if (C() && MetaDataUtils.isMediationKeysBeforeInit(metaDataKey)) {
                ironLog.error("setMetaData with key = " + metaDataKey + " must to be called before init");
            } else {
                rk.b().a(metaDataKey, metaDataValue);
            }
            try {
                ConcurrentHashMap<String, List<String>> c10 = com.ironsource.mediationsdk.c.b().c();
                c10.putAll(rk.b().c());
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, List<String>> entry : c10.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                this.f25862m0.a(jSONObject);
                this.f25860l0.a(jSONObject);
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("got the following error " + e10.getMessage());
            }
            br.i().a(new zb(C() ? 51 : 50, IronSourceUtils.getJsonForMetaData(str, list, metaDataValue)));
        }
    }

    public void a(String str, JSONObject jSONObject) {
        if (gk.a((Object) jSONObject, "setAdRevenueData - impressionData is null") && gk.a((Object) str, "setAdRevenueData - dataSource is null")) {
            this.f25858k0.a(str, jSONObject);
        }
    }

    @Override // com.ironsource.no
    public void a(List<IronSource.AD_UNIT> list, boolean z10, s8 s8Var) {
        b(list, z10, s8Var);
    }

    @Override // com.ironsource.ak
    public void a(Map<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                this.f25851h.log(IronSourceLogger.IronSourceTag.API, this.f25837a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", 1);
                this.f25871r = new HashMap(map);
            } catch (Exception e10) {
                o9.d().a(e10);
                IronSourceLoggerManager ironSourceLoggerManager = this.f25851h;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                ironSourceLoggerManager.logException(ironSourceTag, this.f25837a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", e10);
            }
        }
    }

    private void a(JSONObject jSONObject, Object[][] objArr) {
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    jSONObject.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "IronSourceObject addToDictionary: " + Log.getStackTraceString(e10), 3);
            }
        }
    }

    @Override // com.ironsource.ak
    public void a(boolean z10) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        logger.log(ironSourceTag, "setAdaptersDebug : " + z10, 1);
        com.ironsource.mediationsdk.c.b().a(z10);
    }

    private void a(boolean z10, String str) {
        if (z10) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.F, true, this.f25844d0);
            if (str != null) {
                a(mediationAdditionalData, new Object[][]{new Object[]{"placement", str}});
            }
            b(IronSourceConstants.RV_API_IS_CAPPED_TRUE, mediationAdditionalData);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(boolean r6, boolean r7, int r8, org.json.JSONObject r9, boolean r10) {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L64
            r0.<init>()     // Catch: java.lang.Exception -> L64
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L25
            java.lang.String r6 = ",Activity=%s"
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L64
            com.ironsource.environment.ContextProvider r4 = com.ironsource.environment.ContextProvider.getInstance()     // Catch: java.lang.Exception -> L64
            android.app.Activity r4 = r4.getCurrentActiveActivity()     // Catch: java.lang.Exception -> L64
            if (r4 == 0) goto L19
            r4 = r2
            goto L1a
        L19:
            r4 = r1
        L1a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Exception -> L64
            r3[r1] = r4     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = java.lang.String.format(r6, r3)     // Catch: java.lang.Exception -> L64
            goto L2e
        L25:
            if (r6 != 0) goto L31
            java.lang.String r6 = ","
            r0.append(r6)     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = "init_context_flow"
        L2e:
            r0.append(r6)     // Catch: java.lang.Exception -> L64
        L31:
            java.lang.String r6 = ",cachedUserAgent=%s"
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L64
            com.ironsource.of r4 = r5.f25841c     // Catch: java.lang.Exception -> L64
            boolean r4 = r4.r()     // Catch: java.lang.Exception -> L64
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Exception -> L64
            r3[r1] = r4     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = java.lang.String.format(r6, r3)     // Catch: java.lang.Exception -> L64
            r0.append(r6)     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = "ext1"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L64
            r9.put(r6, r0)     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = "sessionDepth"
            r9.put(r6, r8)     // Catch: java.lang.Exception -> L64
            if (r10 == 0) goto L75
            if (r7 == 0) goto L5e
            java.lang.String r6 = "isMultipleAdObjects"
            goto L60
        L5e:
            java.lang.String r6 = "isMultipleAdUnits"
        L60:
            r9.put(r6, r2)     // Catch: java.lang.Exception -> L64
            goto L75
        L64:
            r6 = move-exception
            com.ironsource.o9 r7 = com.ironsource.o9.d()
            r7.a(r6)
            com.ironsource.mediationsdk.logger.IronLog r7 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r6 = r6.toString()
            r7.error(r6)
        L75:
            com.ironsource.zb r6 = new com.ironsource.zb
            r7 = 14
            r6.<init>(r7, r9)
            com.ironsource.br r7 = com.ironsource.br.i()
            r7.a(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(boolean, boolean, int, org.json.JSONObject, boolean):void");
    }

    private synchronized void a(boolean z10, boolean z11, boolean z12, IronSource.AD_UNIT... ad_unitArr) {
        JSONObject mediationAdditionalData;
        int i10 = 0;
        for (IronSource.AD_UNIT ad_unit : ad_unitArr) {
            if (ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                this.J = true;
            } else if (ad_unit.equals(IronSource.AD_UNIT.BANNER)) {
                this.K = true;
            } else if (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                this.I = true;
            } else if (ad_unit.equals(IronSource.AD_UNIT.NATIVE_AD)) {
                this.L = true;
            }
        }
        if (s.c().a() == s.d.INIT_FAILED) {
            try {
                if (this.f25853i != null) {
                    int length = ad_unitArr.length;
                    while (i10 < length) {
                        IronSource.AD_UNIT ad_unit2 = ad_unitArr[i10];
                        if (!this.f25881z.contains(ad_unit2)) {
                            a(ad_unit2, true);
                        }
                        i10++;
                    }
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            return;
        } else if (!C()) {
            mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z11);
            int length2 = ad_unitArr.length;
            while (i10 < length2) {
                IronSource.AD_UNIT ad_unit3 = ad_unitArr[i10];
                if (this.f25881z.contains(ad_unit3)) {
                    this.f25851h.log(IronSourceLogger.IronSourceTag.API, ad_unit3 + " ad unit has started initializing.", 3);
                } else {
                    this.f25881z.add(ad_unit3);
                    this.A.add(ad_unit3);
                    try {
                        mediationAdditionalData.put(ad_unit3.toString(), true);
                    } catch (Exception e11) {
                        o9.d().a(e11);
                        IronLog.INTERNAL.error(e11.toString());
                    }
                }
                i10++;
            }
            JSONObject jSONObject = mediationAdditionalData;
            int i11 = 1 + this.E;
            this.E = i11;
            a(z10, z11, i11, jSONObject, z12);
            return;
        } else if (this.f25877v == null) {
            return;
        } else {
            try {
                new om().a(this.f25861m.c().b().d().b(), B());
            } catch (Exception e12) {
                o9.d().a(e12);
                IronLog.INTERNAL.error(e12.toString());
            }
            mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z11);
            for (IronSource.AD_UNIT ad_unit4 : ad_unitArr) {
                if (this.f25881z.contains(ad_unit4)) {
                    a(ad_unit4);
                } else {
                    this.f25881z.add(ad_unit4);
                    this.A.add(ad_unit4);
                    try {
                        mediationAdditionalData.put(ad_unit4.toString(), true);
                    } catch (Exception e13) {
                        o9.d().a(e13);
                        IronLog.INTERNAL.error(e13.toString());
                    }
                    List<IronSource.AD_UNIT> list = this.f25877v;
                    if (list == null || !list.contains(ad_unit4)) {
                        a(ad_unit4, false);
                    } else {
                        b(ad_unit4);
                    }
                }
            }
            JSONObject jSONObject2 = mediationAdditionalData;
            int i112 = 1 + this.E;
            this.E = i112;
            a(z10, z11, i112, jSONObject2, z12);
            return;
        }
    }

    boolean a(h7 h7Var) {
        return this.f25845e.b(ContextProvider.getInstance().getApplicationContext(), h7Var, IronSource.AD_UNIT.BANNER);
    }

    private boolean a(h.b bVar) {
        if (s.c().a() == s.d.INIT_IN_PROGRESS) {
            synchronized (this.f25848f0) {
                this.f25848f0.put(bVar.c(), bVar);
            }
            return true;
        }
        return false;
    }

    private boolean a(String str, int i10, int i11) {
        return str != null && str.length() >= i10 && str.length() <= i11;
    }

    public boolean a(boolean z10, ms msVar) {
        if (C()) {
            return true;
        }
        synchronized (this.f25859l) {
            this.f25861m = msVar;
        }
        return b(msVar.g(), z10, msVar.c());
    }
}
