package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.uc;
import com.microsoft.graph.requests.MobileAppContentCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MobileLobApp extends MobileApp {
    @a
    @c(alternate = {"CommittedContentVersion"}, value = "committedContentVersion")

    /* renamed from: s  reason: collision with root package name */
    public String f35115s;
    @a
    @c(alternate = {"FileName"}, value = uc.c.f27944b)

    /* renamed from: t  reason: collision with root package name */
    public String f35116t;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: u  reason: collision with root package name */
    public Long f35117u;
    @a
    @c(alternate = {"ContentVersions"}, value = "contentVersions")

    /* renamed from: v  reason: collision with root package name */
    public MobileAppContentCollectionPage f35118v;

    @Override // com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("contentVersions")) {
            this.f35118v = (MobileAppContentCollectionPage) g0Var.b(kVar.s("contentVersions"), MobileAppContentCollectionPage.class);
        }
    }
}
