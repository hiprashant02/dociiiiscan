package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.identitygovernance.requests.WorkflowCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeletedItemContainer extends Entity {
    @a
    @c(alternate = {"Workflows"}, value = "workflows")

    /* renamed from: d  reason: collision with root package name */
    public WorkflowCollectionPage f32803d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("workflows")) {
            this.f32803d = (WorkflowCollectionPage) g0Var.b(kVar.s("workflows"), WorkflowCollectionPage.class);
        }
    }
}
