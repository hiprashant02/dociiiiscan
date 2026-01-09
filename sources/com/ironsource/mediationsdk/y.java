package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.ai;
import com.ironsource.c3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.o9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class y implements ai.b {

    /* renamed from: a  reason: collision with root package name */
    protected AbstractAdapter f26089a;

    /* renamed from: b  reason: collision with root package name */
    protected c3 f26090b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f26091c;

    /* renamed from: d  reason: collision with root package name */
    protected JSONObject f26092d;

    /* renamed from: e  reason: collision with root package name */
    protected String f26093e;

    /* renamed from: f  reason: collision with root package name */
    protected int f26094f;

    /* renamed from: g  reason: collision with root package name */
    protected Long f26095g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(c3 c3Var, AbstractAdapter abstractAdapter) {
        this.f26090b = c3Var;
        this.f26089a = abstractAdapter;
        this.f26092d = c3Var.c();
    }

    public void a(String str) {
        a(str, 0);
    }

    @Override // com.ironsource.ai.b
    public int b() {
        return this.f26090b.e();
    }

    @Override // com.ironsource.ai.b
    public String c() {
        return this.f26090b.f();
    }

    public abstract IronSource.AD_UNIT d();

    public Long e() {
        return this.f26095g;
    }

    public String f() {
        return String.format("%s %s", i(), Integer.valueOf(hashCode()));
    }

    public int g() {
        return this.f26090b.d();
    }

    public boolean h() {
        return this.f26091c;
    }

    public String i() {
        if (this.f26090b.h().isMultipleInstances()) {
            return this.f26090b.h().getProviderTypeForReflection();
        }
        return this.f26090b.h().getProviderName();
    }

    public String j() {
        return this.f26090b.g();
    }

    public abstract String k();

    public int l() {
        return 1;
    }

    public Map<String, Object> m() {
        String str;
        int i10;
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f26089a;
            String str2 = "";
            if (abstractAdapter == null) {
                str = "";
            } else {
                str = abstractAdapter.getVersion();
            }
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, str);
            AbstractAdapter abstractAdapter2 = this.f26089a;
            if (abstractAdapter2 != null) {
                str2 = abstractAdapter2.getCoreSDKVersion();
            }
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, str2);
            hashMap.put("spId", this.f26090b.i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f26090b.a());
            if (p()) {
                i10 = 2;
            } else {
                i10 = 1;
            }
            hashMap.put("instanceType", Integer.valueOf(i10));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(l()));
            if (!TextUtils.isEmpty(this.f26093e)) {
                hashMap.put("dynamicDemandSource", this.f26093e);
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
            logger.logException(ironSourceTag, "getProviderEventData " + c() + ")", th2);
        }
        return hashMap;
    }

    public int n() {
        return this.f26094f;
    }

    public boolean o() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() == null && this.f26089a.isUsingActivityBeforeImpression(d())) {
                ironLog.verbose(c() + " - is using activity before impression and activity is null");
                return true;
            }
            return false;
        } catch (Throwable th2) {
            o9.d().a(th2);
            b("Exception while calling adapter.isUsingActivityBeforeImpression() - " + th2.getLocalizedMessage());
            return true;
        }
    }

    public boolean p() {
        return this.f26090b.j();
    }

    public void q() {
        try {
            AbstractAdapter abstractAdapter = this.f26089a;
            if (abstractAdapter != null) {
                abstractAdapter.releaseMemory(this.f26090b.b(), this.f26092d);
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception - " + th2.getMessage());
        }
        this.f26089a = null;
    }

    public boolean r() {
        if (o()) {
            return false;
        }
        if (!p() && !s()) {
            return false;
        }
        return true;
    }

    public boolean s() {
        return this.f26090b.k();
    }

    private void a(String str, int i10) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, k() + TokenAuthenticationScheme.SCHEME_DELIMITER + c() + " : " + str, i10);
    }

    public void b(String str) {
        a(str, 3);
    }

    public void c(String str) {
        this.f26093e = d.b().c(str);
    }

    public void a(boolean z10) {
        this.f26091c = z10;
    }
}
