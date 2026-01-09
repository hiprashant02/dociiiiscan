package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.Identity;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseOpenWithApp implements IJsonBackedObject {
    @c("app")
    public Identity app;
    @c("editPostParameters")
    public String editPostParameters;
    @c("editUrl")
    public String editUrl;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("viewPostParameters")
    public String viewPostParameters;
    @c("viewUrl")
    public String viewUrl;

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
