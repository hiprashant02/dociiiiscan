package ca;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.b;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
/* compiled from: PangleInterstitialAd.java */
/* loaded from: classes2.dex */
public class c implements MediationInterstitialAd {

    /* renamed from: a  reason: collision with root package name */
    private final MediationInterstitialAdConfiguration f8008a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> f8009b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.b f8010c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.d f8011d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.a f8012e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.c f8013f;

    /* renamed from: g  reason: collision with root package name */
    private MediationInterstitialAdCallback f8014g;

    /* renamed from: h  reason: collision with root package name */
    private PAGInterstitialAd f8015h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PangleInterstitialAd.java */
    /* loaded from: classes2.dex */
    public class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8016a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8017b;

        /* compiled from: PangleInterstitialAd.java */
        /* renamed from: ca.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0129a implements PAGInterstitialAdLoadListener {
            C0129a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: a */
            public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
                c cVar = c.this;
                cVar.f8014g = (MediationInterstitialAdCallback) cVar.f8009b.onSuccess(c.this);
                c.this.f8015h = pAGInterstitialAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
            public void onError(int i10, String str) {
                AdError b10 = ba.a.b(i10, str);
                Log.w(PangleMediationAdapter.TAG, b10.toString());
                c.this.f8009b.onFailure(b10);
            }
        }

        a(String str, String str2) {
            this.f8016a = str;
            this.f8017b = str2;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a(AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            c.this.f8009b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b() {
            PAGInterstitialRequest d10 = c.this.f8012e.d();
            d10.setAdString(this.f8016a);
            ba.b.a(d10, this.f8016a, c.this.f8008a);
            c.this.f8011d.g(this.f8017b, d10, new C0129a());
        }
    }

    /* compiled from: PangleInterstitialAd.java */
    /* loaded from: classes2.dex */
    class b implements PAGInterstitialAdInteractionListener {
        b() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (c.this.f8014g != null) {
                c.this.f8014g.reportAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (c.this.f8014g != null) {
                c.this.f8014g.onAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (c.this.f8014g != null) {
                c.this.f8014g.onAdOpened();
                c.this.f8014g.reportAdImpression();
            }
        }
    }

    public c(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, com.google.ads.mediation.pangle.b bVar, com.google.ads.mediation.pangle.d dVar, com.google.ads.mediation.pangle.a aVar, com.google.ads.mediation.pangle.c cVar) {
        this.f8008a = mediationInterstitialAdConfiguration;
        this.f8009b = mediationAdLoadCallback;
        this.f8010c = bVar;
        this.f8011d = dVar;
        this.f8012e = aVar;
        this.f8013f = cVar;
    }

    public void h() {
        this.f8013f.b(this.f8008a.taggedForChildDirectedTreatment());
        Bundle serverParameters = this.f8008a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError a10 = ba.a.a(101, "Failed to load interstitial ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, a10.toString());
            this.f8009b.onFailure(a10);
            return;
        }
        String bidResponse = this.f8008a.getBidResponse();
        this.f8010c.b(this.f8008a.getContext(), serverParameters.getString("appid"), new a(bidResponse, string));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        this.f8015h.setAdInteractionListener(new b());
        if (context instanceof Activity) {
            this.f8015h.show((Activity) context);
        } else {
            this.f8015h.show(null);
        }
    }
}
