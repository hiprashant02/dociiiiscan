package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.adapters.ironsource.IronSourceLoadParameters;
import com.ironsource.c3;
import com.ironsource.gk;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.o9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    protected AbstractAdapter f25633a;

    /* renamed from: b  reason: collision with root package name */
    protected c3 f25634b;

    /* renamed from: c  reason: collision with root package name */
    protected JSONObject f25635c;

    /* renamed from: d  reason: collision with root package name */
    private a f25636d;

    /* renamed from: e  reason: collision with root package name */
    private Timer f25637e;

    /* renamed from: f  reason: collision with root package name */
    long f25638f;

    /* renamed from: g  reason: collision with root package name */
    protected String f25639g;

    /* renamed from: h  reason: collision with root package name */
    protected JSONObject f25640h;

    /* renamed from: i  reason: collision with root package name */
    protected List<String> f25641i;

    /* renamed from: j  reason: collision with root package name */
    protected String f25642j;

    /* renamed from: k  reason: collision with root package name */
    private final Object f25643k = new Object();

    /* renamed from: l  reason: collision with root package name */
    private final Object f25644l = new Object();

    /* renamed from: m  reason: collision with root package name */
    protected final IronSource.AD_UNIT f25645m;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes4.dex */
    public enum a {
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS
    }

    public m(c3 c3Var, AbstractAdapter abstractAdapter) {
        this.f25634b = c3Var;
        this.f25645m = c3Var.b();
        this.f25633a = abstractAdapter;
        JSONObject c10 = c3Var.c();
        this.f25635c = c10;
        try {
            c10.put(IronSourceLoadParameters.Constants.DEMAND_ONLY, true);
        } catch (JSONException e10) {
            o9.d().a(e10);
        }
        this.f25636d = a.NOT_LOADED;
        this.f25637e = null;
        this.f25639g = "";
        this.f25640h = null;
        this.f25641i = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a a(a[] aVarArr, a aVar) {
        a aVar2;
        synchronized (this.f25643k) {
            aVar2 = this.f25636d;
            if (Arrays.asList(aVarArr).contains(this.f25636d)) {
                b(aVar);
            }
        }
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(a aVar) {
        IronLog.INTERNAL.verbose("DemandOnlySmash " + this.f25634b.f() + ": current state=" + this.f25636d + ", new state=" + aVar);
        synchronized (this.f25643k) {
            this.f25636d = aVar;
        }
    }

    public c3 f() {
        return this.f25634b;
    }

    public String g() {
        return this.f25639g;
    }

    public String h() {
        return this.f25634b.f();
    }

    public int i() {
        return this.f25634b.d();
    }

    public Map<String, Object> j() {
        String str;
        HashMap hashMap = new HashMap();
        try {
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
            if (o()) {
                hashMap.put("isOneFlow", 1);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
            logger.logException(ironSourceTag, "getProviderEventData " + h() + ")", e10);
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String k() {
        a aVar = this.f25636d;
        if (aVar == null) {
            return "null";
        }
        return aVar.toString();
    }

    public String l() {
        return this.f25634b.i();
    }

    public List<String> m() {
        return this.f25641i;
    }

    public boolean n() {
        return this.f25634b.j();
    }

    public boolean o() {
        return this.f25635c.optBoolean("isOneFlow", false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        synchronized (this.f25644l) {
            Timer timer = this.f25637e;
            if (timer != null) {
                timer.cancel();
                this.f25637e = null;
            }
        }
    }

    public void a(String str) {
        this.f25639g = str;
    }

    public void b(String str) {
        this.f25642j = com.ironsource.mediationsdk.d.b().c(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(List<String> list, String str, int i10, String str2, String str3) {
        for (String str4 : (List) gk.a((ArrayList) list, new ArrayList())) {
            com.ironsource.mediationsdk.d.b().a(str3, str, com.ironsource.mediationsdk.d.b().a(str4, str, i10, str2, "", "", "", ""));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(TimerTask timerTask) {
        synchronized (this.f25644l) {
            p();
            Timer timer = new Timer();
            this.f25637e = timer;
            timer.schedule(timerTask, this.f25638f);
        }
    }

    public void a(JSONObject jSONObject) {
        this.f25640h = jSONObject;
    }

    public void a(boolean z10) {
        try {
            this.f25635c.put("isOneFlow", z10);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("Can't set isOneFlow = " + z10 + ". Error: " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(a aVar) {
        boolean z10;
        synchronized (this.f25643k) {
            z10 = this.f25636d == aVar;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(a aVar, a aVar2) {
        synchronized (this.f25643k) {
            if (this.f25636d == aVar) {
                b(aVar2);
                return true;
            }
            return false;
        }
    }
}
