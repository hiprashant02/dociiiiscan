package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AccessPackageAssignmentCollectionPage;
import com.microsoft.graph.requests.AccessPackageAssignmentPolicyCollectionPage;
import com.microsoft.graph.requests.AccessPackageAssignmentRequestCollectionPage;
import com.microsoft.graph.requests.AccessPackageCatalogCollectionPage;
import com.microsoft.graph.requests.AccessPackageCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceEnvironmentCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceRequestCollectionPage;
import com.microsoft.graph.requests.AccessPackageResourceRoleScopeCollectionPage;
import com.microsoft.graph.requests.ApprovalCollectionPage;
import com.microsoft.graph.requests.ConnectedOrganizationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EntitlementManagement extends Entity {
    @a
    @c(alternate = {"AccessPackageAssignmentApprovals"}, value = "accessPackageAssignmentApprovals")

    /* renamed from: d  reason: collision with root package name */
    public ApprovalCollectionPage f33682d;
    @a
    @c(alternate = {"AccessPackages"}, value = "accessPackages")

    /* renamed from: e  reason: collision with root package name */
    public AccessPackageCollectionPage f33683e;
    @a
    @c(alternate = {"AssignmentPolicies"}, value = "assignmentPolicies")

    /* renamed from: f  reason: collision with root package name */
    public AccessPackageAssignmentPolicyCollectionPage f33684f;
    @a
    @c(alternate = {"AssignmentRequests"}, value = "assignmentRequests")

    /* renamed from: g  reason: collision with root package name */
    public AccessPackageAssignmentRequestCollectionPage f33685g;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: h  reason: collision with root package name */
    public AccessPackageAssignmentCollectionPage f33686h;
    @a
    @c(alternate = {"Catalogs"}, value = "catalogs")

    /* renamed from: i  reason: collision with root package name */
    public AccessPackageCatalogCollectionPage f33687i;
    @a
    @c(alternate = {"ConnectedOrganizations"}, value = "connectedOrganizations")

    /* renamed from: j  reason: collision with root package name */
    public ConnectedOrganizationCollectionPage f33688j;
    @a
    @c(alternate = {"ResourceEnvironments"}, value = "resourceEnvironments")

    /* renamed from: k  reason: collision with root package name */
    public AccessPackageResourceEnvironmentCollectionPage f33689k;
    @a
    @c(alternate = {"ResourceRequests"}, value = "resourceRequests")

    /* renamed from: l  reason: collision with root package name */
    public AccessPackageResourceRequestCollectionPage f33690l;
    @a
    @c(alternate = {"ResourceRoleScopes"}, value = "resourceRoleScopes")

    /* renamed from: m  reason: collision with root package name */
    public AccessPackageResourceRoleScopeCollectionPage f33691m;
    @a
    @c(alternate = {"Resources"}, value = "resources")

    /* renamed from: n  reason: collision with root package name */
    public AccessPackageResourceCollectionPage f33692n;
    @a
    @c(alternate = {"Settings"}, value = "settings")

    /* renamed from: o  reason: collision with root package name */
    public EntitlementManagementSettings f33693o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("accessPackageAssignmentApprovals")) {
            this.f33682d = (ApprovalCollectionPage) g0Var.b(kVar.s("accessPackageAssignmentApprovals"), ApprovalCollectionPage.class);
        }
        if (kVar.v("accessPackages")) {
            this.f33683e = (AccessPackageCollectionPage) g0Var.b(kVar.s("accessPackages"), AccessPackageCollectionPage.class);
        }
        if (kVar.v("assignmentPolicies")) {
            this.f33684f = (AccessPackageAssignmentPolicyCollectionPage) g0Var.b(kVar.s("assignmentPolicies"), AccessPackageAssignmentPolicyCollectionPage.class);
        }
        if (kVar.v("assignmentRequests")) {
            this.f33685g = (AccessPackageAssignmentRequestCollectionPage) g0Var.b(kVar.s("assignmentRequests"), AccessPackageAssignmentRequestCollectionPage.class);
        }
        if (kVar.v("assignments")) {
            this.f33686h = (AccessPackageAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), AccessPackageAssignmentCollectionPage.class);
        }
        if (kVar.v("catalogs")) {
            this.f33687i = (AccessPackageCatalogCollectionPage) g0Var.b(kVar.s("catalogs"), AccessPackageCatalogCollectionPage.class);
        }
        if (kVar.v("connectedOrganizations")) {
            this.f33688j = (ConnectedOrganizationCollectionPage) g0Var.b(kVar.s("connectedOrganizations"), ConnectedOrganizationCollectionPage.class);
        }
        if (kVar.v("resourceEnvironments")) {
            this.f33689k = (AccessPackageResourceEnvironmentCollectionPage) g0Var.b(kVar.s("resourceEnvironments"), AccessPackageResourceEnvironmentCollectionPage.class);
        }
        if (kVar.v("resourceRequests")) {
            this.f33690l = (AccessPackageResourceRequestCollectionPage) g0Var.b(kVar.s("resourceRequests"), AccessPackageResourceRequestCollectionPage.class);
        }
        if (kVar.v("resourceRoleScopes")) {
            this.f33691m = (AccessPackageResourceRoleScopeCollectionPage) g0Var.b(kVar.s("resourceRoleScopes"), AccessPackageResourceRoleScopeCollectionPage.class);
        }
        if (kVar.v("resources")) {
            this.f33692n = (AccessPackageResourceCollectionPage) g0Var.b(kVar.s("resources"), AccessPackageResourceCollectionPage.class);
        }
    }
}
