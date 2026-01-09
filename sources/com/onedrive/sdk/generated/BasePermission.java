package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.IdentitySet;
import com.onedrive.sdk.extensions.ItemReference;
import com.onedrive.sdk.extensions.SharingInvitation;
import com.onedrive.sdk.extensions.SharingLink;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.List;
import md.c;
/* loaded from: classes3.dex */
public class BasePermission implements IJsonBackedObject {
    @c("grantedTo")
    public IdentitySet grantedTo;
    @c("id")

    /* renamed from: id  reason: collision with root package name */
    public String f40401id;
    @c("inheritedFrom")
    public ItemReference inheritedFrom;
    @c("invitation")
    public SharingInvitation invitation;
    @c("link")
    public SharingLink link;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("roles")
    public List<String> roles;
    @c("shareId")
    public String shareId;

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
