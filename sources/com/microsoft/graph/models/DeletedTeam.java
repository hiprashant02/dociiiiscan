package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ChannelCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeletedTeam extends Entity {
    @a
    @c(alternate = {"Channels"}, value = "channels")

    /* renamed from: d  reason: collision with root package name */
    public ChannelCollectionPage f32804d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("channels")) {
            this.f32804d = (ChannelCollectionPage) g0Var.b(kVar.s("channels"), ChannelCollectionPage.class);
        }
    }
}
