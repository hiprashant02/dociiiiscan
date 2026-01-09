package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleManagementPolicyNotificationRule extends UnifiedRoleManagementPolicyRule {
    @a
    @c(alternate = {"IsDefaultRecipientsEnabled"}, value = "isDefaultRecipientsEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38011e;
    @a
    @c(alternate = {"NotificationLevel"}, value = "notificationLevel")

    /* renamed from: f  reason: collision with root package name */
    public String f38012f;
    @a
    @c(alternate = {"NotificationRecipients"}, value = "notificationRecipients")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f38013g;
    @a
    @c(alternate = {"NotificationType"}, value = "notificationType")

    /* renamed from: h  reason: collision with root package name */
    public String f38014h;
    @a
    @c(alternate = {"RecipientType"}, value = "recipientType")

    /* renamed from: i  reason: collision with root package name */
    public String f38015i;

    @Override // com.microsoft.graph.models.UnifiedRoleManagementPolicyRule, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
