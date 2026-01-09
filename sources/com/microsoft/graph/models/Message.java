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
public class Message extends OutlookItem {
    @a
    @c(alternate = {"ReplyTo"}, value = "replyTo")
    public java.util.List<Recipient> A;
    @a
    @c(alternate = {"Sender"}, value = "sender")
    public Recipient B;
    @a
    @c(alternate = {"SentDateTime"}, value = "sentDateTime")
    public OffsetDateTime C;
    @a
    @c(alternate = {"Subject"}, value = "subject")
    public String D;
    @a
    @c(alternate = {"ToRecipients"}, value = "toRecipients")
    public java.util.List<Recipient> E;
    @a
    @c(alternate = {"UniqueBody"}, value = "uniqueBody")
    public ItemBody F;
    @a
    @c(alternate = {"WebLink"}, value = "webLink")
    public String G;
    @a
    @c(alternate = {"Attachments"}, value = "attachments")
    public AttachmentCollectionPage H;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")
    public ExtensionCollectionPage I;
    @a
    @c(alternate = {"MultiValueExtendedProperties"}, value = "multiValueExtendedProperties")
    public MultiValueLegacyExtendedPropertyCollectionPage J;
    @a
    @c(alternate = {"SingleValueExtendedProperties"}, value = "singleValueExtendedProperties")
    public SingleValueLegacyExtendedPropertyCollectionPage K;
    @a
    @c(alternate = {"BccRecipients"}, value = "bccRecipients")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<Recipient> f34962h;
    @a
    @c(alternate = {"Body"}, value = b9.h.E0)

    /* renamed from: i  reason: collision with root package name */
    public ItemBody f34963i;
    @a
    @c(alternate = {"BodyPreview"}, value = "bodyPreview")

    /* renamed from: j  reason: collision with root package name */
    public String f34964j;
    @a
    @c(alternate = {"CcRecipients"}, value = "ccRecipients")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<Recipient> f34965k;
    @a
    @c(alternate = {"ConversationId"}, value = "conversationId")

    /* renamed from: l  reason: collision with root package name */
    public String f34966l;
    @a
    @c(alternate = {"ConversationIndex"}, value = "conversationIndex")

    /* renamed from: m  reason: collision with root package name */
    public byte[] f34967m;
    @a
    @c(alternate = {"Flag"}, value = "flag")

    /* renamed from: n  reason: collision with root package name */
    public FollowupFlag f34968n;
    @a
    @c(alternate = {"From"}, value = "from")

    /* renamed from: o  reason: collision with root package name */
    public Recipient f34969o;
    @a
    @c(alternate = {"HasAttachments"}, value = "hasAttachments")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f34970p;
    @a
    @c(alternate = {"Importance"}, value = "importance")

    /* renamed from: q  reason: collision with root package name */
    public Importance f34971q;
    @a
    @c(alternate = {"InferenceClassification"}, value = "inferenceClassification")

    /* renamed from: r  reason: collision with root package name */
    public InferenceClassificationType f34972r;
    @a
    @c(alternate = {"InternetMessageHeaders"}, value = "internetMessageHeaders")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<InternetMessageHeader> f34973s;
    @a
    @c(alternate = {"InternetMessageId"}, value = "internetMessageId")

    /* renamed from: t  reason: collision with root package name */
    public String f34974t;
    @a
    @c(alternate = {"IsDeliveryReceiptRequested"}, value = "isDeliveryReceiptRequested")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f34975u;
    @a
    @c(alternate = {"IsDraft"}, value = "isDraft")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f34976v;
    @a
    @c(alternate = {"IsRead"}, value = "isRead")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f34977w;
    @a
    @c(alternate = {"IsReadReceiptRequested"}, value = "isReadReceiptRequested")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f34978x;
    @a
    @c(alternate = {"ParentFolderId"}, value = "parentFolderId")

    /* renamed from: y  reason: collision with root package name */
    public String f34979y;
    @a
    @c(alternate = {"ReceivedDateTime"}, value = "receivedDateTime")

    /* renamed from: z  reason: collision with root package name */
    public OffsetDateTime f34980z;

    @Override // com.microsoft.graph.models.OutlookItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("attachments")) {
            this.H = (AttachmentCollectionPage) g0Var.b(kVar.s("attachments"), AttachmentCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.I = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
        if (kVar.v("multiValueExtendedProperties")) {
            this.J = (MultiValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("multiValueExtendedProperties"), MultiValueLegacyExtendedPropertyCollectionPage.class);
        }
        if (kVar.v("singleValueExtendedProperties")) {
            this.K = (SingleValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("singleValueExtendedProperties"), SingleValueLegacyExtendedPropertyCollectionPage.class);
        }
    }
}
