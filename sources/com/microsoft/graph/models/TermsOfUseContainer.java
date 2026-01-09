package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AgreementAcceptanceCollectionPage;
import com.microsoft.graph.requests.AgreementCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TermsOfUseContainer extends Entity {
    @a
    @c(alternate = {"AgreementAcceptances"}, value = "agreementAcceptances")

    /* renamed from: d  reason: collision with root package name */
    public AgreementAcceptanceCollectionPage f37771d;
    @a
    @c(alternate = {"Agreements"}, value = "agreements")

    /* renamed from: e  reason: collision with root package name */
    public AgreementCollectionPage f37772e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("agreementAcceptances")) {
            this.f37771d = (AgreementAcceptanceCollectionPage) g0Var.b(kVar.s("agreementAcceptances"), AgreementAcceptanceCollectionPage.class);
        }
        if (kVar.v("agreements")) {
            this.f37772e = (AgreementCollectionPage) g0Var.b(kVar.s("agreements"), AgreementCollectionPage.class);
        }
    }
}
