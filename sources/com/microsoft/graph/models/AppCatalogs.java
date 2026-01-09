package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.TeamsAppCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppCatalogs extends Entity {
    @a
    @c(alternate = {"TeamsApps"}, value = "teamsApps")

    /* renamed from: d  reason: collision with root package name */
    public TeamsAppCollectionPage f31283d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("teamsApps")) {
            this.f31283d = (TeamsAppCollectionPage) g0Var.b(kVar.s("teamsApps"), TeamsAppCollectionPage.class);
        }
    }
}
