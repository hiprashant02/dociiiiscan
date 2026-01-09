package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.BrowserSiteListCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class InternetExplorerMode extends Entity {
    @a
    @c(alternate = {"SiteLists"}, value = "siteLists")

    /* renamed from: d  reason: collision with root package name */
    public BrowserSiteListCollectionPage f34092d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("siteLists")) {
            this.f34092d = (BrowserSiteListCollectionPage) g0Var.b(kVar.s("siteLists"), BrowserSiteListCollectionPage.class);
        }
    }
}
