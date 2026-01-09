package y9;

import com.google.ads.mediation.inmobi.i;
import com.google.ads.mediation.inmobi.j;
import com.google.ads.mediation.inmobi.k;
import com.google.ads.mediation.inmobi.o;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
/* compiled from: InMobiRtbNativeAd.java */
/* loaded from: classes2.dex */
public class c extends x9.c {
    public c(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, k kVar, com.google.ads.mediation.inmobi.c cVar) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback, kVar, cVar);
    }

    @Override // x9.c
    public void c(o oVar) {
        i a10 = j.a(this.f54676a.getContext(), this.f54676a.getMediationExtras(), "c_google");
        oVar.n(a10.b());
        oVar.o(a10.a());
        oVar.j(this.f54676a.getBidResponse().getBytes());
    }
}
