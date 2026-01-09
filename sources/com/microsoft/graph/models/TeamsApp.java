package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.TeamsAppDefinitionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamsApp extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f37591d;
    @a
    @c(alternate = {"DistributionMethod"}, value = "distributionMethod")

    /* renamed from: e  reason: collision with root package name */
    public TeamsAppDistributionMethod f37592e;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: f  reason: collision with root package name */
    public String f37593f;
    @a
    @c(alternate = {"AppDefinitions"}, value = "appDefinitions")

    /* renamed from: g  reason: collision with root package name */
    public TeamsAppDefinitionCollectionPage f37594g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appDefinitions")) {
            this.f37594g = (TeamsAppDefinitionCollectionPage) g0Var.b(kVar.s("appDefinitions"), TeamsAppDefinitionCollectionPage.class);
        }
    }
}
