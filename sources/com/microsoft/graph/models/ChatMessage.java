package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.requests.ChatMessageCollectionPage;
import com.microsoft.graph.requests.ChatMessageHostedContentCollectionPage;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatMessage extends Entity {
    @a
    @c(alternate = {"Replies"}, value = "replies")
    public ChatMessageCollectionPage A;
    @a
    @c(alternate = {"Attachments"}, value = "attachments")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<ChatMessageAttachment> f32188d;
    @a
    @c(alternate = {"Body"}, value = b9.h.E0)

    /* renamed from: e  reason: collision with root package name */
    public ItemBody f32189e;
    @a
    @c(alternate = {"ChannelIdentity"}, value = "channelIdentity")

    /* renamed from: f  reason: collision with root package name */
    public ChannelIdentity f32190f;
    @a
    @c(alternate = {"ChatId"}, value = "chatId")

    /* renamed from: g  reason: collision with root package name */
    public String f32191g;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f32192h;
    @a
    @c(alternate = {"DeletedDateTime"}, value = "deletedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f32193i;
    @a
    @c(alternate = {"Etag"}, value = BoxItem.FIELD_ETAG)

    /* renamed from: j  reason: collision with root package name */
    public String f32194j;
    @a
    @c(alternate = {"EventDetail"}, value = "eventDetail")

    /* renamed from: k  reason: collision with root package name */
    public EventMessageDetail f32195k;
    @a
    @c(alternate = {"From"}, value = "from")

    /* renamed from: l  reason: collision with root package name */
    public ChatMessageFromIdentitySet f32196l;
    @a
    @c(alternate = {"Importance"}, value = "importance")

    /* renamed from: m  reason: collision with root package name */
    public ChatMessageImportance f32197m;
    @a
    @c(alternate = {"LastEditedDateTime"}, value = "lastEditedDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f32198n;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: o  reason: collision with root package name */
    public OffsetDateTime f32199o;
    @a
    @c(alternate = {"Locale"}, value = IDToken.LOCALE)

    /* renamed from: p  reason: collision with root package name */
    public String f32200p;
    @a
    @c(alternate = {"Mentions"}, value = "mentions")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<ChatMessageMention> f32201q;
    @a
    @c(alternate = {"MessageHistory"}, value = "messageHistory")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<ChatMessageHistoryItem> f32202r;
    @a
    @c(alternate = {"MessageType"}, value = "messageType")

    /* renamed from: s  reason: collision with root package name */
    public ChatMessageType f32203s;
    @a
    @c(alternate = {"PolicyViolation"}, value = "policyViolation")

    /* renamed from: t  reason: collision with root package name */
    public ChatMessagePolicyViolation f32204t;
    @a
    @c(alternate = {"Reactions"}, value = "reactions")

    /* renamed from: u  reason: collision with root package name */
    public java.util.List<ChatMessageReaction> f32205u;
    @a
    @c(alternate = {"ReplyToId"}, value = "replyToId")

    /* renamed from: v  reason: collision with root package name */
    public String f32206v;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: w  reason: collision with root package name */
    public String f32207w;
    @a
    @c(alternate = {"Summary"}, value = "summary")

    /* renamed from: x  reason: collision with root package name */
    public String f32208x;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: y  reason: collision with root package name */
    public String f32209y;
    @a
    @c(alternate = {"HostedContents"}, value = "hostedContents")

    /* renamed from: z  reason: collision with root package name */
    public ChatMessageHostedContentCollectionPage f32210z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("hostedContents")) {
            this.f32210z = (ChatMessageHostedContentCollectionPage) g0Var.b(kVar.s("hostedContents"), ChatMessageHostedContentCollectionPage.class);
        }
        if (kVar.v("replies")) {
            this.A = (ChatMessageCollectionPage) g0Var.b(kVar.s("replies"), ChatMessageCollectionPage.class);
        }
    }
}
