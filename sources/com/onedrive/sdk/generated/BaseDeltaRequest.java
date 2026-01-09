package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.extensions.DeltaCollectionPage;
import com.onedrive.sdk.extensions.DeltaRequest;
import com.onedrive.sdk.extensions.DeltaRequestBuilder;
import com.onedrive.sdk.extensions.IDeltaCollectionPage;
import com.onedrive.sdk.extensions.IDeltaRequest;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.http.BaseCollectionRequest;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseDeltaRequest extends BaseCollectionRequest<BaseDeltaCollectionResponse, IDeltaCollectionPage> implements IBaseDeltaRequest {

    /* renamed from: com.onedrive.sdk.generated.BaseDeltaRequest$1  reason: invalid class name */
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
                this.val$executors.performOnForeground((IExecutors) BaseDeltaRequest.this.get(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                this.val$executors.performOnForeground(e10, this.val$callback);
            }
        }
    }

    public BaseDeltaRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list, String str2) {
        super(str, iOneDriveClient, list, BaseDeltaCollectionResponse.class, IDeltaCollectionPage.class);
        if (str2 != null) {
            addQueryOption(new QueryOption("token", str2));
        }
    }

    public IDeltaCollectionPage buildFromResponse(BaseDeltaCollectionResponse baseDeltaCollectionResponse) {
        String str = baseDeltaCollectionResponse.nextLink;
        DeltaRequestBuilder deltaRequestBuilder = null;
        if (str != null) {
            deltaRequestBuilder = new DeltaRequestBuilder(str, getBaseRequest().getClient(), null, null);
        }
        DeltaCollectionPage deltaCollectionPage = new DeltaCollectionPage(baseDeltaCollectionResponse, deltaRequestBuilder);
        deltaCollectionPage.setRawObject(baseDeltaCollectionResponse.getSerializer(), baseDeltaCollectionResponse.getRawObject());
        return deltaCollectionPage;
    }

    @Override // com.onedrive.sdk.generated.IBaseDeltaRequest
    public IDeltaRequest expand(String str) {
        addQueryOption(new QueryOption("expand", str));
        return (DeltaRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseDeltaRequest
    public void get(ICallback<IDeltaCollectionPage> iCallback) {
        IExecutors executors = getBaseRequest().getClient().getExecutors();
        executors.performOnBackground(new AnonymousClass1(executors, iCallback));
    }

    @Override // com.onedrive.sdk.generated.IBaseDeltaRequest
    public IDeltaRequest select(String str) {
        addQueryOption(new QueryOption("select", str));
        return (DeltaRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseDeltaRequest
    public IDeltaRequest top(int i10) {
        addQueryOption(new QueryOption("top", i10 + ""));
        return (DeltaRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseDeltaRequest
    public IDeltaCollectionPage get() {
        return buildFromResponse(send());
    }
}
