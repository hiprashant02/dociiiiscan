package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.PrintServiceEndpointCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintService extends Entity {
    @a
    @c(alternate = {"Endpoints"}, value = "endpoints")

    /* renamed from: d  reason: collision with root package name */
    public PrintServiceEndpointCollectionPage f35961d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("endpoints")) {
            this.f35961d = (PrintServiceEndpointCollectionPage) g0Var.b(kVar.s("endpoints"), PrintServiceEndpointCollectionPage.class);
        }
    }
}
