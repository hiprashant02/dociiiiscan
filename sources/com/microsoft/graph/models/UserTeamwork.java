package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AssociatedTeamInfoCollectionPage;
import com.microsoft.graph.requests.UserScopeTeamsAppInstallationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserTeamwork extends Entity {
    @a
    @c(alternate = {"AssociatedTeams"}, value = "associatedTeams")

    /* renamed from: d  reason: collision with root package name */
    public AssociatedTeamInfoCollectionPage f38495d;
    @a
    @c(alternate = {"InstalledApps"}, value = "installedApps")

    /* renamed from: e  reason: collision with root package name */
    public UserScopeTeamsAppInstallationCollectionPage f38496e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("associatedTeams")) {
            this.f38495d = (AssociatedTeamInfoCollectionPage) g0Var.b(kVar.s("associatedTeams"), AssociatedTeamInfoCollectionPage.class);
        }
        if (kVar.v("installedApps")) {
            this.f38496e = (UserScopeTeamsAppInstallationCollectionPage) g0Var.b(kVar.s("installedApps"), UserScopeTeamsAppInstallationCollectionPage.class);
        }
    }
}
