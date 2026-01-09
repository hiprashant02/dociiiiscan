package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class NoSpaceError extends VungleError {
    public NoSpaceError() {
        this(null, 1, null);
    }

    public /* synthetic */ NoSpaceError(String str, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? "No space left on device" : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoSpaceError(String msg) {
        super(Sdk$SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE, msg, null);
        kotlin.jvm.internal.r.g(msg, "msg");
    }
}
