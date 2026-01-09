package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ServiceHealthCollectionPage;
import com.microsoft.graph.requests.ServiceHealthIssueCollectionPage;
import com.microsoft.graph.requests.ServiceUpdateMessageCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServiceAnnouncement extends Entity {
    @a
    @c(alternate = {"HealthOverviews"}, value = "healthOverviews")

    /* renamed from: d  reason: collision with root package name */
    public ServiceHealthCollectionPage f36842d;
    @a
    @c(alternate = {"Issues"}, value = "issues")

    /* renamed from: e  reason: collision with root package name */
    public ServiceHealthIssueCollectionPage f36843e;
    @a
    @c(alternate = {"Messages"}, value = "messages")

    /* renamed from: f  reason: collision with root package name */
    public ServiceUpdateMessageCollectionPage f36844f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("healthOverviews")) {
            this.f36842d = (ServiceHealthCollectionPage) g0Var.b(kVar.s("healthOverviews"), ServiceHealthCollectionPage.class);
        }
        if (kVar.v("issues")) {
            this.f36843e = (ServiceHealthIssueCollectionPage) g0Var.b(kVar.s("issues"), ServiceHealthIssueCollectionPage.class);
        }
        if (kVar.v("messages")) {
            this.f36844f = (ServiceUpdateMessageCollectionPage) g0Var.b(kVar.s("messages"), ServiceUpdateMessageCollectionPage.class);
        }
    }
}
