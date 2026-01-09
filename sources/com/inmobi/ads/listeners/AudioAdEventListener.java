package com.inmobi.ads.listeners;

import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import java.util.Map;
import kotlin.jvm.internal.r;
/* loaded from: classes2.dex */
public abstract class AudioAdEventListener extends AdEventListener<InMobiAudio> {
    public void onAdDismissed(InMobiAudio ad2) {
        r.g(ad2, "ad");
    }

    public void onAdDisplayFailed(InMobiAudio ad2) {
        r.g(ad2, "ad");
    }

    public void onAdDisplayed(InMobiAudio ad2) {
        r.g(ad2, "ad");
    }

    public void onAdFetchFailed(InMobiAudio ad2, InMobiAdRequestStatus status) {
        r.g(ad2, "ad");
        r.g(status, "status");
    }

    public void onAudioStatusChanged(InMobiAudio ad2, AudioStatus audioStatus) {
        r.g(ad2, "ad");
        r.g(audioStatus, "audioStatus");
    }

    public void onRewardsUnlocked(InMobiAudio ad2, Map<Object, ? extends Object> rewards) {
        r.g(ad2, "ad");
        r.g(rewards, "rewards");
    }

    public void onUserLeftApplication(InMobiAudio ad2) {
        r.g(ad2, "ad");
    }
}
