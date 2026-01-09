package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PlannerBucketCollectionPage;
import com.microsoft.graph.requests.PlannerPlanCollectionPage;
import com.microsoft.graph.requests.PlannerTaskCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Planner extends Entity {
    @a
    @c(alternate = {"Buckets"}, value = "buckets")

    /* renamed from: d  reason: collision with root package name */
    public PlannerBucketCollectionPage f35724d;
    @a
    @c(alternate = {"Plans"}, value = "plans")

    /* renamed from: e  reason: collision with root package name */
    public PlannerPlanCollectionPage f35725e;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: f  reason: collision with root package name */
    public PlannerTaskCollectionPage f35726f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("buckets")) {
            this.f35724d = (PlannerBucketCollectionPage) g0Var.b(kVar.s("buckets"), PlannerBucketCollectionPage.class);
        }
        if (kVar.v("plans")) {
            this.f35725e = (PlannerPlanCollectionPage) g0Var.b(kVar.s("plans"), PlannerPlanCollectionPage.class);
        }
        if (kVar.v("tasks")) {
            this.f35726f = (PlannerTaskCollectionPage) g0Var.b(kVar.s("tasks"), PlannerTaskCollectionPage.class);
        }
    }
}
