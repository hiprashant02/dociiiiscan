package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.OrganizationalBrandingLocalizationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OrganizationalBranding extends OrganizationalBrandingProperties {
    @a
    @c(alternate = {"Localizations"}, value = "localizations")
    public OrganizationalBrandingLocalizationCollectionPage A;

    @Override // com.microsoft.graph.models.OrganizationalBrandingProperties, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("localizations")) {
            this.A = (OrganizationalBrandingLocalizationCollectionPage) g0Var.b(kVar.s("localizations"), OrganizationalBrandingLocalizationCollectionPage.class);
        }
    }
}
