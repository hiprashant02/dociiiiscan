package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.IdentitySet;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.List;
import md.c;
/* loaded from: classes3.dex */
public class BaseShared implements IJsonBackedObject {
    @c("effectiveRoles")
    public List<String> effectiveRoles;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("owner")
    public IdentitySet owner;
    @c("scope")
    public String scope;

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
