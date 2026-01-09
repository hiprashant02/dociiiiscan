package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.ChatMessageCollectionPage;
import com.microsoft.graph.requests.ConversationMemberCollectionPage;
import com.microsoft.graph.requests.SharedWithChannelTeamInfoCollectionPage;
import com.microsoft.graph.requests.TeamsTabCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Channel extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32125d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f32126e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f32127f;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: g  reason: collision with root package name */
    public String f32128g;
    @a
    @c(alternate = {"IsFavoriteByDefault"}, value = "isFavoriteByDefault")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f32129h;
    @a
    @c(alternate = {"MembershipType"}, value = "membershipType")

    /* renamed from: i  reason: collision with root package name */
    public ChannelMembershipType f32130i;
    @a
    @c(alternate = {"Summary"}, value = "summary")

    /* renamed from: j  reason: collision with root package name */
    public ChannelSummary f32131j;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: k  reason: collision with root package name */
    public String f32132k;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: l  reason: collision with root package name */
    public String f32133l;
    @a
    @c(alternate = {"FilesFolder"}, value = "filesFolder")

    /* renamed from: m  reason: collision with root package name */
    public DriveItem f32134m;
    @a
    @c(alternate = {"Members"}, value = "members")

    /* renamed from: n  reason: collision with root package name */
    public ConversationMemberCollectionPage f32135n;
    @a
    @c(alternate = {"Messages"}, value = "messages")

    /* renamed from: o  reason: collision with root package name */
    public ChatMessageCollectionPage f32136o;
    @a
    @c(alternate = {"SharedWithTeams"}, value = "sharedWithTeams")

    /* renamed from: p  reason: collision with root package name */
    public SharedWithChannelTeamInfoCollectionPage f32137p;
    @a
    @c(alternate = {"Tabs"}, value = "tabs")

    /* renamed from: q  reason: collision with root package name */
    public TeamsTabCollectionPage f32138q;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("members")) {
            this.f32135n = (ConversationMemberCollectionPage) g0Var.b(kVar.s("members"), ConversationMemberCollectionPage.class);
        }
        if (kVar.v("messages")) {
            this.f32136o = (ChatMessageCollectionPage) g0Var.b(kVar.s("messages"), ChatMessageCollectionPage.class);
        }
        if (kVar.v("sharedWithTeams")) {
            this.f32137p = (SharedWithChannelTeamInfoCollectionPage) g0Var.b(kVar.s("sharedWithTeams"), SharedWithChannelTeamInfoCollectionPage.class);
        }
        if (kVar.v("tabs")) {
            this.f32138q = (TeamsTabCollectionPage) g0Var.b(kVar.s("tabs"), TeamsTabCollectionPage.class);
        }
    }
}
