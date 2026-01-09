package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;
/* loaded from: classes4.dex */
public class M1 extends PublisherCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<InMobiBanner> f21696a;

    public M1(InMobiBanner banner) {
        kotlin.jvm.internal.r.g(banner, "banner");
        this.f21696a = new WeakReference<>(banner);
    }

    public final WeakReference<InMobiBanner> a() {
        return this.f21696a;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public byte getType() {
        return (byte) 1;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdClicked(Map<Object, ? extends Object> params) {
        F1 mPubListener$media_release;
        kotlin.jvm.internal.r.g(params, "params");
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a(inMobiBanner, params);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDismissed() {
        InMobiBanner ad2 = this.f21696a.get();
        if (ad2 == null) {
            return;
        }
        F1 mPubListener$media_release = ad2.getMPubListener$media_release();
        if (mPubListener$media_release != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            ((G1) mPubListener$media_release).f21510a.onAdDismissed(ad2);
        }
        ad2.scheduleRefresh$media_release();
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayed(AdMetaInfo info) {
        F1 mPubListener$media_release;
        kotlin.jvm.internal.r.g(info, "info");
        InMobiBanner ad2 = this.f21696a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            ((G1) mPubListener$media_release).f21510a.onAdDisplayed(ad2);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchFailed(InMobiAdRequestStatus status) {
        F1 mPubListener$media_release;
        kotlin.jvm.internal.r.g(status, "status");
        InMobiBanner ad2 = this.f21696a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            kotlin.jvm.internal.r.g(status, "status");
            ((G1) mPubListener$media_release).f21510a.onAdFetchFailed(ad2, status);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchSuccessful(AdMetaInfo info) {
        F1 mPubListener$media_release;
        kotlin.jvm.internal.r.g(info, "info");
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a(inMobiBanner, info);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdImpression(C1064rc c1064rc) {
        F1 f12;
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner != null) {
            f12 = inMobiBanner.getMPubListener$media_release();
        } else {
            f12 = null;
        }
        if (f12 == null) {
            if (c1064rc != null) {
                c1064rc.c();
                return;
            }
            return;
        }
        f12.a(inMobiBanner);
        if (c1064rc != null) {
            c1064rc.d();
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadFailed(InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(status, "status");
        kotlin.jvm.internal.r.f(M1.class.getSimpleName(), "getSimpleName(...)");
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner == null) {
            return;
        }
        F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
        if (mPubListener$media_release != null) {
            mPubListener$media_release.a(inMobiBanner, status);
        }
        inMobiBanner.scheduleRefresh$media_release();
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadSucceeded(AdMetaInfo info) {
        P1 mAdManager$media_release;
        kotlin.jvm.internal.r.g(info, "info");
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner != null && (mAdManager$media_release = inMobiBanner.getMAdManager$media_release()) != null) {
            if (!mAdManager$media_release.B() && mAdManager$media_release.x()) {
                inMobiBanner.swapAdUnitsAndDisplayAd$media_release();
                F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
                if (mPubListener$media_release != null) {
                    mPubListener$media_release.b(inMobiBanner, info);
                }
                inMobiBanner.scheduleRefresh$media_release();
            } else if (mAdManager$media_release.B()) {
                Q0 j10 = mAdManager$media_release.j();
                if (j10 != null) {
                    j10.b((short) 2173);
                }
            } else {
                Q0 j11 = mAdManager$media_release.j();
                if (j11 != null) {
                    j11.b((short) 2174);
                }
            }
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAudioStatusChanged(B1 item) {
        AudioStatus audioStatus;
        kotlin.jvm.internal.r.g(item, "audioStatusInternal");
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner == null) {
            return;
        }
        inMobiBanner.setAudioStatusInternal$media_release(item);
        AudioListener mAudioListener$media_release = inMobiBanner.getMAudioListener$media_release();
        if (mAudioListener$media_release != null) {
            B1.f21315b.getClass();
            kotlin.jvm.internal.r.g(item, "item");
            int ordinal = item.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    audioStatus = AudioStatus.COMPLETED;
                } else {
                    audioStatus = AudioStatus.PAUSED;
                }
            } else {
                audioStatus = AudioStatus.PLAYING;
            }
            mAudioListener$media_release.onAudioStatusChanged(inMobiBanner, audioStatus);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onImraidLog(String log) {
        F1 mPubListener$media_release;
        kotlin.jvm.internal.r.g(log, "log");
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.a(inMobiBanner, log);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreated(byte[] request) {
        F1 mPubListener$media_release;
        kotlin.jvm.internal.r.g(request, "request");
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            ((G1) mPubListener$media_release).f21510a.onRequestPayloadCreated(request);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreationFailed(InMobiAdRequestStatus status) {
        F1 mPubListener$media_release;
        kotlin.jvm.internal.r.g(status, "reason");
        InMobiBanner inMobiBanner = this.f21696a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(status, "status");
            ((G1) mPubListener$media_release).f21510a.onRequestPayloadCreationFailed(status);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRewardsUnlocked(Map<Object, ? extends Object> rewards) {
        F1 mPubListener$media_release;
        kotlin.jvm.internal.r.g(rewards, "rewards");
        InMobiBanner ad2 = this.f21696a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            kotlin.jvm.internal.r.g(rewards, "rewards");
            ((G1) mPubListener$media_release).f21510a.onRewardsUnlocked(ad2, rewards);
        }
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onUserLeftApplication() {
        F1 mPubListener$media_release;
        InMobiBanner ad2 = this.f21696a.get();
        if (ad2 != null && (mPubListener$media_release = ad2.getMPubListener$media_release()) != null) {
            kotlin.jvm.internal.r.g(ad2, "ad");
            ((G1) mPubListener$media_release).f21510a.onUserLeftApplication(ad2);
        }
    }

    public final void a(WeakReference<InMobiBanner> weakReference) {
        kotlin.jvm.internal.r.g(weakReference, "<set-?>");
        this.f21696a = weakReference;
    }
}
