package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.TaskProcessingResultCollectionPage;
import com.microsoft.graph.identitygovernance.requests.UserProcessingResultCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Run extends Entity {
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30595d;
    @a
    @c(alternate = {"FailedTasksCount"}, value = "failedTasksCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f30596e;
    @a
    @c(alternate = {"FailedUsersCount"}, value = "failedUsersCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f30597f;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f30598g;
    @a
    @c(alternate = {"ProcessingStatus"}, value = "processingStatus")

    /* renamed from: h  reason: collision with root package name */
    public LifecycleWorkflowProcessingStatus f30599h;
    @a
    @c(alternate = {"ScheduledDateTime"}, value = "scheduledDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f30600i;
    @a
    @c(alternate = {"StartedDateTime"}, value = "startedDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f30601j;
    @a
    @c(alternate = {"SuccessfulUsersCount"}, value = "successfulUsersCount")

    /* renamed from: k  reason: collision with root package name */
    public Integer f30602k;
    @a
    @c(alternate = {"TotalTasksCount"}, value = "totalTasksCount")

    /* renamed from: l  reason: collision with root package name */
    public Integer f30603l;
    @a
    @c(alternate = {"TotalUnprocessedTasksCount"}, value = "totalUnprocessedTasksCount")

    /* renamed from: m  reason: collision with root package name */
    public Integer f30604m;
    @a
    @c(alternate = {"TotalUsersCount"}, value = "totalUsersCount")

    /* renamed from: n  reason: collision with root package name */
    public Integer f30605n;
    @a
    @c(alternate = {"WorkflowExecutionType"}, value = "workflowExecutionType")

    /* renamed from: o  reason: collision with root package name */
    public WorkflowExecutionType f30606o;
    @a
    @c(alternate = {"TaskProcessingResults"}, value = "taskProcessingResults")

    /* renamed from: p  reason: collision with root package name */
    public TaskProcessingResultCollectionPage f30607p;
    @a
    @c(alternate = {"UserProcessingResults"}, value = "userProcessingResults")

    /* renamed from: q  reason: collision with root package name */
    public UserProcessingResultCollectionPage f30608q;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("taskProcessingResults")) {
            this.f30607p = (TaskProcessingResultCollectionPage) g0Var.b(kVar.s("taskProcessingResults"), TaskProcessingResultCollectionPage.class);
        }
        if (kVar.v("userProcessingResults")) {
            this.f30608q = (UserProcessingResultCollectionPage) g0Var.b(kVar.s("userProcessingResults"), UserProcessingResultCollectionPage.class);
        }
    }
}
