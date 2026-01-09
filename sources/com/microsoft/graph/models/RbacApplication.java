package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.UnifiedRbacResourceNamespaceCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleAssignmentCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleAssignmentScheduleCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleAssignmentScheduleInstanceCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleAssignmentScheduleRequestCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleDefinitionCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleEligibilityScheduleCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleEligibilityScheduleInstanceCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleEligibilityScheduleRequestCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RbacApplication extends Entity {
    @a
    @c(alternate = {"ResourceNamespaces"}, value = "resourceNamespaces")

    /* renamed from: d  reason: collision with root package name */
    public UnifiedRbacResourceNamespaceCollectionPage f36273d;
    @a
    @c(alternate = {"RoleAssignments"}, value = "roleAssignments")

    /* renamed from: e  reason: collision with root package name */
    public UnifiedRoleAssignmentCollectionPage f36274e;
    @a
    @c(alternate = {"RoleDefinitions"}, value = "roleDefinitions")

    /* renamed from: f  reason: collision with root package name */
    public UnifiedRoleDefinitionCollectionPage f36275f;
    @a
    @c(alternate = {"RoleAssignmentScheduleInstances"}, value = "roleAssignmentScheduleInstances")

    /* renamed from: g  reason: collision with root package name */
    public UnifiedRoleAssignmentScheduleInstanceCollectionPage f36276g;
    @a
    @c(alternate = {"RoleAssignmentScheduleRequests"}, value = "roleAssignmentScheduleRequests")

    /* renamed from: h  reason: collision with root package name */
    public UnifiedRoleAssignmentScheduleRequestCollectionPage f36277h;
    @a
    @c(alternate = {"RoleAssignmentSchedules"}, value = "roleAssignmentSchedules")

    /* renamed from: i  reason: collision with root package name */
    public UnifiedRoleAssignmentScheduleCollectionPage f36278i;
    @a
    @c(alternate = {"RoleEligibilityScheduleInstances"}, value = "roleEligibilityScheduleInstances")

    /* renamed from: j  reason: collision with root package name */
    public UnifiedRoleEligibilityScheduleInstanceCollectionPage f36279j;
    @a
    @c(alternate = {"RoleEligibilityScheduleRequests"}, value = "roleEligibilityScheduleRequests")

    /* renamed from: k  reason: collision with root package name */
    public UnifiedRoleEligibilityScheduleRequestCollectionPage f36280k;
    @a
    @c(alternate = {"RoleEligibilitySchedules"}, value = "roleEligibilitySchedules")

    /* renamed from: l  reason: collision with root package name */
    public UnifiedRoleEligibilityScheduleCollectionPage f36281l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("resourceNamespaces")) {
            this.f36273d = (UnifiedRbacResourceNamespaceCollectionPage) g0Var.b(kVar.s("resourceNamespaces"), UnifiedRbacResourceNamespaceCollectionPage.class);
        }
        if (kVar.v("roleAssignments")) {
            this.f36274e = (UnifiedRoleAssignmentCollectionPage) g0Var.b(kVar.s("roleAssignments"), UnifiedRoleAssignmentCollectionPage.class);
        }
        if (kVar.v("roleDefinitions")) {
            this.f36275f = (UnifiedRoleDefinitionCollectionPage) g0Var.b(kVar.s("roleDefinitions"), UnifiedRoleDefinitionCollectionPage.class);
        }
        if (kVar.v("roleAssignmentScheduleInstances")) {
            this.f36276g = (UnifiedRoleAssignmentScheduleInstanceCollectionPage) g0Var.b(kVar.s("roleAssignmentScheduleInstances"), UnifiedRoleAssignmentScheduleInstanceCollectionPage.class);
        }
        if (kVar.v("roleAssignmentScheduleRequests")) {
            this.f36277h = (UnifiedRoleAssignmentScheduleRequestCollectionPage) g0Var.b(kVar.s("roleAssignmentScheduleRequests"), UnifiedRoleAssignmentScheduleRequestCollectionPage.class);
        }
        if (kVar.v("roleAssignmentSchedules")) {
            this.f36278i = (UnifiedRoleAssignmentScheduleCollectionPage) g0Var.b(kVar.s("roleAssignmentSchedules"), UnifiedRoleAssignmentScheduleCollectionPage.class);
        }
        if (kVar.v("roleEligibilityScheduleInstances")) {
            this.f36279j = (UnifiedRoleEligibilityScheduleInstanceCollectionPage) g0Var.b(kVar.s("roleEligibilityScheduleInstances"), UnifiedRoleEligibilityScheduleInstanceCollectionPage.class);
        }
        if (kVar.v("roleEligibilityScheduleRequests")) {
            this.f36280k = (UnifiedRoleEligibilityScheduleRequestCollectionPage) g0Var.b(kVar.s("roleEligibilityScheduleRequests"), UnifiedRoleEligibilityScheduleRequestCollectionPage.class);
        }
        if (kVar.v("roleEligibilitySchedules")) {
            this.f36281l = (UnifiedRoleEligibilityScheduleCollectionPage) g0Var.b(kVar.s("roleEligibilitySchedules"), UnifiedRoleEligibilityScheduleCollectionPage.class);
        }
    }
}
