package ea;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.ads.mediation.vungle.c;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.vungle.ads.VungleError;
import com.vungle.ads.h;
import com.vungle.ads.p;
import com.vungle.ads.q;
/* compiled from: VungleRtbInterstitialAd.java */
/* loaded from: classes2.dex */
public class c implements MediationInterstitialAd, q {

    /* renamed from: a  reason: collision with root package name */
    private final MediationInterstitialAdConfiguration f41968a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> f41969b;

    /* renamed from: c  reason: collision with root package name */
    private MediationInterstitialAdCallback f41970c;

    /* renamed from: d  reason: collision with root package name */
    private p f41971d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.ads.mediation.vungle.b f41972e;

    /* compiled from: VungleRtbInterstitialAd.java */
    /* loaded from: classes2.dex */
    class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f41973a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f41974b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.vungle.ads.b f41975c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f41976d;

        a(Context context, String str, com.vungle.ads.b bVar, String str2) {
            this.f41973a = context;
            this.f41974b = str;
            this.f41975c = bVar;
            this.f41976d = str2;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a(AdError adError) {
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            c.this.f41969b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b() {
            c cVar = c.this;
            cVar.f41971d = cVar.f41972e.c(this.f41973a, this.f41974b, this.f41975c);
            c.this.f41971d.setAdListener(c.this);
            c.this.f41971d.load(this.f41976d);
        }
    }

    public c(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, com.google.ads.mediation.vungle.b bVar) {
        this.f41968a = mediationInterstitialAdConfiguration;
        this.f41969b = mediationAdLoadCallback;
        this.f41972e = bVar;
    }

    public void e() {
        Bundle mediationExtras = this.f41968a.getMediationExtras();
        Bundle serverParameters = this.f41968a.getServerParameters();
        String string = serverParameters.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding interstitial ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.f41969b.onFailure(adError);
            return;
        }
        String string2 = serverParameters.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding interstitial ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.f41969b.onFailure(adError2);
            return;
        }
        String bidResponse = this.f41968a.getBidResponse();
        com.vungle.ads.b a10 = this.f41972e.a();
        if (mediationExtras.containsKey("adOrientation")) {
            a10.setAdOrientation(mediationExtras.getInt("adOrientation", 2));
        }
        String watermark = this.f41968a.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            a10.setWatermark(watermark);
        }
        Context context = this.f41968a.getContext();
        com.google.ads.mediation.vungle.c.a().b(string, context, new a(context, string2, a10, bidResponse));
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdClicked(h hVar) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f41970c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdClicked();
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdEnd(h hVar) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f41970c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdClosed();
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdFailedToLoad(h hVar, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.f41969b.onFailure(adError);
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdFailedToPlay(h hVar, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f41970c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adError);
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdImpression(h hVar) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f41970c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdImpression();
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdLeftApplication(h hVar) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f41970c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdLeftApplication();
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdLoaded(h hVar) {
        this.f41970c = this.f41969b.onSuccess(this);
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdStart(h hVar) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f41970c;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdOpened();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        p pVar = this.f41971d;
        if (pVar != null) {
            pVar.play(context);
        } else if (this.f41970c != null) {
            AdError adError = new AdError(107, "Failed to show bidding rewarded ad from Liftoff Monetize.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.f41970c.onAdFailedToShow(adError);
        }
    }
}
