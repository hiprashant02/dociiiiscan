package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AppLogCollectionRequestCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MobileAppTroubleshootingEvent extends Entity {
    @a
    @c(alternate = {"AppLogCollectionRequests"}, value = "appLogCollectionRequests")

    /* renamed from: d  reason: collision with root package name */
    public AppLogCollectionRequestCollectionPage f35114d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appLogCollectionRequests")) {
            this.f35114d = (AppLogCollectionRequestCollectionPage) g0Var.b(kVar.s("appLogCollectionRequests"), AppLogCollectionRequestCollectionPage.class);
        }
    }
}
