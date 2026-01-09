package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AccessReviewHistoryDefinitionCollectionPage;
import com.microsoft.graph.requests.AccessReviewScheduleDefinitionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewSet extends Entity {
    @a
    @c(alternate = {"Definitions"}, value = "definitions")

    /* renamed from: d  reason: collision with root package name */
    public AccessReviewScheduleDefinitionCollectionPage f31033d;
    @a
    @c(alternate = {"HistoryDefinitions"}, value = "historyDefinitions")

    /* renamed from: e  reason: collision with root package name */
    public AccessReviewHistoryDefinitionCollectionPage f31034e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("definitions")) {
            this.f31033d = (AccessReviewScheduleDefinitionCollectionPage) g0Var.b(kVar.s("definitions"), AccessReviewScheduleDefinitionCollectionPage.class);
        }
        if (kVar.v("historyDefinitions")) {
            this.f31034e = (AccessReviewHistoryDefinitionCollectionPage) g0Var.b(kVar.s("historyDefinitions"), AccessReviewHistoryDefinitionCollectionPage.class);
        }
    }
}
