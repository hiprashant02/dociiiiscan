package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AccessPackageCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceRoleCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceScopeCollectionPage;
import com.microsoft.graph.requests.CustomCalloutExtensionCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageCatalog extends Entity {
    @a
    @c(alternate = {"CatalogType"}, value = "catalogType")

    /* renamed from: d  reason: collision with root package name */
    public AccessPackageCatalogType f30844d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f30845e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f30846f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f30847g;
    @a
    @c(alternate = {"IsExternallyVisible"}, value = "isExternallyVisible")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f30848h;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f30849i;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: j  reason: collision with root package name */
    public AccessPackageCatalogState f30850j;

    /* renamed from: k  reason: collision with root package name */
    public AccessPackageCollectionPage f30851k;
    @a
    @c(alternate = {"CustomWorkflowExtensions"}, value = "customWorkflowExtensions")

    /* renamed from: l  reason: collision with root package name */
    public CustomCalloutExtensionCollectionPage f30852l;
    @a
    @c(alternate = {"ResourceRoles"}, value = "resourceRoles")

    /* renamed from: m  reason: collision with root package name */
    public AccessPackageResourceRoleCollectionPage f30853m;
    @a
    @c(alternate = {"Resources"}, value = "resources")

    /* renamed from: n  reason: collision with root package name */
    public AccessPackageResourceCollectionPage f30854n;
    @a
    @c(alternate = {"ResourceScopes"}, value = "resourceScopes")

    /* renamed from: o  reason: collision with root package name */
    public AccessPackageResourceScopeCollectionPage f30855o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("accessPackages")) {
            this.f30851k = (AccessPackageCollectionPage) g0Var.b(kVar.s("accessPackages"), AccessPackageCollectionPage.class);
        }
        if (kVar.v("customWorkflowExtensions")) {
            this.f30852l = (CustomCalloutExtensionCollectionPage) g0Var.b(kVar.s("customWorkflowExtensions"), CustomCalloutExtensionCollectionPage.class);
        }
        if (kVar.v("resourceRoles")) {
            this.f30853m = (AccessPackageResourceRoleCollectionPage) g0Var.b(kVar.s("resourceRoles"), AccessPackageResourceRoleCollectionPage.class);
        }
        if (kVar.v("resources")) {
            this.f30854n = (AccessPackageResourceCollectionPage) g0Var.b(kVar.s("resources"), AccessPackageResourceCollectionPage.class);
        }
        if (kVar.v("resourceScopes")) {
            this.f30855o = (AccessPackageResourceScopeCollectionPage) g0Var.b(kVar.s("resourceScopes"), AccessPackageResourceScopeCollectionPage.class);
        }
    }
}
