package com.onedrive.sdk.http;

import com.google.gson.k;
import com.onedrive.sdk.http.IRequestBuilder;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import java.util.List;
/* loaded from: classes3.dex */
public interface IBaseCollectionPage<T1, T2 extends IRequestBuilder> extends IJsonBackedObject {
    List<T1> getCurrentPage();

    T2 getNextPage();

    k getRawObject();
}
