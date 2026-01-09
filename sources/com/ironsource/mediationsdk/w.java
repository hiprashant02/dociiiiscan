package com.ironsource.mediationsdk;

import android.content.Context;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.a8;
import com.ironsource.b8;
import com.ironsource.bi;
import com.ironsource.cg;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.h7;
import com.ironsource.ib;
import com.ironsource.m5;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.nm;
import com.ironsource.o9;
import com.ironsource.pj;
import com.ironsource.s4;
import com.ironsource.t5;
import com.ironsource.w7;
import com.ironsource.wp;
import com.ironsource.xf;
import com.ironsource.xl;
import com.ironsource.yf;
import com.ironsource.z7;
import com.ironsource.zb;
import com.ironsource.zu;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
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
/* loaded from: classes4.dex */
public class w extends m implements wp, s4 {
    private ConcurrentHashMap<String, h.a> A;
    private long B;
    private final Object C;
    private ib D;
    private boolean E;
    private final long F;
    private final Runnable G;

    /* renamed from: e  reason: collision with root package name */
    private final bi f26019e;

    /* renamed from: f  reason: collision with root package name */
    private final bi.a f26020f;

    /* renamed from: g  reason: collision with root package name */
    private final cg f26021g;

    /* renamed from: h  reason: collision with root package name */
    private final cg.a f26022h;

    /* renamed from: i  reason: collision with root package name */
    private k f26023i;

    /* renamed from: j  reason: collision with root package name */
    private i f26024j;

    /* renamed from: k  reason: collision with root package name */
    private xl f26025k;

    /* renamed from: l  reason: collision with root package name */
    private IronSourceBannerLayout f26026l;

    /* renamed from: m  reason: collision with root package name */
    private h7 f26027m;

    /* renamed from: n  reason: collision with root package name */
    private int f26028n;

    /* renamed from: o  reason: collision with root package name */
    private x f26029o;

    /* renamed from: p  reason: collision with root package name */
    private int f26030p;

    /* renamed from: q  reason: collision with root package name */
    private final ConcurrentHashMap<String, x> f26031q;

    /* renamed from: r  reason: collision with root package name */
    private CopyOnWriteArrayList<x> f26032r;

    /* renamed from: s  reason: collision with root package name */
    private String f26033s;

    /* renamed from: t  reason: collision with root package name */
    private JSONObject f26034t;

    /* renamed from: u  reason: collision with root package name */
    private String f26035u;

    /* renamed from: v  reason: collision with root package name */
    private int f26036v;

    /* renamed from: w  reason: collision with root package name */
    private com.ironsource.mediationsdk.e f26037w;

    /* renamed from: x  reason: collision with root package name */
    private m5 f26038x;

    /* renamed from: y  reason: collision with root package name */
    private com.ironsource.mediationsdk.h f26039y;

    /* renamed from: z  reason: collision with root package name */
    private ConcurrentHashMap<String, m5> f26040z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements l.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h7 f26041a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceBannerLayout f26042b;

        a(h7 h7Var, IronSourceBannerLayout ironSourceBannerLayout) {
            this.f26041a = h7Var;
            this.f26042b = ironSourceBannerLayout;
        }

        @Override // com.ironsource.mediationsdk.l.b
        public void a() {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("placement = " + this.f26041a.getPlacementName());
            l.b(this.f26042b);
            w.this.f26026l = this.f26042b;
            w.this.f26027m = this.f26041a;
            cg cgVar = w.this.f26021g;
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            h7 h7Var = this.f26041a;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            if (cgVar.b(applicationContext, h7Var, ad_unit)) {
                ironLog.verbose("placement is capped");
                n a10 = n.a();
                a10.b(ad_unit, new IronSourceError(IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED, "placement " + this.f26041a.getPlacementName() + " is capped"));
                w.this.a((int) IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED)}});
                w.this.a(i.READY_TO_LOAD);
                return;
            }
            w.this.b(false);
        }

        @Override // com.ironsource.mediationsdk.l.b
        public void a(String str) {
            IronLog ironLog = IronLog.API;
            ironLog.error("can't load banner - errorMessage = " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b implements l.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IronSourceBannerLayout f26044a;

        b(IronSourceBannerLayout ironSourceBannerLayout) {
            this.f26044a = ironSourceBannerLayout;
        }

        @Override // com.ironsource.mediationsdk.l.b
        public void a() {
            int i10;
            IronLog.INTERNAL.verbose("destroying banner");
            w.this.f26025k.b();
            if (w.this.f26029o == null) {
                i10 = w.this.f26030p;
            } else {
                i10 = w.this.f26029o.n();
            }
            w.this.a((int) IronSourceConstants.BN_DESTROY, (Object[][]) null, i10);
            w.this.h();
            this.f26044a.a();
            w.this.f26026l = null;
            w.this.f26027m = null;
            w.this.a(i.READY_TO_LOAD);
        }

        @Override // com.ironsource.mediationsdk.l.b
        public void a(String str) {
            IronLog ironLog = IronLog.API;
            ironLog.error("destroy banner failed - errorMessage = " + str);
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (w.this.f26026l == null) {
                    IronLog.INTERNAL.verbose("mIronSourceBanner is null");
                    w.this.a((int) IronSourceConstants.BN_SKIP_RELOAD, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL)}});
                } else if (w.this.o()) {
                    w.this.v();
                } else {
                    IronLog.INTERNAL.verbose("banner is not visible, reload skipped");
                    w.this.a((int) IronSourceConstants.BN_SKIP_RELOAD, new Object[][]{new Object[]{"errorCode", Integer.valueOf((int) IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE)}});
                    w.this.f26025k.a(TimeUnit.SECONDS.toMillis(w.this.f26023i.f()));
                }
            } catch (Throwable th2) {
                o9.d().a(th2);
                w.this.a((int) IronSourceConstants.TROUBLESHOOTING_BN_RELOAD_EXCEPTION, new Object[][]{new Object[]{"reason", th2.getMessage()}});
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.w();
            if (w.this.y()) {
                return;
            }
            w.this.a((int) IronSourceConstants.BN_AUCTION_REQUEST);
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            w.this.b(hashMap, arrayList, sb2, arrayList2);
            w.this.a(hashMap, arrayList, sb2, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class e implements z7.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Map f26048a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ StringBuilder f26049b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f26050c;

        e(Map map, StringBuilder sb2, List list) {
            this.f26048a = map;
            this.f26049b = sb2;
            this.f26050c = list;
        }

        @Override // com.ironsource.z7.b
        public void a(List<a8> list, long j10, List<String> list2) {
            w.this.a((int) IronSourceConstants.BN_COLLECT_TOKENS_COMPLETED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}});
            for (a8 a8Var : list) {
                if (a8Var.a() != null) {
                    this.f26048a.put(a8Var.c(), a8Var.a());
                    StringBuilder sb2 = this.f26049b;
                    sb2.append(a8Var.d());
                    sb2.append(a8Var.c());
                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    ((x) w.this.f26031q.get(a8Var.c())).a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(a8Var.e())}});
                } else {
                    ((x) w.this.f26031q.get(a8Var.c())).a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(a8Var.e())}, new Object[]{"reason", a8Var.b()}});
                }
            }
            for (String str : list2) {
                ((x) w.this.f26031q.get(str)).a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}});
            }
            w.this.a(this.f26048a, this.f26050c, this.f26049b);
        }

        @Override // com.ironsource.z7.b
        public void onFailure(String str) {
            w.this.a((int) IronSourceConstants.BN_COLLECT_TOKENS_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, str}});
            w.this.a(this.f26048a, this.f26050c, this.f26049b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NetworkSettings f26052a;

        f(NetworkSettings networkSettings) {
            this.f26052a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.a(this.f26052a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class g implements b8 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f26054a;

        g(x xVar) {
            this.f26054a = xVar;
        }

        @Override // com.ironsource.b8
        public void a() {
            this.f26054a.D();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class h extends TimerTask {
        h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            w.this.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public enum i {
        NONE,
        READY_TO_LOAD,
        STARTED_LOADING,
        FIRST_AUCTION,
        AUCTION,
        LOADING,
        RELOADING,
        LOADED
    }

    w(yf yfVar, xf xfVar, List<NetworkSettings> list, k kVar, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        this.f26024j = i.NONE;
        this.f26035u = "";
        this.C = new Object();
        this.E = false;
        c cVar = new c();
        this.G = cVar;
        bi k10 = yfVar.k();
        this.f26019e = k10;
        this.f26020f = xfVar.e();
        this.f26021g = yfVar.B();
        this.f26022h = xfVar.m();
        long time = new Date().getTime();
        a(IronSourceConstants.BN_MANAGER_INIT_STARTED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.PROG_BN_MANAGER_NAME}});
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("isAuctionEnabled = " + kVar.j());
        this.f26023i = kVar;
        this.f26031q = new ConcurrentHashMap<>();
        this.f26032r = new CopyOnWriteArrayList<>();
        this.f26040z = new ConcurrentHashMap<>();
        this.A = new ConcurrentHashMap<>();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        this.f26030p = k10.a(ad_unit);
        n.a().a(ad_unit, this.f26023i.d());
        if (this.f26023i.j()) {
            this.f26037w = new com.ironsource.mediationsdk.e(ad_unit, this.f26023i.b(), this);
        }
        this.f26039y = new com.ironsource.mediationsdk.h(list, this.f26023i.b().c());
        a(list, kVar);
        this.B = new Date().getTime();
        a(i.READY_TO_LOAD);
        this.F = kVar.g();
        this.f26025k = new xl(cVar, com.ironsource.lifecycle.b.d(), new zu());
        a(IronSourceConstants.BN_MANAGER_INIT_ENDED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - time)}});
    }

    private String b(m5 m5Var) {
        x xVar = this.f26031q.get(m5Var.c());
        String str = (xVar == null ? !TextUtils.isEmpty(m5Var.k()) : xVar.p()) ? "2" : "1";
        return str + m5Var.c();
    }

    private void f(x xVar) {
        String str;
        IronSourceBannerLayout ironSourceBannerLayout = this.f26026l;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            return;
        }
        IronSourceBannerLayout ironSourceBannerLayout2 = null;
        if (xVar.p()) {
            str = this.f26040z.get(xVar.c()).k();
            xVar.c(str);
        } else {
            str = null;
        }
        JSONObject a10 = this.f26040z.get(xVar.c()).a();
        try {
            ironSourceBannerLayout2 = this.f26026l.b();
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.verbose("Failed to make copy of banner layout: " + e10.getMessage());
        }
        xVar.a(ironSourceBannerLayout2, this.f26027m, str, a10);
    }

    private List<m5> i() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (x xVar : this.f26031q.values()) {
            if (!xVar.p() && !this.f26021g.b(ContextProvider.getInstance().getApplicationContext(), this.f26027m, IronSource.AD_UNIT.BANNER)) {
                copyOnWriteArrayList.add(new m5(xVar.c()));
            }
        }
        return copyOnWriteArrayList;
    }

    private ISBannerSize j() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f26026l;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
            return null;
        }
        return this.f26026l.getSize().isSmart() ? AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? ISBannerSize.f25347e : ISBannerSize.BANNER : this.f26026l.getSize();
    }

    private ISBannerSize k() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f26026l;
        if (ironSourceBannerLayout != null) {
            return ironSourceBannerLayout.getSize();
        }
        return null;
    }

    private void m() {
        String str;
        if (this.f26032r.isEmpty()) {
            str = "Empty waterfall";
        } else {
            str = "Mediation No fill";
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("errorReason = " + str);
        g((x) null);
        i iVar = i.LOADING;
        i iVar2 = i.READY_TO_LOAD;
        if (a(iVar, iVar2)) {
            a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{"errorCode", 606}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}});
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(606, str));
        } else if (a(i.RELOADING, i.LOADED)) {
            a(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}});
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(606, str));
            this.f26025k.a(TimeUnit.SECONDS.toMillis(this.f26023i.f()));
        } else {
            a(iVar2);
            ironLog.error("wrong state = " + this.f26024j);
        }
    }

    private void n() {
        String l10 = l();
        cg.a aVar = this.f26022h;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        aVar.a(applicationContext, l10, ad_unit);
        if (this.f26021g.b(ContextProvider.getInstance().getApplicationContext(), this.f26027m, ad_unit)) {
            a(IronSourceConstants.BN_PLACEMENT_CAPPED);
        }
    }

    private boolean p() {
        i iVar = this.f26024j;
        if (iVar != i.RELOADING && iVar != i.AUCTION) {
            return false;
        }
        return true;
    }

    private boolean q() {
        boolean z10;
        synchronized (this.C) {
            if (this.f26024j == i.LOADED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    private boolean r() {
        boolean z10;
        synchronized (this.C) {
            i iVar = this.f26024j;
            if (iVar != i.FIRST_AUCTION && iVar != i.AUCTION) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    private boolean s() {
        boolean z10;
        synchronized (this.C) {
            i iVar = this.f26024j;
            if (iVar != i.LOADING && iVar != i.RELOADING) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    private void t() {
        try {
            for (int i10 = this.f26028n; i10 < this.f26032r.size(); i10++) {
                x xVar = this.f26032r.get(i10);
                if (xVar.h()) {
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose("loading smash - " + xVar.f());
                    this.f26028n = i10 + 1;
                    f(xVar);
                    return;
                }
            }
            m();
        } catch (Exception e10) {
            o9.d().a(e10);
            a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, "loadNextSmash"}, new Object[]{"reason", Log.getStackTraceString(e10)}});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        IronLog.INTERNAL.verbose();
        AsyncTask.execute(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("");
        if (a(i.LOADED, i.STARTED_LOADING)) {
            b(true);
            return;
        }
        ironLog.error("wrong state = " + this.f26024j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (!this.A.isEmpty()) {
            this.f26039y.a(this.A);
            this.A.clear();
        }
    }

    private void x() {
        List<m5> i10 = i();
        this.f26033s = e();
        a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y() {
        long a10 = l.a(this.B, this.f26023i.h());
        if (a10 > 0) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("waiting before auction - timeToWaitBeforeAuction = " + a10);
            new Timer().schedule(new h(), a10);
            return true;
        }
        return false;
    }

    public boolean o() {
        IronLog ironLog;
        String str;
        if (!this.f26026l.isShown()) {
            ironLog = IronLog.INTERNAL;
            str = "banner or one of its parents are INVISIBLE or GONE";
        } else if (!this.f26026l.hasWindowFocus()) {
            ironLog = IronLog.INTERNAL;
            str = "banner has no window focus";
        } else {
            boolean globalVisibleRect = this.f26026l.getGlobalVisibleRect(new Rect());
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.verbose("visible = " + globalVisibleRect);
            return globalVisibleRect;
        }
        ironLog.verbose(str);
        return false;
    }

    public w(List<NetworkSettings> list, k kVar, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        this(nm.S(), nm.M(), list, kVar, hashSet, ironSourceSegment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f26029o != null) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("mActiveSmash = " + this.f26029o.f());
            this.f26029o.t();
            this.f26029o = null;
        }
    }

    private String l() {
        h7 h7Var = this.f26027m;
        return h7Var != null ? h7Var.getPlacementName() : "";
    }

    @Override // com.ironsource.wp
    public void c(x xVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(xVar.f());
        if (g()) {
            t5.a().c(this.f25781d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(IronSourceConstants.BN_CALLBACK_LEAVE_APP, objArr, xVar.n());
    }

    @Override // com.ironsource.wp
    public void d(x xVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(xVar.f());
        if (g()) {
            t5.a().f(this.f25781d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(IronSourceConstants.BN_CALLBACK_PRESENT_SCREEN, objArr, xVar.n());
    }

    @Override // com.ironsource.wp
    public void e(x xVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(xVar.f());
        if (g()) {
            t5.a().e(this.f25781d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(IronSourceConstants.BN_CALLBACK_DISMISS_SCREEN, objArr, xVar.n());
    }

    public void g(x xVar) {
        Iterator<x> it2 = this.f26032r.iterator();
        while (it2.hasNext()) {
            x next = it2.next();
            if (!next.equals(xVar)) {
                next.q();
            }
        }
    }

    private boolean g() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f26026l;
        return (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) ? false : true;
    }

    private String a(List<m5> list) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("waterfall.size() = " + list.size());
        this.f26032r.clear();
        this.f26040z.clear();
        this.A.clear();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            m5 m5Var = list.get(i10);
            a(m5Var);
            sb2.append(b(m5Var));
            if (i10 != list.size() - 1) {
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            }
        }
        IronLog.INTERNAL.verbose("updateWaterfall() - next waterfall is " + sb2.toString());
        return sb2.toString();
    }

    @Override // com.ironsource.wp
    public void b(x xVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(xVar.f());
        if (g()) {
            t5.a().b(this.f25781d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(IronSourceConstants.BN_CALLBACK_CLICK, objArr, xVar.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        a(i10, (Object[][]) null);
    }

    private void b(x xVar, View view, FrameLayout.LayoutParams layoutParams) {
        if (this.f26026l != null) {
            xVar.E();
            l.a(this.f26026l, view, layoutParams, new g(xVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb2, List<w7> list2) {
        if (this.f26021g.b(ContextProvider.getInstance().getApplicationContext(), this.f26027m, IronSource.AD_UNIT.BANNER)) {
            return;
        }
        for (x xVar : this.f26031q.values()) {
            AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(xVar.f26092d, IronSource.AD_UNIT.BANNER, null, this.f26026l);
            if (xVar.p()) {
                list2.add(new w7(xVar.g(), xVar.c(), createAdDataForNetworkAdapter, xVar, null, null));
            } else if (!xVar.p()) {
                list.add(xVar.c());
                sb2.append(xVar.g() + xVar.c() + SchemaConstants.SEPARATOR_COMMA);
            }
        }
    }

    @Override // com.ironsource.s4
    public void a(int i10, String str, int i11, String str2, long j10) {
        String str3 = "Auction failed | moving to fallback waterfall (error " + i10 + " - " + str + ")";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(str3);
        IronSourceUtils.sendAutomationLog("BN: " + str3);
        if (!r()) {
            ironLog.warning("wrong state - mCurrentState = " + this.f26024j);
            return;
        }
        this.f26035u = str2;
        this.f26036v = i11;
        this.f26034t = null;
        x();
        a(IronSourceConstants.BN_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}, new Object[]{"errorCode", Integer.valueOf(i10)}, new Object[]{"reason", str}});
        a(this.f26024j == i.FIRST_AUCTION ? i.LOADING : i.RELOADING);
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, Object[][] objArr) {
        a(i10, objArr, this.f26030p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("current state = " + this.f26024j);
        if (!a(i.STARTED_LOADING, this.f26023i.j() ? z10 ? i.AUCTION : i.FIRST_AUCTION : z10 ? i.RELOADING : i.LOADING)) {
            ironLog.error("wrong state - " + this.f26024j);
            return;
        }
        this.D = new ib();
        this.f26033s = "";
        this.f26034t = null;
        this.f26028n = 0;
        this.f26030p = this.f26019e.a(IronSource.AD_UNIT.BANNER);
        a(z10 ? IronSourceConstants.BN_RELOAD : 3001);
        if (this.f26023i.j()) {
            u();
            return;
        }
        x();
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, Object[][] objArr, int i11) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        try {
            ISBannerSize k10 = k();
            if (k10 != null) {
                a(mediationAdditionalData, k10);
            }
            if (this.f26027m != null) {
                mediationAdditionalData.put("placement", l());
            }
            mediationAdditionalData.put("sessionDepth", i11);
            if (!TextUtils.isEmpty(this.f26033s)) {
                mediationAdditionalData.put("auctionId", this.f26033s);
            }
            JSONObject jSONObject = this.f26034t;
            if (jSONObject != null && jSONObject.length() > 0) {
                mediationAdditionalData.put("genericParams", this.f26034t);
            }
            if (b(i10)) {
                mediationAdditionalData.put(IronSourceConstants.AUCTION_TRIALS, this.f26036v);
                if (!TextUtils.isEmpty(this.f26035u)) {
                    mediationAdditionalData.put(IronSourceConstants.AUCTION_FALLBACK, this.f26035u);
                }
            }
            if (objArr != null) {
                for (Object[] objArr2 : objArr) {
                    mediationAdditionalData.put(objArr2[0].toString(), objArr2[1]);
                }
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(Log.getStackTraceString(e10));
        }
        pj.i().a(new zb(i10, mediationAdditionalData));
    }

    private boolean b(int i10) {
        return i10 == 3201 || i10 == 3110 || i10 == 3111 || i10 == 3116 || i10 == 3119 || i10 == 3112 || i10 == 3115 || i10 == 3501 || i10 == 3502 || i10 == 3506;
    }

    private void a(m5 m5Var) {
        x xVar = this.f26031q.get(m5Var.c());
        if (xVar == null) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("could not find matching smash for auction response item - item = " + m5Var.c());
            return;
        }
        AbstractAdapter a10 = com.ironsource.mediationsdk.c.b().a(xVar.f26090b.h());
        if (a10 != null) {
            x xVar2 = new x(this.f26023i, this, xVar.f26090b.h(), a10, this.f26030p, this.f26033s, this.f26034t, this.f26036v, this.f26035u, p());
            xVar2.a(true);
            this.f26032r.add(xVar2);
            this.f26040z.put(xVar2.c(), m5Var);
            this.A.put(m5Var.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout) {
        IronLog.INTERNAL.verbose();
        l.a(ironSourceBannerLayout, new b(ironSourceBannerLayout));
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, h7 h7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        a(ad_unit);
        f();
        if (!a(i.READY_TO_LOAD, i.STARTED_LOADING)) {
            IronLog.API.error("can't load banner - loadBanner already called and still in progress");
        } else if (n.a().b(ad_unit)) {
            ironLog.verbose("can't load banner - already has pending invocation");
        } else {
            l.a(ironSourceBannerLayout, h7Var, new a(h7Var, ironSourceBannerLayout));
        }
    }

    @Override // com.ironsource.wp
    public void a(IronSourceError ironSourceError, x xVar, boolean z10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("error = " + ironSourceError);
        if (xVar.x() == this.f26033s) {
            if (s()) {
                this.A.put(xVar.c(), h.a.ISAuctionPerformanceFailedToLoad);
                t();
                return;
            }
            ironLog.warning("wrong state - mCurrentState = " + this.f26024j);
            return;
        }
        ironLog.error("invoked with auctionId: " + xVar.x() + " and the current id is " + this.f26033s);
        xVar.a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 3}, new Object[]{"reason", "Wrong auction " + xVar.x() + " State - " + this.f26024j}, new Object[]{IronSourceConstants.EVENTS_EXT1, xVar.c()}});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter a10 = com.ironsource.mediationsdk.c.b().a(networkSettings, networkSettings.getBannerSettings(), false);
        if (a10 != null) {
            x xVar = new x(this.f26023i, this, networkSettings, a10, this.f26030p, p());
            this.f26031q.put(xVar.c(), xVar);
        } else {
            ironLog.verbose(networkSettings.getProviderInstanceName() + " can't load adapter");
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(i iVar) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("from '" + this.f26024j + "' to '" + iVar + "'");
        synchronized (this.C) {
            this.f26024j = iVar;
        }
    }

    @Override // com.ironsource.wp
    public void a(x xVar) {
        m5 m5Var;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(xVar.f());
        if (q()) {
            if (this.f26023i.j() && this.f26023i.b().q() && (m5Var = this.f26040z.get(xVar.c())) != null) {
                a(xVar, m5Var);
            }
            a(IronSourceConstants.BN_CALLBACK_SHOW);
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.f26024j);
        String c10 = xVar.c();
        a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 1}, new Object[]{"reason", "Wrong State - " + this.f26024j}, new Object[]{IronSourceConstants.EVENTS_EXT1, c10}});
    }

    @Override // com.ironsource.wp
    public void a(x xVar, View view, FrameLayout.LayoutParams layoutParams) {
        Object[][] objArr;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash = " + xVar.f());
        if (xVar.x() != this.f26033s) {
            ironLog.error("invoked with auctionId: " + xVar.x() + " and the current id is " + this.f26033s);
            xVar.a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 2}, new Object[]{"reason", "Wrong auction id " + xVar.x() + " State - " + this.f26024j}, new Object[]{IronSourceConstants.EVENTS_EXT1, xVar.c()}});
        } else if (s()) {
            x xVar2 = this.f26029o;
            if (xVar2 != null) {
                xVar2.q();
            }
            g(xVar);
            this.f26029o = xVar;
            b(xVar, view, layoutParams);
            this.A.put(xVar.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
            if (this.f26023i.j()) {
                m5 m5Var = this.f26040z.get(xVar.c());
                if (m5Var != null) {
                    a(m5Var.a(l()), m5Var.d());
                    this.f26037w.a(m5Var, xVar.g(), this.f26038x);
                    this.f26037w.a(this.f26032r, this.f26040z, xVar.g(), this.f26038x, m5Var);
                    if (!this.f26023i.b().q()) {
                        a(xVar, m5Var);
                    }
                } else {
                    String c10 = xVar.c();
                    ironLog.error("onLoadSuccess winner instance " + c10 + " missing from waterfall. auctionId = " + this.f26033s);
                    a(IronSourceConstants.TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR, new Object[][]{new Object[]{"errorCode", 1010}, new Object[]{"reason", "Loaded missing"}, new Object[]{IronSourceConstants.EVENTS_EXT1, c10}});
                }
            }
            if (this.f26024j == i.LOADING) {
                if (g()) {
                    t5.a().d(this.f25781d);
                    objArr = new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}};
                } else {
                    objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}};
                }
                a(IronSourceConstants.BN_CALLBACK_LOAD_SUCCESS, objArr);
            } else {
                if (g()) {
                    t5.a().d(this.f25781d);
                }
                IronSourceUtils.sendAutomationLog("bannerReloadSucceeded");
                a(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}});
            }
            n();
            this.f26020f.b(IronSource.AD_UNIT.BANNER);
            a(i.LOADED);
            this.f26025k.a(TimeUnit.SECONDS.toMillis(this.f26023i.f()));
        } else {
            ironLog.warning("wrong state - mCurrentState = " + this.f26024j);
        }
    }

    private void a(x xVar, m5 m5Var) {
        this.f26037w.a(m5Var, xVar.g(), this.f26038x, l());
        a(this.f26040z.get(xVar.c()), l());
    }

    private void a(List<NetworkSettings> list, k kVar) {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : list) {
            arrayList.add(new f(networkSettings));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(kVar.c().l(), kVar.c().n(), arrayList);
    }

    @Override // com.ironsource.s4
    public void a(List<m5> list, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auctionId = " + str);
        if (!r()) {
            ironLog.warning("wrong state - mCurrentState = " + this.f26024j);
            return;
        }
        this.f26035u = "";
        this.f26033s = str;
        this.f26036v = i10;
        this.f26038x = m5Var;
        this.f26034t = jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            a(88002, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i11)}, new Object[]{"reason", str2}});
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        a(jSONObject2, ad_unit);
        if (!this.f25779b.a(ad_unit)) {
            a(IronSourceConstants.BN_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10)}});
            a(this.f26024j == i.FIRST_AUCTION ? i.LOADING : i.RELOADING);
            a(IronSourceConstants.BN_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, a(list)}});
            t();
            return;
        }
        a(IronSourceConstants.BN_AD_UNIT_CAPPED, new Object[][]{new Object[]{"auctionId", str}});
        i iVar = this.f26024j;
        a(i.READY_TO_LOAD);
        if (iVar == i.FIRST_AUCTION) {
            n.a().b(ad_unit, new IronSourceError(IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auction waterfallString = " + ((Object) sb2));
        if (map.size() != 0 || list.size() != 0) {
            a(IronSourceConstants.BN_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb2.toString()}});
            com.ironsource.mediationsdk.e eVar = this.f26037w;
            if (eVar != null) {
                eVar.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f26039y, this.f26030p, this.f25780c, j());
                return;
            } else {
                ironLog.error("mAuctionHandler is null");
                return;
            }
        }
        a(IronSourceConstants.BN_AUCTION_FAILED, new Object[][]{new Object[]{"errorCode", 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}});
        if (a(i.AUCTION, i.LOADED)) {
            this.f26025k.a(TimeUnit.SECONDS.toMillis(this.f26023i.f()));
            return;
        }
        n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(1005, "No candidates available for auctioning"));
        a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{"errorCode", 1005}});
        a(i.READY_TO_LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb2, List<w7> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb2);
            return;
        }
        z7 z7Var = new z7();
        e eVar = new e(map, sb2, list);
        a(IronSourceConstants.BN_COLLECT_TOKENS);
        z7Var.a(list2, eVar, this.F, TimeUnit.MILLISECONDS);
    }

    private static void a(JSONObject jSONObject, ISBannerSize iSBannerSize) {
        char c10;
        try {
            String description = iSBannerSize.getDescription();
            switch (description.hashCode()) {
                case -387072689:
                    if (description.equals(l.f25740c)) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 72205083:
                    if (description.equals(l.f25739b)) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 79011241:
                    if (description.equals(l.f25742e)) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1951953708:
                    if (description.equals(l.f25738a)) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1999208305:
                    if (description.equals(l.f25743f)) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            if (c10 == 0) {
                jSONObject.put(l.f25745h, 1);
            } else if (c10 == 1) {
                jSONObject.put(l.f25745h, 2);
            } else if (c10 == 2) {
                jSONObject.put(l.f25745h, 3);
            } else if (c10 == 3) {
                jSONObject.put(l.f25745h, 5);
            } else if (c10 == 4) {
                jSONObject.put(l.f25745h, 6);
                jSONObject.put("custom_banner_size", iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight());
            }
            if (iSBannerSize.isAdaptive()) {
                boolean has = jSONObject.has(IronSourceConstants.EVENTS_EXT1);
                String str = l.f25754q;
                if (has) {
                    str = jSONObject.optString(IronSourceConstants.EVENTS_EXT1) + " , " + l.f25754q;
                }
                jSONObject.put(IronSourceConstants.EVENTS_EXT1, str);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(Log.getStackTraceString(e10));
        }
    }

    private boolean a(i iVar, i iVar2) {
        boolean z10;
        synchronized (this.C) {
            if (this.f26024j == iVar) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("set state from '" + this.f26024j + "' to '" + iVar2 + "'");
                this.f26024j = iVar2;
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }
}
