package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.OutlookCategoryCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OutlookUser extends Entity {
    @a
    @c(alternate = {"MasterCategories"}, value = "masterCategories")

    /* renamed from: d  reason: collision with root package name */
    public OutlookCategoryCollectionPage f35503d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("masterCategories")) {
            this.f35503d = (OutlookCategoryCollectionPage) g0Var.b(kVar.s("masterCategories"), OutlookCategoryCollectionPage.class);
        }
    }
}
