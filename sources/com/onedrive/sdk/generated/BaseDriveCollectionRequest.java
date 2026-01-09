package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.extensions.DriveCollectionPage;
import com.onedrive.sdk.extensions.DriveCollectionRequest;
import com.onedrive.sdk.extensions.DriveCollectionRequestBuilder;
import com.onedrive.sdk.extensions.IDriveCollectionPage;
import com.onedrive.sdk.extensions.IDriveCollectionRequest;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.http.BaseCollectionRequest;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseDriveCollectionRequest extends BaseCollectionRequest<BaseDriveCollectionResponse, IDriveCollectionPage> implements IBaseDriveCollectionRequest {

    /* renamed from: com.onedrive.sdk.generated.BaseDriveCollectionRequest$1  reason: invalid class name */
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
                this.val$executors.performOnForeground((IExecutors) BaseDriveCollectionRequest.this.get(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                this.val$executors.performOnForeground(e10, this.val$callback);
            }
        }
    }

    public BaseDriveCollectionRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, BaseDriveCollectionResponse.class, IDriveCollectionPage.class);
    }

    public IDriveCollectionPage buildFromResponse(BaseDriveCollectionResponse baseDriveCollectionResponse) {
        String str = baseDriveCollectionResponse.nextLink;
        DriveCollectionRequestBuilder driveCollectionRequestBuilder = null;
        if (str != null) {
            driveCollectionRequestBuilder = new DriveCollectionRequestBuilder(str, getBaseRequest().getClient(), null);
        }
        DriveCollectionPage driveCollectionPage = new DriveCollectionPage(baseDriveCollectionResponse, driveCollectionRequestBuilder);
        driveCollectionPage.setRawObject(baseDriveCollectionResponse.getSerializer(), baseDriveCollectionResponse.getRawObject());
        return driveCollectionPage;
    }

    @Override // com.onedrive.sdk.generated.IBaseDriveCollectionRequest
    public IDriveCollectionRequest expand(String str) {
        addQueryOption(new QueryOption("expand", str));
        return (DriveCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseDriveCollectionRequest
    public void get(ICallback<IDriveCollectionPage> iCallback) {
        IExecutors executors = getBaseRequest().getClient().getExecutors();
        executors.performOnBackground(new AnonymousClass1(executors, iCallback));
    }

    @Override // com.onedrive.sdk.generated.IBaseDriveCollectionRequest
    public IDriveCollectionRequest select(String str) {
        addQueryOption(new QueryOption("select", str));
        return (DriveCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseDriveCollectionRequest
    public IDriveCollectionRequest top(int i10) {
        addQueryOption(new QueryOption("top", i10 + ""));
        return (DriveCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseDriveCollectionRequest
    public IDriveCollectionPage get() {
        return buildFromResponse(send());
    }
}
