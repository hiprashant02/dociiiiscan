package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class AssetResponseDataError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetResponseDataError(String msg) {
        super(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, msg, null);
        kotlin.jvm.internal.r.g(msg, "msg");
    }
}
