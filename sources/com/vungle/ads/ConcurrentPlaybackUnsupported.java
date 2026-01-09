package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class ConcurrentPlaybackUnsupported extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentPlaybackUnsupported(String message) {
        super(Sdk$SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED, message, null);
        kotlin.jvm.internal.r.g(message, "message");
    }
}
