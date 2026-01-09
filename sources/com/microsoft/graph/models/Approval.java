package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ApprovalStageCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Approval extends Entity {
    @a
    @c(alternate = {"Stages"}, value = "stages")

    /* renamed from: d  reason: collision with root package name */
    public ApprovalStageCollectionPage f31397d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("stages")) {
            this.f31397d = (ApprovalStageCollectionPage) g0Var.b(kVar.s("stages"), ApprovalStageCollectionPage.class);
        }
    }
}
