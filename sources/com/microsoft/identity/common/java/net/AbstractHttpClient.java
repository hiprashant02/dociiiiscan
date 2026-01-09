package com.microsoft.identity.common.java.net;

import com.microsoft.identity.common.java.net.HttpClient;
import java.net.URL;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class AbstractHttpClient implements HttpClient {
    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse delete(@NonNull URL url, @NonNull Map<String, String> map, byte[] bArr) {
        if (url != null) {
            if (map != null) {
                return method(HttpClient.HttpMethod.DELETE, url, map, bArr);
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse get(@NonNull URL url, @NonNull Map<String, String> map) {
        if (url != null) {
            if (map != null) {
                return method(HttpClient.HttpMethod.GET, url, map, (byte[]) null);
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse head(@NonNull URL url, @NonNull Map<String, String> map) {
        if (url != null) {
            if (map != null) {
                return method(HttpClient.HttpMethod.HEAD, url, map, (byte[]) null);
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public abstract HttpResponse method(@NonNull HttpClient.HttpMethod httpMethod, @NonNull URL url, @NonNull Map<String, String> map, byte[] bArr);

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse method(@NonNull String str, @NonNull URL url, @NonNull Map<String, String> map, byte[] bArr) {
        if (str != null) {
            if (url != null) {
                if (map != null) {
                    return method(HttpClient.HttpMethod.validateAndNormalizeMethod(str), url, map, bArr);
                }
                throw new NullPointerException("requestHeaders is marked non-null but is null");
            }
            throw new NullPointerException("requestUrl is marked non-null but is null");
        }
        throw new NullPointerException("httpMethod is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse options(@NonNull URL url, @NonNull Map<String, String> map) {
        if (url != null) {
            if (map != null) {
                return method(HttpClient.HttpMethod.OPTIONS, url, map, (byte[]) null);
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse patch(@NonNull URL url, @NonNull Map<String, String> map, byte[] bArr) {
        if (url != null) {
            if (map != null) {
                return method(HttpClient.HttpMethod.PATCH, url, map, bArr);
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse post(@NonNull URL url, @NonNull Map<String, String> map, byte[] bArr) {
        if (url != null) {
            if (map != null) {
                return method(HttpClient.HttpMethod.POST, url, map, bArr);
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse put(@NonNull URL url, @NonNull Map<String, String> map, byte[] bArr) {
        if (url != null) {
            if (map != null) {
                return method(HttpClient.HttpMethod.PUT, url, map, bArr);
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse trace(@NonNull URL url, @NonNull Map<String, String> map) {
        if (url != null) {
            if (map != null) {
                return method(HttpClient.HttpMethod.TRACE, url, map, (byte[]) null);
            }
            throw new NullPointerException("requestHeaders is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }
}
