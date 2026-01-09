package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.B2xIdentityUserFlowCollectionPage;
import com.microsoft.graph.requests.IdentityApiConnectorCollectionPage;
import com.microsoft.graph.requests.IdentityProviderBaseCollectionPage;
import com.microsoft.graph.requests.IdentityUserFlowAttributeCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IdentityContainer extends Entity {
    @a
    @c(alternate = {"ApiConnectors"}, value = "apiConnectors")

    /* renamed from: d  reason: collision with root package name */
    public IdentityApiConnectorCollectionPage f33962d;
    @a
    @c(alternate = {"B2xUserFlows"}, value = "b2xUserFlows")

    /* renamed from: e  reason: collision with root package name */
    public B2xIdentityUserFlowCollectionPage f33963e;
    @a
    @c(alternate = {"IdentityProviders"}, value = "identityProviders")

    /* renamed from: f  reason: collision with root package name */
    public IdentityProviderBaseCollectionPage f33964f;
    @a
    @c(alternate = {"UserFlowAttributes"}, value = "userFlowAttributes")

    /* renamed from: g  reason: collision with root package name */
    public IdentityUserFlowAttributeCollectionPage f33965g;
    @a
    @c(alternate = {"ConditionalAccess"}, value = "conditionalAccess")

    /* renamed from: h  reason: collision with root package name */
    public ConditionalAccessRoot f33966h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("apiConnectors")) {
            this.f33962d = (IdentityApiConnectorCollectionPage) g0Var.b(kVar.s("apiConnectors"), IdentityApiConnectorCollectionPage.class);
        }
        if (kVar.v("b2xUserFlows")) {
            this.f33963e = (B2xIdentityUserFlowCollectionPage) g0Var.b(kVar.s("b2xUserFlows"), B2xIdentityUserFlowCollectionPage.class);
        }
        if (kVar.v("identityProviders")) {
            this.f33964f = (IdentityProviderBaseCollectionPage) g0Var.b(kVar.s("identityProviders"), IdentityProviderBaseCollectionPage.class);
        }
        if (kVar.v("userFlowAttributes")) {
            this.f33965g = (IdentityUserFlowAttributeCollectionPage) g0Var.b(kVar.s("userFlowAttributes"), IdentityUserFlowAttributeCollectionPage.class);
        }
    }
}
