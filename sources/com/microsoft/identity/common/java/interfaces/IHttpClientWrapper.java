package com.microsoft.identity.common.java.interfaces;

import com.microsoft.identity.common.java.net.HttpClient;
import lombok.NonNull;
/* loaded from: classes4.dex */
public interface IHttpClientWrapper {
    @NonNull
    HttpClient wrap(@NonNull HttpClient httpClient);
}
