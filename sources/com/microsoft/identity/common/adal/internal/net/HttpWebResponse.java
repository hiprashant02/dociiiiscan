package com.microsoft.identity.common.adal.internal.net;

import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class HttpWebResponse {
    private final String mResponseBody;
    private final Map<String, List<String>> mResponseHeaders;
    private final int mStatusCode;

    public HttpWebResponse(int i10, String str, Map<String, List<String>> map) {
        this.mStatusCode = i10;
        this.mResponseBody = str;
        this.mResponseHeaders = map;
    }

    public String getBody() {
        return this.mResponseBody;
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.mResponseHeaders;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }
}
