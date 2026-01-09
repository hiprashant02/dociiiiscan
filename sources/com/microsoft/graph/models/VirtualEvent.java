package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.VirtualEventSessionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VirtualEvent extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public CommunicationsIdentitySet f38544d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public ItemBody f38545e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f38546f;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: g  reason: collision with root package name */
    public DateTimeTimeZone f38547g;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: h  reason: collision with root package name */
    public DateTimeTimeZone f38548h;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: i  reason: collision with root package name */
    public VirtualEventStatus f38549i;
    @a
    @c(alternate = {"Sessions"}, value = "sessions")

    /* renamed from: j  reason: collision with root package name */
    public VirtualEventSessionCollectionPage f38550j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("sessions")) {
            this.f38550j = (VirtualEventSessionCollectionPage) g0Var.b(kVar.s("sessions"), VirtualEventSessionCollectionPage.class);
        }
    }
}
