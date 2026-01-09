package com.onedrive.sdk.generated;

import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.IThumbnailRequest;
import com.onedrive.sdk.extensions.IThumbnailStreamRequestBuilder;
import com.onedrive.sdk.extensions.ThumbnailRequest;
import com.onedrive.sdk.extensions.ThumbnailStreamRequestBuilder;
import com.onedrive.sdk.http.BaseRequestBuilder;
import com.onedrive.sdk.options.Option;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseThumbnailRequestBuilder extends BaseRequestBuilder implements IBaseThumbnailRequestBuilder {
    public BaseThumbnailRequestBuilder(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list);
    }

    @Override // com.onedrive.sdk.generated.IBaseThumbnailRequestBuilder
    public IThumbnailRequest buildRequest() {
        return buildRequest(getOptions());
    }

    @Override // com.onedrive.sdk.generated.IBaseThumbnailRequestBuilder
    public IThumbnailStreamRequestBuilder getContent() {
        return new ThumbnailStreamRequestBuilder(getRequestUrlWithAdditionalSegment("content"), getClient(), null);
    }

    @Override // com.onedrive.sdk.generated.IBaseThumbnailRequestBuilder
    public IThumbnailRequest buildRequest(List<Option> list) {
        return new ThumbnailRequest(getRequestUrl(), getClient(), list);
    }
}
