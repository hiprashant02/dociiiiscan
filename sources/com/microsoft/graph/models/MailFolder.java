package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.MailFolderCollectionPage;
import com.microsoft.graph.requests.MessageCollectionPage;
import com.microsoft.graph.requests.MessageRuleCollectionPage;
import com.microsoft.graph.requests.MultiValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.requests.SingleValueLegacyExtendedPropertyCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MailFolder extends Entity {
    @a
    @c(alternate = {"ChildFolderCount"}, value = "childFolderCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f34632d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f34633e;
    @a
    @c(alternate = {"IsHidden"}, value = "isHidden")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f34634f;
    @a
    @c(alternate = {"ParentFolderId"}, value = "parentFolderId")

    /* renamed from: g  reason: collision with root package name */
    public String f34635g;
    @a
    @c(alternate = {"TotalItemCount"}, value = "totalItemCount")

    /* renamed from: h  reason: collision with root package name */
    public Integer f34636h;
    @a
    @c(alternate = {"UnreadItemCount"}, value = "unreadItemCount")

    /* renamed from: i  reason: collision with root package name */
    public Integer f34637i;
    @a
    @c(alternate = {"ChildFolders"}, value = "childFolders")

    /* renamed from: j  reason: collision with root package name */
    public MailFolderCollectionPage f34638j;
    @a
    @c(alternate = {"MessageRules"}, value = "messageRules")

    /* renamed from: k  reason: collision with root package name */
    public MessageRuleCollectionPage f34639k;
    @a
    @c(alternate = {"Messages"}, value = "messages")

    /* renamed from: l  reason: collision with root package name */
    public MessageCollectionPage f34640l;
    @a
    @c(alternate = {"MultiValueExtendedProperties"}, value = "multiValueExtendedProperties")

    /* renamed from: m  reason: collision with root package name */
    public MultiValueLegacyExtendedPropertyCollectionPage f34641m;
    @a
    @c(alternate = {"SingleValueExtendedProperties"}, value = "singleValueExtendedProperties")

    /* renamed from: n  reason: collision with root package name */
    public SingleValueLegacyExtendedPropertyCollectionPage f34642n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("childFolders")) {
            this.f34638j = (MailFolderCollectionPage) g0Var.b(kVar.s("childFolders"), MailFolderCollectionPage.class);
        }
        if (kVar.v("messageRules")) {
            this.f34639k = (MessageRuleCollectionPage) g0Var.b(kVar.s("messageRules"), MessageRuleCollectionPage.class);
        }
        if (kVar.v("messages")) {
            this.f34640l = (MessageCollectionPage) g0Var.b(kVar.s("messages"), MessageCollectionPage.class);
        }
        if (kVar.v("multiValueExtendedProperties")) {
            this.f34641m = (MultiValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("multiValueExtendedProperties"), MultiValueLegacyExtendedPropertyCollectionPage.class);
        }
        if (kVar.v("singleValueExtendedProperties")) {
            this.f34642n = (SingleValueLegacyExtendedPropertyCollectionPage) g0Var.b(kVar.s("singleValueExtendedProperties"), SingleValueLegacyExtendedPropertyCollectionPage.class);
        }
    }
}
