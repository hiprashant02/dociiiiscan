package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RunSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30609a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30610b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"FailedRuns"}, value = "failedRuns")

    /* renamed from: c  reason: collision with root package name */
    public Integer f30611c;
    @a
    @c(alternate = {"FailedTasks"}, value = "failedTasks")

    /* renamed from: d  reason: collision with root package name */
    public Integer f30612d;
    @a
    @c(alternate = {"SuccessfulRuns"}, value = "successfulRuns")

    /* renamed from: e  reason: collision with root package name */
    public Integer f30613e;
    @a
    @c(alternate = {"TotalRuns"}, value = "totalRuns")

    /* renamed from: f  reason: collision with root package name */
    public Integer f30614f;
    @a
    @c(alternate = {"TotalTasks"}, value = "totalTasks")

    /* renamed from: g  reason: collision with root package name */
    public Integer f30615g;
    @a
    @c(alternate = {"TotalUsers"}, value = "totalUsers")

    /* renamed from: h  reason: collision with root package name */
    public Integer f30616h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30610b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
