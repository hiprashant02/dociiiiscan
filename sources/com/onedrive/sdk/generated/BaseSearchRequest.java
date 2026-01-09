package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.ISearchCollectionPage;
import com.onedrive.sdk.extensions.ISearchRequest;
import com.onedrive.sdk.extensions.SearchCollectionPage;
import com.onedrive.sdk.extensions.SearchRequest;
import com.onedrive.sdk.extensions.SearchRequestBuilder;
import com.onedrive.sdk.http.BaseCollectionRequest;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseSearchRequest extends BaseCollectionRequest<BaseSearchCollectionResponse, ISearchCollectionPage> implements IBaseSearchRequest {

    /* renamed from: com.onedrive.sdk.generated.BaseSearchRequest$1  reason: invalid class name */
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
                this.val$executors.performOnForeground((IExecutors) BaseSearchRequest.this.get(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                this.val$executors.performOnForeground(e10, this.val$callback);
            }
        }
    }

    public BaseSearchRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list, String str2) {
        super(str, iOneDriveClient, list, BaseSearchCollectionResponse.class, ISearchCollectionPage.class);
        if (str2 != null) {
            addQueryOption(new QueryOption("q", str2));
        }
    }

    public ISearchCollectionPage buildFromResponse(BaseSearchCollectionResponse baseSearchCollectionResponse) {
        String str = baseSearchCollectionResponse.nextLink;
        SearchRequestBuilder searchRequestBuilder = null;
        if (str != null) {
            searchRequestBuilder = new SearchRequestBuilder(str, getBaseRequest().getClient(), null, null);
        }
        SearchCollectionPage searchCollectionPage = new SearchCollectionPage(baseSearchCollectionResponse, searchRequestBuilder);
        searchCollectionPage.setRawObject(baseSearchCollectionResponse.getSerializer(), baseSearchCollectionResponse.getRawObject());
        return searchCollectionPage;
    }

    @Override // com.onedrive.sdk.generated.IBaseSearchRequest
    public ISearchRequest expand(String str) {
        addQueryOption(new QueryOption("expand", str));
        return (SearchRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseSearchRequest
    public void get(ICallback<ISearchCollectionPage> iCallback) {
        IExecutors executors = getBaseRequest().getClient().getExecutors();
        executors.performOnBackground(new AnonymousClass1(executors, iCallback));
    }

    @Override // com.onedrive.sdk.generated.IBaseSearchRequest
    public ISearchRequest select(String str) {
        addQueryOption(new QueryOption("select", str));
        return (SearchRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseSearchRequest
    public ISearchRequest top(int i10) {
        addQueryOption(new QueryOption("top", i10 + ""));
        return (SearchRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseSearchRequest
    public ISearchCollectionPage get() {
        return buildFromResponse(send());
    }
}
