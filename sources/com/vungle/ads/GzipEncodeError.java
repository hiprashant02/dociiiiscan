package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class GzipEncodeError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GzipEncodeError(String msg) {
        super(Sdk$SDKError.Reason.GZIP_ENCODE_ERROR, msg, null);
        kotlin.jvm.internal.r.g(msg, "msg");
    }
}
