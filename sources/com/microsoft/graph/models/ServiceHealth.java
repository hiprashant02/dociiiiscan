package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ServiceHealthIssueCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServiceHealth extends Entity {
    @a
    @c(alternate = {"Service"}, value = "service")

    /* renamed from: d  reason: collision with root package name */
    public String f36854d;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: e  reason: collision with root package name */
    public ServiceHealthStatus f36855e;
    @a
    @c(alternate = {"Issues"}, value = "issues")

    /* renamed from: f  reason: collision with root package name */
    public ServiceHealthIssueCollectionPage f36856f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("issues")) {
            this.f36856f = (ServiceHealthIssueCollectionPage) g0Var.b(kVar.s("issues"), ServiceHealthIssueCollectionPage.class);
        }
    }
}
