package com.onedrive.sdk.http;

import com.google.gson.k;
import com.onedrive.sdk.http.IRequestBuilder;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.Collections;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class BaseCollectionPage<T1, T2 extends IRequestBuilder> implements IBaseCollectionPage<T1, T2> {
    private final List<T1> mPageContents;
    private transient k mRawObject;
    private final T2 mRequestBuilder;
    private transient ISerializer mSerializer;

    public BaseCollectionPage(List<T1> list, T2 t22) {
        this.mPageContents = Collections.unmodifiableList(list);
        this.mRequestBuilder = t22;
    }

    @Override // com.onedrive.sdk.http.IBaseCollectionPage
    public List<T1> getCurrentPage() {
        return this.mPageContents;
    }

    @Override // com.onedrive.sdk.http.IBaseCollectionPage
    public T2 getNextPage() {
        return this.mRequestBuilder;
    }

    @Override // com.onedrive.sdk.http.IBaseCollectionPage
    public k getRawObject() {
        return this.mRawObject;
    }

    protected ISerializer getSerializer() {
        return this.mSerializer;
    }

    @Override // com.onedrive.sdk.serializer.IJsonBackedObject
    public void setRawObject(ISerializer iSerializer, k kVar) {
        this.mSerializer = iSerializer;
        this.mRawObject = kVar;
    }
}
