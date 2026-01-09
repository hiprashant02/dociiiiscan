package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ApprovalCollectionPage;
import com.microsoft.graph.requests.PrivilegedAccessGroupAssignmentScheduleCollectionPage;
import com.microsoft.graph.requests.PrivilegedAccessGroupAssignmentScheduleInstanceCollectionPage;
import com.microsoft.graph.requests.PrivilegedAccessGroupAssignmentScheduleRequestCollectionPage;
import com.microsoft.graph.requests.PrivilegedAccessGroupEligibilityScheduleCollectionPage;
import com.microsoft.graph.requests.PrivilegedAccessGroupEligibilityScheduleInstanceCollectionPage;
import com.microsoft.graph.requests.PrivilegedAccessGroupEligibilityScheduleRequestCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrivilegedAccessGroup extends Entity {
    @a
    @c(alternate = {"AssignmentApprovals"}, value = "assignmentApprovals")

    /* renamed from: d  reason: collision with root package name */
    public ApprovalCollectionPage f36097d;
    @a
    @c(alternate = {"AssignmentScheduleInstances"}, value = "assignmentScheduleInstances")

    /* renamed from: e  reason: collision with root package name */
    public PrivilegedAccessGroupAssignmentScheduleInstanceCollectionPage f36098e;
    @a
    @c(alternate = {"AssignmentScheduleRequests"}, value = "assignmentScheduleRequests")

    /* renamed from: f  reason: collision with root package name */
    public PrivilegedAccessGroupAssignmentScheduleRequestCollectionPage f36099f;
    @a
    @c(alternate = {"AssignmentSchedules"}, value = "assignmentSchedules")

    /* renamed from: g  reason: collision with root package name */
    public PrivilegedAccessGroupAssignmentScheduleCollectionPage f36100g;
    @a
    @c(alternate = {"EligibilityScheduleInstances"}, value = "eligibilityScheduleInstances")

    /* renamed from: h  reason: collision with root package name */
    public PrivilegedAccessGroupEligibilityScheduleInstanceCollectionPage f36101h;
    @a
    @c(alternate = {"EligibilityScheduleRequests"}, value = "eligibilityScheduleRequests")

    /* renamed from: i  reason: collision with root package name */
    public PrivilegedAccessGroupEligibilityScheduleRequestCollectionPage f36102i;
    @a
    @c(alternate = {"EligibilitySchedules"}, value = "eligibilitySchedules")

    /* renamed from: j  reason: collision with root package name */
    public PrivilegedAccessGroupEligibilityScheduleCollectionPage f36103j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignmentApprovals")) {
            this.f36097d = (ApprovalCollectionPage) g0Var.b(kVar.s("assignmentApprovals"), ApprovalCollectionPage.class);
        }
        if (kVar.v("assignmentScheduleInstances")) {
            this.f36098e = (PrivilegedAccessGroupAssignmentScheduleInstanceCollectionPage) g0Var.b(kVar.s("assignmentScheduleInstances"), PrivilegedAccessGroupAssignmentScheduleInstanceCollectionPage.class);
        }
        if (kVar.v("assignmentScheduleRequests")) {
            this.f36099f = (PrivilegedAccessGroupAssignmentScheduleRequestCollectionPage) g0Var.b(kVar.s("assignmentScheduleRequests"), PrivilegedAccessGroupAssignmentScheduleRequestCollectionPage.class);
        }
        if (kVar.v("assignmentSchedules")) {
            this.f36100g = (PrivilegedAccessGroupAssignmentScheduleCollectionPage) g0Var.b(kVar.s("assignmentSchedules"), PrivilegedAccessGroupAssignmentScheduleCollectionPage.class);
        }
        if (kVar.v("eligibilityScheduleInstances")) {
            this.f36101h = (PrivilegedAccessGroupEligibilityScheduleInstanceCollectionPage) g0Var.b(kVar.s("eligibilityScheduleInstances"), PrivilegedAccessGroupEligibilityScheduleInstanceCollectionPage.class);
        }
        if (kVar.v("eligibilityScheduleRequests")) {
            this.f36102i = (PrivilegedAccessGroupEligibilityScheduleRequestCollectionPage) g0Var.b(kVar.s("eligibilityScheduleRequests"), PrivilegedAccessGroupEligibilityScheduleRequestCollectionPage.class);
        }
        if (kVar.v("eligibilitySchedules")) {
            this.f36103j = (PrivilegedAccessGroupEligibilityScheduleCollectionPage) g0Var.b(kVar.s("eligibilitySchedules"), PrivilegedAccessGroupEligibilityScheduleCollectionPage.class);
        }
    }
}
