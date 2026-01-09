package com.onedrive.sdk.generated;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.ironsource.b9;
import com.onedrive.sdk.extensions.Identity;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseIdentitySet implements IJsonBackedObject {
    @c("application")
    public Identity application;
    @c(b9.h.G)
    public Identity device;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c(BoxUser.TYPE)
    public Identity user;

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
