package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mb;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.demandOnly.i;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ng;
import com.ironsource.o9;
import com.ironsource.ra;
import com.ironsource.zq;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class k implements i.c {

    /* renamed from: a  reason: collision with root package name */
    private final ra f25621a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, l> f25622b;

    /* renamed from: c  reason: collision with root package name */
    private final ng<ISDemandOnlyRewardedVideoListener> f25623c;

    public k(List<NetworkSettings> list, zq zqVar, com.ironsource.mediationsdk.c cVar, ng<ISDemandOnlyRewardedVideoListener> ngVar, String str, String str2, ra raVar) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean d10 = zqVar.d();
        com.ironsource.mediationsdk.f fVar = new com.ironsource.mediationsdk.f(zqVar.k(), sessionId);
        this.f25622b = new ConcurrentHashMap<>();
        this.f25621a = raVar;
        this.f25623c = ngVar;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter a10 = cVar.a(networkSettings, networkSettings.getRewardedVideoSettings(), true);
                if (a10 != null) {
                    l lVar = new l(str, str2, networkSettings, this.f25623c.a(networkSettings.getSubProviderId()), zqVar.i(), a10, new com.ironsource.mediationsdk.e(fVar));
                    lVar.a(d10);
                    this.f25622b.put(networkSettings.getSubProviderId(), lVar);
                }
            } else {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    public ConcurrentHashMap<String, l> a() {
        return this.f25622b;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.c
    public void b(String str) {
        try {
            l lVar = this.f25622b.get(str);
            if (lVar == null) {
                this.f25621a.a(1507, str);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.f25623c.a(str).onRewardedVideoAdShowFailed(str, buildNonExistentInstanceError);
                return;
            }
            lVar.e();
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceError buildShowFailedError = ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, "showRewardedVideo exception " + e10.getMessage());
            IronLog.API.error(buildShowFailedError.getErrorMessage());
            this.f25623c.a(str).onRewardedVideoAdShowFailed(str, buildShowFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.c
    public void a(h.d dVar) {
        String c10 = dVar.c();
        try {
            l lVar = this.f25622b.get(c10);
            if (lVar == null) {
                this.f25621a.a(1503, c10);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.f25623c.a(c10).onRewardedVideoAdLoadFailed(c10, buildNonExistentInstanceError);
            } else if (dVar.d()) {
                lVar.b(new o.a(IronSourceAES.decode(mb.b().c(), dVar.b())));
            } else {
                lVar.d();
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideo exception " + e10.getMessage());
            IronLog.API.error(buildLoadFailedError.getErrorMessage());
            this.f25623c.a(c10).onRewardedVideoAdLoadFailed(c10, buildLoadFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.c
    public boolean a(String str) {
        l lVar = this.f25622b.get(str);
        if (lVar == null) {
            this.f25621a.a(1500, str);
            return false;
        }
        return lVar.a();
    }
}
