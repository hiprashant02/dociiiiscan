package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class AdMarkupInvalidError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMarkupInvalidError(String message) {
        super(Sdk$SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD, message, null);
        kotlin.jvm.internal.r.g(message, "message");
    }
}
