package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.mb;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.demandOnly.e;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.demandOnly.i;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ng;
import com.ironsource.nj;
import com.ironsource.o9;
import com.ironsource.ra;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class f implements i.b {

    /* renamed from: a  reason: collision with root package name */
    private final ra f25556a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, g> f25557b;

    /* renamed from: c  reason: collision with root package name */
    private final ng<ISDemandOnlyInterstitialListener> f25558c;

    public f(List<NetworkSettings> list, nj njVar, com.ironsource.mediationsdk.c cVar, ng<ISDemandOnlyInterstitialListener> ngVar, String str, String str2, ra raVar) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean j10 = njVar.j();
        com.ironsource.mediationsdk.f fVar = new com.ironsource.mediationsdk.f(njVar.g(), sessionId);
        this.f25557b = new ConcurrentHashMap<>();
        this.f25556a = raVar;
        this.f25558c = ngVar;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter a10 = cVar.a(networkSettings, networkSettings.getInterstitialSettings(), true);
                if (a10 != null) {
                    g gVar = new g(str, str2, networkSettings, this.f25558c.a(networkSettings.getSubProviderId()), njVar.e(), a10, new com.ironsource.mediationsdk.e(fVar));
                    gVar.a(j10);
                    this.f25557b.put(networkSettings.getSubProviderId(), gVar);
                }
            } else {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    public ConcurrentHashMap<String, g> a() {
        return this.f25557b;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.b
    public boolean b(String str) {
        g gVar = this.f25557b.get(str);
        if (gVar == null) {
            this.f25556a.a(e.b.f25543p, str);
            return false;
        }
        return gVar.a();
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.b
    public void a(h.d dVar) {
        String c10 = dVar.c();
        String b10 = dVar.b();
        try {
            g gVar = this.f25557b.get(c10);
            if (gVar == null) {
                this.f25556a.a(2503, c10);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.f25558c.a(c10).onInterstitialAdLoadFailed(c10, buildNonExistentInstanceError);
            } else if (TextUtils.isEmpty(b10)) {
                gVar.c();
            } else {
                gVar.a(new o.a(IronSourceAES.decode(mb.b().c(), b10)));
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitial exception " + e10.getMessage());
            IronLog.API.error(buildLoadFailedError.getErrorMessage());
            this.f25558c.a(c10).onInterstitialAdLoadFailed(c10, buildLoadFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.b
    public void a(String str) {
        try {
            g gVar = this.f25557b.get(str);
            if (gVar != null) {
                gVar.b();
                return;
            }
            this.f25556a.a(2507, str);
            IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
            IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
            this.f25558c.a(str).onInterstitialAdShowFailed(str, buildNonExistentInstanceError);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceError buildShowFailedError = ErrorBuilder.buildShowFailedError("Interstitial", "showInterstitial exception " + e10.getMessage());
            IronLog.API.error(buildShowFailedError.getErrorMessage());
            this.f25558c.a(str).onInterstitialAdShowFailed(str, buildShowFailedError);
        }
    }
}
