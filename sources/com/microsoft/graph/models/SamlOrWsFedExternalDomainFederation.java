package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ExternalDomainNameCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SamlOrWsFedExternalDomainFederation extends SamlOrWsFedProvider {
    @a
    @c(alternate = {"Domains"}, value = "domains")

    /* renamed from: j  reason: collision with root package name */
    public ExternalDomainNameCollectionPage f36619j;

    @Override // com.microsoft.graph.models.SamlOrWsFedProvider, com.microsoft.graph.models.IdentityProviderBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("domains")) {
            this.f36619j = (ExternalDomainNameCollectionPage) g0Var.b(kVar.s("domains"), ExternalDomainNameCollectionPage.class);
        }
    }
}
