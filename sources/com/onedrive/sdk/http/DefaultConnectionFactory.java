package com.onedrive.sdk.http;
/* loaded from: classes3.dex */
public class DefaultConnectionFactory implements IConnectionFactory {
    @Override // com.onedrive.sdk.http.IConnectionFactory
    public IConnection createFromRequest(IHttpRequest iHttpRequest) {
        return new UrlConnection(iHttpRequest);
    }
}
