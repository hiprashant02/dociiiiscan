package com.ironsource;

import android.text.TextUtils;
import com.ironsource.ai;
import com.ironsource.e2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.r2;
import com.ironsource.rt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class q7<Listener extends r2> implements NetworkInitializationListener, rt.a, d2, AdapterAdListener, ai.b {

    /* renamed from: a  reason: collision with root package name */
    protected m1 f26787a;

    /* renamed from: b  reason: collision with root package name */
    protected Listener f26788b;

    /* renamed from: c  reason: collision with root package name */
    protected BaseAdAdapter<?, AdapterAdListener> f26789c;

    /* renamed from: d  reason: collision with root package name */
    protected e2 f26790d;

    /* renamed from: e  reason: collision with root package name */
    protected h f26791e;

    /* renamed from: g  reason: collision with root package name */
    protected Placement f26793g;

    /* renamed from: h  reason: collision with root package name */
    protected c3 f26794h;

    /* renamed from: i  reason: collision with root package name */
    protected JSONObject f26795i;

    /* renamed from: j  reason: collision with root package name */
    protected String f26796j;

    /* renamed from: k  reason: collision with root package name */
    protected AdData f26797k;

    /* renamed from: l  reason: collision with root package name */
    protected Long f26798l;

    /* renamed from: m  reason: collision with root package name */
    protected ib f26799m;

    /* renamed from: o  reason: collision with root package name */
    private final m5 f26801o;

    /* renamed from: p  reason: collision with root package name */
    private final up f26802p;

    /* renamed from: f  reason: collision with root package name */
    private AtomicBoolean f26792f = new AtomicBoolean(false);

    /* renamed from: n  reason: collision with root package name */
    private rt f26800n = new rt(TimeUnit.SECONDS.toMillis(s()));

    /* renamed from: q  reason: collision with root package name */
    protected final Object f26803q = new Object();

    /* loaded from: classes4.dex */
    class a extends ir {
        a() {
        }

        @Override // com.ironsource.ir
        public void a() {
            q7.this.L();
        }
    }

    /* loaded from: classes4.dex */
    class b extends ir {
        b() {
        }

        @Override // com.ironsource.ir
        public void a() {
            q7.this.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class c extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f26806a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f26807b;

        c(int i10, String str) {
            this.f26806a = i10;
            this.f26807b = str;
        }

        @Override // com.ironsource.ir
        public void a() {
            q7.this.a(this.f26806a, this.f26807b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class d extends ir {
        d() {
        }

        @Override // com.ironsource.ir
        public void a() {
            q7.this.I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class e extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AdapterErrorType f26810a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f26811b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f26812c;

        e(AdapterErrorType adapterErrorType, int i10, String str) {
            this.f26810a = adapterErrorType;
            this.f26811b = i10;
            this.f26812c = str;
        }

        @Override // com.ironsource.ir
        public void a() {
            q7.this.a(this.f26810a, this.f26811b, this.f26812c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class f extends ir {
        f() {
        }

        @Override // com.ironsource.ir
        public void a() {
            q7.this.J();
        }
    }

    /* loaded from: classes4.dex */
    class g extends ir {
        g() {
        }

        @Override // com.ironsource.ir
        public void a() {
            q7.this.H();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes4.dex */
    public enum h {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        SHOWING,
        FAILED
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q7(up upVar, m1 m1Var, BaseAdAdapter<?, ?> baseAdAdapter, c3 c3Var, m5 m5Var, Listener listener) {
        this.f26787a = m1Var;
        this.f26788b = listener;
        this.f26790d = new e2(m1Var.a(), e2.b.PROVIDER, this);
        this.f26794h = c3Var;
        this.f26795i = c3Var.c();
        this.f26789c = baseAdAdapter;
        this.f26801o = m5Var;
        this.f26802p = upVar;
        a(h.NONE);
    }

    private boolean D() {
        if (this.f26791e == h.INIT_IN_PROGRESS) {
            return true;
        }
        return false;
    }

    private void F() {
        IronLog.INTERNAL.verbose(d());
        a(h.LOADING);
        a(false);
        try {
            this.f26800n.a((rt.a) this);
            G();
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "unexpected error while calling adapter.loadAd() - " + th2.getMessage() + " - state = " + this.f26791e;
            IronLog.INTERNAL.error(a(str));
            e2 e2Var = this.f26790d;
            if (e2Var != null) {
                e2Var.f24067k.g(str);
            }
            onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        IronLog.INTERNAL.verbose(d());
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            e2Var.f24066j.a(j());
        }
        this.f26788b.f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        boolean z10;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        rt rtVar = this.f26800n;
        if (rtVar != null) {
            rtVar.e();
        }
        synchronized (this.f26803q) {
            h hVar = this.f26791e;
            z10 = false;
            if (hVar == h.LOADING) {
                long a10 = ib.a(this.f26799m);
                ironLog.verbose(a("Load duration = " + a10));
                if (this.f26790d != null) {
                    if (v()) {
                        this.f26790d.f24063g.a(a10);
                    } else {
                        this.f26790d.f24063g.a(a10, false);
                    }
                }
                a(h.LOADED);
                z10 = O();
            } else if (hVar != h.FAILED) {
                ironLog.error(a(String.format("unexpected load success for %s, state - %s", k(), this.f26791e)));
                String format = String.format("unexpected load success, state - %s", this.f26791e);
                if (this.f26790d != null) {
                    if (v()) {
                        this.f26790d.f24067k.r(format);
                    } else {
                        this.f26790d.f24067k.o(format);
                    }
                }
            }
        }
        if (z10) {
            this.f26788b.e(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        IronLog.INTERNAL.verbose(d());
        a(h.SHOWING);
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            e2Var.f24066j.g(j());
        }
        this.f26788b.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (D()) {
            rt rtVar = this.f26800n;
            if (rtVar != null) {
                rtVar.e();
            }
            a(h.READY_TO_LOAD);
            F();
        } else if (this.f26791e != h.FAILED) {
            ironLog.error(a(String.format("unexpected init success for %s, state - %s", k(), this.f26791e)));
            if (this.f26790d != null) {
                this.f26790d.f24067k.m(String.format("unexpected init success, state - %s", this.f26791e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        long a10 = ib.a(this.f26799m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + a10 + ", state = " + this.f26791e + ", isBidder = " + w()));
        synchronized (this.f26803q) {
            if (z()) {
                a(h.FAILED);
                e2 e2Var = this.f26790d;
                if (e2Var != null) {
                    e2Var.f24063g.a(a10, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, false);
                    this.f26790d.f24063g.a(a10, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, "time out", false);
                }
                this.f26788b.a(ErrorBuilder.buildLoadFailedError("time out"), this);
                return;
            }
            ironLog.error(a(String.format("unexpected timeout for %s, state - %s, error - %s", k(), this.f26791e, Integer.valueOf((int) IronSourceError.ERROR_LOAD_FAILED_TIMEOUT))));
            if (this.f26790d != null) {
                this.f26790d.f24067k.t(String.format("unexpected timeout, state - %s, error - %s", this.f26791e, Integer.valueOf((int) IronSourceError.ERROR_LOAD_FAILED_TIMEOUT)));
            }
        }
    }

    private int o() {
        return 1;
    }

    private int s() {
        int f10;
        m5 m5Var = this.f26801o;
        if (m5Var == null) {
            return this.f26787a.f();
        }
        Integer f11 = m5Var.f();
        if (f11 != null && f11.intValue() > 0) {
            f10 = f11.intValue();
        } else {
            f10 = this.f26787a.f();
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load timeout for " + this.f26801o.c() + " - " + f10 + " seconds"));
        return f10;
    }

    public AtomicBoolean A() {
        return this.f26792f;
    }

    public boolean B() {
        return y();
    }

    public boolean C() {
        if (this.f26791e == h.SHOWING) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    public void E() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        m5 i10 = i();
        String k10 = i10.k();
        Map<String, Object> a10 = nk.a(i10.a());
        a10.put("adUnit", this.f26787a.a());
        b(k10);
        try {
            boolean z10 = false;
            if (v()) {
                this.f26790d.f24063g.a();
            } else {
                this.f26790d.f24063g.a(false);
            }
            this.f26798l = null;
            this.f26799m = new ib();
            this.f26797k = a(k10, a10);
            synchronized (this.f26803q) {
                if (this.f26791e != h.NONE) {
                    z10 = true;
                } else {
                    a(h.INIT_IN_PROGRESS);
                }
            }
            if (z10) {
                String str = "loadAd - incorrect state while loading, state = " + this.f26791e;
                ironLog.error(a(str));
                this.f26790d.f24067k.g(str);
                onInitFailed(a2.c(this.f26787a.a()), str);
                return;
            }
            this.f26800n.a((rt.a) this);
            ?? networkAdapter = this.f26789c.getNetworkAdapter();
            if (networkAdapter != 0) {
                networkAdapter.init(this.f26797k, ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str2 = "loadAd - network adapter not available " + k();
            ironLog.error(a(str2));
            onInitFailed(a2.c(this.f26787a.a()), str2);
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str3 = "loadAd - exception = " + th2.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str3));
            e2 e2Var = this.f26790d;
            if (e2Var != null) {
                e2Var.f24067k.g(str3);
            }
            onInitFailed(a2.c(this.f26787a.a()), str3);
        }
    }

    protected void G() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
        if (baseAdAdapter instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface) baseAdAdapter).loadAd(this.f26797k, ContextProvider.getInstance().getCurrentActiveActivity(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    public void M() {
        synchronized (this) {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
            if (baseAdAdapter != null) {
                try {
                    baseAdAdapter.releaseMemory();
                    this.f26789c = null;
                } catch (Exception e10) {
                    o9.d().a(e10);
                    String str = "Exception while calling adapter.releaseMemory() from " + this.f26794h.f() + " - " + e10.getMessage() + " - state = " + this.f26791e;
                    IronLog.INTERNAL.error(a(str));
                    e2 e2Var = this.f26790d;
                    if (e2Var != null) {
                        e2Var.f24067k.g(str);
                    }
                }
            }
            e2 e2Var2 = this.f26790d;
            if (e2Var2 != null) {
                e2Var2.f();
                this.f26790d = null;
            }
            rt rtVar = this.f26800n;
            if (rtVar != null) {
                rtVar.d();
                this.f26800n = null;
            }
        }
    }

    public void N() {
        IronLog.INTERNAL.verbose(d());
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            e2Var.f24066j.a();
        }
    }

    protected boolean O() {
        return true;
    }

    protected AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    @Override // com.ironsource.ai.b
    public int b() {
        return this.f26794h.e();
    }

    @Override // com.ironsource.ai.b
    public String c() {
        return this.f26794h.f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String d() {
        return a((String) null);
    }

    public Long e() {
        return this.f26798l;
    }

    public AdInfo f() {
        return new AdInfo(this.f26801o.a(j()), this.f26801o.d());
    }

    public IronSource.AD_UNIT g() {
        return this.f26787a.a();
    }

    public String h() {
        return this.f26787a.c();
    }

    public m5 i() {
        return this.f26801o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String j() {
        Placement placement = this.f26793g;
        if (placement == null) {
            return "";
        }
        return placement.getPlacementName();
    }

    public String k() {
        return String.format("%s %s", c(), Integer.valueOf(hashCode()));
    }

    public int l() {
        return this.f26794h.d();
    }

    public String m() {
        if (this.f26794h.h().isMultipleInstances()) {
            return this.f26794h.h().getProviderTypeForReflection();
        }
        return this.f26794h.f();
    }

    public String n() {
        return this.f26794h.g();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        if (!this.f26802p.c()) {
            H();
        } else {
            this.f26802p.a(new g());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(AdapterErrorType adapterErrorType, int i10, String str) {
        if (!this.f26802p.c()) {
            a(adapterErrorType, i10, str);
        } else {
            this.f26802p.a(new e(adapterErrorType, i10, str));
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        if (!this.f26802p.c()) {
            I();
        } else {
            this.f26802p.a(new d());
        }
    }

    public void onAdOpened() {
        if (!this.f26802p.c()) {
            J();
        } else {
            this.f26802p.a(new f());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(int i10, String str) {
        if (!this.f26802p.c()) {
            a(i10, str);
        } else {
            this.f26802p.a(new c(i10, str));
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        if (!this.f26802p.c()) {
            K();
        } else {
            this.f26802p.a(new b());
        }
    }

    public NetworkSettings p() {
        return this.f26787a.g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, Object> q() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(nk.a(this.f26795i));
        return hashMap;
    }

    public Integer r() {
        m1 m1Var = this.f26787a;
        if (m1Var != null) {
            return Integer.valueOf(m1Var.h());
        }
        return null;
    }

    public h t() {
        return this.f26791e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public up u() {
        return this.f26802p;
    }

    protected boolean v() {
        return false;
    }

    public boolean w() {
        return this.f26794h.j();
    }

    public boolean x() {
        if (this.f26791e == h.FAILED) {
            return true;
        }
        return false;
    }

    public boolean y() {
        if (this.f26791e == h.LOADED) {
            return true;
        }
        return false;
    }

    public boolean z() {
        h hVar = this.f26791e;
        if (hVar != h.INIT_IN_PROGRESS && hVar != h.LOADING) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a(String str) {
        String str2 = this.f26787a.a().name() + " - " + k() + " - state = " + this.f26791e;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    public Map<String, Object> a(b2 b2Var) {
        HashMap hashMap = new HashMap();
        try {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, baseAdAdapter != null ? baseAdAdapter.getNetworkAdapter().getAdapterVersion() : "");
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter2 = this.f26789c;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, baseAdAdapter2 != null ? baseAdAdapter2.getNetworkAdapter().getNetworkSDKVersion() : "");
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(a("could not get adapter version for event data" + k()));
        }
        hashMap.put("spId", this.f26794h.i());
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f26794h.a());
        hashMap.put("instanceType", Integer.valueOf(l()));
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(o()));
        if (!TextUtils.isEmpty(this.f26796j)) {
            hashMap.put("dynamicDemandSource", this.f26796j);
        }
        hashMap.put("sessionDepth", r());
        if (this.f26787a.e() != null && this.f26787a.e().length() > 0) {
            hashMap.put("genericParams", this.f26787a.e());
        }
        if (!TextUtils.isEmpty(this.f26787a.c())) {
            hashMap.put("auctionId", this.f26787a.c());
        }
        if (b(b2Var)) {
            hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f26787a.d()));
            if (!TextUtils.isEmpty(this.f26787a.b())) {
                hashMap.put(IronSourceConstants.AUCTION_FALLBACK, this.f26787a.b());
            }
        }
        if (!TextUtils.isEmpty(this.f26787a.g().getCustomNetwork())) {
            hashMap.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, this.f26787a.g().getCustomNetwork());
        }
        return hashMap;
    }

    public void b(String str) {
        this.f26796j = com.ironsource.mediationsdk.d.b().c(str);
    }

    private boolean b(b2 b2Var) {
        return new ArrayList(Arrays.asList(b2.LOAD_AD, b2.LOAD_AD_SUCCESS, b2.LOAD_AD_FAILED, b2.LOAD_AD_FAILED_WITH_REASON, b2.LOAD_AD_NO_FILL, b2.RELOAD_AD, b2.RELOAD_AD_SUCCESS, b2.RELOAD_AD_FAILED_WITH_REASON, b2.RELOAD_AD_NO_FILL, b2.DESTROY_AD, b2.AD_PRESENT_SCREEN, b2.AD_DISMISS_SCREEN, b2.AD_LEFT_APPLICATION, b2.AD_OPENED, b2.AD_CLOSED, b2.SHOW_AD, b2.SHOW_AD_FAILED, b2.AD_CLICKED, b2.AD_REWARDED)).contains(b2Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, Object> a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("userId", this.f26787a.i());
        return map;
    }

    @Override // com.ironsource.rt.a
    public void a() {
        if (this.f26802p.c()) {
            this.f26802p.a(new a());
        } else {
            L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i10 + ", " + str));
        if (D()) {
            rt rtVar = this.f26800n;
            if (rtVar != null) {
                rtVar.e();
            }
            a(h.FAILED);
            a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i10, str, ib.a(this.f26799m));
            this.f26788b.a(new IronSourceError(i10, str), this);
        } else if (this.f26791e == h.FAILED) {
        } else {
            ironLog.error(a(String.format("unexpected init failed for %s, state - %s, error - %s, %s", k(), this.f26791e, Integer.valueOf(i10), str)));
            if (this.f26790d != null) {
                this.f26790d.f24067k.l(String.format("unexpected init failed, state - %s, error - %s, %s", this.f26791e, Integer.valueOf(i10), str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdapterErrorType adapterErrorType, int i10, String str) {
        long a10 = ib.a(this.f26799m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + a10 + ", error = " + i10 + ", " + str));
        rt rtVar = this.f26800n;
        if (rtVar != null) {
            rtVar.e();
        }
        synchronized (this.f26803q) {
            h hVar = this.f26791e;
            if (hVar == h.LOADING) {
                a(adapterErrorType, i10, str, a10);
                a(h.FAILED);
                this.f26788b.a(new IronSourceError(i10, str), this);
            } else if (hVar == h.FAILED) {
                a(adapterErrorType, i10, str, a10);
            } else if (hVar == h.LOADED && adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
                this.f26798l = Long.valueOf(System.currentTimeMillis());
                ironLog.error(a(String.format("ad expired for %s, state = %s", this.f26794h.f(), this.f26791e)));
                e2 e2Var = this.f26790d;
                if (e2Var != null) {
                    e2Var.f24067k.a(String.format("ad expired, state = %s", this.f26791e));
                }
            } else {
                ironLog.error(a(String.format("unexpected load failed for %s, state - %s, error - %s, %s", k(), this.f26791e, Integer.valueOf(i10), str)));
                String format = String.format("unexpected load failed, state - %s, error - %s, %s", this.f26791e, Integer.valueOf(i10), str);
                if (this.f26790d != null) {
                    if (v()) {
                        this.f26790d.f24067k.q(format);
                    } else if (this.f26787a.a() != IronSource.AD_UNIT.REWARDED_VIDEO || this.f26791e != h.SHOWING) {
                        this.f26790d.f24067k.n(format);
                    }
                }
            }
        }
    }

    private void a(AdapterErrorType adapterErrorType, int i10, String str, long j10) {
        if (this.f26790d != null) {
            if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
                if (v()) {
                    this.f26790d.f24063g.b(j10, i10);
                } else {
                    this.f26790d.f24063g.a(j10, i10);
                }
            } else if (TextUtils.isEmpty(str)) {
                this.f26790d.f24063g.a(j10, i10, false);
            } else if (v()) {
                this.f26790d.f24063g.a(j10, i10, str);
            } else {
                this.f26790d.f24063g.a(j10, i10, str, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(h hVar) {
        IronLog.INTERNAL.verbose(d());
        this.f26791e = hVar;
    }

    public void a(boolean z10) {
        this.f26792f.set(z10);
    }
}
