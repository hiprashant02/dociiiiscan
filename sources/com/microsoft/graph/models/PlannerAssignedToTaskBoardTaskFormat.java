package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerAssignedToTaskBoardTaskFormat extends Entity {
    @a
    @c(alternate = {"OrderHintsByAssignee"}, value = "orderHintsByAssignee")

    /* renamed from: d  reason: collision with root package name */
    public PlannerOrderHintsByAssignee f35729d;
    @a
    @c(alternate = {"UnassignedOrderHint"}, value = "unassignedOrderHint")

    /* renamed from: e  reason: collision with root package name */
    public String f35730e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
