package com.onedrive.sdk.http;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.options.HeaderOption;
import com.onedrive.sdk.options.Option;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class BaseStreamRequest<T> implements IHttpStreamRequest {
    private final BaseRequest mBaseRequest;

    /* renamed from: com.onedrive.sdk.http.BaseStreamRequest$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 extends BaseRequest {
        AnonymousClass1(String str, IOneDriveClient iOneDriveClient, List list, Class cls) {
            super(str, iOneDriveClient, list, cls);
        }
    }

    public BaseStreamRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list, Class<T> cls) {
        this.mBaseRequest = new AnonymousClass1(str, iOneDriveClient, list, cls);
    }

    @Override // com.onedrive.sdk.http.IHttpRequest
    public void addHeader(String str, String str2) {
        this.mBaseRequest.addHeader(str, str2);
    }

    @Override // com.onedrive.sdk.http.IHttpRequest
    public List<HeaderOption> getHeaders() {
        return this.mBaseRequest.getHeaders();
    }

    @Override // com.onedrive.sdk.http.IHttpRequest
    public HttpMethod getHttpMethod() {
        return this.mBaseRequest.getHttpMethod();
    }

    @Override // com.onedrive.sdk.http.IHttpRequest
    public List<Option> getOptions() {
        return this.mBaseRequest.getOptions();
    }

    @Override // com.onedrive.sdk.http.IHttpRequest
    public URL getRequestUrl() {
        return this.mBaseRequest.getRequestUrl();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void send(ICallback<InputStream> iCallback) {
        this.mBaseRequest.setHttpMethod(HttpMethod.GET);
        this.mBaseRequest.getClient().getHttpProvider().send(this, iCallback, InputStream.class, (Class) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public InputStream send() {
        this.mBaseRequest.setHttpMethod(HttpMethod.GET);
        return (InputStream) this.mBaseRequest.getClient().getHttpProvider().send(this, InputStream.class, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void send(byte[] bArr, ICallback<T> iCallback) {
        this.mBaseRequest.setHttpMethod(HttpMethod.PUT);
        this.mBaseRequest.getClient().getHttpProvider().send((IHttpRequest) this, (ICallback) iCallback, this.mBaseRequest.getResponseType(), (Class) bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T send(byte[] bArr) {
        this.mBaseRequest.setHttpMethod(HttpMethod.PUT);
        return (T) this.mBaseRequest.getClient().getHttpProvider().send(this, this.mBaseRequest.getResponseType(), bArr);
    }
}
