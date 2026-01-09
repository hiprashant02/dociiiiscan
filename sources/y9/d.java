package y9;

import com.google.ads.mediation.inmobi.i;
import com.google.ads.mediation.inmobi.j;
import com.google.ads.mediation.inmobi.k;
import com.google.ads.mediation.inmobi.l;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
/* compiled from: InMobiRtbRewardedAd.java */
/* loaded from: classes2.dex */
public class d extends x9.d {
    public d(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, k kVar, com.google.ads.mediation.inmobi.c cVar) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback, kVar, cVar);
    }

    @Override // x9.d
    protected void b(l lVar) {
        i a10 = j.a(this.f54688b.getContext(), this.f54688b.getMediationExtras(), "c_google");
        lVar.d(a10.b());
        lVar.e(a10.a());
        lVar.c(this.f54688b.getBidResponse().getBytes());
    }
}
