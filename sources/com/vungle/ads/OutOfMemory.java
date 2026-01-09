package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class OutOfMemory extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutOfMemory(String errorMessage) {
        super(Sdk$SDKError.Reason.OUT_OF_MEMORY, errorMessage, null);
        kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
    }
}
