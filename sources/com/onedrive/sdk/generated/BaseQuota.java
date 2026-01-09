package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.ironsource.b9;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseQuota implements IJsonBackedObject {
    @c("deleted")
    public Long deleted;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("remaining")
    public Long remaining;
    @c("state")
    public String state;
    @c(b9.h.f23630l)
    public Long total;
    @c("used")
    public Long used;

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
