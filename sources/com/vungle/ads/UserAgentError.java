package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class UserAgentError extends VungleError {
    public UserAgentError() {
        super(Sdk$SDKError.Reason.USER_AGENT_ERROR, "Fail to get user agent.", null);
    }
}
