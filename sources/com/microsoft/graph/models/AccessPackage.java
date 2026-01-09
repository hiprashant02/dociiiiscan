package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AccessPackageAssignmentPolicyCollectionPage;
import com.microsoft.graph.requests.AccessPackageCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceRoleScopeCollectionPage;
import com.microsoft.graph.requests.GroupCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackage extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30726d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f30727e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f30728f;
    @a
    @c(alternate = {"IsHidden"}, value = "isHidden")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f30729g;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f30730h;

    /* renamed from: i  reason: collision with root package name */
    public AccessPackageCollectionPage f30731i;
    @a
    @c(alternate = {"AssignmentPolicies"}, value = "assignmentPolicies")

    /* renamed from: j  reason: collision with root package name */
    public AccessPackageAssignmentPolicyCollectionPage f30732j;
    @a
    @c(alternate = {"Catalog"}, value = "catalog")

    /* renamed from: k  reason: collision with root package name */
    public AccessPackageCatalog f30733k;

    /* renamed from: l  reason: collision with root package name */
    public AccessPackageCollectionPage f30734l;
    @a
    @c(alternate = {"IncompatibleGroups"}, value = "incompatibleGroups")

    /* renamed from: m  reason: collision with root package name */
    public GroupCollectionPage f30735m;
    @a
    @c(alternate = {"ResourceRoleScopes"}, value = "resourceRoleScopes")

    /* renamed from: n  reason: collision with root package name */
    public AccessPackageResourceRoleScopeCollectionPage f30736n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("accessPackagesIncompatibleWith")) {
            this.f30731i = (AccessPackageCollectionPage) g0Var.b(kVar.s("accessPackagesIncompatibleWith"), AccessPackageCollectionPage.class);
        }
        if (kVar.v("assignmentPolicies")) {
            this.f30732j = (AccessPackageAssignmentPolicyCollectionPage) g0Var.b(kVar.s("assignmentPolicies"), AccessPackageAssignmentPolicyCollectionPage.class);
        }
        if (kVar.v("incompatibleAccessPackages")) {
            this.f30734l = (AccessPackageCollectionPage) g0Var.b(kVar.s("incompatibleAccessPackages"), AccessPackageCollectionPage.class);
        }
        if (kVar.v("incompatibleGroups")) {
            this.f30735m = (GroupCollectionPage) g0Var.b(kVar.s("incompatibleGroups"), GroupCollectionPage.class);
        }
        if (kVar.v("resourceRoleScopes")) {
            this.f30736n = (AccessPackageResourceRoleScopeCollectionPage) g0Var.b(kVar.s("resourceRoleScopes"), AccessPackageResourceRoleScopeCollectionPage.class);
        }
    }
}
