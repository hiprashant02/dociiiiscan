package aa;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.google.ads.mediation.ironsource.IronSourceMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.banner.BannerAdLoader;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import com.unity3d.ironsourceads.banner.BannerAdViewListener;
/* compiled from: IronSourceRtbBannerAd.java */
/* loaded from: classes2.dex */
public class b implements MediationBannerAd, BannerAdLoaderListener, BannerAdViewListener {

    /* renamed from: a  reason: collision with root package name */
    private MediationBannerAdCallback f73a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f74b;

    /* renamed from: c  reason: collision with root package name */
    private final String f75c;

    /* renamed from: d  reason: collision with root package name */
    private final String f76d;

    /* renamed from: e  reason: collision with root package name */
    private final AdSize f77e;

    /* renamed from: f  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> f78f;

    /* renamed from: g  reason: collision with root package name */
    private final String f79g;

    /* renamed from: h  reason: collision with root package name */
    private FrameLayout f80h;

    public b(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        this.f75c = mediationBannerAdConfiguration.getServerParameters().getString("instanceId", "");
        this.f74b = mediationBannerAdConfiguration.getContext();
        this.f77e = mediationBannerAdConfiguration.getAdSize();
        this.f78f = mediationAdLoadCallback;
        this.f79g = mediationBannerAdConfiguration.getWatermark();
        this.f76d = mediationBannerAdConfiguration.getBidResponse();
    }

    public void a() {
        if (TextUtils.isEmpty(this.f75c)) {
            this.f78f.onFailure(a.a(101, "Missing or invalid instance ID."));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("google_watermark", this.f79g);
        Context context = this.f74b;
        BannerAdRequest build = new BannerAdRequest.Builder(context, this.f75c, this.f76d, a.d(context, this.f77e)).withExtraParams(bundle).build();
        this.f80h = new FrameLayout(this.f74b);
        BannerAdLoader.loadAd(build, this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        return this.f80h;
    }

    @Override // com.unity3d.ironsourceads.banner.BannerAdViewListener
    public void onBannerAdClicked(BannerAdView bannerAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f73a;
        if (mediationBannerAdCallback == null) {
            return;
        }
        mediationBannerAdCallback.onAdOpened();
        this.f73a.reportAdClicked();
    }

    @Override // com.unity3d.ironsourceads.banner.BannerAdLoaderListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        if (this.f78f == null) {
            return;
        }
        this.f78f.onFailure(new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), IronSourceMediationAdapter.IRONSOURCE_SDK_ERROR_DOMAIN));
    }

    @Override // com.unity3d.ironsourceads.banner.BannerAdLoaderListener
    public void onBannerAdLoaded(BannerAdView bannerAdView) {
        if (this.f80h != null && this.f78f != null) {
            bannerAdView.setListener(this);
            this.f80h.addView(bannerAdView);
            this.f73a = this.f78f.onSuccess(this);
        }
    }

    @Override // com.unity3d.ironsourceads.banner.BannerAdViewListener
    public void onBannerAdShown(BannerAdView bannerAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f73a;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }
}
