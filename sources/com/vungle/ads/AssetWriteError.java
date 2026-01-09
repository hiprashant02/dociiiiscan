package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class AssetWriteError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetWriteError(String msg) {
        super(Sdk$SDKError.Reason.ASSET_WRITE_ERROR, msg, null);
        kotlin.jvm.internal.r.g(msg, "msg");
    }
}
