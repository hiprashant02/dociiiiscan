package ea;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.ads.mediation.vungle.c;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.vungle.ads.VungleError;
import com.vungle.ads.h;
import com.vungle.ads.u;
import com.vungle.ads.v;
import java.util.ArrayList;
import java.util.Map;
/* compiled from: VungleRtbNativeAd.java */
/* loaded from: classes2.dex */
public class d extends UnifiedNativeAdMapper implements v {

    /* renamed from: a  reason: collision with root package name */
    private final MediationNativeAdConfiguration f41978a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> f41979b;

    /* renamed from: c  reason: collision with root package name */
    private MediationNativeAdCallback f41980c;

    /* renamed from: d  reason: collision with root package name */
    private u f41981d;

    /* renamed from: e  reason: collision with root package name */
    private com.vungle.ads.internal.ui.view.c f41982e;

    /* renamed from: f  reason: collision with root package name */
    private String f41983f;

    /* renamed from: g  reason: collision with root package name */
    private final com.google.ads.mediation.vungle.b f41984g;

    /* compiled from: VungleRtbNativeAd.java */
    /* loaded from: classes2.dex */
    class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f41985a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f41986b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f41987c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f41988d;

        a(Context context, String str, int i10, String str2) {
            this.f41985a = context;
            this.f41986b = str;
            this.f41987c = i10;
            this.f41988d = str2;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a(AdError adError) {
            Log.d(VungleMediationAdapter.TAG, adError.toString());
            d.this.f41979b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b() {
            d dVar = d.this;
            dVar.f41981d = dVar.f41984g.d(this.f41985a, this.f41986b);
            d.this.f41981d.setAdOptionsPosition(this.f41987c);
            d.this.f41981d.setAdListener(d.this);
            d.this.f41982e = new com.vungle.ads.internal.ui.view.c(this.f41985a);
            if (!TextUtils.isEmpty(this.f41988d)) {
                d.this.f41981d.getAdConfig().setWatermark(this.f41988d);
            }
            d.this.f41981d.load(d.this.f41983f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VungleRtbNativeAd.java */
    /* loaded from: classes2.dex */
    public static class b extends NativeAd.Image {

        /* renamed from: a  reason: collision with root package name */
        private Uri f41990a;

        public b(Uri uri) {
            this.f41990a = uri;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Drawable getDrawable() {
            return null;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return 1.0d;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Uri getUri() {
            return this.f41990a;
        }
    }

    public d(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, com.google.ads.mediation.vungle.b bVar) {
        this.f41978a = mediationNativeAdConfiguration;
        this.f41979b = mediationAdLoadCallback;
        this.f41984g = bVar;
    }

    private void g() {
        setHeadline(this.f41981d.getAdTitle());
        setBody(this.f41981d.getAdBodyText());
        setCallToAction(this.f41981d.getAdCallToActionText());
        Double adStarRating = this.f41981d.getAdStarRating();
        if (adStarRating != null) {
            setStarRating(adStarRating);
        }
        setAdvertiser(this.f41981d.getAdSponsoredText());
        setMediaView(this.f41982e);
        String appIcon = this.f41981d.getAppIcon();
        if (!TextUtils.isEmpty(appIcon) && appIcon.startsWith(com.vungle.ads.internal.model.a.FILE_SCHEME)) {
            setIcon(new b(Uri.parse(appIcon)));
        }
        if (TextUtils.isEmpty(this.f41983f)) {
            setOverrideImpressionRecording(true);
        }
        setOverrideClickHandling(true);
    }

    public void h() {
        int i10;
        int i11;
        Bundle serverParameters = this.f41978a.getServerParameters();
        NativeAdOptions nativeAdOptions = this.f41978a.getNativeAdOptions();
        Context context = this.f41978a.getContext();
        String string = serverParameters.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or invalid app ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError.toString());
            this.f41979b.onFailure(adError);
            return;
        }
        String string2 = serverParameters.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or Invalid placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError2.toString());
            this.f41979b.onFailure(adError2);
            return;
        }
        this.f41983f = this.f41978a.getBidResponse();
        int adChoicesPlacement = nativeAdOptions.getAdChoicesPlacement();
        if (adChoicesPlacement != 0) {
            if (adChoicesPlacement != 2) {
                if (adChoicesPlacement != 3) {
                    i10 = 1;
                } else {
                    i11 = 2;
                }
            } else {
                i11 = 3;
            }
            com.google.ads.mediation.vungle.c.a().b(string, context, new a(context, string2, i11, this.f41978a.getWatermark()));
        }
        i10 = 0;
        i11 = i10;
        com.google.ads.mediation.vungle.c.a().b(string, context, new a(context, string2, i11, this.f41978a.getWatermark()));
    }

    @Override // com.vungle.ads.v, com.vungle.ads.i
    public void onAdClicked(h hVar) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f41980c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.f41980c.onAdOpened();
        }
    }

    @Override // com.vungle.ads.v, com.vungle.ads.i
    public void onAdFailedToLoad(h hVar, VungleError vungleError) {
        this.f41979b.onFailure(VungleMediationAdapter.getAdError(vungleError));
    }

    @Override // com.vungle.ads.v, com.vungle.ads.i
    public void onAdFailedToPlay(h hVar, VungleError vungleError) {
        Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
    }

    @Override // com.vungle.ads.v, com.vungle.ads.i
    public void onAdImpression(h hVar) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f41980c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    @Override // com.vungle.ads.v, com.vungle.ads.i
    public void onAdLeftApplication(h hVar) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f41980c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdLeftApplication();
        }
    }

    @Override // com.vungle.ads.v, com.vungle.ads.i
    public void onAdLoaded(h hVar) {
        g();
        this.f41980c = this.f41979b.onSuccess(this);
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(View view, Map<String, View> map, Map<String, View> map2) {
        super.trackViews(view, map, map2);
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "trackViews()");
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        u uVar = this.f41981d;
        if (uVar != null && uVar.canPlayAd().booleanValue()) {
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            if (!(childAt instanceof FrameLayout)) {
                Log.d(str, "Vungle requires a FrameLayout to render the native ad.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            ImageView imageView = null;
            KeyEvent.Callback callback = null;
            for (Map.Entry<String, View> entry : map.entrySet()) {
                arrayList.add(entry.getValue());
                if (entry.getKey().equals("3003")) {
                    callback = (View) entry.getValue();
                }
            }
            if (callback instanceof ImageView) {
                imageView = (ImageView) callback;
            } else {
                Log.d(VungleMediationAdapter.TAG, "The view to display a Vungle native icon image is not a type of ImageView, so it can't be registered for click events.");
            }
            this.f41981d.registerViewForInteraction((FrameLayout) childAt, this.f41982e, imageView, arrayList);
        }
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void untrackView(View view) {
        super.untrackView(view);
        Log.d(VungleMediationAdapter.TAG, "untrackView()");
        u uVar = this.f41981d;
        if (uVar == null) {
            return;
        }
        uVar.unregisterView();
    }

    @Override // com.vungle.ads.v, com.vungle.ads.i
    public void onAdEnd(h hVar) {
    }

    @Override // com.vungle.ads.v, com.vungle.ads.i
    public void onAdStart(h hVar) {
    }
}
