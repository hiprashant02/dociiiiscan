package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AgreementFileVersionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AgreementFileLocalization extends AgreementFileProperties {
    @a
    @c(alternate = {"Versions"}, value = "versions")

    /* renamed from: k  reason: collision with root package name */
    public AgreementFileVersionCollectionPage f31120k;

    @Override // com.microsoft.graph.models.AgreementFileProperties, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("versions")) {
            this.f31120k = (AgreementFileVersionCollectionPage) g0Var.b(kVar.s("versions"), AgreementFileVersionCollectionPage.class);
        }
    }
}
