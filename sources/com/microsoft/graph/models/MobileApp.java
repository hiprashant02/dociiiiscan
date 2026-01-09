package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.im;
import com.microsoft.graph.requests.MobileAppAssignmentCollectionPage;
import com.microsoft.graph.requests.MobileAppCategoryCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MobileApp extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35074d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f35075e;
    @a
    @c(alternate = {"Developer"}, value = "developer")

    /* renamed from: f  reason: collision with root package name */
    public String f35076f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f35077g;
    @a
    @c(alternate = {"InformationUrl"}, value = "informationUrl")

    /* renamed from: h  reason: collision with root package name */
    public String f35078h;
    @a
    @c(alternate = {"IsFeatured"}, value = "isFeatured")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f35079i;
    @a
    @c(alternate = {"LargeIcon"}, value = "largeIcon")

    /* renamed from: j  reason: collision with root package name */
    public MimeContent f35080j;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f35081k;
    @a
    @c(alternate = {"Notes"}, value = "notes")

    /* renamed from: l  reason: collision with root package name */
    public String f35082l;
    @a
    @c(alternate = {"Owner"}, value = "owner")

    /* renamed from: m  reason: collision with root package name */
    public String f35083m;
    @a
    @c(alternate = {"PrivacyInformationUrl"}, value = "privacyInformationUrl")

    /* renamed from: n  reason: collision with root package name */
    public String f35084n;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: o  reason: collision with root package name */
    public String f35085o;
    @a
    @c(alternate = {"PublishingState"}, value = "publishingState")

    /* renamed from: p  reason: collision with root package name */
    public MobileAppPublishingState f35086p;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: q  reason: collision with root package name */
    public MobileAppAssignmentCollectionPage f35087q;

    /* renamed from: r  reason: collision with root package name */
    public MobileAppCategoryCollectionPage f35088r;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignments")) {
            this.f35087q = (MobileAppAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), MobileAppAssignmentCollectionPage.class);
        }
        if (kVar.v("categories")) {
            this.f35088r = (MobileAppCategoryCollectionPage) g0Var.b(kVar.s("categories"), MobileAppCategoryCollectionPage.class);
        }
    }
}
