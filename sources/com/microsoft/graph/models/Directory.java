package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AdministrativeUnitCollectionPage;
import com.microsoft.graph.requests.AttributeSetCollectionPage;
import com.microsoft.graph.requests.CustomSecurityAttributeDefinitionCollectionPage;
import com.microsoft.graph.requests.DeviceLocalCredentialInfoCollectionPage;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.IdentityProviderBaseCollectionPage;
import com.microsoft.graph.requests.OnPremisesDirectorySynchronizationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Directory extends Entity {
    @a
    @c(alternate = {"DeviceLocalCredentials"}, value = "deviceLocalCredentials")

    /* renamed from: d  reason: collision with root package name */
    public DeviceLocalCredentialInfoCollectionPage f33248d;
    @a
    @c(alternate = {"AdministrativeUnits"}, value = "administrativeUnits")

    /* renamed from: e  reason: collision with root package name */
    public AdministrativeUnitCollectionPage f33249e;
    @a
    @c(alternate = {"AttributeSets"}, value = "attributeSets")

    /* renamed from: f  reason: collision with root package name */
    public AttributeSetCollectionPage f33250f;
    @a
    @c(alternate = {"CustomSecurityAttributeDefinitions"}, value = "customSecurityAttributeDefinitions")

    /* renamed from: g  reason: collision with root package name */
    public CustomSecurityAttributeDefinitionCollectionPage f33251g;

    /* renamed from: h  reason: collision with root package name */
    public DirectoryObjectCollectionPage f33252h;
    @a
    @c(alternate = {"FederationConfigurations"}, value = "federationConfigurations")

    /* renamed from: i  reason: collision with root package name */
    public IdentityProviderBaseCollectionPage f33253i;
    @a
    @c(alternate = {"OnPremisesSynchronization"}, value = "onPremisesSynchronization")

    /* renamed from: j  reason: collision with root package name */
    public OnPremisesDirectorySynchronizationCollectionPage f33254j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("deviceLocalCredentials")) {
            this.f33248d = (DeviceLocalCredentialInfoCollectionPage) g0Var.b(kVar.s("deviceLocalCredentials"), DeviceLocalCredentialInfoCollectionPage.class);
        }
        if (kVar.v("administrativeUnits")) {
            this.f33249e = (AdministrativeUnitCollectionPage) g0Var.b(kVar.s("administrativeUnits"), AdministrativeUnitCollectionPage.class);
        }
        if (kVar.v("attributeSets")) {
            this.f33250f = (AttributeSetCollectionPage) g0Var.b(kVar.s("attributeSets"), AttributeSetCollectionPage.class);
        }
        if (kVar.v("customSecurityAttributeDefinitions")) {
            this.f33251g = (CustomSecurityAttributeDefinitionCollectionPage) g0Var.b(kVar.s("customSecurityAttributeDefinitions"), CustomSecurityAttributeDefinitionCollectionPage.class);
        }
        if (kVar.v("deletedItems")) {
            this.f33252h = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("deletedItems"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("federationConfigurations")) {
            this.f33253i = (IdentityProviderBaseCollectionPage) g0Var.b(kVar.s("federationConfigurations"), IdentityProviderBaseCollectionPage.class);
        }
        if (kVar.v("onPremisesSynchronization")) {
            this.f33254j = (OnPremisesDirectorySynchronizationCollectionPage) g0Var.b(kVar.s("onPremisesSynchronization"), OnPremisesDirectorySynchronizationCollectionPage.class);
        }
    }
}
