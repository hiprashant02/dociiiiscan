package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class AdResponseEmptyError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdResponseEmptyError(String message) {
        super(Sdk$SDKError.Reason.AD_RESPONSE_EMPTY, message, null);
        kotlin.jvm.internal.r.g(message, "message");
    }
}
