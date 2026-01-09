package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AccessPackageResourceRoleCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceScopeCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageResource extends Entity {
    @a
    @c(alternate = {"Attributes"}, value = "attributes")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<AccessPackageResourceAttribute> f30867d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f30868e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f30869f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f30870g;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f30871h;
    @a
    @c(alternate = {"OriginId"}, value = "originId")

    /* renamed from: i  reason: collision with root package name */
    public String f30872i;
    @a
    @c(alternate = {"OriginSystem"}, value = "originSystem")

    /* renamed from: j  reason: collision with root package name */
    public String f30873j;
    @a
    @c(alternate = {"Environment"}, value = "environment")

    /* renamed from: k  reason: collision with root package name */
    public AccessPackageResourceEnvironment f30874k;
    @a
    @c(alternate = {"Roles"}, value = "roles")

    /* renamed from: l  reason: collision with root package name */
    public AccessPackageResourceRoleCollectionPage f30875l;
    @a
    @c(alternate = {"Scopes"}, value = "scopes")

    /* renamed from: m  reason: collision with root package name */
    public AccessPackageResourceScopeCollectionPage f30876m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("roles")) {
            this.f30875l = (AccessPackageResourceRoleCollectionPage) g0Var.b(kVar.s("roles"), AccessPackageResourceRoleCollectionPage.class);
        }
        if (kVar.v("scopes")) {
            this.f30876m = (AccessPackageResourceScopeCollectionPage) g0Var.b(kVar.s("scopes"), AccessPackageResourceScopeCollectionPage.class);
        }
    }
}
