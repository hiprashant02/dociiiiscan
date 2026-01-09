package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PlannerPlanCollectionPage;
import com.microsoft.graph.requests.PlannerTaskCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerUser extends Entity {
    @a
    @c(alternate = {"Plans"}, value = "plans")

    /* renamed from: d  reason: collision with root package name */
    public PlannerPlanCollectionPage f35833d;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: e  reason: collision with root package name */
    public PlannerTaskCollectionPage f35834e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("plans")) {
            this.f35833d = (PlannerPlanCollectionPage) g0Var.b(kVar.s("plans"), PlannerPlanCollectionPage.class);
        }
        if (kVar.v("tasks")) {
            this.f35834e = (PlannerTaskCollectionPage) g0Var.b(kVar.s("tasks"), PlannerTaskCollectionPage.class);
        }
    }
}
