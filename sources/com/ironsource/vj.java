package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.ms;
import com.ironsource.v0;
import com.unity3d.ironsourceads.InitListener;
import com.unity3d.ironsourceads.InitRequest;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class vj {

    /* renamed from: a */
    public static final vj f28120a = new vj();

    /* renamed from: b */
    private static final ui f28121b = new ui();

    /* loaded from: classes4.dex */
    public static final class b implements rr {

        /* renamed from: a */
        final /* synthetic */ Context f28122a;

        /* renamed from: b */
        final /* synthetic */ ib f28123b;

        /* renamed from: c */
        final /* synthetic */ InitListener f28124c;

        b(Context context, ib ibVar, InitListener initListener) {
            this.f28122a = context;
            this.f28123b = ibVar;
            this.f28124c = initListener;
        }

        @Override // com.ironsource.rr
        public void a(lr sdkConfig) {
            kotlin.jvm.internal.r.g(sdkConfig, "sdkConfig");
            vj.f28120a.a(this.f28122a, sdkConfig.d(), this.f28123b, this.f28124c);
        }

        @Override // com.ironsource.rr
        public void a(nr error) {
            kotlin.jvm.internal.r.g(error, "error");
            vj.f28120a.a(this.f28124c, this.f28123b, error);
        }
    }

    private vj() {
    }

    public final void a(Context context, ms msVar, ib ibVar, InitListener initListener) {
        String u10 = com.ironsource.mediationsdk.p.m().u();
        mi f10 = msVar.f();
        kotlin.jvm.internal.r.f(f10, "serverResponse.initialConfiguration");
        NetworkSettings b10 = msVar.k().b("IronSource");
        kotlin.jvm.internal.r.f(b10, "serverResponse.providerS…s.IRONSOURCE_CONFIG_NAME)");
        JSONObject interstitialSettings = b10.getInterstitialSettings();
        kotlin.jvm.internal.r.f(interstitialSettings, "networkSettings.interstitialSettings");
        f10.a(new v0.a(interstitialSettings));
        f10.a(ConfigFile.getConfigFile().getPluginType());
        f10.b(u10);
        new x0(new sn()).a(context, f10, new a());
        a(msVar, ibVar, initListener);
    }

    public final void a(Context context, InitRequest initRequest, InitListener initializationListener) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(initRequest, "initRequest");
        kotlin.jvm.internal.r.g(initializationListener, "initializationListener");
        IronLog ironLog = IronLog.API;
        ironLog.info("IronSourceAds.init() appkey: " + initRequest.getAppKey() + ", legacyAdFormats: " + initRequest.getLegacyAdFormats() + ", context: " + context.getClass().getSimpleName());
        f28121b.a(new f10(initRequest, context, initializationListener));
    }

    private final void a(ms msVar, ib ibVar, InitListener initListener) {
        j4 d10;
        a4 b10 = msVar.c().b();
        new om().a((b10 == null || (d10 = b10.d()) == null) ? null : d10.b(), true);
        String sessionId = com.ironsource.mediationsdk.p.m().u();
        ln a10 = ln.f25202e.a();
        a10.a(msVar.k());
        a10.a(msVar.c());
        kotlin.jvm.internal.r.f(sessionId, "sessionId");
        a10.a(sessionId);
        a10.g();
        long a11 = ib.a(ibVar);
        ui uiVar = f28121b;
        ms.a h10 = msVar.h();
        kotlin.jvm.internal.r.f(h10, "serverResponse.origin");
        uiVar.a(a11, h10);
        uiVar.b(new d10(initListener));
    }

    public static final void a(nr error, InitListener initListener) {
        kotlin.jvm.internal.r.g(error, "$error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InitListener.onInitFailed() error " + error);
        if (initListener != null) {
            initListener.onInitFailed(f28121b.a(error));
        }
    }

    public static final void a(InitListener initListener) {
        IronLog.CALLBACK.info("InitListener.onInitSuccess()");
        if (initListener != null) {
            initListener.onInitSuccess();
        }
    }

    public final void a(InitListener initListener, ib ibVar, nr nrVar) {
        long a10 = ib.a(ibVar);
        ui uiVar = f28121b;
        uiVar.a(nrVar, a10);
        uiVar.b(new e10(nrVar, initListener));
    }

    public static final void a(InitRequest initRequest, Context context, InitListener initializationListener) {
        List M;
        kotlin.jvm.internal.r.g(initRequest, "$initRequest");
        kotlin.jvm.internal.r.g(context, "$context");
        kotlin.jvm.internal.r.g(initializationListener, "$initializationListener");
        ib ibVar = new ib();
        String appKey = initRequest.getAppKey();
        M = yj.n.M(f28121b.a(initRequest.getLegacyAdFormats()));
        zr.f28689a.c(context, new sr(appKey, null, M, 2, null), new b(context, ibVar, initializationListener));
    }

    /* loaded from: classes4.dex */
    public static final class a implements InitListener {
        a() {
        }

        @Override // com.unity3d.ironsourceads.InitListener
        public void onInitFailed(IronSourceError error) {
            kotlin.jvm.internal.r.g(error, "error");
        }

        @Override // com.unity3d.ironsourceads.InitListener
        public void onInitSuccess() {
        }
    }
}
