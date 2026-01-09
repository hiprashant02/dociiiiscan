package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.AttachmentCollectionPage;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.requests.MultiValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.requests.SingleValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Post extends OutlookItem {
    @a
    @c(alternate = {"Body"}, value = b9.h.E0)

    /* renamed from: h  reason: collision with root package name */
    public ItemBody f35859h;
    @a
    @c(alternate = {"ConversationId"}, value = "conversationId")

    /* renamed from: i  reason: collision with root package name */
    public String f35860i;
    @a
    @c(alternate = {"ConversationThreadId"}, value = "conversationThreadId")

    /* renamed from: j  reason: collision with root package name */
    public String f35861j;
    @a
    @c(alternate = {"From"}, value = "from")

    /* renamed from: k  reason: collision with root package name */
    public Recipient f35862k;
    @a
    @c(alternate = {"HasAttachments"}, value = "hasAttachments")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f35863l;
    @a
    @c(alternate = {"NewParticipants"}, value = "newParticipants")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<Recipient> f35864m;
    @a
    @c(alternate = {"ReceivedDateTime"}, value = "receivedDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f35865n;
    @a
    @c(alternate = {"Sender"}, value = "sender")

    /* renamed from: o  reason: collision with root package name */
    public Recipient f35866o;
    @a
    @c(alternate = {"Attachments"}, value = "attachments")

    /* renamed from: p  reason: collision with root package name */
    public AttachmentCollectionPage f35867p;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")

    /* renamed from: q  reason: collision with root package name */
    public ExtensionCollectionPage f35868q;
    @a
    @c(alternate = {"InReplyTo"}, value = "inReplyTo")

    /* renamed from: r  reason: collision with root package name */
    public Post f35869r;
    @a
    @c(alternate = {"MultiValueExtendedProperties"}, value = "multiValueExtendedProperties")

    /* renamed from: s  reason: collision with root package name */
    public MultiValueLegacyExtendedPropertyCollectionPage f35870s;
    @a
    @c(alternate = {"SingleValueExtendedProperties"}, value = "singleValueExtendedProperties")

    /* renamed from: t  reason: collision with root package name */
    public SingleValueLegacyExtendedPropertyCollectionPage f35871t;

    @Override // com.microsoft.graph.models.OutlookItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("attachments")) {
            this.f35867p = (AttachmentCollectionPage) g0Var.b(kVar.s("attachments"), AttachmentCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.f35868q = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
        if (kVar.v("multiValueExtendedProperties")) {
            this.f35870s = (MultiValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("multiValueExtendedProperties"), MultiValueLegacyExtendedPropertyCollectionPage.class);
        }
        if (kVar.v("singleValueExtendedProperties")) {
            this.f35871t = (SingleValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("singleValueExtendedProperties"), SingleValueLegacyExtendedPropertyCollectionPage.class);
        }
    }
}
