package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AppConsentRequestCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppConsentApprovalRoute extends Entity {
    @a
    @c(alternate = {"AppConsentRequests"}, value = "appConsentRequests")

    /* renamed from: d  reason: collision with root package name */
    public AppConsentRequestCollectionPage f31289d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appConsentRequests")) {
            this.f31289d = (AppConsentRequestCollectionPage) g0Var.b(kVar.s("appConsentRequests"), AppConsentRequestCollectionPage.class);
        }
    }
}
