package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.VirtualEventCollectionPage;
import com.microsoft.graph.requests.VirtualEventWebinarCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VirtualEventsRoot extends Entity {
    @a
    @c(alternate = {"Events"}, value = "events")

    /* renamed from: d  reason: collision with root package name */
    public VirtualEventCollectionPage f38571d;
    @a
    @c(alternate = {"Webinars"}, value = "webinars")

    /* renamed from: e  reason: collision with root package name */
    public VirtualEventWebinarCollectionPage f38572e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("events")) {
            this.f38571d = (VirtualEventCollectionPage) g0Var.b(kVar.s("events"), VirtualEventCollectionPage.class);
        }
        if (kVar.v("webinars")) {
            this.f38572e = (VirtualEventWebinarCollectionPage) g0Var.b(kVar.s("webinars"), VirtualEventWebinarCollectionPage.class);
        }
    }
}
