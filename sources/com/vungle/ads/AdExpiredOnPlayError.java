package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class AdExpiredOnPlayError extends VungleError {
    public AdExpiredOnPlayError() {
        super(Sdk$SDKError.Reason.AD_EXPIRED_ON_PLAY, "Ad expired upon playback request", null);
    }
}
