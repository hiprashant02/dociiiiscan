package y9;

import com.google.ads.mediation.inmobi.f;
import com.google.ads.mediation.inmobi.i;
import com.google.ads.mediation.inmobi.j;
import com.google.ads.mediation.inmobi.k;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
/* compiled from: InMobiRtbBannerAd.java */
/* loaded from: classes2.dex */
public class a extends x9.a {
    public a(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, k kVar, com.google.ads.mediation.inmobi.c cVar) {
        super(mediationBannerAdConfiguration, mediationAdLoadCallback, kVar, cVar);
    }

    @Override // x9.a
    public void c(f fVar) {
        i a10 = j.a(this.f54657a.getContext(), this.f54657a.getMediationExtras(), "c_google");
        fVar.f(a10.b());
        fVar.g(a10.a());
        fVar.c(this.f54657a.getBidResponse().getBytes());
    }
}
