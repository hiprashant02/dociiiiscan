package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.IRecentCollectionPage;
import com.onedrive.sdk.extensions.IRecentRequest;
import com.onedrive.sdk.extensions.RecentCollectionPage;
import com.onedrive.sdk.extensions.RecentRequest;
import com.onedrive.sdk.extensions.RecentRequestBuilder;
import com.onedrive.sdk.http.BaseCollectionRequest;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseRecentRequest extends BaseCollectionRequest<BaseRecentCollectionResponse, IRecentCollectionPage> implements IBaseRecentRequest {

    /* renamed from: com.onedrive.sdk.generated.BaseRecentRequest$1  reason: invalid class name */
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
                this.val$executors.performOnForeground((IExecutors) BaseRecentRequest.this.get(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                this.val$executors.performOnForeground(e10, this.val$callback);
            }
        }
    }

    public BaseRecentRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, BaseRecentCollectionResponse.class, IRecentCollectionPage.class);
    }

    public IRecentCollectionPage buildFromResponse(BaseRecentCollectionResponse baseRecentCollectionResponse) {
        String str = baseRecentCollectionResponse.nextLink;
        RecentRequestBuilder recentRequestBuilder = null;
        if (str != null) {
            recentRequestBuilder = new RecentRequestBuilder(str, getBaseRequest().getClient(), null);
        }
        RecentCollectionPage recentCollectionPage = new RecentCollectionPage(baseRecentCollectionResponse, recentRequestBuilder);
        recentCollectionPage.setRawObject(baseRecentCollectionResponse.getSerializer(), baseRecentCollectionResponse.getRawObject());
        return recentCollectionPage;
    }

    @Override // com.onedrive.sdk.generated.IBaseRecentRequest
    public IRecentRequest expand(String str) {
        addQueryOption(new QueryOption("expand", str));
        return (RecentRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseRecentRequest
    public void get(ICallback<IRecentCollectionPage> iCallback) {
        IExecutors executors = getBaseRequest().getClient().getExecutors();
        executors.performOnBackground(new AnonymousClass1(executors, iCallback));
    }

    @Override // com.onedrive.sdk.generated.IBaseRecentRequest
    public IRecentRequest select(String str) {
        addQueryOption(new QueryOption("select", str));
        return (RecentRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseRecentRequest
    public IRecentRequest top(int i10) {
        addQueryOption(new QueryOption("top", i10 + ""));
        return (RecentRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseRecentRequest
    public IRecentCollectionPage get() {
        return buildFromResponse(send());
    }
}
