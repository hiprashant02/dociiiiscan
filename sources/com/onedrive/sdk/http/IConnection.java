package com.onedrive.sdk.http;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
/* loaded from: classes3.dex */
public interface IConnection {
    void addRequestHeader(String str, String str2);

    void close();

    Map<String, String> getHeaders();

    InputStream getInputStream();

    OutputStream getOutputStream();

    String getRequestMethod();

    int getResponseCode();

    String getResponseMessage();

    void setContentLength(int i10);

    void setFollowRedirects(boolean z10);
}
