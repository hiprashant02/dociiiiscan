package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.Calendar;
import md.c;
/* loaded from: classes3.dex */
public class BaseFileSystemInfo implements IJsonBackedObject {
    @c("createdDateTime")
    public Calendar createdDateTime;
    @c("lastModifiedDateTime")
    public Calendar lastModifiedDateTime;
    private transient k mRawObject;
    private transient ISerializer mSerializer;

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
