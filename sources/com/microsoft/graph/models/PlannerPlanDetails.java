package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerPlanDetails extends Entity {
    @a
    @c(alternate = {"CategoryDescriptions"}, value = "categoryDescriptions")

    /* renamed from: d  reason: collision with root package name */
    public PlannerCategoryDescriptions f35803d;
    @a
    @c(alternate = {"SharedWith"}, value = "sharedWith")

    /* renamed from: e  reason: collision with root package name */
    public PlannerUserIds f35804e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
