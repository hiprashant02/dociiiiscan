package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EndUserNotificationSetting implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33655a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33656b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"NotificationPreference"}, value = "notificationPreference")

    /* renamed from: c  reason: collision with root package name */
    public EndUserNotificationPreference f33657c;
    @a
    @c(alternate = {"PositiveReinforcement"}, value = "positiveReinforcement")

    /* renamed from: d  reason: collision with root package name */
    public PositiveReinforcementNotification f33658d;
    @a
    @c(alternate = {"SettingType"}, value = "settingType")

    /* renamed from: e  reason: collision with root package name */
    public EndUserNotificationSettingType f33659e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33656b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
