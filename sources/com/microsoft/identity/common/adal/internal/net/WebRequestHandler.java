package com.microsoft.identity.common.adal.internal.net;

import android.os.Build;
import com.microsoft.identity.common.adal.internal.util.StringExtensions;
import java.net.URL;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes4.dex */
public class WebRequestHandler implements IWebRequestHandler {
    public static final String HEADER_ACCEPT = "Accept";
    public static final String HEADER_ACCEPT_JSON = "application/json";
    private UUID mRequestCorrelationId = null;
    private String mCurrentClientVersion = "";

    private Map<String, String> updateHeaders(Map<String, String> map) {
        UUID uuid = this.mRequestCorrelationId;
        if (uuid != null) {
            map.put("client-request-id", uuid.toString());
        }
        map.put("x-client-SKU", "Android");
        map.put("x-client-Ver", this.mCurrentClientVersion);
        map.put("x-client-OS", "" + Build.VERSION.SDK_INT);
        map.put("x-client-DM", Build.MODEL);
        return map;
    }

    @Override // com.microsoft.identity.common.adal.internal.net.IWebRequestHandler
    public HttpWebResponse sendGet(URL url, Map<String, String> map) {
        return new HttpWebRequest(url, "GET", updateHeaders(map)).send();
    }

    @Override // com.microsoft.identity.common.adal.internal.net.IWebRequestHandler
    public HttpWebResponse sendPost(URL url, Map<String, String> map, byte[] bArr, String str) {
        return new HttpWebRequest(url, "POST", updateHeaders(map), bArr, str).send();
    }

    @Override // com.microsoft.identity.common.adal.internal.net.IWebRequestHandler
    public void setClientVersion(String str) {
        if (!StringExtensions.isNullOrBlank(str)) {
            this.mCurrentClientVersion = str;
        }
    }

    @Override // com.microsoft.identity.common.adal.internal.net.IWebRequestHandler
    public void setRequestCorrelationId(UUID uuid) {
        this.mRequestCorrelationId = uuid;
    }
}
