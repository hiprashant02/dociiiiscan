package com.microsoft.identity.common.java.net;

import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class HttpRequest {
    private static final String HOST = "Host";
    private final byte[] mRequestContent;
    private final String mRequestContentType;
    private final Map<String, String> mRequestHeaders;
    private final String mRequestMethod;
    private final URL mRequestUrl;

    public HttpRequest(@NonNull URL url, @NonNull Map<String, String> map, @NonNull String str, byte[] bArr, String str2) {
        byte[] bArr2;
        HashMap hashMap = new HashMap();
        this.mRequestHeaders = hashMap;
        if (url != null) {
            if (map != null) {
                if (str != null) {
                    this.mRequestUrl = url;
                    hashMap.put(HOST, url.getAuthority());
                    hashMap.putAll(map);
                    this.mRequestMethod = str;
                    if (bArr != null) {
                        bArr2 = Arrays.copyOf(bArr, bArr.length);
                    } else {
                        bArr2 = null;
                    }
                    this.mRequestContent = bArr2;
                    this.mRequestContentType = str2;
                    return;
                }
                throw new NullPointerException("requestMethod is marked non-null but is null");
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    public byte[] getRequestContent() {
        byte[] bArr = this.mRequestContent;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public String getRequestContentType() {
        return this.mRequestContentType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, String> getRequestHeaders() {
        return Collections.unmodifiableMap(this.mRequestHeaders);
    }

    public String getRequestMethod() {
        return this.mRequestMethod;
    }

    public URL getRequestUrl() {
        return this.mRequestUrl;
    }
}
