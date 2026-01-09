package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.IdentitySet;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseSharingInvitation implements IJsonBackedObject {
    @c("email")
    public String email;
    @c("inviteErrorResolveUrl")
    public String inviteErrorResolveUrl;
    @c("invitedBy")
    public IdentitySet invitedBy;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("sendInvitationStatus")
    public String sendInvitationStatus;
    @c("signInRequired")
    public Boolean signInRequired;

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
