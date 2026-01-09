package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TaskReportSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30651a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30652b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"FailedTasks"}, value = "failedTasks")

    /* renamed from: c  reason: collision with root package name */
    public Integer f30653c;
    @a
    @c(alternate = {"SuccessfulTasks"}, value = "successfulTasks")

    /* renamed from: d  reason: collision with root package name */
    public Integer f30654d;
    @a
    @c(alternate = {"TotalTasks"}, value = "totalTasks")

    /* renamed from: e  reason: collision with root package name */
    public Integer f30655e;
    @a
    @c(alternate = {"UnprocessedTasks"}, value = "unprocessedTasks")

    /* renamed from: f  reason: collision with root package name */
    public Integer f30656f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30652b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
