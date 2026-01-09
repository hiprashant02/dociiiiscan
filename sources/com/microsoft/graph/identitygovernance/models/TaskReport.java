package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.TaskProcessingResultCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TaskReport extends Entity {
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30639d;
    @a
    @c(alternate = {"FailedUsersCount"}, value = "failedUsersCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f30640e;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f30641f;
    @a
    @c(alternate = {"ProcessingStatus"}, value = "processingStatus")

    /* renamed from: g  reason: collision with root package name */
    public LifecycleWorkflowProcessingStatus f30642g;
    @a
    @c(alternate = {"RunId"}, value = "runId")

    /* renamed from: h  reason: collision with root package name */
    public String f30643h;
    @a
    @c(alternate = {"StartedDateTime"}, value = "startedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f30644i;
    @a
    @c(alternate = {"SuccessfulUsersCount"}, value = "successfulUsersCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f30645j;
    @a
    @c(alternate = {"TotalUsersCount"}, value = "totalUsersCount")

    /* renamed from: k  reason: collision with root package name */
    public Integer f30646k;
    @a
    @c(alternate = {"UnprocessedUsersCount"}, value = "unprocessedUsersCount")

    /* renamed from: l  reason: collision with root package name */
    public Integer f30647l;
    @a
    @c(alternate = {"Task"}, value = "task")

    /* renamed from: m  reason: collision with root package name */
    public Task f30648m;
    @a
    @c(alternate = {"TaskDefinition"}, value = "taskDefinition")

    /* renamed from: n  reason: collision with root package name */
    public TaskDefinition f30649n;
    @a
    @c(alternate = {"TaskProcessingResults"}, value = "taskProcessingResults")

    /* renamed from: o  reason: collision with root package name */
    public TaskProcessingResultCollectionPage f30650o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("taskProcessingResults")) {
            this.f30650o = (TaskProcessingResultCollectionPage) g0Var.b(kVar.s("taskProcessingResults"), TaskProcessingResultCollectionPage.class);
        }
    }
}
