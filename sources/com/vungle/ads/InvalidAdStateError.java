package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class InvalidAdStateError extends VungleError {
    public /* synthetic */ InvalidAdStateError(Sdk$SDKError.Reason reason, String str, int i10, kotlin.jvm.internal.j jVar) {
        this(reason, (i10 & 2) != 0 ? "Ad state is invalid" : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidAdStateError(Sdk$SDKError.Reason loggableReason, String errorMessage) {
        super(loggableReason, errorMessage, null);
        kotlin.jvm.internal.r.g(loggableReason, "loggableReason");
        kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
    }
}
