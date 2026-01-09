package ca;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.b;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PangleNativeAd.java */
/* loaded from: classes2.dex */
public class d extends UnifiedNativeAdMapper {

    /* renamed from: a  reason: collision with root package name */
    private final MediationNativeAdConfiguration f8021a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> f8022b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.b f8023c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.d f8024d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.a f8025e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.c f8026f;

    /* renamed from: g  reason: collision with root package name */
    private MediationNativeAdCallback f8027g;

    /* renamed from: h  reason: collision with root package name */
    private PAGNativeAd f8028h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PangleNativeAd.java */
    /* loaded from: classes2.dex */
    public class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8029a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8030b;

        /* compiled from: PangleNativeAd.java */
        /* renamed from: ca.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0130a implements PAGNativeAdLoadListener {
            C0130a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: a */
            public void onAdLoaded(PAGNativeAd pAGNativeAd) {
                d.this.i(pAGNativeAd);
                d dVar = d.this;
                dVar.f8027g = (MediationNativeAdCallback) dVar.f8022b.onSuccess(d.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
            public void onError(int i10, String str) {
                AdError b10 = ba.a.b(i10, str);
                Log.w(PangleMediationAdapter.TAG, b10.toString());
                d.this.f8022b.onFailure(b10);
            }
        }

        a(String str, String str2) {
            this.f8029a = str;
            this.f8030b = str2;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a(AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            d.this.f8022b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b() {
            PAGNativeRequest e10 = d.this.f8025e.e();
            e10.setAdString(this.f8029a);
            ba.b.a(e10, this.f8029a, d.this.f8021a);
            d.this.f8024d.h(this.f8030b, e10, new C0130a());
        }
    }

    /* compiled from: PangleNativeAd.java */
    /* loaded from: classes2.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.f8028h.showPrivacyActivity();
        }
    }

    /* compiled from: PangleNativeAd.java */
    /* renamed from: ca.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0131d extends NativeAd.Image {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable f8035a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f8036b;

        /* renamed from: c  reason: collision with root package name */
        private final double f8037c;

        /* synthetic */ C0131d(d dVar, Drawable drawable, Uri uri, double d10, a aVar) {
            this(drawable, uri, d10);
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Drawable getDrawable() {
            return this.f8035a;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return this.f8037c;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Uri getUri() {
            return this.f8036b;
        }

        private C0131d(Drawable drawable, Uri uri, double d10) {
            this.f8035a = drawable;
            this.f8036b = uri;
            this.f8037c = d10;
        }
    }

    public d(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, com.google.ads.mediation.pangle.b bVar, com.google.ads.mediation.pangle.d dVar, com.google.ads.mediation.pangle.a aVar, com.google.ads.mediation.pangle.c cVar) {
        this.f8021a = mediationNativeAdConfiguration;
        this.f8022b = mediationAdLoadCallback;
        this.f8023c = bVar;
        this.f8024d = dVar;
        this.f8025e = aVar;
        this.f8026f = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(PAGNativeAd pAGNativeAd) {
        this.f8028h = pAGNativeAd;
        PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
        setHeadline(nativeAdData.getTitle());
        setBody(nativeAdData.getDescription());
        setCallToAction(nativeAdData.getButtonText());
        if (nativeAdData.getIcon() != null) {
            setIcon(new C0131d(this, null, Uri.parse(nativeAdData.getIcon().getImageUrl()), 1.0d, null));
        }
        setOverrideClickHandling(true);
        setMediaView(nativeAdData.getMediaView());
        setAdChoicesContent(nativeAdData.getAdLogoView());
    }

    public void j() {
        this.f8026f.b(this.f8021a.taggedForChildDirectedTreatment());
        Bundle serverParameters = this.f8021a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError a10 = ba.a.a(101, "Failed to load native ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, a10.toString());
            this.f8022b.onFailure(a10);
            return;
        }
        String bidResponse = this.f8021a.getBidResponse();
        this.f8023c.b(this.f8021a.getContext(), serverParameters.getString("appid"), new a(bidResponse, string));
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(View view, Map<String, View> map, Map<String, View> map2) {
        HashMap hashMap = new HashMap(map);
        hashMap.remove("3011");
        hashMap.remove("3012");
        View view2 = (View) hashMap.get("3002");
        ArrayList arrayList = new ArrayList();
        if (view2 != null) {
            arrayList.add(view2);
        }
        this.f8028h.registerViewForInteraction((ViewGroup) view, new ArrayList(hashMap.values()), arrayList, (View) null, new b());
        getAdChoicesContent().setOnClickListener(new c());
    }

    /* compiled from: PangleNativeAd.java */
    /* loaded from: classes2.dex */
    class b implements PAGNativeAdInteractionListener {
        b() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (d.this.f8027g != null) {
                d.this.f8027g.reportAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (d.this.f8027g != null) {
                d.this.f8027g.reportAdImpression();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
        }
    }
}
