package com.inmobi.ads.listeners;

import com.inmobi.ads.InMobiNative;
import kotlin.jvm.internal.r;
/* loaded from: classes2.dex */
public abstract class VideoEventListener {
    public void onAudioStateChanged(InMobiNative inMobiNative, boolean z10) {
        r.g(inMobiNative, "inMobiNative");
    }

    public void onVideoCompleted(InMobiNative ad2) {
        r.g(ad2, "ad");
    }

    public void onVideoSkipped(InMobiNative ad2) {
        r.g(ad2, "ad");
    }
}
