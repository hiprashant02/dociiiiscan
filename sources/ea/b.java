package ea;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.ads.mediation.vungle.c;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.vungle.ads.VungleError;
import com.vungle.ads.c0;
import com.vungle.ads.e0;
import com.vungle.ads.g;
import com.vungle.ads.h;
import com.vungle.mediation.VungleInterstitialAdapter;
/* compiled from: VungleRtbBannerAd.java */
/* loaded from: classes2.dex */
public class b implements MediationBannerAd, g {

    /* renamed from: a  reason: collision with root package name */
    private final MediationBannerAdConfiguration f41955a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> f41956b;

    /* renamed from: c  reason: collision with root package name */
    private MediationBannerAdCallback f41957c;

    /* renamed from: d  reason: collision with root package name */
    private e0 f41958d;

    /* renamed from: e  reason: collision with root package name */
    private RelativeLayout f41959e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.ads.mediation.vungle.b f41960f;

    /* compiled from: VungleRtbBannerAd.java */
    /* loaded from: classes2.dex */
    class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f41961a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f41962b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ AdSize f41963c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c0 f41964d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f41965e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f41966f;

        a(Context context, String str, AdSize adSize, c0 c0Var, String str2, String str3) {
            this.f41961a = context;
            this.f41962b = str;
            this.f41963c = adSize;
            this.f41964d = c0Var;
            this.f41965e = str2;
            this.f41966f = str3;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a(AdError adError) {
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            b.this.f41956b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b() {
            b.this.c(this.f41961a, this.f41962b, this.f41963c, this.f41964d, this.f41965e, this.f41966f);
        }
    }

    public b(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, com.google.ads.mediation.vungle.b bVar) {
        this.f41955a = mediationBannerAdConfiguration;
        this.f41956b = mediationAdLoadCallback;
        this.f41960f = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context, String str, AdSize adSize, c0 c0Var, String str2, String str3) {
        this.f41959e = new RelativeLayout(context);
        int heightInPixels = adSize.getHeightInPixels(context);
        if (heightInPixels <= 0) {
            heightInPixels = Math.round(c0Var.getHeight() * context.getResources().getDisplayMetrics().density);
        }
        this.f41959e.setLayoutParams(new RelativeLayout.LayoutParams(adSize.getWidthInPixels(context), heightInPixels));
        e0 b10 = this.f41960f.b(context, str, c0Var);
        this.f41958d = b10;
        b10.setAdListener(this);
        if (!TextUtils.isEmpty(str3)) {
            this.f41958d.getAdConfig().setWatermark(str3);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14, -1);
        layoutParams.addRule(15, -1);
        this.f41959e.addView(this.f41958d, layoutParams);
        this.f41958d.load(str2);
    }

    public void d() {
        Bundle serverParameters = this.f41955a.getServerParameters();
        String string = serverParameters.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding banner ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.e(VungleMediationAdapter.TAG, adError.getMessage());
            this.f41956b.onFailure(adError);
            return;
        }
        String string2 = serverParameters.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding banner ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.e(VungleMediationAdapter.TAG, adError2.getMessage());
            this.f41956b.onFailure(adError2);
            return;
        }
        Context context = this.f41955a.getContext();
        AdSize adSize = this.f41955a.getAdSize();
        com.google.ads.mediation.vungle.c.a().b(string, context, new a(context, string2, adSize, VungleInterstitialAdapter.getVungleBannerAdSizeFromGoogleAdSize(adSize, string2), this.f41955a.getBidResponse(), this.f41955a.getWatermark()));
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        return this.f41959e;
    }

    @Override // com.vungle.ads.g, com.vungle.ads.i
    public void onAdClicked(h hVar) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f41957c;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
            this.f41957c.onAdOpened();
        }
    }

    @Override // com.vungle.ads.g, com.vungle.ads.i
    public void onAdFailedToLoad(h hVar, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.f41956b.onFailure(adError);
    }

    @Override // com.vungle.ads.g, com.vungle.ads.i
    public void onAdFailedToPlay(h hVar, VungleError vungleError) {
        Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
    }

    @Override // com.vungle.ads.g, com.vungle.ads.i
    public void onAdImpression(h hVar) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f41957c;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    @Override // com.vungle.ads.g, com.vungle.ads.i
    public void onAdLeftApplication(h hVar) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f41957c;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdLeftApplication();
        }
    }

    @Override // com.vungle.ads.g, com.vungle.ads.i
    public void onAdLoaded(h hVar) {
        this.f41957c = this.f41956b.onSuccess(this);
    }

    @Override // com.vungle.ads.g, com.vungle.ads.i
    public void onAdEnd(h hVar) {
    }

    @Override // com.vungle.ads.g, com.vungle.ads.i
    public void onAdStart(h hVar) {
    }
}
