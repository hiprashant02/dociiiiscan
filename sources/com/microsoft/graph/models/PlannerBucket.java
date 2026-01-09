package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PlannerTaskCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerBucket extends Entity {
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f35738d;
    @a
    @c(alternate = {"OrderHint"}, value = "orderHint")

    /* renamed from: e  reason: collision with root package name */
    public String f35739e;
    @a
    @c(alternate = {"PlanId"}, value = "planId")

    /* renamed from: f  reason: collision with root package name */
    public String f35740f;
    @a
    @c(alternate = {"Tasks"}, value = "tasks")

    /* renamed from: g  reason: collision with root package name */
    public PlannerTaskCollectionPage f35741g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("tasks")) {
            this.f35741g = (PlannerTaskCollectionPage) g0Var.b(kVar.s("tasks"), PlannerTaskCollectionPage.class);
        }
    }
}
