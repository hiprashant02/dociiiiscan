package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.RoomCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RoomList extends Place {
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: h  reason: collision with root package name */
    public String f36590h;
    @a
    @c(alternate = {"Rooms"}, value = "rooms")

    /* renamed from: i  reason: collision with root package name */
    public RoomCollectionPage f36591i;

    @Override // com.microsoft.graph.models.Place, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("rooms")) {
            this.f36591i = (RoomCollectionPage) g0Var.b(kVar.s("rooms"), RoomCollectionPage.class);
        }
    }
}
