package com.onedrive.sdk.generated;

import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.IShareCollectionPage;
import com.onedrive.sdk.extensions.IShareCollectionRequest;
import com.onedrive.sdk.extensions.ShareCollectionPage;
import com.onedrive.sdk.extensions.ShareCollectionRequest;
import com.onedrive.sdk.extensions.ShareCollectionRequestBuilder;
import com.onedrive.sdk.http.BaseCollectionRequest;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseShareCollectionRequest extends BaseCollectionRequest<BaseShareCollectionResponse, IShareCollectionPage> implements IBaseShareCollectionRequest {
    public BaseShareCollectionRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, BaseShareCollectionResponse.class, IShareCollectionPage.class);
    }

    public IShareCollectionPage buildFromResponse(BaseShareCollectionResponse baseShareCollectionResponse) {
        String str = baseShareCollectionResponse.nextLink;
        ShareCollectionRequestBuilder shareCollectionRequestBuilder = null;
        if (str != null) {
            shareCollectionRequestBuilder = new ShareCollectionRequestBuilder(str, getBaseRequest().getClient(), null);
        }
        ShareCollectionPage shareCollectionPage = new ShareCollectionPage(baseShareCollectionResponse, shareCollectionRequestBuilder);
        shareCollectionPage.setRawObject(baseShareCollectionResponse.getSerializer(), baseShareCollectionResponse.getRawObject());
        return shareCollectionPage;
    }

    @Override // com.onedrive.sdk.generated.IBaseShareCollectionRequest
    public IShareCollectionRequest expand(String str) {
        addQueryOption(new QueryOption("expand", str));
        return (ShareCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseShareCollectionRequest
    public IShareCollectionRequest select(String str) {
        addQueryOption(new QueryOption("select", str));
        return (ShareCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseShareCollectionRequest
    public IShareCollectionRequest top(int i10) {
        addQueryOption(new QueryOption("top", i10 + ""));
        return (ShareCollectionRequest) this;
    }
}
