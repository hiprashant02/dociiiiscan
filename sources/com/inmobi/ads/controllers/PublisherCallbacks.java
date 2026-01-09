package com.inmobi.ads.controllers;

import androidx.annotation.Keep;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.B1;
import com.inmobi.media.C0824ba;
import com.inmobi.media.C1064rc;
import java.util.Map;
import kotlin.jvm.internal.r;
@Keep
/* loaded from: classes2.dex */
public abstract class PublisherCallbacks {
    public static final C0824ba Companion = new C0824ba();
    public static final byte NORMAL_FLOW = 0;
    public static final byte PRELOAD_FLOW = 1;

    public abstract byte getType();

    public abstract void onAdClicked(Map<Object, ? extends Object> map);

    public abstract void onAdDismissed();

    public abstract void onAdDisplayed(AdMetaInfo adMetaInfo);

    public abstract void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus);

    public void onAdFetchSuccessful(AdMetaInfo info) {
        r.g(info, "info");
    }

    public abstract void onAdLoadFailed(InMobiAdRequestStatus inMobiAdRequestStatus);

    public abstract void onAdLoadSucceeded(AdMetaInfo adMetaInfo);

    public void onAudioStatusChanged(B1 audioStatusInternal) {
        r.g(audioStatusInternal, "audioStatusInternal");
    }

    public void onImraidLog(String log) {
        r.g(log, "log");
    }

    public abstract void onRequestPayloadCreated(byte[] bArr);

    public abstract void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus);

    public void onRewardsUnlocked(Map<Object, ? extends Object> rewards) {
        r.g(rewards, "rewards");
    }

    public abstract void onUserLeftApplication();

    public void onAdDisplayFailed() {
    }

    public void onAdImpressed() {
    }

    public void onAdWillDisplay() {
    }

    public void onVideoCompleted() {
    }

    public void onVideoSkipped() {
    }

    public void onAdImpression(C1064rc c1064rc) {
    }

    public void onAudioStateChanged(boolean z10) {
    }
}
