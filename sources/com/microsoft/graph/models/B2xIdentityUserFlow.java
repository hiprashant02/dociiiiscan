package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.IdentityProviderBaseCollectionPage;
import com.microsoft.graph.requests.IdentityProviderCollectionPage;
import com.microsoft.graph.requests.IdentityUserFlowAttributeAssignmentCollectionPage;
import com.microsoft.graph.requests.UserFlowLanguageConfigurationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class B2xIdentityUserFlow extends IdentityUserFlow {
    @a
    @c(alternate = {"ApiConnectorConfiguration"}, value = "apiConnectorConfiguration")

    /* renamed from: f  reason: collision with root package name */
    public UserFlowApiConnectorConfiguration f31734f;
    @Deprecated

    /* renamed from: g  reason: collision with root package name */
    public IdentityProviderCollectionPage f31735g;
    @a
    @c(alternate = {"Languages"}, value = "languages")

    /* renamed from: h  reason: collision with root package name */
    public UserFlowLanguageConfigurationCollectionPage f31736h;
    @a
    @c(alternate = {"UserAttributeAssignments"}, value = "userAttributeAssignments")

    /* renamed from: i  reason: collision with root package name */
    public IdentityUserFlowAttributeAssignmentCollectionPage f31737i;

    /* renamed from: j  reason: collision with root package name */
    public IdentityProviderBaseCollectionPage f31738j;

    @Override // com.microsoft.graph.models.IdentityUserFlow, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("identityProviders")) {
            this.f31735g = (IdentityProviderCollectionPage) g0Var.b(kVar.s("identityProviders"), IdentityProviderCollectionPage.class);
        }
        if (kVar.v("languages")) {
            this.f31736h = (UserFlowLanguageConfigurationCollectionPage) g0Var.b(kVar.s("languages"), UserFlowLanguageConfigurationCollectionPage.class);
        }
        if (kVar.v("userAttributeAssignments")) {
            this.f31737i = (IdentityUserFlowAttributeAssignmentCollectionPage) g0Var.b(kVar.s("userAttributeAssignments"), IdentityUserFlowAttributeAssignmentCollectionPage.class);
        }
        if (kVar.v("userFlowIdentityProviders")) {
            this.f31738j = (IdentityProviderBaseCollectionPage) g0Var.b(kVar.s("userFlowIdentityProviders"), IdentityProviderBaseCollectionPage.class);
        }
    }
}
