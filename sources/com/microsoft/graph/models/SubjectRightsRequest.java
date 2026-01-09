package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AuthoredNoteCollectionPage;
import com.microsoft.graph.requests.UserCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SubjectRightsRequest extends Entity {
    @a
    @c(alternate = {"Type"}, value = "type")
    public SubjectRightsRequestType A;
    public UserCollectionPage B;
    public UserCollectionPage C;
    @a
    @c(alternate = {"Notes"}, value = "notes")
    public AuthoredNoteCollectionPage D;
    @a
    @c(alternate = {"Team"}, value = "team")
    public Team E;
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: d  reason: collision with root package name */
    public Identity f37306d;
    @a
    @c(alternate = {"ClosedDateTime"}, value = "closedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f37307e;
    @a
    @c(alternate = {"ContentQuery"}, value = "contentQuery")

    /* renamed from: f  reason: collision with root package name */
    public String f37308f;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: g  reason: collision with root package name */
    public IdentitySet f37309g;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f37310h;
    @a
    @c(alternate = {"DataSubject"}, value = "dataSubject")

    /* renamed from: i  reason: collision with root package name */
    public DataSubject f37311i;
    @a
    @c(alternate = {"DataSubjectType"}, value = "dataSubjectType")

    /* renamed from: j  reason: collision with root package name */
    public DataSubjectType f37312j;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: k  reason: collision with root package name */
    public String f37313k;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: l  reason: collision with root package name */
    public String f37314l;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: m  reason: collision with root package name */
    public String f37315m;
    @a
    @c(alternate = {"History"}, value = "history")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<SubjectRightsRequestHistory> f37316n;
    @a
    @c(alternate = {"IncludeAllVersions"}, value = "includeAllVersions")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f37317o;
    @a
    @c(alternate = {"IncludeAuthoredContent"}, value = "includeAuthoredContent")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f37318p;
    @a
    @c(alternate = {"Insight"}, value = "insight")

    /* renamed from: q  reason: collision with root package name */
    public SubjectRightsRequestDetail f37319q;
    @a
    @c(alternate = {"InternalDueDateTime"}, value = "internalDueDateTime")

    /* renamed from: r  reason: collision with root package name */
    public OffsetDateTime f37320r;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: s  reason: collision with root package name */
    public IdentitySet f37321s;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: t  reason: collision with root package name */
    public OffsetDateTime f37322t;
    @a
    @c(alternate = {"MailboxLocations"}, value = "mailboxLocations")

    /* renamed from: u  reason: collision with root package name */
    public SubjectRightsRequestMailboxLocation f37323u;
    @a
    @c(alternate = {"PauseAfterEstimate"}, value = "pauseAfterEstimate")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f37324v;
    @a
    @c(alternate = {"Regulations"}, value = "regulations")

    /* renamed from: w  reason: collision with root package name */
    public java.util.List<String> f37325w;
    @a
    @c(alternate = {"SiteLocations"}, value = "siteLocations")

    /* renamed from: x  reason: collision with root package name */
    public SubjectRightsRequestSiteLocation f37326x;
    @a
    @c(alternate = {"Stages"}, value = "stages")

    /* renamed from: y  reason: collision with root package name */
    public java.util.List<SubjectRightsRequestStageDetail> f37327y;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: z  reason: collision with root package name */
    public SubjectRightsRequestStatus f37328z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("approvers")) {
            this.B = (UserCollectionPage) g0Var.b(kVar.s("approvers"), UserCollectionPage.class);
        }
        if (kVar.v("collaborators")) {
            this.C = (UserCollectionPage) g0Var.b(kVar.s("collaborators"), UserCollectionPage.class);
        }
        if (kVar.v("notes")) {
            this.D = (AuthoredNoteCollectionPage) g0Var.b(kVar.s("notes"), AuthoredNoteCollectionPage.class);
        }
    }
}
