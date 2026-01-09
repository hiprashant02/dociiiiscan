package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.TeamworkTagMemberCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamworkTag extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f37666d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f37667e;
    @a
    @c(alternate = {"MemberCount"}, value = "memberCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f37668f;
    @a
    @c(alternate = {"TagType"}, value = "tagType")

    /* renamed from: g  reason: collision with root package name */
    public TeamworkTagType f37669g;
    @a
    @c(alternate = {"TeamId"}, value = "teamId")

    /* renamed from: h  reason: collision with root package name */
    public String f37670h;
    @a
    @c(alternate = {"Members"}, value = "members")

    /* renamed from: i  reason: collision with root package name */
    public TeamworkTagMemberCollectionPage f37671i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("members")) {
            this.f37671i = (TeamworkTagMemberCollectionPage) g0Var.b(kVar.s("members"), TeamworkTagMemberCollectionPage.class);
        }
    }
}
