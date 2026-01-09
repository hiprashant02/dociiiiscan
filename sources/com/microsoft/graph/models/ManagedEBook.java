package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.im;
import com.microsoft.graph.requests.DeviceInstallStateCollectionPage;
import com.microsoft.graph.requests.ManagedEBookAssignmentCollectionPage;
import com.microsoft.graph.requests.UserInstallStateSummaryCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedEBook extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f34835d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f34836e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f34837f;
    @a
    @c(alternate = {"InformationUrl"}, value = "informationUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f34838g;
    @a
    @c(alternate = {"LargeCover"}, value = "largeCover")

    /* renamed from: h  reason: collision with root package name */
    public MimeContent f34839h;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f34840i;
    @a
    @c(alternate = {"PrivacyInformationUrl"}, value = "privacyInformationUrl")

    /* renamed from: j  reason: collision with root package name */
    public String f34841j;
    @a
    @c(alternate = {"PublishedDateTime"}, value = "publishedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f34842k;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: l  reason: collision with root package name */
    public String f34843l;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: m  reason: collision with root package name */
    public ManagedEBookAssignmentCollectionPage f34844m;
    @a
    @c(alternate = {"DeviceStates"}, value = "deviceStates")

    /* renamed from: n  reason: collision with root package name */
    public DeviceInstallStateCollectionPage f34845n;
    @a
    @c(alternate = {"InstallSummary"}, value = "installSummary")

    /* renamed from: o  reason: collision with root package name */
    public EBookInstallSummary f34846o;
    @a
    @c(alternate = {"UserStateSummary"}, value = "userStateSummary")

    /* renamed from: p  reason: collision with root package name */
    public UserInstallStateSummaryCollectionPage f34847p;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignments")) {
            this.f34844m = (ManagedEBookAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), ManagedEBookAssignmentCollectionPage.class);
        }
        if (kVar.v("deviceStates")) {
            this.f34845n = (DeviceInstallStateCollectionPage) g0Var.b(kVar.s("deviceStates"), DeviceInstallStateCollectionPage.class);
        }
        if (kVar.v("userStateSummary")) {
            this.f34847p = (UserInstallStateSummaryCollectionPage) g0Var.b(kVar.s("userStateSummary"), UserInstallStateSummaryCollectionPage.class);
        }
    }
}
