package com.ironsource;

import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ironsource.bi;
import com.ironsource.cg;
import com.ironsource.e2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.o2;
import com.ironsource.q7;
import com.ironsource.z7;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class n7<Smash extends q7<?>, Listener extends AdapterAdListener> implements r2, s4, d2, gm, eo, p, fw, x7, up {
    private AdInfo A;
    private rk B;
    final bi C;
    final bi.a D;
    protected final cg E;
    private final cg.a F;
    private boolean G;
    private fu H;
    private AtomicBoolean I;
    private zj J;

    /* renamed from: a  reason: collision with root package name */
    protected ew<Smash> f26272a;

    /* renamed from: b  reason: collision with root package name */
    protected ConcurrentHashMap<String, h.a> f26273b;

    /* renamed from: c  reason: collision with root package name */
    protected com.ironsource.mediationsdk.e f26274c;

    /* renamed from: d  reason: collision with root package name */
    protected com.ironsource.mediationsdk.h f26275d;

    /* renamed from: e  reason: collision with root package name */
    protected int f26276e;

    /* renamed from: f  reason: collision with root package name */
    protected String f26277f;

    /* renamed from: g  reason: collision with root package name */
    protected JSONObject f26278g;

    /* renamed from: h  reason: collision with root package name */
    protected m5 f26279h;

    /* renamed from: i  reason: collision with root package name */
    protected Placement f26280i;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f26281j;

    /* renamed from: k  reason: collision with root package name */
    private NetworkStateReceiver f26282k;

    /* renamed from: l  reason: collision with root package name */
    protected rs f26283l;

    /* renamed from: m  reason: collision with root package name */
    protected ib f26284m;

    /* renamed from: n  reason: collision with root package name */
    protected ib f26285n;

    /* renamed from: o  reason: collision with root package name */
    protected u0 f26286o;

    /* renamed from: p  reason: collision with root package name */
    protected f f26287p;

    /* renamed from: q  reason: collision with root package name */
    protected q2 f26288q;

    /* renamed from: r  reason: collision with root package name */
    protected nc f26289r;

    /* renamed from: s  reason: collision with root package name */
    protected e2 f26290s;

    /* renamed from: t  reason: collision with root package name */
    protected l2 f26291t;

    /* renamed from: u  reason: collision with root package name */
    protected s f26292u;

    /* renamed from: v  reason: collision with root package name */
    protected IronSourceSegment f26293v;

    /* renamed from: w  reason: collision with root package name */
    protected UUID f26294w;

    /* renamed from: x  reason: collision with root package name */
    protected final Object f26295x;

    /* renamed from: y  reason: collision with root package name */
    private long f26296y;

    /* renamed from: z  reason: collision with root package name */
    private Boolean f26297z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a extends ir {
        a() {
        }

        @Override // com.ironsource.ir
        public void a() {
            n7.this.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NetworkSettings f26299a;

        b(NetworkSettings networkSettings) {
            this.f26299a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            n7.this.c(this.f26299a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            n7.this.D();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n7.this.f26278g = new JSONObject();
            n7.this.f26290s.f24065i.a();
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            n7.this.b(hashMap, arrayList, sb2, arrayList2);
            n7.this.a(hashMap, arrayList, sb2, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class e implements z7.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Map f26303a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ StringBuilder f26304b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f26305c;

        e(Map map, StringBuilder sb2, List list) {
            this.f26303a = map;
            this.f26304b = sb2;
            this.f26305c = list;
        }

        @Override // com.ironsource.z7.b
        public void a(List<a8> list, long j10, List<String> list2) {
            n7.this.f26290s.f24064h.a(j10);
            for (a8 a8Var : list) {
                NetworkSettings a10 = n7.this.f26286o.a(a8Var.c());
                Map<String, Object> b10 = n7.this.b(a10, com.ironsource.mediationsdk.c.b().b(a10, n7.this.f26286o.b(), n7.this.k()));
                if (a8Var.a() != null) {
                    this.f26303a.put(a8Var.c(), a8Var.a());
                    StringBuilder sb2 = this.f26304b;
                    sb2.append(a8Var.d());
                    sb2.append(a8Var.c());
                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    n7.this.f26290s.f24064h.a(b10, a8Var.e());
                } else {
                    n7.this.f26290s.f24064h.a(b10, a8Var.e(), a8Var.b());
                }
            }
            for (String str : list2) {
                NetworkSettings a11 = n7.this.f26286o.a(str);
                n7.this.f26290s.f24064h.b(n7.this.b(a11, com.ironsource.mediationsdk.c.b().b(a11, n7.this.f26286o.b(), n7.this.k())), j10);
            }
            n7.this.a(this.f26303a, this.f26305c, this.f26304b.toString());
        }

        @Override // com.ironsource.z7.b
        public void onFailure(String str) {
            n7.this.f26290s.f24064h.a(str);
            n7.this.a(this.f26303a, this.f26305c, this.f26304b.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes4.dex */
    public enum f {
        NONE,
        READY_TO_LOAD,
        AUCTION,
        LOADING,
        READY_TO_SHOW,
        SHOWING
    }

    public n7(u0 u0Var, rk rkVar, IronSourceSegment ironSourceSegment) {
        this(nm.S(), nm.M(), u0Var, rkVar, ironSourceSegment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        f fVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        synchronized (this.f26295x) {
            if (this.f26286o.h().e() && this.f26283l.a()) {
                ironLog.verbose(b("all smashes are capped"));
                a(a2.a(this.f26286o.b()), "all smashes are capped", false);
            } else if (!t() && this.f26287p == f.SHOWING) {
                IronLog.API.error(b("load cannot be invoked while showing an ad"));
                a(new IronSourceError(a2.d(this.f26286o.b()), "load cannot be invoked while showing an ad"));
            } else if (this.f26286o.h().a() != o2.a.AUTOMATIC_LOAD_WHILE_SHOW && this.f26286o.h().a() != o2.a.MANUAL_WITH_LOAD_ON_SHOW && (((fVar = this.f26287p) != f.READY_TO_LOAD && fVar != f.READY_TO_SHOW) || com.ironsource.mediationsdk.n.a().b(this.f26286o.b()))) {
                IronLog.API.error(b("load is already in progress"));
            } else {
                this.f26278g = new JSONObject();
                F();
                if (v()) {
                    this.f26290s.f24063g.a();
                } else {
                    this.f26290s.f24063g.a(q());
                }
                this.f26285n = new ib();
                if (this.f26286o.q()) {
                    if (!this.f26273b.isEmpty()) {
                        this.f26275d.a(this.f26273b);
                        this.f26273b.clear();
                    }
                    K();
                } else {
                    a(f.LOADING);
                }
                if (!this.f26286o.q()) {
                    ironLog.verbose(b("auction disabled"));
                    L();
                    C();
                }
            }
        }
    }

    private void C() {
        kw<Smash> E = E();
        if (E.c()) {
            a((int) IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill", false);
        }
        for (Smash smash : E.a()) {
            smash.E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        IronLog.INTERNAL.verbose(i());
        AsyncTask.execute(new d());
    }

    private kw<Smash> E() {
        IronLog.INTERNAL.verbose();
        return new jw(this.f26286o).d(this.f26272a.b());
    }

    private void F() {
        this.f26292u.a(this.f26286o.b(), false);
    }

    private void K() {
        IronLog.INTERNAL.verbose(i());
        synchronized (this.f26295x) {
            f fVar = this.f26287p;
            f fVar2 = f.AUCTION;
            if (fVar == fVar2) {
                return;
            }
            a(fVar2);
            this.I.set(false);
            long k10 = this.f26286o.d().k() - ib.a(this.f26284m);
            if (k10 > 0) {
                new Timer().schedule(new c(), k10);
            } else {
                D();
            }
        }
    }

    private void L() {
        IronLog.INTERNAL.verbose(i());
        a(j(), m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(NetworkSettings networkSettings) {
        IronLog.INTERNAL.verbose(b(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
        AdData a10 = a(networkSettings, this.f26286o.o());
        AdapterBaseInterface b10 = com.ironsource.mediationsdk.c.b().b(networkSettings, this.f26286o.b(), k());
        if (b10 != null) {
            try {
                b10.init(a10, ContextProvider.getInstance().getApplicationContext(), null);
            } catch (Exception e10) {
                o9.d().a(e10);
                gv gvVar = this.f26290s.f24067k;
                gvVar.g("initProvider - exception while calling networkAdapter.init with " + networkSettings.getProviderName() + " - " + e10);
            }
        }
        IronLog.INTERNAL.verbose(b(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
    }

    private boolean d(NetworkSettings networkSettings) {
        AdapterBaseInterface b10 = com.ironsource.mediationsdk.c.b().b(networkSettings, this.f26286o.b(), k());
        if (b10 instanceof AdapterSettingsInterface) {
            return this.f26272a.a(this.f26286o.h().a(), networkSettings.getProviderInstanceName(), networkSettings.getProviderTypeForReflection(), a(networkSettings, b10), b10, this.f26286o.b());
        }
        return false;
    }

    private List<m5> j() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (NetworkSettings networkSettings : this.f26286o.j()) {
            if (!networkSettings.isBidder(this.f26286o.b()) && d(networkSettings)) {
                qs qsVar = new qs(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f26286o.b()));
                if (!this.f26283l.b(qsVar)) {
                    copyOnWriteArrayList.add(new m5(qsVar.c()));
                }
            }
        }
        return copyOnWriteArrayList;
    }

    private int p() {
        return 1;
    }

    private void r() {
        IronLog.INTERNAL.verbose(i());
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f26286o.j()) {
            if (c(networkSettings, com.ironsource.mediationsdk.c.b().b(networkSettings, this.f26286o.b(), k()))) {
                arrayList.add(new b(networkSettings));
            }
        }
        IronSourceThreadManager.INSTANCE.executeTasks(this.f26286o.k(), this.f26286o.p(), arrayList);
    }

    private void s() {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f26286o.j()) {
            arrayList.add(new qs(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f26286o.b())));
        }
        rs rsVar = new rs();
        this.f26283l = rsVar;
        rsVar.a(arrayList);
    }

    public void A() {
        if (!c()) {
            B();
        } else {
            a(new a());
        }
    }

    protected void G() {
        com.ironsource.mediationsdk.n.a().a(this.f26286o.b(), this.f26286o.f());
    }

    protected boolean H() {
        return true;
    }

    protected boolean I() {
        return true;
    }

    public void J() {
        for (NetworkSettings networkSettings : this.f26286o.j()) {
            com.ironsource.mediationsdk.c.b().b(networkSettings, this.f26286o.b(), k());
        }
    }

    protected LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return LoadWhileShowSupportState.NONE;
    }

    protected abstract Smash a(NetworkSettings networkSettings, BaseAdAdapter<?, Listener> baseAdAdapter, int i10, String str, m5 m5Var);

    /* JADX INFO: Access modifiers changed from: protected */
    public String b(String str) {
        String str2 = this.f26286o.b().name() + " state:" + this.f26287p;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    protected abstract JSONObject b(NetworkSettings networkSettings);

    @Override // com.ironsource.r2
    public void e(q7<?> q7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(q7Var.k()));
        if (!q7Var.h().equals(this.f26272a.c())) {
            ironLog.error(b("invoked from " + q7Var.c() + " with state = " + this.f26287p + " auctionId: " + q7Var.h() + " and the current id is " + this.f26272a.c()));
            gv gvVar = this.f26290s.f24067k;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onAdLoadSuccess invoked with state = ");
            sb2.append(this.f26287p);
            gvVar.o(sb2.toString());
            return;
        }
        if (this.f26286o.m()) {
            List<Smash> b10 = this.f26272a.b();
            jw jwVar = new jw(this.f26286o);
            boolean a10 = jwVar.a(q7Var, b10);
            synchronized (this.f26295x) {
                if (a10) {
                    if (w()) {
                        i(q7Var);
                    }
                }
                if (jwVar.a(b10)) {
                    i(jwVar.c(b10));
                }
            }
        }
        this.f26273b.put(q7Var.c(), h.a.ISAuctionPerformanceLoadedSuccessfully);
        if (a(f.LOADING, f.READY_TO_SHOW)) {
            long a11 = ib.a(this.f26285n);
            if (v()) {
                this.f26290s.f24063g.a(a11);
            } else {
                this.f26290s.f24063g.a(a11, q());
            }
            if (this.f26286o.h().e()) {
                this.f26289r.a(0L);
            }
            if (!this.f26286o.m()) {
                i(q7Var);
            }
            h(q7Var);
        }
    }

    @Override // com.ironsource.r2
    public void f(q7<?> q7Var) {
        IronLog.INTERNAL.verbose(b(q7Var.k()));
        this.f26290s.f24066j.a(n());
        this.f26291t.a(this.f26280i, q7Var.f());
    }

    protected abstract l2 g();

    protected void g(q7<?> q7Var) {
        this.f26291t.d(q7Var.f());
    }

    protected q2 h() {
        return new q2(this.f26286o.h(), this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String i() {
        return b((String) null);
    }

    public UUID k() {
        return this.f26294w;
    }

    protected abstract String l();

    protected String m() {
        return "fallback_" + System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String n() {
        Placement placement = this.f26280i;
        if (placement == null) {
            return "";
        }
        return placement.getPlacementName();
    }

    abstract String o();

    protected boolean q() {
        return false;
    }

    protected boolean t() {
        return false;
    }

    protected boolean u() {
        return false;
    }

    protected abstract boolean v();

    protected boolean w() {
        boolean z10;
        synchronized (this.f26295x) {
            f fVar = this.f26287p;
            if (fVar != f.LOADING && fVar != f.READY_TO_SHOW) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean x() {
        boolean z10;
        synchronized (this.f26295x) {
            if (this.f26287p == f.READY_TO_SHOW) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    protected boolean y() {
        boolean z10;
        synchronized (this.f26295x) {
            if (this.f26287p == f.AUCTION) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    protected boolean z() {
        boolean z10;
        synchronized (this.f26295x) {
            if (this.f26287p == f.LOADING) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n7(yf yfVar, xf xfVar, u0 u0Var, rk rkVar, IronSourceSegment ironSourceSegment) {
        this.f26277f = "";
        this.f26281j = false;
        this.f26295x = new Object();
        this.f26296y = 0L;
        this.I = new AtomicBoolean(false);
        this.f26294w = UUID.randomUUID();
        this.C = yfVar.k();
        this.D = xfVar.e();
        this.E = yfVar.B();
        this.F = xfVar.m();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adUnit = " + u0Var.b() + ", loading mode = " + u0Var.h().a());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(u0Var.b());
        sb2.append(" initiated object per waterfall mode");
        IronSourceUtils.sendAutomationLog(sb2.toString());
        ib ibVar = new ib();
        this.J = a(u0Var);
        this.f26293v = ironSourceSegment;
        this.f26286o = u0Var;
        this.f26290s = new e2(u0Var.b(), e2.b.MEDIATION, this);
        this.f26291t = g();
        this.f26288q = h();
        a(f.NONE);
        this.B = rkVar;
        this.f26272a = new ew<>(this.f26286o.d().f(), this.f26286o.d().i(), this);
        this.f26290s.f24062f.a(o(), this.f26286o.h().a().toString());
        this.f26273b = new ConcurrentHashMap<>();
        this.f26280i = null;
        G();
        this.f26278g = new JSONObject();
        if (this.f26286o.q()) {
            this.f26274c = new com.ironsource.mediationsdk.e(new com.ironsource.mediationsdk.f(this.f26286o.d(), IronSourceUtils.getSessionId()));
        }
        this.f26275d = new com.ironsource.mediationsdk.h(this.f26286o.j(), this.f26286o.d().c());
        s();
        r();
        this.f26284m = new ib();
        a(f.READY_TO_LOAD);
        this.f26289r = new nc(u0Var.a(), this);
        this.f26292u = new s();
        this.f26290s.f24062f.a(ib.a(ibVar));
        if (this.f26286o.h().e()) {
            ironLog.verbose("first automatic load");
            A();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, networkSettings.getProviderDefaultInstance());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface.getAdapterVersion());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface.getNetworkSDKVersion());
            hashMap.put("spId", networkSettings.getSubProviderId());
            hashMap.put("instanceType", Integer.valueOf(networkSettings.getInstanceType(this.f26286o.b())));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(p()));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            logger.logException(ironSourceTag, "getProviderEventData " + networkSettings.getProviderDefaultInstance(), e10);
        }
        return hashMap;
    }

    protected BaseAdAdapter<?, Listener> a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        BaseAdAdapter<?, Listener> baseAdAdapter = (BaseAdAdapter<?, Listener>) com.ironsource.mediationsdk.c.b().a(networkSettings, ad_unit, k());
        if (baseAdAdapter != null) {
            return baseAdAdapter;
        }
        return null;
    }

    @Override // com.ironsource.up
    public boolean c() {
        zj zjVar = this.J;
        if (zjVar == null || zjVar == Thread.currentThread()) {
            return false;
        }
        return this.f26286o.l();
    }

    protected void h(q7<?> q7Var) {
        if (this.f26286o.h().f()) {
            a(q7Var, q7Var.f());
        } else {
            a(true, false, q7Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(q7<?> q7Var) {
        if (this.f26286o.q() && this.I.compareAndSet(false, true)) {
            m5 i10 = q7Var.i();
            this.f26274c.a(i10, q7Var.l(), this.f26279h);
            ArrayList<String> arrayList = new ArrayList<>();
            ConcurrentHashMap<String, m5> concurrentHashMap = new ConcurrentHashMap<>();
            for (Smash smash : this.f26272a.b()) {
                arrayList.add(smash.c());
                concurrentHashMap.put(smash.c(), smash.i());
            }
            this.f26274c.a(arrayList, concurrentHashMap, q7Var.l(), this.f26279h, i10);
        }
    }

    private boolean c(b2 b2Var) {
        return new ArrayList(Arrays.asList(b2.LOAD_AD_SUCCESS, b2.LOAD_AD_FAILED, b2.LOAD_AD_FAILED_WITH_REASON, b2.AUCTION_SUCCESS, b2.AUCTION_FAILED, b2.AUCTION_FAILED_NO_CANDIDATES, b2.AD_FORMAT_CAPPED, b2.AD_OPENED, b2.SHOW_AD, b2.SHOW_AD_FAILED, b2.AD_CLICKED, b2.RELOAD_AD_FAILED_WITH_REASON, b2.RELOAD_AD_SUCCESS, b2.AD_LEFT_APPLICATION)).contains(b2Var);
    }

    protected AdData a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(b(networkSettings), this.f26286o.b(), str);
    }

    public void b() {
        IronLog.INTERNAL.verbose(i());
        A();
    }

    private Smash a(m5 m5Var, String str) {
        NetworkSettings a10 = this.f26286o.a(m5Var.c());
        if (a10 != null) {
            com.ironsource.mediationsdk.c.b().b(a10, this.f26286o.b(), k());
            BaseAdAdapter<?, Listener> a11 = a(a10, this.f26286o.b());
            if (a11 != null) {
                Smash a12 = a(a10, a11, this.C.a(this.f26286o.b()), str, m5Var);
                this.f26273b.put(m5Var.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
                return a12;
            }
            IronLog.INTERNAL.error(b("addSmashToWaterfall - could not load ad adapter for " + a10.getProviderInstanceName()));
        } else {
            String str2 = "could not find matching provider settings for auction response item - item = " + m5Var.c() + " state = " + this.f26287p;
            IronLog.INTERNAL.error(b(str2));
            this.f26290s.f24067k.h(str2);
        }
        return null;
    }

    private boolean c(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (this.f26272a.a(adapterBaseInterface, this.f26286o.b(), networkSettings.getProviderInstanceName())) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.f26286o.b());
    }

    protected void b(m5 m5Var, String str) {
        if (m5Var == null) {
            IronLog.INTERNAL.error(b("reportImpressionDataToPublisher - no auctionResponseItem or listener"));
            e2 e2Var = this.f26290s;
            if (e2Var != null) {
                e2Var.f24067k.g("reportImpressionDataToPublisher - no auctionResponseItem or listener");
                return;
            }
            return;
        }
        ImpressionData a10 = m5Var.a(str);
        if (a10 != null) {
            for (ImpressionDataListener impressionDataListener : new HashSet(this.B.a())) {
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info(b("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + a10));
                impressionDataListener.onImpressionSuccess(a10);
            }
        }
    }

    private zj a(u0 u0Var) {
        if (u0Var.l()) {
            return IronSourceThreadManager.INSTANCE.getSharedManagersThread();
        }
        return null;
    }

    private boolean c(boolean z10) {
        Boolean bool = this.f26297z;
        if (bool == null) {
            return false;
        }
        return (z10 && !bool.booleanValue() && u()) || (!z10 && this.f26297z.booleanValue());
    }

    protected String a(m5 m5Var, int i10) {
        return String.format("%s%s", Integer.valueOf(i10), m5Var.c());
    }

    private String a(List<m5> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b("waterfall.size() = " + list.size()));
        this.f26273b.clear();
        StringBuilder sb2 = new StringBuilder();
        CopyOnWriteArrayList<Smash> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (int i10 = 0; i10 < list.size(); i10++) {
            m5 m5Var = list.get(i10);
            Smash a10 = a(m5Var, str);
            if (a10 != null) {
                copyOnWriteArrayList.add(a10);
                sb2.append(a(m5Var, a10.l()));
            }
            if (i10 != list.size() - 1) {
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            }
        }
        this.f26272a.a(this.f26286o.h().a(), copyOnWriteArrayList, str);
        IronLog.INTERNAL.verbose(b("updateWaterfall() - next waterfall is " + ((Object) sb2)));
        return sb2.toString();
    }

    @Override // com.ironsource.r2
    public void b(q7<?> q7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(q7Var.k()));
        this.f26290s.f24066j.g(n());
        this.f26272a.a(q7Var);
        this.f26272a.b(q7Var);
        this.f26283l.a(q7Var);
        if (this.f26283l.b(q7Var)) {
            ironLog.verbose(b(q7Var.c() + " was session capped"));
            q7Var.N();
            IronSourceUtils.sendAutomationLog(q7Var.c() + " was session capped");
        }
        this.F.a(ContextProvider.getInstance().getApplicationContext(), n(), this.f26286o.b());
        if (this.E.b(ContextProvider.getInstance().getApplicationContext(), this.f26280i, this.f26286o.b())) {
            ironLog.verbose(b("placement " + n() + " is capped"));
            this.f26290s.f24066j.b(n(), null);
        }
        this.D.b(this.f26286o.b());
        if (this.f26286o.q()) {
            m5 i10 = q7Var.i();
            this.f26274c.a(i10, q7Var.l(), this.f26279h, n());
            this.f26273b.put(q7Var.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
            if (H()) {
                b(i10, n());
            }
        }
        g(q7Var);
        if (this.f26286o.h().e()) {
            b(false);
        }
        this.f26288q.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb2, List<w7> list2) {
        StringBuilder sb3;
        String str;
        for (NetworkSettings networkSettings : this.f26286o.j()) {
            fu fuVar = this.H;
            if (fuVar == null || fuVar.a(networkSettings, this.f26286o.b())) {
                if (!this.f26283l.b(new qs(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f26286o.b()))) && d(networkSettings)) {
                    AdData a10 = a(networkSettings, (String) null);
                    if (networkSettings.isBidder(this.f26286o.b())) {
                        AdapterBaseInterface b10 = com.ironsource.mediationsdk.c.b().b(networkSettings, this.f26286o.b(), k());
                        if (b10 instanceof y7) {
                            list2.add(new w7(networkSettings.getInstanceType(this.f26286o.b()), networkSettings.getProviderInstanceName(), a10, (y7) b10, this, networkSettings));
                        } else {
                            if (b10 == null) {
                                sb3 = new StringBuilder();
                                sb3.append("prepareAuctionCandidates - could not load network adapter ");
                                str = networkSettings.getProviderName();
                            } else {
                                sb3 = new StringBuilder();
                                sb3.append("network adapter ");
                                sb3.append(networkSettings.getProviderName());
                                str = " does not implementing BiddingDataInterface";
                            }
                            sb3.append(str);
                            this.f26290s.f24067k.g(sb3.toString());
                        }
                    } else {
                        list.add(networkSettings.getProviderInstanceName());
                        sb2.append(networkSettings.getInstanceType(this.f26286o.b()));
                        sb2.append(networkSettings.getProviderInstanceName());
                        sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    }
                }
            }
        }
    }

    public Map<String, Object> a(b2 b2Var) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        JSONObject jSONObject = this.f26278g;
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap.put("genericParams", this.f26278g);
        }
        hashMap.put("sessionDepth", Integer.valueOf(this.C.a(this.f26286o.b())));
        if (c(b2Var)) {
            hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f26276e));
            if (!TextUtils.isEmpty(this.f26277f)) {
                hashMap.put(IronSourceConstants.AUCTION_FALLBACK, this.f26277f);
            }
        }
        if (b(b2Var) && !TextUtils.isEmpty(this.f26272a.c())) {
            hashMap.put("auctionId", this.f26272a.c());
        }
        return hashMap;
    }

    private void b(JSONObject jSONObject) {
        int i10;
        try {
            if (jSONObject == null) {
                this.f26286o.b(false);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose(b("loading configuration from auction response is null, using the following: " + this.f26286o.r()));
                return;
            }
            try {
                if (jSONObject.has(com.ironsource.mediationsdk.d.f25446x) && (i10 = jSONObject.getInt(com.ironsource.mediationsdk.d.f25446x)) > 0) {
                    this.f26286o.a(i10);
                }
                if (jSONObject.has(com.ironsource.mediationsdk.d.f25447y)) {
                    this.f26286o.a(jSONObject.getBoolean(com.ironsource.mediationsdk.d.f25447y));
                }
                this.f26286o.b(jSONObject.optBoolean(com.ironsource.mediationsdk.d.f25448z, false));
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("failed to update loading configuration for" + this.f26286o.b() + " Error: " + e10.getMessage());
                ironLog2.verbose(b(this.f26286o.r()));
            }
        } finally {
            IronLog.INTERNAL.verbose(b(this.f26286o.r()));
        }
    }

    @Override // com.ironsource.p
    public void a() {
        if (this.f26286o.h().e()) {
            a(f.READY_TO_LOAD);
            b(true);
            A();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(boolean z10) {
        a(false, z10, (q7<?>) null);
    }

    private boolean b(b2 b2Var) {
        return !new ArrayList(Arrays.asList(b2.INIT_STARTED, b2.LOAD_AD, b2.AUCTION_REQUEST, b2.AUCTION_REQUEST_WATERFALL, b2.AUCTION_FAILED_NO_CANDIDATES, b2.COLLECT_TOKEN, b2.COLLECT_TOKENS_COMPLETED, b2.COLLECT_TOKENS_FAILED, b2.INSTANCE_COLLECT_TOKEN, b2.INSTANCE_COLLECT_TOKEN_SUCCESS, b2.INSTANCE_COLLECT_TOKEN_FAILED, b2.INSTANCE_COLLECT_TOKEN_TIMED_OUT)).contains(b2Var);
    }

    @Override // com.ironsource.fw
    public void a(int i10) {
        gv gvVar = this.f26290s.f24067k;
        gvVar.u("waterfalls hold too many with size = " + i10);
    }

    @Override // com.ironsource.s4
    public void a(int i10, String str, int i11, String str2, long j10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        if (!y()) {
            String str3 = "unexpected auction fail - error = " + i10 + ", " + str + " state = " + this.f26287p;
            ironLog.error(b(str3));
            this.f26290s.f24067k.i(str3);
            return;
        }
        String str4 = "Auction failed | moving to fallback waterfall (error " + i10 + " - " + str + ")";
        ironLog.verbose(b(str4));
        IronSourceUtils.sendAutomationLog(l() + ": " + str4);
        this.f26276e = i11;
        this.f26277f = str2;
        this.f26278g = new JSONObject();
        L();
        this.f26290s.f24065i.a(j10, i10, str);
        a(f.LOADING);
        C();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i10, String str, boolean z10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        a(f.READY_TO_LOAD);
        ironLog.verbose(b("errorCode = " + i10 + ", errorReason = " + str));
        if (this.f26286o.h().f()) {
            if (!z10) {
                this.f26290s.f24063g.a(ib.a(this.f26285n), i10, str, q());
            }
            a(new IronSourceError(i10, str));
        } else {
            if (!z10) {
                this.f26290s.f24067k.b(i10, str);
            }
            b(false);
        }
        this.f26288q.e();
    }

    protected void a(Context context, com.ironsource.mediationsdk.i iVar, s4 s4Var) {
        com.ironsource.mediationsdk.e eVar = this.f26274c;
        if (eVar != null) {
            eVar.a(context, iVar, s4Var);
        } else {
            IronLog.INTERNAL.error(b("mAuctionHandler is null"));
        }
    }

    public void a(Context context, boolean z10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b("track = " + z10));
        try {
            this.f26281j = z10;
            if (z10) {
                if (this.f26282k == null) {
                    this.f26282k = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f26282k, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f26282k != null) {
                context.getApplicationContext().unregisterReceiver(this.f26282k);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("Got an error from receiver with message: " + e10.getMessage());
        }
    }

    public void a(fu fuVar) {
        this.H = fuVar;
        this.G = fuVar != null;
        this.f26297z = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(l2 l2Var) {
        this.f26291t = l2Var;
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.f26293v = ironSourceSegment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(IronSourceError ironSourceError) {
        com.ironsource.mediationsdk.n.a().b(this.f26286o.b(), ironSourceError);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    @Override // com.ironsource.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.ironsource.mediationsdk.logger.IronSourceError r5, com.ironsource.q7<?> r6) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.n7.a(com.ironsource.mediationsdk.logger.IronSourceError, com.ironsource.q7):void");
    }

    @Override // com.ironsource.x7
    public void a(NetworkSettings networkSettings) {
        AdapterBaseInterface b10 = com.ironsource.mediationsdk.c.b().b(networkSettings, this.f26286o.b(), k());
        if (b10 != null) {
            this.f26290s.f24064h.a(b(networkSettings, b10));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(f fVar) {
        synchronized (this.f26295x) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("set current state to = " + fVar);
            this.f26287p = fVar;
        }
    }

    protected void a(q7<?> q7Var, AdInfo adInfo) {
        this.f26291t.c(adInfo);
    }

    @Override // com.ironsource.up
    public void a(Runnable runnable) {
        zj zjVar = this.J;
        if (zjVar != null) {
            zjVar.a(runnable);
        }
    }

    @Override // com.ironsource.x7
    public void a(String str) {
        this.f26290s.f24067k.g(str);
    }

    @Override // com.ironsource.s4
    public void a(List<m5> list, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        if (!y()) {
            ironLog.error(b("unexpected auction success for auctionId - " + str + " state = " + this.f26287p));
            gv gvVar = this.f26290s.f24067k;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("unexpected auction success, state = ");
            sb2.append(this.f26287p);
            gvVar.j(sb2.toString());
            return;
        }
        this.f26277f = "";
        this.f26276e = i10;
        this.f26279h = m5Var;
        this.f26278g = jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            this.f26290s.f24067k.a(i11, str2);
        }
        a(jSONObject2);
        if (this.f26292u.a(this.f26286o.b())) {
            this.f26290s.f24065i.a(str);
            a((int) IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped", true);
            return;
        }
        String a10 = a(list, str);
        this.f26290s.f24065i.a(j10, this.f26286o.r());
        this.f26290s.f24065i.c(a10);
        a(f.LOADING);
        C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b("auction waterfallString = " + str));
        boolean z10 = false;
        if (map.size() == 0 && list.size() == 0) {
            ironLog.verbose(b("auction failed - no candidates"));
            this.f26290s.f24065i.a(1005, "No candidates available for auctioning");
            a(a2.e(this.f26286o.b()), "no available ad to load", false);
            return;
        }
        this.f26290s.f24065i.b(str);
        if (this.f26274c == null) {
            ironLog.error(b("mAuctionHandler is null"));
            return;
        }
        int a10 = this.C.a(this.f26286o.b());
        com.ironsource.mediationsdk.i iVar = new com.ironsource.mediationsdk.i(this.f26286o.b());
        iVar.b(IronSourceUtils.isEncryptedResponse());
        iVar.a(map);
        iVar.a(list);
        iVar.a(this.f26275d);
        iVar.a(a10);
        iVar.a(this.f26293v);
        iVar.d(this.G);
        fu fuVar = this.H;
        if (fuVar != null && fuVar.b()) {
            z10 = true;
        }
        iVar.e(z10);
        a(ContextProvider.getInstance().getApplicationContext(), iVar, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb2, List<w7> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb2.toString());
            return;
        }
        z7 z7Var = new z7();
        e eVar = new e(map, sb2, list);
        this.f26290s.f24064h.a();
        z7Var.a(list2, eVar, this.f26286o.e(), TimeUnit.MILLISECONDS);
    }

    private void a(JSONObject jSONObject) {
        this.f26292u.a(this.f26286o.b(), jSONObject != null ? jSONObject.optBoolean(com.ironsource.mediationsdk.d.f25428f, false) : false);
        b(jSONObject);
    }

    @Override // com.ironsource.eo
    public void a(boolean z10) {
        if (!this.f26281j || this.f26286o.h().f()) {
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("network availability changed to - " + z10);
        if (c(z10)) {
            a(z10, false, (q7<?>) null);
        }
    }

    protected void a(boolean z10, boolean z11, q7<?> q7Var) {
        synchronized (this.f26295x) {
            Boolean bool = this.f26297z;
            if (bool == null || bool.booleanValue() != z10) {
                this.f26297z = Boolean.valueOf(z10);
                long j10 = 0;
                if (this.f26296y != 0) {
                    j10 = new Date().getTime() - this.f26296y;
                }
                this.f26296y = new Date().getTime();
                this.f26290s.f24063g.a(z10, j10, z11);
                AdInfo f10 = q7Var != null ? q7Var.f() : this.A;
                this.A = f10;
                l2 l2Var = this.f26291t;
                if (!z10) {
                    f10 = null;
                }
                l2Var.a(z10, f10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(f fVar, f fVar2) {
        boolean z10;
        synchronized (this.f26295x) {
            if (this.f26287p == fVar) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("expected state = " + fVar + ", state to set = " + fVar2);
                this.f26287p = fVar2;
                z10 = true;
            } else {
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.verbose("wrong state, current state = " + this.f26287p + ", expected state = " + fVar);
                z10 = false;
            }
        }
        return z10;
    }
}
