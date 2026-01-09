package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.Identity;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseSharingLink implements IJsonBackedObject {
    @c("application")
    public Identity application;
    @c("configuratorUrl")
    public String configuratorUrl;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("type")
    public String type;
    @c("webHtml")
    public String webHtml;
    @c("webUrl")
    public String webUrl;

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
