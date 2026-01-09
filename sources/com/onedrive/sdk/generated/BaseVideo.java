package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseVideo implements IJsonBackedObject {
    @c("bitrate")
    public Integer bitrate;
    @c(IronSourceConstants.EVENTS_DURATION)
    public Long duration;
    @c("height")
    public Integer height;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("width")
    public Integer width;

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
