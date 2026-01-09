package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class AdExpiredError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdExpiredError(String message) {
        super(Sdk$SDKError.Reason.AD_EXPIRED, message, null);
        kotlin.jvm.internal.r.g(message, "message");
    }
}
