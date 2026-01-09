package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Permission extends Entity {
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35615d;
    @a
    @c(alternate = {"GrantedTo"}, value = "grantedTo")
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f35616e;
    @a
    @c(alternate = {"GrantedToIdentities"}, value = "grantedToIdentities")
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<IdentitySet> f35617f;
    @a
    @c(alternate = {"GrantedToIdentitiesV2"}, value = "grantedToIdentitiesV2")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<SharePointIdentitySet> f35618g;
    @a
    @c(alternate = {"GrantedToV2"}, value = "grantedToV2")

    /* renamed from: h  reason: collision with root package name */
    public SharePointIdentitySet f35619h;
    @a
    @c(alternate = {"HasPassword"}, value = "hasPassword")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f35620i;
    @a
    @c(alternate = {"InheritedFrom"}, value = "inheritedFrom")

    /* renamed from: j  reason: collision with root package name */
    public ItemReference f35621j;
    @a
    @c(alternate = {"Invitation"}, value = "invitation")

    /* renamed from: k  reason: collision with root package name */
    public SharingInvitation f35622k;
    @a
    @c(alternate = {"Link"}, value = "link")

    /* renamed from: l  reason: collision with root package name */
    public SharingLink f35623l;
    @a
    @c(alternate = {"Roles"}, value = "roles")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f35624m;
    @a
    @c(alternate = {"ShareId"}, value = "shareId")

    /* renamed from: n  reason: collision with root package name */
    public String f35625n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
