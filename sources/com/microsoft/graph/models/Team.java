package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.ChannelCollectionPage;
import com.microsoft.graph.requests.ConversationMemberCollectionPage;
import com.microsoft.graph.requests.ResourceSpecificPermissionGrantCollectionPage;
import com.microsoft.graph.requests.TeamsAppInstallationCollectionPage;
import com.microsoft.graph.requests.TeamsAsyncOperationCollectionPage;
import com.microsoft.graph.requests.TeamworkTagCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Team extends Entity {
    @a
    @c(alternate = {"Photo"}, value = "photo")
    public ProfilePhoto A;
    @a
    @c(alternate = {"PrimaryChannel"}, value = "primaryChannel")
    public Channel B;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)
    public TeamworkTagCollectionPage C;
    @a
    @c(alternate = {"Template"}, value = "template")
    public TeamsTemplate D;
    @a
    @c(alternate = {"Schedule"}, value = "schedule")
    public Schedule E;
    @a
    @c(alternate = {"Classification"}, value = "classification")

    /* renamed from: d  reason: collision with root package name */
    public String f37513d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f37514e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f37515f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f37516g;
    @a
    @c(alternate = {"FunSettings"}, value = "funSettings")

    /* renamed from: h  reason: collision with root package name */
    public TeamFunSettings f37517h;
    @a
    @c(alternate = {"GuestSettings"}, value = "guestSettings")

    /* renamed from: i  reason: collision with root package name */
    public TeamGuestSettings f37518i;
    @a
    @c(alternate = {"InternalId"}, value = "internalId")

    /* renamed from: j  reason: collision with root package name */
    public String f37519j;
    @a
    @c(alternate = {"IsArchived"}, value = "isArchived")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f37520k;
    @a
    @c(alternate = {"MemberSettings"}, value = "memberSettings")

    /* renamed from: l  reason: collision with root package name */
    public TeamMemberSettings f37521l;
    @a
    @c(alternate = {"MessagingSettings"}, value = "messagingSettings")

    /* renamed from: m  reason: collision with root package name */
    public TeamMessagingSettings f37522m;
    @a
    @c(alternate = {"Specialization"}, value = "specialization")

    /* renamed from: n  reason: collision with root package name */
    public TeamSpecialization f37523n;
    @a
    @c(alternate = {"Summary"}, value = "summary")

    /* renamed from: o  reason: collision with root package name */
    public TeamSummary f37524o;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: p  reason: collision with root package name */
    public String f37525p;
    @a
    @c(alternate = {"Visibility"}, value = "visibility")

    /* renamed from: q  reason: collision with root package name */
    public TeamVisibilityType f37526q;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: r  reason: collision with root package name */
    public String f37527r;

    /* renamed from: s  reason: collision with root package name */
    public ChannelCollectionPage f37528s;
    @a
    @c(alternate = {"Channels"}, value = "channels")

    /* renamed from: t  reason: collision with root package name */
    public ChannelCollectionPage f37529t;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: u  reason: collision with root package name */
    public Group f37530u;

    /* renamed from: v  reason: collision with root package name */
    public ChannelCollectionPage f37531v;
    @a
    @c(alternate = {"InstalledApps"}, value = "installedApps")

    /* renamed from: w  reason: collision with root package name */
    public TeamsAppInstallationCollectionPage f37532w;
    @a
    @c(alternate = {"Members"}, value = "members")

    /* renamed from: x  reason: collision with root package name */
    public ConversationMemberCollectionPage f37533x;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: y  reason: collision with root package name */
    public TeamsAsyncOperationCollectionPage f37534y;
    @a
    @c(alternate = {"PermissionGrants"}, value = "permissionGrants")

    /* renamed from: z  reason: collision with root package name */
    public ResourceSpecificPermissionGrantCollectionPage f37535z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("allChannels")) {
            this.f37528s = (ChannelCollectionPage) g0Var.b(kVar.s("allChannels"), ChannelCollectionPage.class);
        }
        if (kVar.v("channels")) {
            this.f37529t = (ChannelCollectionPage) g0Var.b(kVar.s("channels"), ChannelCollectionPage.class);
        }
        if (kVar.v("incomingChannels")) {
            this.f37531v = (ChannelCollectionPage) g0Var.b(kVar.s("incomingChannels"), ChannelCollectionPage.class);
        }
        if (kVar.v("installedApps")) {
            this.f37532w = (TeamsAppInstallationCollectionPage) g0Var.b(kVar.s("installedApps"), TeamsAppInstallationCollectionPage.class);
        }
        if (kVar.v("members")) {
            this.f37533x = (ConversationMemberCollectionPage) g0Var.b(kVar.s("members"), ConversationMemberCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f37534y = (TeamsAsyncOperationCollectionPage) g0Var.b(kVar.s("operations"), TeamsAsyncOperationCollectionPage.class);
        }
        if (kVar.v("permissionGrants")) {
            this.f37535z = (ResourceSpecificPermissionGrantCollectionPage) g0Var.b(kVar.s("permissionGrants"), ResourceSpecificPermissionGrantCollectionPage.class);
        }
        if (kVar.v(BoxItem.FIELD_TAGS)) {
            this.C = (TeamworkTagCollectionPage) g0Var.b(kVar.s(BoxItem.FIELD_TAGS), TeamworkTagCollectionPage.class);
        }
    }
}
