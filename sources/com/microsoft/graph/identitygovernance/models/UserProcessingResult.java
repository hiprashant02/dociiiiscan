package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.TaskProcessingResultCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.User;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserProcessingResult extends Entity {
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30661d;
    @a
    @c(alternate = {"FailedTasksCount"}, value = "failedTasksCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f30662e;
    @a
    @c(alternate = {"ProcessingStatus"}, value = "processingStatus")

    /* renamed from: f  reason: collision with root package name */
    public LifecycleWorkflowProcessingStatus f30663f;
    @a
    @c(alternate = {"ScheduledDateTime"}, value = "scheduledDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f30664g;
    @a
    @c(alternate = {"StartedDateTime"}, value = "startedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f30665h;
    @a
    @c(alternate = {"TotalTasksCount"}, value = "totalTasksCount")

    /* renamed from: i  reason: collision with root package name */
    public Integer f30666i;
    @a
    @c(alternate = {"TotalUnprocessedTasksCount"}, value = "totalUnprocessedTasksCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f30667j;
    @a
    @c(alternate = {"WorkflowExecutionType"}, value = "workflowExecutionType")

    /* renamed from: k  reason: collision with root package name */
    public WorkflowExecutionType f30668k;
    @a
    @c(alternate = {"WorkflowVersion"}, value = "workflowVersion")

    /* renamed from: l  reason: collision with root package name */
    public Integer f30669l;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: m  reason: collision with root package name */
    public User f30670m;
    @a
    @c(alternate = {"TaskProcessingResults"}, value = "taskProcessingResults")

    /* renamed from: n  reason: collision with root package name */
    public TaskProcessingResultCollectionPage f30671n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("taskProcessingResults")) {
            this.f30671n = (TaskProcessingResultCollectionPage) g0Var.b(kVar.s("taskProcessingResults"), TaskProcessingResultCollectionPage.class);
        }
    }
}
