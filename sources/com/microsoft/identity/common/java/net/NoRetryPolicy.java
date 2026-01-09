package com.microsoft.identity.common.java.net;

import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public class NoRetryPolicy implements IRetryPolicy<HttpResponse> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.microsoft.identity.common.java.net.IRetryPolicy
    public HttpResponse attempt(Callable<HttpResponse> callable) {
        return callable.call();
    }
}
