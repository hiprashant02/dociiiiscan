package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.security.requests.EdiscoveryReviewSetQueryCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EdiscoveryReviewSet extends DataSet {
    @a
    @c(alternate = {"Queries"}, value = "queries")

    /* renamed from: g  reason: collision with root package name */
    public EdiscoveryReviewSetQueryCollectionPage f39549g;

    @Override // com.microsoft.graph.security.models.DataSet, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("queries")) {
            this.f39549g = (EdiscoveryReviewSetQueryCollectionPage) g0Var.b(kVar.s("queries"), EdiscoveryReviewSetQueryCollectionPage.class);
        }
    }
}
