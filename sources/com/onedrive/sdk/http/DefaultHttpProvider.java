package com.onedrive.sdk.http;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.concurrency.IProgressCallback;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.logger.ILogger;
import com.onedrive.sdk.serializer.ISerializer;
import java.io.InputStream;
import java.util.Scanner;
/* loaded from: classes3.dex */
public class DefaultHttpProvider implements IHttpProvider {
    static final String CONTENT_TYPE_HEADER_NAME = "Content-Type";
    static final String JSON_CONTENT_TYPE = "application/json";
    private IConnectionFactory mConnectionFactory = new DefaultConnectionFactory();
    private final IExecutors mExecutors;
    private final ILogger mLogger;
    private final IRequestInterceptor mRequestInterceptor;
    private final ISerializer mSerializer;

    /* renamed from: com.onedrive.sdk.http.DefaultHttpProvider$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ ICallback val$callback;
        final /* synthetic */ IProgressCallback val$progressCallback;
        final /* synthetic */ IHttpRequest val$request;
        final /* synthetic */ Class val$resultClass;
        final /* synthetic */ Object val$serializable;

        AnonymousClass1(IHttpRequest iHttpRequest, Class cls, Object obj, IProgressCallback iProgressCallback, ICallback iCallback) {
            this.val$request = iHttpRequest;
            this.val$resultClass = cls;
            this.val$serializable = obj;
            this.val$progressCallback = iProgressCallback;
            this.val$callback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DefaultHttpProvider.this.mExecutors.performOnForeground((IExecutors) DefaultHttpProvider.this.sendRequestInternal(this.val$request, this.val$resultClass, this.val$serializable, this.val$progressCallback, null), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                DefaultHttpProvider.this.mExecutors.performOnForeground(e10, this.val$callback);
            }
        }
    }

    public DefaultHttpProvider(ISerializer iSerializer, IRequestInterceptor iRequestInterceptor, IExecutors iExecutors, ILogger iLogger) {
        this.mSerializer = iSerializer;
        this.mRequestInterceptor = iRequestInterceptor;
        this.mExecutors = iExecutors;
        this.mLogger = iLogger;
    }

    private <Body> void handleErrorResponse(IHttpRequest iHttpRequest, Body body, IConnection iConnection) {
        throw OneDriveServiceException.createFromConnection(iHttpRequest, body, this.mSerializer, iConnection);
    }

    private <Result> Result handleJsonResponse(InputStream inputStream, Class<Result> cls) {
        if (cls == null) {
            return null;
        }
        return (Result) getSerializer().deserializeObject(streamToString(inputStream), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f9 A[Catch: OneDriveServiceException -> 0x01fd, Exception -> 0x020a, TryCatch #4 {Exception -> 0x020a, blocks: (B:3:0x000c, B:5:0x0010, B:6:0x0013, B:41:0x0118, B:62:0x0173, B:64:0x0178, B:71:0x01a5, B:72:0x01a8, B:77:0x01bc, B:103:0x01f9, B:108:0x0203, B:109:0x0209, B:85:0x01d2, B:87:0x01d7), top: B:128:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0201 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <Result, Body, DeserializeType> Result sendRequestInternal(com.onedrive.sdk.http.IHttpRequest r18, java.lang.Class<Result> r19, Body r20, com.onedrive.sdk.concurrency.IProgressCallback<Result> r21, com.onedrive.sdk.http.IStatefulResponseHandler<Result, DeserializeType> r22) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onedrive.sdk.http.DefaultHttpProvider.sendRequestInternal(com.onedrive.sdk.http.IHttpRequest, java.lang.Class, java.lang.Object, com.onedrive.sdk.concurrency.IProgressCallback, com.onedrive.sdk.http.IStatefulResponseHandler):java.lang.Object");
    }

    public static String streamToString(InputStream inputStream) {
        return new Scanner(inputStream, "UTF-8").useDelimiter("\\A").next();
    }

    @Override // com.onedrive.sdk.http.IHttpProvider
    public ISerializer getSerializer() {
        return this.mSerializer;
    }

    @Override // com.onedrive.sdk.http.IHttpProvider
    public <Result, Body> void send(IHttpRequest iHttpRequest, ICallback<Result> iCallback, Class<Result> cls, Body body) {
        this.mExecutors.performOnBackground(new AnonymousClass1(iHttpRequest, cls, body, iCallback instanceof IProgressCallback ? (IProgressCallback) iCallback : null, iCallback));
    }

    void setConnectionFactory(IConnectionFactory iConnectionFactory) {
        this.mConnectionFactory = iConnectionFactory;
    }

    @Override // com.onedrive.sdk.http.IHttpProvider
    public <Result, Body> Result send(IHttpRequest iHttpRequest, Class<Result> cls, Body body) {
        return (Result) send(iHttpRequest, cls, (Class<Result>) body, (IStatefulResponseHandler<Object, DeserializeType>) null);
    }

    @Override // com.onedrive.sdk.http.IHttpProvider
    public <Result, Body, DeserializeType> Result send(IHttpRequest iHttpRequest, Class<Result> cls, Body body, IStatefulResponseHandler<Result, DeserializeType> iStatefulResponseHandler) {
        return (Result) sendRequestInternal(iHttpRequest, cls, body, null, iStatefulResponseHandler);
    }

    private InputStream handleBinaryStream(InputStream inputStream) {
        return inputStream;
    }
}
