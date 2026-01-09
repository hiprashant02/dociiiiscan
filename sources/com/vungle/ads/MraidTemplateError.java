package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class MraidTemplateError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidTemplateError(Sdk$SDKError.Reason loggableReason, String message) {
        super(loggableReason, message, null);
        kotlin.jvm.internal.r.g(loggableReason, "loggableReason");
        kotlin.jvm.internal.r.g(message, "message");
    }
}
