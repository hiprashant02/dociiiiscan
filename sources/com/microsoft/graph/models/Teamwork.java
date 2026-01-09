package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DeletedTeamCollectionPage;
import com.microsoft.graph.requests.WorkforceIntegrationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Teamwork extends Entity {
    @a
    @c(alternate = {"WorkforceIntegrations"}, value = "workforceIntegrations")

    /* renamed from: d  reason: collision with root package name */
    public WorkforceIntegrationCollectionPage f37647d;
    @a
    @c(alternate = {"DeletedTeams"}, value = "deletedTeams")

    /* renamed from: e  reason: collision with root package name */
    public DeletedTeamCollectionPage f37648e;
    @a
    @c(alternate = {"TeamsAppSettings"}, value = "teamsAppSettings")

    /* renamed from: f  reason: collision with root package name */
    public TeamsAppSettings f37649f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("workforceIntegrations")) {
            this.f37647d = (WorkforceIntegrationCollectionPage) g0Var.b(kVar.s("workforceIntegrations"), WorkforceIntegrationCollectionPage.class);
        }
        if (kVar.v("deletedTeams")) {
            this.f37648e = (DeletedTeamCollectionPage) g0Var.b(kVar.s("deletedTeams"), DeletedTeamCollectionPage.class);
        }
    }
}
