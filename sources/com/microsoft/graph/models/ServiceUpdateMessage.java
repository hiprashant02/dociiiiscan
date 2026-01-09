package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.ServiceAnnouncementAttachmentCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServiceUpdateMessage extends ServiceAnnouncementBase {
    @a
    @c(alternate = {"ActionRequiredByDateTime"}, value = "actionRequiredByDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f36938i;
    @a
    @c(alternate = {"Body"}, value = b9.h.E0)

    /* renamed from: j  reason: collision with root package name */
    public ItemBody f36939j;
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: k  reason: collision with root package name */
    public ServiceUpdateCategory f36940k;
    @a
    @c(alternate = {"HasAttachments"}, value = "hasAttachments")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f36941l;
    @a
    @c(alternate = {"IsMajorChange"}, value = "isMajorChange")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f36942m;
    @a
    @c(alternate = {"Services"}, value = "services")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<String> f36943n;
    @a
    @c(alternate = {"Severity"}, value = "severity")

    /* renamed from: o  reason: collision with root package name */
    public ServiceUpdateSeverity f36944o;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<String> f36945p;
    @a
    @c(alternate = {"ViewPoint"}, value = "viewPoint")

    /* renamed from: q  reason: collision with root package name */
    public ServiceUpdateMessageViewpoint f36946q;
    @a
    @c(alternate = {"Attachments"}, value = "attachments")

    /* renamed from: r  reason: collision with root package name */
    public ServiceAnnouncementAttachmentCollectionPage f36947r;

    @Override // com.microsoft.graph.models.ServiceAnnouncementBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("attachments")) {
            this.f36947r = (ServiceAnnouncementAttachmentCollectionPage) g0Var.b(kVar.s("attachments"), ServiceAnnouncementAttachmentCollectionPage.class);
        }
    }
}
