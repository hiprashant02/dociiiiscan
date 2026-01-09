package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TrainingNotificationSetting extends EndUserNotificationSetting {
    @a
    @c(alternate = {"TrainingAssignment"}, value = "trainingAssignment")

    /* renamed from: f  reason: collision with root package name */
    public BaseEndUserNotification f37895f;
    @a
    @c(alternate = {"TrainingReminder"}, value = "trainingReminder")

    /* renamed from: g  reason: collision with root package name */
    public TrainingReminderNotification f37896g;

    @Override // com.microsoft.graph.models.EndUserNotificationSetting, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
