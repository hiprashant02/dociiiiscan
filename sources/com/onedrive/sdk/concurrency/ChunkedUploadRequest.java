package com.onedrive.sdk.concurrency;

import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.core.OneDriveErrorCodes;
import com.onedrive.sdk.extensions.ChunkedUploadResult;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.http.BaseRequest;
import com.onedrive.sdk.http.HttpMethod;
import com.onedrive.sdk.http.IHttpRequest;
import com.onedrive.sdk.http.IStatefulResponseHandler;
import com.onedrive.sdk.options.Option;
import java.util.List;
/* loaded from: classes3.dex */
public class ChunkedUploadRequest {
    private static final String CONTENT_RANGE_FORMAT = "bytes %1$d-%2$d/%3$d";
    private static final String CONTENT_RANGE_HEADER_NAME = "Content-Range";
    private static final int RETRY_DELAY = 2000;
    private final BaseRequest mBaseRequest;
    private final byte[] mData;
    private final int mMaxRetry;
    private int mRetryCount;

    /* renamed from: com.onedrive.sdk.concurrency.ChunkedUploadRequest$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 extends BaseRequest {
        AnonymousClass1(String str, IOneDriveClient iOneDriveClient, List list, Class cls) {
            super(str, iOneDriveClient, list, cls);
        }
    }

    public ChunkedUploadRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list, byte[] bArr, int i10, int i11, int i12, int i13) {
        byte[] bArr2 = new byte[i10];
        this.mData = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        this.mRetryCount = 0;
        this.mMaxRetry = i11;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(str, iOneDriveClient, list, ChunkedUploadResult.class);
        this.mBaseRequest = anonymousClass1;
        anonymousClass1.setHttpMethod(HttpMethod.PUT);
        anonymousClass1.addHeader(CONTENT_RANGE_HEADER_NAME, String.format(CONTENT_RANGE_FORMAT, Integer.valueOf(i12), Integer.valueOf((i12 + i10) - 1), Integer.valueOf(i13)));
    }

    public <UploadType> ChunkedUploadResult upload(ChunkedUploadResponseHandler<UploadType> chunkedUploadResponseHandler) {
        int i10;
        while (true) {
            ChunkedUploadResult chunkedUploadResult = null;
            if (this.mRetryCount < this.mMaxRetry) {
                try {
                    Thread.sleep(i10 * 2000 * i10);
                } catch (InterruptedException e10) {
                    this.mBaseRequest.getClient().getLogger().logError("Exception while waiting upload file retry", e10);
                }
                try {
                    chunkedUploadResult = (ChunkedUploadResult) this.mBaseRequest.getClient().getHttpProvider().send((IHttpRequest) this.mBaseRequest, (Class<Object>) ChunkedUploadResult.class, (Class) this.mData, (IStatefulResponseHandler<Object, DeserializeType>) chunkedUploadResponseHandler);
                } catch (ClientException unused) {
                    this.mBaseRequest.getClient().getLogger().logDebug("Request failed with, retry if necessary.");
                }
                if (chunkedUploadResult != null && chunkedUploadResult.chunkCompleted()) {
                    return chunkedUploadResult;
                }
                this.mRetryCount++;
            } else {
                return new ChunkedUploadResult(new ClientException("Upload session failed to many times.", null, OneDriveErrorCodes.UploadSessionIncomplete));
            }
        }
    }
}
