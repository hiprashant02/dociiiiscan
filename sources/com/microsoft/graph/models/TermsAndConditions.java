package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.TermsAndConditionsAcceptanceStatusCollectionPage;
import com.microsoft.graph.requests.TermsAndConditionsAssignmentCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TermsAndConditions extends Entity {
    @a
    @c(alternate = {"AcceptanceStatement"}, value = "acceptanceStatement")

    /* renamed from: d  reason: collision with root package name */
    public String f37751d;
    @a
    @c(alternate = {"BodyText"}, value = "bodyText")

    /* renamed from: e  reason: collision with root package name */
    public String f37752e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f37753f;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: g  reason: collision with root package name */
    public String f37754g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f37755h;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f37756i;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: j  reason: collision with root package name */
    public String f37757j;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: k  reason: collision with root package name */
    public Integer f37758k;
    @a
    @c(alternate = {"AcceptanceStatuses"}, value = "acceptanceStatuses")

    /* renamed from: l  reason: collision with root package name */
    public TermsAndConditionsAcceptanceStatusCollectionPage f37759l;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: m  reason: collision with root package name */
    public TermsAndConditionsAssignmentCollectionPage f37760m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("acceptanceStatuses")) {
            this.f37759l = (TermsAndConditionsAcceptanceStatusCollectionPage) g0Var.b(kVar.s("acceptanceStatuses"), TermsAndConditionsAcceptanceStatusCollectionPage.class);
        }
        if (kVar.v("assignments")) {
            this.f37760m = (TermsAndConditionsAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), TermsAndConditionsAssignmentCollectionPage.class);
        }
    }
}
