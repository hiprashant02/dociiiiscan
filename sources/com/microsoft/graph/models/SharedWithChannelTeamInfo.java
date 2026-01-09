package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ConversationMemberCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharedWithChannelTeamInfo extends TeamInfo {
    @a
    @c(alternate = {"IsHostTeam"}, value = "isHostTeam")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f37025g;

    /* renamed from: h  reason: collision with root package name */
    public ConversationMemberCollectionPage f37026h;

    @Override // com.microsoft.graph.models.TeamInfo, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("allowedMembers")) {
            this.f37026h = (ConversationMemberCollectionPage) g0Var.b(kVar.s("allowedMembers"), ConversationMemberCollectionPage.class);
        }
    }
}
