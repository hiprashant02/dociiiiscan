package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceComplianceActionItem extends Entity {
    @a
    @c(alternate = {"ActionType"}, value = "actionType")

    /* renamed from: d  reason: collision with root package name */
    public DeviceComplianceActionType f32869d;
    @a
    @c(alternate = {"GracePeriodHours"}, value = "gracePeriodHours")

    /* renamed from: e  reason: collision with root package name */
    public Integer f32870e;
    @a
    @c(alternate = {"NotificationMessageCCList"}, value = "notificationMessageCCList")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f32871f;
    @a
    @c(alternate = {"NotificationTemplateId"}, value = "notificationTemplateId")

    /* renamed from: g  reason: collision with root package name */
    public String f32872g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
