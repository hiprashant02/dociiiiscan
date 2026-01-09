package com.microsoft.identity.common.java.net;

import androidx.camera.view.i;
import com.google.api.client.googleapis.MethodOverride;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.commands.SilentTokenCommand;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.net.HttpClient;
import com.microsoft.identity.common.java.net.HttpConstants;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.telemetry.events.HttpEndEvent;
import com.microsoft.identity.common.java.telemetry.events.HttpStartEvent;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ported.Consumer;
import com.microsoft.identity.common.java.util.ported.Function;
import com.microsoft.identity.common.java.util.ported.Supplier;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class UrlConnectionHttpClient extends AbstractHttpClient {
    protected static final int DEFAULT_CONNECT_TIME_OUT_MS = 30000;
    protected static final int DEFAULT_READ_TIME_OUT_MS = 30000;
    protected static final int DEFAULT_STREAM_BUFFER_SIZE_BYTE = 1024;
    protected static final int RETRY_TIME_WAITING_PERIOD_MSEC = 1000;
    private static final Object TAG = UrlConnectionHttpClient.class.getName();
    private static final transient AtomicReference<UrlConnectionHttpClient> defaultReference = new AtomicReference<>(null);
    private final int connectTimeoutMs;
    private final Supplier<Integer> connectTimeoutMsSupplier;
    private final int readTimeoutMs;
    private final Supplier<Integer> readTimeoutMsSupplier;
    private final IRetryPolicy<HttpResponse> retryPolicy;
    private final SSLSocketFactoryWrapper sslSocketFactory;
    private final int streamBufferSize;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.net.UrlConnectionHttpClient$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Function<Exception, Boolean> {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.util.ported.Function
        public Boolean apply(Exception exc) {
            return Boolean.valueOf(exc instanceof SocketTimeoutException);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.net.UrlConnectionHttpClient$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements Function<HttpResponse, Boolean> {
        AnonymousClass2() {
        }

        @Override // com.microsoft.identity.common.java.util.ported.Function
        public Boolean apply(HttpResponse httpResponse) {
            return Boolean.valueOf(httpResponse != null && UrlConnectionHttpClient.isRetryableError(httpResponse.getStatusCode()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.net.UrlConnectionHttpClient$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements Function<HttpResponse, Boolean> {
        AnonymousClass3() {
        }

        @Override // com.microsoft.identity.common.java.util.ported.Function
        public Boolean apply(HttpResponse httpResponse) {
            return Boolean.valueOf(httpResponse != null && httpResponse.getStatusCode() < 400);
        }
    }

    /* renamed from: com.microsoft.identity.common.java.net.UrlConnectionHttpClient$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements Callable<HttpResponse> {
        final /* synthetic */ HttpRequest val$request;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.microsoft.identity.common.java.net.UrlConnectionHttpClient$4$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        public class AnonymousClass1 implements Consumer<HttpResponse> {
            AnonymousClass1() {
            }

            @Override // com.microsoft.identity.common.java.util.ported.Consumer
            public void accept(HttpResponse httpResponse) {
                UrlConnectionHttpClient.recordHttpTelemetryEventEnd(httpResponse);
            }
        }

        AnonymousClass4(HttpRequest httpRequest) {
            this.val$request = httpRequest;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public HttpResponse call() {
            return UrlConnectionHttpClient.this.executeHttpSend(this.val$request, new AnonymousClass1());
        }
    }

    /* loaded from: classes4.dex */
    public static class UrlConnectionHttpClientBuilder {
        private Integer connectTimeoutMs;
        private Supplier<Integer> connectTimeoutMsSupplier;
        private Integer readTimeoutMs;
        private Supplier<Integer> readTimeoutMsSupplier;
        private IRetryPolicy<HttpResponse> retryPolicy;
        private SSLContext sslContext;
        private Integer streamBufferSize;
        private List<String> supportedSslProtocols;

        UrlConnectionHttpClientBuilder() {
        }

        public UrlConnectionHttpClient build() {
            return new UrlConnectionHttpClient(this.retryPolicy, this.streamBufferSize, this.connectTimeoutMs, this.readTimeoutMs, this.connectTimeoutMsSupplier, this.readTimeoutMsSupplier, this.supportedSslProtocols, this.sslContext, null);
        }

        public UrlConnectionHttpClientBuilder connectTimeoutMs(Integer num) {
            this.connectTimeoutMs = num;
            return this;
        }

        public UrlConnectionHttpClientBuilder connectTimeoutMsSupplier(Supplier<Integer> supplier) {
            this.connectTimeoutMsSupplier = supplier;
            return this;
        }

        public UrlConnectionHttpClientBuilder readTimeoutMs(Integer num) {
            this.readTimeoutMs = num;
            return this;
        }

        public UrlConnectionHttpClientBuilder readTimeoutMsSupplier(Supplier<Integer> supplier) {
            this.readTimeoutMsSupplier = supplier;
            return this;
        }

        public UrlConnectionHttpClientBuilder retryPolicy(IRetryPolicy<HttpResponse> iRetryPolicy) {
            this.retryPolicy = iRetryPolicy;
            return this;
        }

        public UrlConnectionHttpClientBuilder sslContext(SSLContext sSLContext) {
            this.sslContext = sSLContext;
            return this;
        }

        public UrlConnectionHttpClientBuilder streamBufferSize(Integer num) {
            this.streamBufferSize = num;
            return this;
        }

        public UrlConnectionHttpClientBuilder supportedSslProtocols(List<String> list) {
            this.supportedSslProtocols = list;
            return this;
        }

        public String toString() {
            return "UrlConnectionHttpClient.UrlConnectionHttpClientBuilder(retryPolicy=" + this.retryPolicy + ", streamBufferSize=" + this.streamBufferSize + ", connectTimeoutMs=" + this.connectTimeoutMs + ", readTimeoutMs=" + this.readTimeoutMs + ", connectTimeoutMsSupplier=" + this.connectTimeoutMsSupplier + ", readTimeoutMsSupplier=" + this.readTimeoutMsSupplier + ", supportedSslProtocols=" + this.supportedSslProtocols + ", sslContext=" + this.sslContext + ")";
        }
    }

    public UrlConnectionHttpClient(IRetryPolicy<HttpResponse> iRetryPolicy, int i10, int i11, int i12, Supplier<Integer> supplier, Supplier<Integer> supplier2, SSLSocketFactoryWrapper sSLSocketFactoryWrapper) {
        this.retryPolicy = iRetryPolicy;
        this.streamBufferSize = i10;
        this.connectTimeoutMs = i11;
        this.readTimeoutMs = i12;
        this.connectTimeoutMsSupplier = supplier;
        this.readTimeoutMsSupplier = supplier2;
        this.sslSocketFactory = sSLSocketFactoryWrapper;
    }

    public static UrlConnectionHttpClientBuilder builder() {
        return new UrlConnectionHttpClientBuilder();
    }

    private static HttpRequest constructHttpRequest(@NonNull HttpClient.HttpMethod httpMethod, @NonNull URL url, @NonNull Map<String, String> map, byte[] bArr) {
        HashMap hashMap;
        if (httpMethod != null) {
            if (url != null) {
                if (map != null) {
                    HttpClient.HttpMethod httpMethod2 = HttpClient.HttpMethod.PATCH;
                    if (httpMethod2 == httpMethod) {
                        httpMethod = HttpClient.HttpMethod.POST;
                        HashMap hashMap2 = new HashMap(map);
                        hashMap2.put(MethodOverride.HEADER, httpMethod2.name());
                        hashMap = hashMap2;
                    } else {
                        hashMap = map;
                    }
                    return new HttpRequest(url, hashMap, httpMethod.name(), bArr, null);
                }
                throw new NullPointerException("requestHeaders is marked non-null but is null");
            }
            throw new NullPointerException("requestUrl is marked non-null but is null");
        }
        throw new NullPointerException("httpMethod is marked non-null but is null");
    }

    private String convertStreamToString(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AuthenticationConstants.CHARSET_UTF8));
            char[] cArr = new char[this.streamBufferSize];
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int read = bufferedReader.read(cArr);
                if (read > -1) {
                    sb2.append(cArr, 0, read);
                } else {
                    return sb2.toString();
                }
            }
        } finally {
            safeCloseStream(inputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HttpResponse executeHttpSend(HttpRequest httpRequest, Consumer<HttpResponse> consumer) {
        InputStream errorStream;
        String convertStreamToString;
        HttpURLConnection httpURLConnection = setupConnection(httpRequest);
        sendRequest(httpURLConnection, httpRequest.getRequestContent(), httpRequest.getRequestHeaders().get("Content-Type"));
        try {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (SocketTimeoutException e10) {
                throw e10;
            } catch (IOException unused) {
                errorStream = httpURLConnection.getErrorStream();
            }
            try {
                int responseCode = httpURLConnection.getResponseCode();
                Date date = new Date(httpURLConnection.getDate());
                if (errorStream == null) {
                    convertStreamToString = "";
                } else {
                    convertStreamToString = convertStreamToString(errorStream);
                }
                HttpResponse httpResponse = new HttpResponse(date, responseCode, convertStreamToString, httpURLConnection.getHeaderFields());
                consumer.accept(httpResponse);
                safeCloseStream(errorStream);
                return httpResponse;
            } catch (Throwable th2) {
                th = th2;
                consumer.accept(null);
                safeCloseStream(errorStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            errorStream = null;
            consumer.accept(null);
            safeCloseStream(errorStream);
            throw th;
        }
    }

    private int getConnectTimeoutMs() {
        Supplier<Integer> supplier = this.connectTimeoutMsSupplier;
        if (supplier == null) {
            return this.connectTimeoutMs;
        }
        return supplier.get().intValue();
    }

    public static synchronized UrlConnectionHttpClient getDefaultInstance() {
        UrlConnectionHttpClient urlConnectionHttpClient;
        synchronized (UrlConnectionHttpClient.class) {
            AtomicReference<UrlConnectionHttpClient> atomicReference = defaultReference;
            urlConnectionHttpClient = atomicReference.get();
            if (urlConnectionHttpClient == null) {
                i.a(atomicReference, null, builder().retryPolicy(StatusCodeAndExceptionRetry.builder().number(1).extensionFactor(2).isAcceptable(new AnonymousClass3()).initialDelay(1000).isRetryable(new AnonymousClass2()).isRetryableException(new AnonymousClass1()).build()).build());
                urlConnectionHttpClient = atomicReference.get();
            }
        }
        return urlConnectionHttpClient;
    }

    private int getReadTimeoutMs() {
        Supplier<Integer> supplier = this.readTimeoutMsSupplier;
        if (supplier == null) {
            return this.readTimeoutMs;
        }
        return supplier.get().intValue();
    }

    public static boolean isRetryableError(int i10) {
        if (i10 != 500 && i10 != 504 && i10 != 503) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void recordHttpTelemetryEventEnd(HttpResponse httpResponse) {
        HttpEndEvent httpEndEvent = new HttpEndEvent();
        if (httpResponse != null) {
            httpEndEvent.putStatusCode(httpResponse.getStatusCode());
        }
        Telemetry.emit(httpEndEvent);
    }

    private static void recordHttpTelemetryEventStart(@NonNull String str, @NonNull URL url, String str2) {
        if (str != null) {
            if (url != null) {
                Telemetry.emit(new HttpStartEvent().putMethod(str).putPath(url).putRequestIdHeader(str2));
                return;
            }
            throw new NullPointerException("requestUrl is marked non-null but is null");
        }
        throw new NullPointerException("requestMethod is marked non-null but is null");
    }

    private static void safeCloseStream(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e10) {
            Logger.error(TAG + ":safeCloseStream", "Encountered IO exception when trying to close the stream", e10);
        }
    }

    private static void sendRequest(@NonNull HttpURLConnection httpURLConnection, byte[] bArr, String str) {
        OutputStream outputStream;
        if (httpURLConnection != null) {
            if (bArr == null) {
                return;
            }
            httpURLConnection.setDoOutput(true);
            if (!StringUtil.isNullOrEmpty(str)) {
                httpURLConnection.setRequestProperty("Content-Type", str);
            }
            httpURLConnection.setRequestProperty(HttpConstants.HeaderField.CONTENT_LENGTH, String.valueOf(bArr.length));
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
        } else {
            throw new NullPointerException("connection is marked non-null but is null");
        }
    }

    private HttpURLConnection setupConnection(HttpRequest httpRequest) {
        HttpURLConnection createHttpURLConnection = HttpUrlConnectionFactory.createHttpURLConnection(httpRequest.getRequestUrl());
        for (Map.Entry<String, String> entry : httpRequest.getRequestHeaders().entrySet()) {
            createHttpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        if (createHttpURLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection) createHttpURLConnection).setSSLSocketFactory(this.sslSocketFactory);
        } else if (!AuthenticationConstants.HTTPS_PROTOCOL_STRING.equalsIgnoreCase(httpRequest.getRequestUrl().getProtocol())) {
            if ("http".equalsIgnoreCase(httpRequest.getRequestUrl().getProtocol())) {
                Logger.warn(TAG + ":setupConnection", "Making a request for non-https URL.");
            } else {
                Logger.warn(TAG + ":setupConnection", "gets a request from an unexpected protocol: " + httpRequest.getRequestUrl().getProtocol());
            }
        } else {
            throw new IllegalStateException("Trying to initiate a HTTPS request, but didn't get back HttpsURLConnection");
        }
        createHttpURLConnection.setRequestMethod(httpRequest.getRequestMethod());
        createHttpURLConnection.setConnectTimeout(getConnectTimeoutMs());
        createHttpURLConnection.setReadTimeout(getReadTimeoutMs());
        createHttpURLConnection.setInstanceFollowRedirects(true);
        createHttpURLConnection.setUseCaches(true);
        createHttpURLConnection.setDoInput(true);
        return createHttpURLConnection;
    }

    @Override // com.microsoft.identity.common.java.net.AbstractHttpClient, com.microsoft.identity.common.java.net.HttpClient
    public HttpResponse method(@NonNull HttpClient.HttpMethod httpMethod, @NonNull URL url, @NonNull Map<String, String> map, byte[] bArr) {
        if (httpMethod != null) {
            if (url != null) {
                if (map != null) {
                    recordHttpTelemetryEventStart(httpMethod.name(), url, map.get("client-request-id"));
                    return this.retryPolicy.attempt(new AnonymousClass4(constructHttpRequest(httpMethod, url, map, bArr)));
                }
                throw new NullPointerException("requestHeaders is marked non-null but is null");
            }
            throw new NullPointerException("requestUrl is marked non-null but is null");
        }
        throw new NullPointerException("httpMethod is marked non-null but is null");
    }

    /* synthetic */ UrlConnectionHttpClient(IRetryPolicy iRetryPolicy, Integer num, Integer num2, Integer num3, Supplier supplier, Supplier supplier2, List list, SSLContext sSLContext, AnonymousClass1 anonymousClass1) {
        this(iRetryPolicy, num, num2, num3, supplier, supplier2, list, sSLContext);
    }

    private UrlConnectionHttpClient(IRetryPolicy<HttpResponse> iRetryPolicy, Integer num, Integer num2, Integer num3, Supplier<Integer> supplier, Supplier<Integer> supplier2, List<String> list, SSLContext sSLContext) {
        this.retryPolicy = iRetryPolicy == null ? new NoRetryPolicy() : iRetryPolicy;
        this.streamBufferSize = num != null ? num.intValue() : 1024;
        int i10 = SilentTokenCommand.ACQUIRE_TOKEN_SILENT_DEFAULT_TIMEOUT_MILLISECONDS;
        this.connectTimeoutMs = num2 != null ? num2.intValue() : 30000;
        this.readTimeoutMs = num3 != null ? num3.intValue() : i10;
        this.connectTimeoutMsSupplier = supplier;
        this.readTimeoutMsSupplier = supplier2;
        list = list == null ? SSLSocketFactoryWrapper.SUPPORTED_SSL_PROTOCOLS : list;
        if (sSLContext == null) {
            this.sslSocketFactory = new SSLSocketFactoryWrapper((SSLSocketFactory) SSLSocketFactory.getDefault(), list);
        } else {
            this.sslSocketFactory = new SSLSocketFactoryWrapper(sSLContext.getSocketFactory(), list);
        }
    }
}
