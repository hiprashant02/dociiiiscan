package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class OmSdkJsError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OmSdkJsError(Sdk$SDKError.Reason reason, String errorMessage) {
        super(reason, errorMessage, null);
        kotlin.jvm.internal.r.g(reason, "reason");
        kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
    }
}
