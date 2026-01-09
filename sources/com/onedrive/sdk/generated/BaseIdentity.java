package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.ThumbnailSet;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseIdentity implements IJsonBackedObject {
    @c("displayName")
    public String displayName;
    @c("id")

    /* renamed from: id  reason: collision with root package name */
    public String f40398id;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("thumbnails")
    public ThumbnailSet thumbnails;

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
