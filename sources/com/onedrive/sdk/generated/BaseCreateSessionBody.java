package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.ChunkedUploadSessionDescriptor;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseCreateSessionBody {
    @c("item")
    public ChunkedUploadSessionDescriptor item;
    private transient k mRawObject;
    private transient ISerializer mSerializer;

    public k getRawObject() {
        return this.mRawObject;
    }

    protected ISerializer getSerializer() {
        return this.mSerializer;
    }

    public void setRawObject(ISerializer iSerializer, k kVar) {
        this.mSerializer = iSerializer;
        this.mRawObject = kVar;
    }
}
