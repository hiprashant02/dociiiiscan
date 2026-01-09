package ca;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.b;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
/* compiled from: PangleAppOpenAd.java */
/* loaded from: classes2.dex */
public class a implements MediationAppOpenAd {

    /* renamed from: a  reason: collision with root package name */
    private final MediationAppOpenAdConfiguration f7982a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> f7983b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.b f7984c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.d f7985d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.a f7986e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.c f7987f;

    /* renamed from: g  reason: collision with root package name */
    private MediationAppOpenAdCallback f7988g;

    /* renamed from: h  reason: collision with root package name */
    private PAGAppOpenAd f7989h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PangleAppOpenAd.java */
    /* renamed from: ca.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0126a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7990a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f7991b;

        /* compiled from: PangleAppOpenAd.java */
        /* renamed from: ca.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0127a implements PAGAppOpenAdLoadListener {
            C0127a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: a */
            public void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
                a aVar = a.this;
                aVar.f7988g = (MediationAppOpenAdCallback) aVar.f7983b.onSuccess(a.this);
                a.this.f7989h = pAGAppOpenAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
            public void onError(int i10, String str) {
                AdError b10 = ba.a.b(i10, str);
                Log.w(PangleMediationAdapter.TAG, b10.toString());
                a.this.f7983b.onFailure(b10);
            }
        }

        C0126a(String str, String str2) {
            this.f7990a = str;
            this.f7991b = str2;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a(AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            a.this.f7983b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b() {
            PAGAppOpenRequest b10 = a.this.f7986e.b();
            b10.setAdString(this.f7990a);
            ba.b.a(b10, this.f7990a, a.this.f7982a);
            a.this.f7985d.e(this.f7991b, b10, new C0127a());
        }
    }

    /* compiled from: PangleAppOpenAd.java */
    /* loaded from: classes2.dex */
    class b implements PAGAppOpenAdInteractionListener {
        b() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (a.this.f7988g != null) {
                a.this.f7988g.reportAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (a.this.f7988g != null) {
                a.this.f7988g.onAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (a.this.f7988g != null) {
                a.this.f7988g.onAdOpened();
                a.this.f7988g.reportAdImpression();
            }
        }
    }

    public a(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, com.google.ads.mediation.pangle.b bVar, com.google.ads.mediation.pangle.d dVar, com.google.ads.mediation.pangle.a aVar, com.google.ads.mediation.pangle.c cVar) {
        this.f7982a = mediationAppOpenAdConfiguration;
        this.f7983b = mediationAdLoadCallback;
        this.f7984c = bVar;
        this.f7985d = dVar;
        this.f7986e = aVar;
        this.f7987f = cVar;
    }

    public void h() {
        this.f7987f.b(this.f7982a.taggedForChildDirectedTreatment());
        Bundle serverParameters = this.f7982a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError a10 = ba.a.a(101, "Failed to load app open ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, a10.toString());
            this.f7983b.onFailure(a10);
            return;
        }
        String bidResponse = this.f7982a.getBidResponse();
        this.f7984c.b(this.f7982a.getContext(), serverParameters.getString("appid"), new C0126a(bidResponse, string));
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(Context context) {
        this.f7989h.setAdInteractionListener(new b());
        if (context instanceof Activity) {
            this.f7989h.show((Activity) context);
        } else {
            this.f7989h.show(null);
        }
    }
}
