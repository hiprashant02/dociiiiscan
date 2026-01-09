package x9;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.e;
import com.google.ads.mediation.inmobi.f;
import com.google.ads.mediation.inmobi.h;
import com.google.ads.mediation.inmobi.k;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.util.Map;
/* compiled from: InMobiBannerAd.java */
/* loaded from: classes2.dex */
public abstract class a extends BannerAdEventListener implements MediationBannerAd {

    /* renamed from: a  reason: collision with root package name */
    protected final MediationBannerAdConfiguration f54657a;

    /* renamed from: b  reason: collision with root package name */
    protected final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> f54658b;

    /* renamed from: c  reason: collision with root package name */
    private MediationBannerAdCallback f54659c;

    /* renamed from: d  reason: collision with root package name */
    private com.google.ads.mediation.inmobi.d f54660d;

    /* renamed from: e  reason: collision with root package name */
    private k f54661e;

    /* renamed from: f  reason: collision with root package name */
    private com.google.ads.mediation.inmobi.c f54662f;

    /* compiled from: InMobiBannerAd.java */
    /* renamed from: x9.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0745a implements k.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f54663a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f54664b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ AdSize f54665c;

        C0745a(Context context, long j10, AdSize adSize) {
            this.f54663a = context;
            this.f54664b = j10;
            this.f54665c = adSize;
        }

        @Override // com.google.ads.mediation.inmobi.k.a
        public void a(AdError adError) {
            Log.w(InMobiMediationAdapter.TAG, adError.toString());
            a.this.f54658b.onFailure(adError);
        }

        @Override // com.google.ads.mediation.inmobi.k.a
        public void b() {
            a.this.b(this.f54663a, this.f54664b, this.f54665c);
        }
    }

    public a(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, k kVar, com.google.ads.mediation.inmobi.c cVar) {
        this.f54657a = mediationBannerAdConfiguration;
        this.f54658b = mediationAdLoadCallback;
        this.f54661e = kVar;
        this.f54662f = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, long j10, AdSize adSize) {
        e.i();
        e.a(this.f54657a.getMediationExtras());
        f b10 = this.f54662f.b(context, Long.valueOf(j10));
        b10.e(Boolean.FALSE);
        b10.d(InMobiBanner.AnimationType.ANIMATION_OFF);
        b10.i(this);
        String watermark = this.f54657a.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            b10.j(new WatermarkData(watermark, 0.3f));
        }
        com.google.ads.mediation.inmobi.d a10 = this.f54662f.a(context);
        this.f54660d = a10;
        a10.c(new FrameLayout.LayoutParams(adSize.getWidthInPixels(context), adSize.getHeightInPixels(context)));
        b10.h(new LinearLayout.LayoutParams(adSize.getWidthInPixels(context), adSize.getHeightInPixels(context)));
        this.f54660d.a(b10);
        c(b10);
    }

    protected abstract void c(f fVar);

    public void d() {
        Context context = this.f54657a.getContext();
        AdSize b10 = e.b(context, this.f54657a.getAdSize());
        if (b10 == null) {
            AdError a10 = h.a(102, String.format("The requested banner size: %s is not supported by InMobi SDK.", this.f54657a.getAdSize()));
            Log.e(InMobiMediationAdapter.TAG, a10.toString());
            this.f54658b.onFailure(a10);
            return;
        }
        Bundle serverParameters = this.f54657a.getServerParameters();
        String string = serverParameters.getString("accountid");
        long g10 = e.g(serverParameters);
        AdError k10 = e.k(string, g10);
        if (k10 != null) {
            this.f54658b.onFailure(k10);
        } else {
            this.f54661e.b(context, string, new C0745a(context, g10, b10));
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    /* renamed from: e */
    public void onAdClicked(InMobiBanner inMobiBanner, Map<Object, Object> map) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f54659c;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    /* renamed from: f */
    public void onAdImpression(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f54659c;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    /* renamed from: g */
    public void onAdLoadFailed(InMobiBanner inMobiBanner, InMobiAdRequestStatus inMobiAdRequestStatus) {
        AdError b10 = h.b(e.f(inMobiAdRequestStatus), inMobiAdRequestStatus.getMessage());
        Log.w(InMobiMediationAdapter.TAG, b10.toString());
        this.f54658b.onFailure(b10);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        return this.f54660d.b();
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    /* renamed from: h */
    public void onAdLoadSucceeded(InMobiBanner inMobiBanner, AdMetaInfo adMetaInfo) {
        this.f54659c = this.f54658b.onSuccess(this);
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onAdDismissed(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f54659c;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdClosed();
        }
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onAdDisplayed(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f54659c;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onUserLeftApplication(InMobiBanner inMobiBanner) {
        this.f54659c.onAdLeftApplication();
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onRewardsUnlocked(InMobiBanner inMobiBanner, Map<Object, Object> map) {
    }
}
