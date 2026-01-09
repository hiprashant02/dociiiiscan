package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ChatMessageCollectionPage;
import com.microsoft.graph.requests.ConversationMemberCollectionPage;
import com.microsoft.graph.requests.PinnedChatMessageInfoCollectionPage;
import com.microsoft.graph.requests.ResourceSpecificPermissionGrantCollectionPage;
import com.microsoft.graph.requests.TeamsAppInstallationCollectionPage;
import com.microsoft.graph.requests.TeamsTabCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Chat extends Entity {
    @a
    @c(alternate = {"ChatType"}, value = "chatType")

    /* renamed from: d  reason: collision with root package name */
    public ChatType f32167d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32168e;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f32169f;
    @a
    @c(alternate = {"OnlineMeetingInfo"}, value = "onlineMeetingInfo")

    /* renamed from: g  reason: collision with root package name */
    public TeamworkOnlineMeetingInfo f32170g;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: h  reason: collision with root package name */
    public String f32171h;
    @a
    @c(alternate = {"Topic"}, value = "topic")

    /* renamed from: i  reason: collision with root package name */
    public String f32172i;
    @a
    @c(alternate = {"Viewpoint"}, value = "viewpoint")

    /* renamed from: j  reason: collision with root package name */
    public ChatViewpoint f32173j;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: k  reason: collision with root package name */
    public String f32174k;
    @a
    @c(alternate = {"InstalledApps"}, value = "installedApps")

    /* renamed from: l  reason: collision with root package name */
    public TeamsAppInstallationCollectionPage f32175l;
    @a
    @c(alternate = {"LastMessagePreview"}, value = "lastMessagePreview")

    /* renamed from: m  reason: collision with root package name */
    public ChatMessageInfo f32176m;
    @a
    @c(alternate = {"Members"}, value = "members")

    /* renamed from: n  reason: collision with root package name */
    public ConversationMemberCollectionPage f32177n;
    @a
    @c(alternate = {"Messages"}, value = "messages")

    /* renamed from: o  reason: collision with root package name */
    public ChatMessageCollectionPage f32178o;
    @a
    @c(alternate = {"PermissionGrants"}, value = "permissionGrants")

    /* renamed from: p  reason: collision with root package name */
    public ResourceSpecificPermissionGrantCollectionPage f32179p;
    @a
    @c(alternate = {"PinnedMessages"}, value = "pinnedMessages")

    /* renamed from: q  reason: collision with root package name */
    public PinnedChatMessageInfoCollectionPage f32180q;
    @a
    @c(alternate = {"Tabs"}, value = "tabs")

    /* renamed from: r  reason: collision with root package name */
    public TeamsTabCollectionPage f32181r;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("installedApps")) {
            this.f32175l = (TeamsAppInstallationCollectionPage) g0Var.b(kVar.s("installedApps"), TeamsAppInstallationCollectionPage.class);
        }
        if (kVar.v("members")) {
            this.f32177n = (ConversationMemberCollectionPage) g0Var.b(kVar.s("members"), ConversationMemberCollectionPage.class);
        }
        if (kVar.v("messages")) {
            this.f32178o = (ChatMessageCollectionPage) g0Var.b(kVar.s("messages"), ChatMessageCollectionPage.class);
        }
        if (kVar.v("permissionGrants")) {
            this.f32179p = (ResourceSpecificPermissionGrantCollectionPage) g0Var.b(kVar.s("permissionGrants"), ResourceSpecificPermissionGrantCollectionPage.class);
        }
        if (kVar.v("pinnedMessages")) {
            this.f32180q = (PinnedChatMessageInfoCollectionPage) g0Var.b(kVar.s("pinnedMessages"), PinnedChatMessageInfoCollectionPage.class);
        }
        if (kVar.v("tabs")) {
            this.f32181r = (TeamsTabCollectionPage) g0Var.b(kVar.s("tabs"), TeamsTabCollectionPage.class);
        }
    }
}
