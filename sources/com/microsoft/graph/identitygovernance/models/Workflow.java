package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.RunCollectionPage;
import com.microsoft.graph.identitygovernance.requests.TaskReportCollectionPage;
import com.microsoft.graph.identitygovernance.requests.UserProcessingResultCollectionPage;
import com.microsoft.graph.identitygovernance.requests.WorkflowVersionCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Workflow extends WorkflowBase {
    @a
    @c(alternate = {"DeletedDateTime"}, value = "deletedDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f30686n;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: o  reason: collision with root package name */
    public String f30687o;
    @a
    @c(alternate = {"NextScheduleRunDateTime"}, value = "nextScheduleRunDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f30688p;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: q  reason: collision with root package name */
    public Integer f30689q;

    /* renamed from: r  reason: collision with root package name */
    public UserProcessingResultCollectionPage f30690r;
    @a
    @c(alternate = {"Runs"}, value = "runs")

    /* renamed from: s  reason: collision with root package name */
    public RunCollectionPage f30691s;
    @a
    @c(alternate = {"TaskReports"}, value = "taskReports")

    /* renamed from: t  reason: collision with root package name */
    public TaskReportCollectionPage f30692t;
    @a
    @c(alternate = {"UserProcessingResults"}, value = "userProcessingResults")

    /* renamed from: u  reason: collision with root package name */
    public UserProcessingResultCollectionPage f30693u;
    @a
    @c(alternate = {"Versions"}, value = "versions")

    /* renamed from: v  reason: collision with root package name */
    public WorkflowVersionCollectionPage f30694v;

    @Override // com.microsoft.graph.identitygovernance.models.WorkflowBase, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("executionScope")) {
            this.f30690r = (UserProcessingResultCollectionPage) g0Var.b(kVar.s("executionScope"), UserProcessingResultCollectionPage.class);
        }
        if (kVar.v("runs")) {
            this.f30691s = (RunCollectionPage) g0Var.b(kVar.s("runs"), RunCollectionPage.class);
        }
        if (kVar.v("taskReports")) {
            this.f30692t = (TaskReportCollectionPage) g0Var.b(kVar.s("taskReports"), TaskReportCollectionPage.class);
        }
        if (kVar.v("userProcessingResults")) {
            this.f30693u = (UserProcessingResultCollectionPage) g0Var.b(kVar.s("userProcessingResults"), UserProcessingResultCollectionPage.class);
        }
        if (kVar.v("versions")) {
            this.f30694v = (WorkflowVersionCollectionPage) g0Var.b(kVar.s("versions"), WorkflowVersionCollectionPage.class);
        }
    }
}
