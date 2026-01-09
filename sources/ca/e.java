package ca;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.b;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
/* compiled from: PangleRewardedAd.java */
/* loaded from: classes2.dex */
public class e implements MediationRewardedAd {

    /* renamed from: a  reason: collision with root package name */
    private final MediationRewardedAdConfiguration f8039a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> f8040b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.b f8041c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.d f8042d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.a f8043e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.c f8044f;

    /* renamed from: g  reason: collision with root package name */
    private MediationRewardedAdCallback f8045g;

    /* renamed from: h  reason: collision with root package name */
    private PAGRewardedAd f8046h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PangleRewardedAd.java */
    /* loaded from: classes2.dex */
    public class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8047a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8048b;

        /* compiled from: PangleRewardedAd.java */
        /* renamed from: ca.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0132a implements PAGRewardedAdLoadListener {
            C0132a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: a */
            public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
                e eVar = e.this;
                eVar.f8045g = (MediationRewardedAdCallback) eVar.f8040b.onSuccess(e.this);
                e.this.f8046h = pAGRewardedAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
            public void onError(int i10, String str) {
                AdError b10 = ba.a.b(i10, str);
                Log.w(PangleMediationAdapter.TAG, b10.toString());
                e.this.f8040b.onFailure(b10);
            }
        }

        a(String str, String str2) {
            this.f8047a = str;
            this.f8048b = str2;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a(AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            e.this.f8040b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b() {
            PAGRewardedRequest f10 = e.this.f8043e.f();
            f10.setAdString(this.f8047a);
            ba.b.a(f10, this.f8047a, e.this.f8039a);
            e.this.f8042d.i(this.f8048b, f10, new C0132a());
        }
    }

    /* compiled from: PangleRewardedAd.java */
    /* loaded from: classes2.dex */
    class b implements PAGRewardedAdInteractionListener {
        b() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (e.this.f8045g != null) {
                e.this.f8045g.reportAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (e.this.f8045g != null) {
                e.this.f8045g.onAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (e.this.f8045g != null) {
                e.this.f8045g.onAdOpened();
                e.this.f8045g.reportAdImpression();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
        public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
            if (e.this.f8045g != null) {
                e.this.f8045g.onUserEarnedReward();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
        public void onUserEarnedRewardFail(int i10, String str) {
            Log.d(PangleMediationAdapter.TAG, ba.a.b(i10, String.format("Failed to reward user: %s", str)).toString());
        }
    }

    public e(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, com.google.ads.mediation.pangle.b bVar, com.google.ads.mediation.pangle.d dVar, com.google.ads.mediation.pangle.a aVar, com.google.ads.mediation.pangle.c cVar) {
        this.f8039a = mediationRewardedAdConfiguration;
        this.f8040b = mediationAdLoadCallback;
        this.f8041c = bVar;
        this.f8042d = dVar;
        this.f8043e = aVar;
        this.f8044f = cVar;
    }

    public void h() {
        this.f8044f.b(this.f8039a.taggedForChildDirectedTreatment());
        Bundle serverParameters = this.f8039a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError a10 = ba.a.a(101, "Failed to load rewarded ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, a10.toString());
            this.f8040b.onFailure(a10);
            return;
        }
        String bidResponse = this.f8039a.getBidResponse();
        this.f8041c.b(this.f8039a.getContext(), serverParameters.getString("appid"), new a(bidResponse, string));
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        this.f8046h.setAdInteractionListener(new b());
        if (context instanceof Activity) {
            this.f8046h.show((Activity) context);
        } else {
            this.f8046h.show(null);
        }
    }
}
