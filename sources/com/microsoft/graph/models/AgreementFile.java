package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AgreementFileLocalizationCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AgreementFile extends AgreementFileProperties {
    @a
    @c(alternate = {"Localizations"}, value = "localizations")

    /* renamed from: k  reason: collision with root package name */
    public AgreementFileLocalizationCollectionPage f31116k;

    @Override // com.microsoft.graph.models.AgreementFileProperties, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("localizations")) {
            this.f31116k = (AgreementFileLocalizationCollectionPage) g0Var.b(kVar.s("localizations"), AgreementFileLocalizationCollectionPage.class);
        }
    }
}
