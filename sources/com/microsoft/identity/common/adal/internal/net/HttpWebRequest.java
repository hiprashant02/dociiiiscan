package com.microsoft.identity.common.adal.internal.net;

import android.os.Debug;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.adal.internal.AuthenticationSettings;
import com.microsoft.identity.common.java.net.HttpConstants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class HttpWebRequest {
    private static final int CONNECT_TIME_OUT;
    private static final int DEBUG_SIMULATE_DELAY = 0;
    private static final int READ_TIME_OUT;
    static final String REQUEST_METHOD_GET = "GET";
    static final String REQUEST_METHOD_POST = "POST";
    private final byte[] mRequestContent;
    private final String mRequestContentType;
    private final Map<String, String> mRequestHeaders;
    private final String mRequestMethod;
    private final URL mUrl;

    static {
        AuthenticationSettings authenticationSettings = AuthenticationSettings.INSTANCE;
        CONNECT_TIME_OUT = authenticationSettings.getConnectTimeOut();
        READ_TIME_OUT = authenticationSettings.getReadTimeOut();
    }

    public HttpWebRequest(URL url, String str, Map<String, String> map) {
        this(url, str, map, null, null);
    }

    private static String convertStreamToString(InputStream inputStream) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AuthenticationConstants.CHARSET_UTF8));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    if (sb2.length() > 0) {
                        sb2.append('\n');
                    }
                    sb2.append(readLine);
                } else {
                    String sb3 = sb2.toString();
                    bufferedReader.close();
                    return sb3;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            throw th;
        }
    }

    private static void safeCloseStream(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private static void setRequestBody(HttpURLConnection httpURLConnection, byte[] bArr, String str) {
        OutputStream outputStream;
        if (bArr != null) {
            httpURLConnection.setDoOutput(true);
            if (str != null && !str.isEmpty()) {
                httpURLConnection.setRequestProperty("Content-Type", str);
            }
            httpURLConnection.setRequestProperty(HttpConstants.HeaderField.CONTENT_LENGTH, Integer.toString(bArr.length));
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            try {
                outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bArr);
                    safeCloseStream(outputStream);
                } catch (Throwable th2) {
                    th = th2;
                    safeCloseStream(outputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
            }
        }
    }

    private HttpURLConnection setupConnection() {
        URL url = this.mUrl;
        if (url != null) {
            if (!url.getProtocol().equalsIgnoreCase("http") && !this.mUrl.getProtocol().equalsIgnoreCase(com.microsoft.identity.common.java.AuthenticationConstants.HTTPS_PROTOCOL_STRING)) {
                throw new IllegalArgumentException("requestURL");
            }
            HttpURLConnection.setFollowRedirects(true);
            HttpURLConnection createHttpUrlConnection = HttpUrlConnectionFactory.createHttpUrlConnection(this.mUrl);
            createHttpUrlConnection.setConnectTimeout(CONNECT_TIME_OUT);
            for (Map.Entry<String, String> entry : this.mRequestHeaders.entrySet()) {
                createHttpUrlConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            createHttpUrlConnection.setReadTimeout(READ_TIME_OUT);
            createHttpUrlConnection.setInstanceFollowRedirects(true);
            createHttpUrlConnection.setUseCaches(false);
            createHttpUrlConnection.setRequestMethod(this.mRequestMethod);
            createHttpUrlConnection.setDoInput(true);
            setRequestBody(createHttpUrlConnection, this.mRequestContent, this.mRequestContentType);
            return createHttpUrlConnection;
        }
        throw new IllegalArgumentException("requestURL");
    }

    public HttpWebResponse send() {
        InputStream errorStream;
        HttpURLConnection httpURLConnection = setupConnection();
        try {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (IOException e10) {
                errorStream = httpURLConnection.getErrorStream();
                if (errorStream == null) {
                    throw e10;
                }
            }
            int responseCode = httpURLConnection.getResponseCode();
            String convertStreamToString = convertStreamToString(errorStream);
            Debug.isDebuggerConnected();
            HttpWebResponse httpWebResponse = new HttpWebResponse(responseCode, convertStreamToString, httpURLConnection.getHeaderFields());
            safeCloseStream(errorStream);
            return httpWebResponse;
        } catch (Throwable th2) {
            safeCloseStream(null);
            throw th2;
        }
    }

    public HttpWebRequest(URL url, String str, Map<String, String> map, byte[] bArr, String str2) {
        this.mUrl = url;
        this.mRequestMethod = str;
        HashMap hashMap = new HashMap();
        this.mRequestHeaders = hashMap;
        if (url != null) {
            hashMap.put("Host", url.getAuthority());
        }
        hashMap.putAll(map);
        this.mRequestContent = bArr;
        this.mRequestContentType = str2;
    }
}
