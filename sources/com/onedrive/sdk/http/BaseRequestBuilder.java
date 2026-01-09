package com.onedrive.sdk.http;

import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.options.Option;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class BaseRequestBuilder implements IRequestBuilder {
    private final IOneDriveClient mClient;
    private final List<Option> mOptions;
    private final String mRequestUrl;

    public BaseRequestBuilder(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        ArrayList arrayList = new ArrayList();
        this.mOptions = arrayList;
        this.mRequestUrl = str;
        this.mClient = iOneDriveClient;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    @Override // com.onedrive.sdk.http.IRequestBuilder
    public IOneDriveClient getClient() {
        return this.mClient;
    }

    public List<Option> getOptions() {
        return Collections.unmodifiableList(this.mOptions);
    }

    @Override // com.onedrive.sdk.http.IRequestBuilder
    public String getRequestUrl() {
        return this.mRequestUrl;
    }

    @Override // com.onedrive.sdk.http.IRequestBuilder
    public String getRequestUrlWithAdditionalSegment(String str) {
        return this.mRequestUrl + "/" + str;
    }
}
