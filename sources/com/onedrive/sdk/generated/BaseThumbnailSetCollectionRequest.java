package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.IThumbnailSetCollectionPage;
import com.onedrive.sdk.extensions.IThumbnailSetCollectionRequest;
import com.onedrive.sdk.extensions.ThumbnailSetCollectionPage;
import com.onedrive.sdk.extensions.ThumbnailSetCollectionRequest;
import com.onedrive.sdk.extensions.ThumbnailSetCollectionRequestBuilder;
import com.onedrive.sdk.http.BaseCollectionRequest;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseThumbnailSetCollectionRequest extends BaseCollectionRequest<BaseThumbnailSetCollectionResponse, IThumbnailSetCollectionPage> implements IBaseThumbnailSetCollectionRequest {

    /* renamed from: com.onedrive.sdk.generated.BaseThumbnailSetCollectionRequest$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ ICallback val$callback;
        final /* synthetic */ IExecutors val$executors;

        AnonymousClass1(IExecutors iExecutors, ICallback iCallback) {
            this.val$executors = iExecutors;
            this.val$callback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.val$executors.performOnForeground((IExecutors) BaseThumbnailSetCollectionRequest.this.get(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                this.val$executors.performOnForeground(e10, this.val$callback);
            }
        }
    }

    public BaseThumbnailSetCollectionRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, BaseThumbnailSetCollectionResponse.class, IThumbnailSetCollectionPage.class);
    }

    public IThumbnailSetCollectionPage buildFromResponse(BaseThumbnailSetCollectionResponse baseThumbnailSetCollectionResponse) {
        String str = baseThumbnailSetCollectionResponse.nextLink;
        ThumbnailSetCollectionRequestBuilder thumbnailSetCollectionRequestBuilder = null;
        if (str != null) {
            thumbnailSetCollectionRequestBuilder = new ThumbnailSetCollectionRequestBuilder(str, getBaseRequest().getClient(), null);
        }
        ThumbnailSetCollectionPage thumbnailSetCollectionPage = new ThumbnailSetCollectionPage(baseThumbnailSetCollectionResponse, thumbnailSetCollectionRequestBuilder);
        thumbnailSetCollectionPage.setRawObject(baseThumbnailSetCollectionResponse.getSerializer(), baseThumbnailSetCollectionResponse.getRawObject());
        return thumbnailSetCollectionPage;
    }

    @Override // com.onedrive.sdk.generated.IBaseThumbnailSetCollectionRequest
    public IThumbnailSetCollectionRequest expand(String str) {
        addQueryOption(new QueryOption("expand", str));
        return (ThumbnailSetCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseThumbnailSetCollectionRequest
    public void get(ICallback<IThumbnailSetCollectionPage> iCallback) {
        IExecutors executors = getBaseRequest().getClient().getExecutors();
        executors.performOnBackground(new AnonymousClass1(executors, iCallback));
    }

    @Override // com.onedrive.sdk.generated.IBaseThumbnailSetCollectionRequest
    public IThumbnailSetCollectionRequest select(String str) {
        addQueryOption(new QueryOption("select", str));
        return (ThumbnailSetCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseThumbnailSetCollectionRequest
    public IThumbnailSetCollectionRequest top(int i10) {
        addQueryOption(new QueryOption("top", i10 + ""));
        return (ThumbnailSetCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseThumbnailSetCollectionRequest
    public IThumbnailSetCollectionPage get() {
        return buildFromResponse(send());
    }
}
