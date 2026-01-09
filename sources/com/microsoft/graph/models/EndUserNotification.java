package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.EndUserNotificationDetailCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EndUserNotification extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public EmailIdentity f33638d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f33639e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f33640f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f33641g;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: h  reason: collision with root package name */
    public EmailIdentity f33642h;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f33643i;
    @a
    @c(alternate = {"NotificationType"}, value = "notificationType")

    /* renamed from: j  reason: collision with root package name */
    public EndUserNotificationType f33644j;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: k  reason: collision with root package name */
    public SimulationContentSource f33645k;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: l  reason: collision with root package name */
    public SimulationContentStatus f33646l;
    @a
    @c(alternate = {"SupportedLocales"}, value = "supportedLocales")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f33647m;
    @a
    @c(alternate = {"Details"}, value = "details")

    /* renamed from: n  reason: collision with root package name */
    public EndUserNotificationDetailCollectionPage f33648n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("details")) {
            this.f33648n = (EndUserNotificationDetailCollectionPage) g0Var.b(kVar.s("details"), EndUserNotificationDetailCollectionPage.class);
        }
    }
}
