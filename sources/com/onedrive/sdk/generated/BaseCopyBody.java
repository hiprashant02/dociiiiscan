package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.ItemReference;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseCopyBody {
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("name")
    public String name;
    @c("parentReference")
    public ItemReference parentReference;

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
