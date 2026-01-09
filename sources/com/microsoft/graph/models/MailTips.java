package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MailTips implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34647a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34648b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AutomaticReplies"}, value = "automaticReplies")

    /* renamed from: c  reason: collision with root package name */
    public AutomaticRepliesMailTips f34649c;
    @a
    @c(alternate = {"CustomMailTip"}, value = "customMailTip")

    /* renamed from: d  reason: collision with root package name */
    public String f34650d;
    @a
    @c(alternate = {"DeliveryRestricted"}, value = "deliveryRestricted")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f34651e;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: f  reason: collision with root package name */
    public EmailAddress f34652f;
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: g  reason: collision with root package name */
    public MailTipsError f34653g;
    @a
    @c(alternate = {"ExternalMemberCount"}, value = "externalMemberCount")

    /* renamed from: h  reason: collision with root package name */
    public Integer f34654h;
    @a
    @c(alternate = {"IsModerated"}, value = "isModerated")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f34655i;
    @a
    @c(alternate = {"MailboxFull"}, value = "mailboxFull")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f34656j;
    @a
    @c(alternate = {"MaxMessageSize"}, value = "maxMessageSize")

    /* renamed from: k  reason: collision with root package name */
    public Integer f34657k;
    @a
    @c(alternate = {"RecipientScope"}, value = "recipientScope")

    /* renamed from: l  reason: collision with root package name */
    public EnumSet<RecipientScopeType> f34658l;
    @a
    @c(alternate = {"RecipientSuggestions"}, value = "recipientSuggestions")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<Recipient> f34659m;
    @a
    @c(alternate = {"TotalMemberCount"}, value = "totalMemberCount")

    /* renamed from: n  reason: collision with root package name */
    public Integer f34660n;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34648b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
