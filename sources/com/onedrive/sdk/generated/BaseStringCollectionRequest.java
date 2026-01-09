package com.onedrive.sdk.generated;

import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.IStringCollectionPage;
import com.onedrive.sdk.extensions.IStringCollectionRequest;
import com.onedrive.sdk.extensions.StringCollectionPage;
import com.onedrive.sdk.extensions.StringCollectionRequest;
import com.onedrive.sdk.extensions.StringCollectionRequestBuilder;
import com.onedrive.sdk.http.BaseCollectionRequest;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseStringCollectionRequest extends BaseCollectionRequest<BaseStringCollectionResponse, IStringCollectionPage> implements IBaseStringCollectionRequest {
    public BaseStringCollectionRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, BaseStringCollectionResponse.class, IStringCollectionPage.class);
    }

    public IStringCollectionPage buildFromResponse(BaseStringCollectionResponse baseStringCollectionResponse) {
        String str = baseStringCollectionResponse.nextLink;
        StringCollectionRequestBuilder stringCollectionRequestBuilder = null;
        if (str != null) {
            stringCollectionRequestBuilder = new StringCollectionRequestBuilder(str, getBaseRequest().getClient(), null);
        }
        StringCollectionPage stringCollectionPage = new StringCollectionPage(baseStringCollectionResponse, stringCollectionRequestBuilder);
        stringCollectionPage.setRawObject(baseStringCollectionResponse.getSerializer(), baseStringCollectionResponse.getRawObject());
        return stringCollectionPage;
    }

    @Override // com.onedrive.sdk.generated.IBaseStringCollectionRequest
    public IStringCollectionRequest expand(String str) {
        addQueryOption(new QueryOption("expand", str));
        return (StringCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseStringCollectionRequest
    public IStringCollectionRequest select(String str) {
        addQueryOption(new QueryOption("select", str));
        return (StringCollectionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseStringCollectionRequest
    public IStringCollectionRequest top(int i10) {
        addQueryOption(new QueryOption("top", i10 + ""));
        return (StringCollectionRequest) this;
    }
}
