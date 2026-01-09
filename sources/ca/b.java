package ca;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.b;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PangleBannerAd.java */
/* loaded from: classes2.dex */
public class b implements MediationBannerAd, PAGBannerAdInteractionListener {

    /* renamed from: a  reason: collision with root package name */
    private final MediationBannerAdConfiguration f7995a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> f7996b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.b f7997c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.d f7998d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.a f7999e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.c f8000f;

    /* renamed from: g  reason: collision with root package name */
    private MediationBannerAdCallback f8001g;

    /* renamed from: h  reason: collision with root package name */
    FrameLayout f8002h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PangleBannerAd.java */
    /* loaded from: classes2.dex */
    public class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f8003a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8004b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f8005c;

        /* compiled from: PangleBannerAd.java */
        /* renamed from: ca.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0128a implements PAGBannerAdLoadListener {
            C0128a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: a */
            public void onAdLoaded(PAGBannerAd pAGBannerAd) {
                pAGBannerAd.setAdInteractionListener(b.this);
                b.this.f8002h.addView(pAGBannerAd.getBannerView());
                b bVar = b.this;
                bVar.f8001g = (MediationBannerAdCallback) bVar.f7996b.onSuccess(b.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
            public void onError(int i10, String str) {
                AdError b10 = ba.a.b(i10, str);
                Log.w(PangleMediationAdapter.TAG, b10.toString());
                b.this.f7996b.onFailure(b10);
            }
        }

        a(Context context, String str, String str2) {
            this.f8003a = context;
            this.f8004b = str;
            this.f8005c = str2;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a(AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            b.this.f7996b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b() {
            AdSize findClosestSize = MediationUtils.findClosestSize(this.f8003a, b.this.f7995a.getAdSize(), b.f());
            if (findClosestSize == null) {
                AdError a10 = ba.a.a(102, "Failed to request banner ad from Pangle. Invalid banner size.");
                Log.w(PangleMediationAdapter.TAG, a10.toString());
                b.this.f7996b.onFailure(a10);
                return;
            }
            b.this.f8002h = new FrameLayout(this.f8003a);
            PAGBannerRequest c10 = b.this.f7999e.c(new PAGBannerSize(findClosestSize.getWidth(), findClosestSize.getHeight()));
            c10.setAdString(this.f8004b);
            ba.b.a(c10, this.f8004b, b.this.f7995a);
            b.this.f7998d.f(this.f8005c, c10, new C0128a());
        }
    }

    public b(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, com.google.ads.mediation.pangle.b bVar, com.google.ads.mediation.pangle.d dVar, com.google.ads.mediation.pangle.a aVar, com.google.ads.mediation.pangle.c cVar) {
        this.f7995a = mediationBannerAdConfiguration;
        this.f7996b = mediationAdLoadCallback;
        this.f7997c = bVar;
        this.f7998d = dVar;
        this.f7999e = aVar;
        this.f8000f = cVar;
    }

    static List<AdSize> f() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new AdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50));
        arrayList.add(new AdSize(300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED));
        arrayList.add(new AdSize(728, 90));
        return arrayList;
    }

    public void g() {
        this.f8000f.b(this.f7995a.taggedForChildDirectedTreatment());
        Bundle serverParameters = this.f7995a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError a10 = ba.a.a(101, "Failed to load banner ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, a10.toString());
            this.f7996b.onFailure(a10);
            return;
        }
        String bidResponse = this.f7995a.getBidResponse();
        Context context = this.f7995a.getContext();
        this.f7997c.b(context, serverParameters.getString("appid"), new a(context, bidResponse, string));
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        return this.f8002h;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        MediationBannerAdCallback mediationBannerAdCallback = this.f8001g;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        MediationBannerAdCallback mediationBannerAdCallback = this.f8001g;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
    }
}
