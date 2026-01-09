package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;
/* loaded from: classes4.dex */
public class R5 extends PublisherCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<InMobiInterstitial> f21928a;

    public R5(InMobiInterstitial interstitial) {
        kotlin.jvm.internal.r.g(interstitial, "interstitial");
        this.f21928a = new WeakReference<>(interstitial);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public byte getType() {
        return (byte) 1;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdClicked(Map<Object, ? extends Object> params) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(params, "params");
        InMobiInterstitial inMobiInterstitial = this.f21928a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a(inMobiInterstitial, params);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDismissed() {
        L5 mPubListener$media_release;
        InMobiInterstitial ad2 = this.f21928a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            ((M5) mPubListener$media_release).f21707a.onAdDismissed(ad2);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayFailed() {
        L5 mPubListener$media_release;
        InMobiInterstitial ad2 = this.f21928a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            ((M5) mPubListener$media_release).f21707a.onAdDisplayFailed(ad2);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayed(AdMetaInfo info) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(info, "info");
        InMobiInterstitial ad2 = this.f21928a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            kotlin.jvm.internal.r.g(info, "info");
            ((M5) mPubListener$media_release).f21707a.onAdDisplayed(ad2, info);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchFailed(InMobiAdRequestStatus status) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(status, "status");
        InMobiInterstitial ad2 = this.f21928a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            kotlin.jvm.internal.r.g(status, "status");
            ((M5) mPubListener$media_release).f21707a.onAdFetchFailed(ad2, status);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchSuccessful(AdMetaInfo info) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(info, "info");
        InMobiInterstitial inMobiInterstitial = this.f21928a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a(inMobiInterstitial, info);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdImpression(C1064rc c1064rc) {
        L5 l52;
        InMobiInterstitial inMobiInterstitial = this.f21928a.get();
        if (inMobiInterstitial != null) {
            l52 = inMobiInterstitial.getMPubListener$media_release();
        } else {
            l52 = null;
        }
        if (l52 == null) {
            if (c1064rc != null) {
                c1064rc.c();
                return;
            }
            return;
        }
        l52.a(inMobiInterstitial);
        if (c1064rc != null) {
            c1064rc.d();
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadFailed(InMobiAdRequestStatus status) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(status, "status");
        InMobiInterstitial inMobiInterstitial = this.f21928a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a(inMobiInterstitial, status);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadSucceeded(AdMetaInfo info) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(info, "info");
        InMobiInterstitial inMobiInterstitial = this.f21928a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.b(inMobiInterstitial, info);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdWillDisplay() {
        L5 mPubListener$media_release;
        InMobiInterstitial ad2 = this.f21928a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            ((M5) mPubListener$media_release).f21707a.onAdWillDisplay(ad2);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onImraidLog(String log) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(log, "log");
        InMobiInterstitial inMobiInterstitial = this.f21928a.get();
        if (inMobiInterstitial == null || (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.a(inMobiInterstitial, log);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreated(byte[] request) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(request, "request");
        InMobiInterstitial inMobiInterstitial = this.f21928a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).f21707a.onRequestPayloadCreated(request);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreationFailed(InMobiAdRequestStatus status) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(status, "reason");
        InMobiInterstitial inMobiInterstitial = this.f21928a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(status, "status");
            ((M5) mPubListener$media_release).f21707a.onRequestPayloadCreationFailed(status);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRewardsUnlocked(Map<Object, ? extends Object> rewards) {
        L5 mPubListener$media_release;
        kotlin.jvm.internal.r.g(rewards, "rewards");
        InMobiInterstitial ad2 = this.f21928a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            kotlin.jvm.internal.r.g(rewards, "rewards");
            ((M5) mPubListener$media_release).f21707a.onRewardsUnlocked(ad2, rewards);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onUserLeftApplication() {
        L5 mPubListener$media_release;
        InMobiInterstitial ad2 = this.f21928a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            ((M5) mPubListener$media_release).f21707a.onUserLeftApplication(ad2);
        }
    }
}
