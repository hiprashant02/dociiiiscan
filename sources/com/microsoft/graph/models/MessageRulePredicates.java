package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MessageRulePredicates implements f0 {
    @a
    @c(alternate = {"SentOnlyToMe"}, value = "sentOnlyToMe")
    public Boolean A;
    @a
    @c(alternate = {"SentToAddresses"}, value = "sentToAddresses")
    public java.util.List<Recipient> B;
    @a
    @c(alternate = {"SentToMe"}, value = "sentToMe")
    public Boolean C;
    @a
    @c(alternate = {"SentToOrCcMe"}, value = "sentToOrCcMe")
    public Boolean D;
    @a
    @c(alternate = {"SubjectContains"}, value = "subjectContains")
    public java.util.List<String> E;
    @a
    @c(alternate = {"WithinSizeRange"}, value = "withinSizeRange")
    public SizeRange F;
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35004a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35005b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BodyContains"}, value = "bodyContains")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f35006c;
    @a
    @c(alternate = {"BodyOrSubjectContains"}, value = "bodyOrSubjectContains")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f35007d;
    @a
    @c(alternate = {"Categories"}, value = "categories")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f35008e;
    @a
    @c(alternate = {"FromAddresses"}, value = "fromAddresses")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<Recipient> f35009f;
    @a
    @c(alternate = {"HasAttachments"}, value = "hasAttachments")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f35010g;
    @a
    @c(alternate = {"HeaderContains"}, value = "headerContains")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f35011h;
    @a
    @c(alternate = {"Importance"}, value = "importance")

    /* renamed from: i  reason: collision with root package name */
    public Importance f35012i;
    @a
    @c(alternate = {"IsApprovalRequest"}, value = "isApprovalRequest")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f35013j;
    @a
    @c(alternate = {"IsAutomaticForward"}, value = "isAutomaticForward")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f35014k;
    @a
    @c(alternate = {"IsAutomaticReply"}, value = "isAutomaticReply")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f35015l;
    @a
    @c(alternate = {"IsEncrypted"}, value = "isEncrypted")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f35016m;
    @a
    @c(alternate = {"IsMeetingRequest"}, value = "isMeetingRequest")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f35017n;
    @a
    @c(alternate = {"IsMeetingResponse"}, value = "isMeetingResponse")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f35018o;
    @a
    @c(alternate = {"IsNonDeliveryReport"}, value = "isNonDeliveryReport")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f35019p;
    @a
    @c(alternate = {"IsPermissionControlled"}, value = "isPermissionControlled")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f35020q;
    @a
    @c(alternate = {"IsReadReceipt"}, value = "isReadReceipt")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f35021r;
    @a
    @c(alternate = {"IsSigned"}, value = "isSigned")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f35022s;
    @a
    @c(alternate = {"IsVoicemail"}, value = "isVoicemail")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f35023t;
    @a
    @c(alternate = {"MessageActionFlag"}, value = "messageActionFlag")

    /* renamed from: u  reason: collision with root package name */
    public MessageActionFlag f35024u;
    @a
    @c(alternate = {"NotSentToMe"}, value = "notSentToMe")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f35025v;
    @a
    @c(alternate = {"RecipientContains"}, value = "recipientContains")

    /* renamed from: w  reason: collision with root package name */
    public java.util.List<String> f35026w;
    @a
    @c(alternate = {"SenderContains"}, value = "senderContains")

    /* renamed from: x  reason: collision with root package name */
    public java.util.List<String> f35027x;
    @a
    @c(alternate = {"Sensitivity"}, value = "sensitivity")

    /* renamed from: y  reason: collision with root package name */
    public Sensitivity f35028y;
    @a
    @c(alternate = {"SentCcMe"}, value = "sentCcMe")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f35029z;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35005b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
