package fa;

import com.google.ads.mediation.vungle.b;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import kotlin.jvm.internal.r;
/* compiled from: VungleWaterfallAppOpenAd.kt */
/* loaded from: classes2.dex */
public final class a extends da.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, b vungleFactory) {
        super(mediationAppOpenAdConfiguration, mediationAdLoadCallback, vungleFactory);
        r.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        r.g(mediationAdLoadCallback, "mediationAdLoadCallback");
        r.g(vungleFactory, "vungleFactory");
    }

    @Override // da.a
    public String f(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        r.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        return null;
    }

    @Override // da.a
    public void g(com.vungle.ads.b adConfig, MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        r.g(adConfig, "adConfig");
        r.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
    }
}
