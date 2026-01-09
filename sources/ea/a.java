package ea;

import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import kotlin.jvm.internal.r;
/* compiled from: VungleRtbAppOpenAd.kt */
/* loaded from: classes2.dex */
public final class a extends da.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, com.google.ads.mediation.vungle.b vungleFactory) {
        super(mediationAppOpenAdConfiguration, mediationAdLoadCallback, vungleFactory);
        r.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        r.g(mediationAdLoadCallback, "mediationAdLoadCallback");
        r.g(vungleFactory, "vungleFactory");
    }

    @Override // da.a
    public String f(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        r.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        String bidResponse = mediationAppOpenAdConfiguration.getBidResponse();
        r.f(bidResponse, "getBidResponse(...)");
        return bidResponse;
    }

    @Override // da.a
    public void g(com.vungle.ads.b adConfig, MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        boolean z10;
        r.g(adConfig, "adConfig");
        r.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        String watermark = mediationAppOpenAdConfiguration.getWatermark();
        r.f(watermark, "getWatermark(...)");
        if (watermark.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            adConfig.setWatermark(watermark);
        }
    }
}
