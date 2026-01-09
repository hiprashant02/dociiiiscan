package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.IPermissionCollectionPage;
import com.onedrive.sdk.extensions.IPermissionCollectionRequest;
import com.onedrive.sdk.extensions.PermissionCollectionPage;
import com.onedrive.sdk.extensions.PermissionCollectionRequest;
import com.onedrive.sdk.extensions.PermissionCollectionRequestBuilder;
import com.onedrive.sdk.http.BaseCollectionRequest;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BasePermissionCollectionRequest extends BaseCollectionRequest<BasePermissionCollectionResponse, IPermissionCollectionPage> implements IBasePermissionCollectionRequest {

    /* renamed from: com.onedrive.sdk.generated.BasePermissionCollectionRequest$1  reason: invalid class name */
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
                this.val$executors.performOnForeground((IExecutors) BasePermissionCollectionRequest.this.get(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                this.val$executors.performOnForeground(e10, this.val$callback);
            }
        }
    }

    public BasePermissionCollectionRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, BasePermissionCollectionResponse.class, IPermissionCollectionPage.class);
    }

    public IPermissionCollectionPage buildFromResponse(BasePermissionCollectionResponse basePermissionCollectionResponse) {
        String str = basePermissionCollectionResponse.nextLink;
        PermissionCollectionRequestBuilder permissionCollectionRequestBuilder = null;
        if (str != null) {
            permissionCollectionRequestBuilder = new PermissionCollectionRequestBuilder(str, getBaseRequest().getClient(), null);
        }
        PermissionCollectionPage permissionCollectionPage = new PermissionCollectionPage(basePermissionCollectionResponse, permissionCollectionRequestBuilder);
        permissionCollectionPage.setRawObject(basePermissionCollectionResponse.getSerializer(), basePermissionCollectionResponse.getRawObject());
        return permissionCollectionPage;
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionCollectionRequest
    public IPermissionCollectionRequest expand(String str) {
        addQueryOption(new QueryOption("expand", str));
        return (PermissionCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionCollectionRequest
    public void get(ICallback<IPermissionCollectionPage> iCallback) {
        IExecutors executors = getBaseRequest().getClient().getExecutors();
        executors.performOnBackground(new AnonymousClass1(executors, iCallback));
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionCollectionRequest
    public IPermissionCollectionRequest select(String str) {
        addQueryOption(new QueryOption("select", str));
        return (PermissionCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionCollectionRequest
    public IPermissionCollectionRequest top(int i10) {
        addQueryOption(new QueryOption("top", i10 + ""));
        return (PermissionCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionCollectionRequest
    public IPermissionCollectionPage get() {
        return buildFromResponse(send());
    }
}
