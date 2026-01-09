package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class SdkVersionTooLow extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkVersionTooLow(String msg) {
        super(Sdk$SDKError.Reason.API_REQUEST_ERROR, msg, null);
        kotlin.jvm.internal.r.g(msg, "msg");
    }
}
