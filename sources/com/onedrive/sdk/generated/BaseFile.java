package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.Hashes;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseFile implements IJsonBackedObject {
    @c("hashes")
    public Hashes hashes;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("mimeType")
    public String mimeType;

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
