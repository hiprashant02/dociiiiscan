package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.uc;
import com.microsoft.graph.requests.MobileAppContentCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedMobileLobApp extends ManagedApp {
    @a
    @c(alternate = {"CommittedContentVersion"}, value = "committedContentVersion")

    /* renamed from: u  reason: collision with root package name */
    public String f34858u;
    @a
    @c(alternate = {"FileName"}, value = uc.c.f27944b)

    /* renamed from: v  reason: collision with root package name */
    public String f34859v;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: w  reason: collision with root package name */
    public Long f34860w;
    @a
    @c(alternate = {"ContentVersions"}, value = "contentVersions")

    /* renamed from: x  reason: collision with root package name */
    public MobileAppContentCollectionPage f34861x;

    @Override // com.microsoft.graph.models.ManagedApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("contentVersions")) {
            this.f34861x = (MobileAppContentCollectionPage) g0Var.b(kVar.s("contentVersions"), MobileAppContentCollectionPage.class);
        }
    }
}
