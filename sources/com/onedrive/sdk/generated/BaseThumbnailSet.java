package com.onedrive.sdk.generated;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.onedrive.sdk.extensions.Thumbnail;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseThumbnailSet implements IJsonBackedObject {
    @c("id")

    /* renamed from: id  reason: collision with root package name */
    public String f40403id;
    @c("large")
    public Thumbnail large;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("medium")
    public Thumbnail medium;
    @c("small")
    public Thumbnail small;
    @c(BoxEvent.FIELD_SOURCE)
    public Thumbnail source;

    public k getRawObject() {
        return this.mRawObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ISerializer getSerializer() {
        return this.mSerializer;
    }

    @Override // com.onedrive.sdk.serializer.IJsonBackedObject
    public void setRawObject(ISerializer iSerializer, k kVar) {
        this.mSerializer = iSerializer;
        this.mRawObject = kVar;
    }
}
