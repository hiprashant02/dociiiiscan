package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.PlannerBucketCollectionPage;
import com.microsoft.graph.requests.PlannerTaskCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerPlan extends Entity {
    @a
    @c(alternate = {"Container"}, value = "container")

    /* renamed from: d  reason: collision with root package name */
    public PlannerPlanContainer f35790d;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f35791e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f35792f;
    @a
    @c(alternate = {"Owner"}, value = "owner")
    @Deprecated

    /* renamed from: g  reason: collision with root package name */
    public String f35793g;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: h  reason: collision with root package name */
    public String f35794h;
    @a
    @c(alternate = {"Buckets"}, value = "buckets")

    /* renamed from: i  reason: collision with root package name */
    public PlannerBucketCollectionPage f35795i;
    @a
    @c(alternate = {"Details"}, value = "details")

    /* renamed from: j  reason: collision with root package name */
    public PlannerPlanDetails f35796j;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: k  reason: collision with root package name */
    public PlannerTaskCollectionPage f35797k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("buckets")) {
            this.f35795i = (PlannerBucketCollectionPage) g0Var.b(kVar.s("buckets"), PlannerBucketCollectionPage.class);
        }
        if (kVar.v("tasks")) {
            this.f35797k = (PlannerTaskCollectionPage) g0Var.b(kVar.s("tasks"), PlannerTaskCollectionPage.class);
        }
    }
}
