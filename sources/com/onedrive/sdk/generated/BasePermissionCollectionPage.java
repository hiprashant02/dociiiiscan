package com.onedrive.sdk.generated;

import com.onedrive.sdk.extensions.IPermissionCollectionRequestBuilder;
import com.onedrive.sdk.extensions.Permission;
import com.onedrive.sdk.http.BaseCollectionPage;
/* loaded from: classes3.dex */
public class BasePermissionCollectionPage extends BaseCollectionPage<Permission, IPermissionCollectionRequestBuilder> implements IBasePermissionCollectionPage {
    public BasePermissionCollectionPage(BasePermissionCollectionResponse basePermissionCollectionResponse, IPermissionCollectionRequestBuilder iPermissionCollectionRequestBuilder) {
        super(basePermissionCollectionResponse.value, iPermissionCollectionRequestBuilder);
    }
}
