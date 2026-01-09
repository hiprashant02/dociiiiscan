package ea;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.ads.mediation.vungle.c;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.vungle.ads.VungleError;
import com.vungle.ads.h;
import com.vungle.ads.y;
import com.vungle.ads.z;
/* compiled from: VungleRtbRewardedAd.java */
/* loaded from: classes2.dex */
public class e implements MediationRewardedAd, z {

    /* renamed from: a  reason: collision with root package name */
    private final MediationRewardedAdConfiguration f41991a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> f41992b;

    /* renamed from: c  reason: collision with root package name */
    private MediationRewardedAdCallback f41993c;

    /* renamed from: d  reason: collision with root package name */
    private y f41994d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.ads.mediation.vungle.b f41995e;

    /* compiled from: VungleRtbRewardedAd.java */
    /* loaded from: classes2.dex */
    class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f41996a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f41997b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.vungle.ads.b f41998c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f41999d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f42000e;

        a(Context context, String str, com.vungle.ads.b bVar, String str2, String str3) {
            this.f41996a = context;
            this.f41997b = str;
            this.f41998c = bVar;
            this.f41999d = str2;
            this.f42000e = str3;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a(AdError adError) {
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            e.this.f41992b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b() {
            e eVar = e.this;
            eVar.f41994d = eVar.f41995e.e(this.f41996a, this.f41997b, this.f41998c);
            e.this.f41994d.setAdListener(e.this);
            if (!TextUtils.isEmpty(this.f41999d)) {
                e.this.f41994d.setUserId(this.f41999d);
            }
            e.this.f41994d.load(this.f42000e);
        }
    }

    public e(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, com.google.ads.mediation.vungle.b bVar) {
        this.f41991a = mediationRewardedAdConfiguration;
        this.f41992b = mediationAdLoadCallback;
        this.f41995e = bVar;
    }

    public void e() {
        Bundle mediationExtras = this.f41991a.getMediationExtras();
        Bundle serverParameters = this.f41991a.getServerParameters();
        String string = mediationExtras.getString("userId");
        String string2 = serverParameters.getString("appid");
        if (TextUtils.isEmpty(string2)) {
            AdError adError = new AdError(101, "Failed to load bidding rewarded ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.f41992b.onFailure(adError);
            return;
        }
        String string3 = serverParameters.getString("placementID");
        if (TextUtils.isEmpty(string3)) {
            AdError adError2 = new AdError(101, "Failed to load bidding rewarded ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.f41992b.onFailure(adError2);
            return;
        }
        String bidResponse = this.f41991a.getBidResponse();
        com.vungle.ads.b a10 = this.f41995e.a();
        if (mediationExtras.containsKey("adOrientation")) {
            a10.setAdOrientation(mediationExtras.getInt("adOrientation", 2));
        }
        String watermark = this.f41991a.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            a10.setWatermark(watermark);
        }
        Context context = this.f41991a.getContext();
        com.google.ads.mediation.vungle.c.a().b(string2, context, new a(context, string3, a10, string, bidResponse));
    }

    @Override // com.vungle.ads.z, com.vungle.ads.n, com.vungle.ads.i
    public void onAdClicked(h hVar) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f41993c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdClicked();
        }
    }

    @Override // com.vungle.ads.z, com.vungle.ads.n, com.vungle.ads.i
    public void onAdEnd(h hVar) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f41993c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdClosed();
        }
    }

    @Override // com.vungle.ads.z, com.vungle.ads.n, com.vungle.ads.i
    public void onAdFailedToLoad(h hVar, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.f41992b.onFailure(adError);
    }

    @Override // com.vungle.ads.z, com.vungle.ads.n, com.vungle.ads.i
    public void onAdFailedToPlay(h hVar, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f41993c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adError);
        }
    }

    @Override // com.vungle.ads.z, com.vungle.ads.n, com.vungle.ads.i
    public void onAdImpression(h hVar) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f41993c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onVideoStart();
            this.f41993c.reportAdImpression();
        }
    }

    @Override // com.vungle.ads.z, com.vungle.ads.n, com.vungle.ads.i
    public void onAdLoaded(h hVar) {
        this.f41993c = this.f41992b.onSuccess(this);
    }

    @Override // com.vungle.ads.z
    public void onAdRewarded(h hVar) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f41993c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onVideoComplete();
            this.f41993c.onUserEarnedReward();
        }
    }

    @Override // com.vungle.ads.z, com.vungle.ads.n, com.vungle.ads.i
    public void onAdStart(h hVar) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f41993c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdOpened();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        y yVar = this.f41994d;
        if (yVar != null) {
            yVar.play(context);
        } else if (this.f41993c != null) {
            AdError adError = new AdError(107, "Failed to show bidding rewardedad from Liftoff Monetize.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.f41993c.onAdFailedToShow(adError);
        }
    }

    @Override // com.vungle.ads.z, com.vungle.ads.n, com.vungle.ads.i
    public void onAdLeftApplication(h hVar) {
    }
}
