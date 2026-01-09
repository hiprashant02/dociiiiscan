package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PlannerPlanCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerGroup extends Entity {
    @a
    @c(alternate = {"Plans"}, value = "plans")

    /* renamed from: d  reason: collision with root package name */
    public PlannerPlanCollectionPage f35787d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("plans")) {
            this.f35787d = (PlannerPlanCollectionPage) g0Var.b(kVar.s("plans"), PlannerPlanCollectionPage.class);
        }
    }
}
