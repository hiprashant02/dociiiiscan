package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.SharedInsightCollectionPage;
import com.microsoft.graph.requests.TrendingCollectionPage;
import com.microsoft.graph.requests.UsedInsightCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OfficeGraphInsights extends Entity {
    @a
    @c(alternate = {"Shared"}, value = "shared")

    /* renamed from: d  reason: collision with root package name */
    public SharedInsightCollectionPage f35237d;
    @a
    @c(alternate = {"Trending"}, value = "trending")

    /* renamed from: e  reason: collision with root package name */
    public TrendingCollectionPage f35238e;
    @a
    @c(alternate = {"Used"}, value = "used")

    /* renamed from: f  reason: collision with root package name */
    public UsedInsightCollectionPage f35239f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("shared")) {
            this.f35237d = (SharedInsightCollectionPage) g0Var.b(kVar.s("shared"), SharedInsightCollectionPage.class);
        }
        if (kVar.v("trending")) {
            this.f35238e = (TrendingCollectionPage) g0Var.b(kVar.s("trending"), TrendingCollectionPage.class);
        }
        if (kVar.v("used")) {
            this.f35239f = (UsedInsightCollectionPage) g0Var.b(kVar.s("used"), UsedInsightCollectionPage.class);
        }
    }
}
