package com.onedrive.sdk.http;

import com.google.gson.k;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.a;
import md.c;
/* loaded from: classes3.dex */
public class OneDriveErrorResponse implements IJsonBackedObject {
    @c("error")
    public OneDriveError error;
    @a(deserialize = false, serialize = false)
    public k rawObject;

    @Override // com.onedrive.sdk.serializer.IJsonBackedObject
    public void setRawObject(ISerializer iSerializer, k kVar) {
        this.rawObject = kVar;
    }
}
