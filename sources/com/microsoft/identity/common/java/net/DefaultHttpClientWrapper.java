package com.microsoft.identity.common.java.net;

import com.microsoft.identity.common.java.interfaces.IHttpClientWrapper;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class DefaultHttpClientWrapper implements IHttpClientWrapper {
    @Override // com.microsoft.identity.common.java.interfaces.IHttpClientWrapper
    @NonNull
    public HttpClient wrap(@NonNull HttpClient httpClient) {
        if (httpClient != null) {
            return httpClient;
        }
        throw new NullPointerException("client is marked non-null but is null");
    }
}
