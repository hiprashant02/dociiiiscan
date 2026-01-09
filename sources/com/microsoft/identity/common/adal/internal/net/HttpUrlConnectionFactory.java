package com.microsoft.identity.common.adal.internal.net;

import java.net.HttpURLConnection;
import java.net.URL;
/* loaded from: classes4.dex */
public final class HttpUrlConnectionFactory {
    private static HttpURLConnection sMockedConnection;
    private static URL sMockedConnectionOpenUrl;

    private HttpUrlConnectionFactory() {
    }

    public static HttpURLConnection createHttpUrlConnection(URL url) {
        HttpURLConnection httpURLConnection = sMockedConnection;
        if (httpURLConnection != null) {
            sMockedConnectionOpenUrl = url;
            return httpURLConnection;
        }
        return (HttpURLConnection) url.openConnection();
    }

    public static URL getMockedConnectionOpenUrl() {
        return sMockedConnectionOpenUrl;
    }

    public static void setMockedHttpUrlConnection(HttpURLConnection httpURLConnection) {
        sMockedConnection = httpURLConnection;
        if (httpURLConnection == null) {
            sMockedConnectionOpenUrl = null;
        }
    }
}
