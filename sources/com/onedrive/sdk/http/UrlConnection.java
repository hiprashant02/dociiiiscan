package com.onedrive.sdk.http;

import com.google.api.client.googleapis.MethodOverride;
import com.onedrive.sdk.options.HeaderOption;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class UrlConnection implements IConnection {
    private final HttpURLConnection mConnection;
    private HashMap<String, String> mHeaders;

    public UrlConnection(IHttpRequest iHttpRequest) {
        this.mConnection = (HttpURLConnection) iHttpRequest.getRequestUrl().openConnection();
        for (HeaderOption headerOption : iHttpRequest.getHeaders()) {
            this.mConnection.addRequestProperty(headerOption.getName(), headerOption.getValue());
        }
        try {
            this.mConnection.setRequestMethod(iHttpRequest.getHttpMethod().toString());
        } catch (ProtocolException unused) {
            this.mConnection.setRequestMethod(HttpMethod.POST.toString());
            this.mConnection.addRequestProperty(MethodOverride.HEADER, iHttpRequest.getHttpMethod().toString());
            this.mConnection.addRequestProperty("X-HTTP-Method", iHttpRequest.getHttpMethod().toString());
        }
    }

    private static HashMap<String, String> getResponseHeaders(HttpURLConnection httpURLConnection) {
        HashMap<String, String> hashMap = new HashMap<>();
        int i10 = 0;
        while (true) {
            String headerFieldKey = httpURLConnection.getHeaderFieldKey(i10);
            String headerField = httpURLConnection.getHeaderField(i10);
            if (headerFieldKey == null && headerField == null) {
                return hashMap;
            }
            hashMap.put(headerFieldKey, headerField);
            i10++;
        }
    }

    @Override // com.onedrive.sdk.http.IConnection
    public void addRequestHeader(String str, String str2) {
        this.mConnection.addRequestProperty(str, str2);
    }

    @Override // com.onedrive.sdk.http.IConnection
    public void close() {
        this.mConnection.disconnect();
    }

    @Override // com.onedrive.sdk.http.IConnection
    public Map<String, String> getHeaders() {
        if (this.mHeaders == null) {
            this.mHeaders = getResponseHeaders(this.mConnection);
        }
        return this.mHeaders;
    }

    @Override // com.onedrive.sdk.http.IConnection
    public InputStream getInputStream() {
        if (this.mConnection.getResponseCode() >= 400) {
            return this.mConnection.getErrorStream();
        }
        return this.mConnection.getInputStream();
    }

    @Override // com.onedrive.sdk.http.IConnection
    public OutputStream getOutputStream() {
        this.mConnection.setDoOutput(true);
        return this.mConnection.getOutputStream();
    }

    @Override // com.onedrive.sdk.http.IConnection
    public String getRequestMethod() {
        return this.mConnection.getRequestMethod();
    }

    @Override // com.onedrive.sdk.http.IConnection
    public int getResponseCode() {
        return this.mConnection.getResponseCode();
    }

    @Override // com.onedrive.sdk.http.IConnection
    public String getResponseMessage() {
        return this.mConnection.getResponseMessage();
    }

    @Override // com.onedrive.sdk.http.IConnection
    public void setContentLength(int i10) {
        this.mConnection.setFixedLengthStreamingMode(i10);
    }

    @Override // com.onedrive.sdk.http.IConnection
    public void setFollowRedirects(boolean z10) {
        this.mConnection.setInstanceFollowRedirects(z10);
    }
}
