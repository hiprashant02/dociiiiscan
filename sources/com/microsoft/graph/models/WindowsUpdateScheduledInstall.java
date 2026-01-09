package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsUpdateScheduledInstall extends WindowsUpdateInstallScheduleType {
    @a
    @c(alternate = {"ScheduledInstallDay"}, value = "scheduledInstallDay")

    /* renamed from: c  reason: collision with root package name */
    public WeeklySchedule f39086c;
    @a
    @c(alternate = {"ScheduledInstallTime"}, value = "scheduledInstallTime")

    /* renamed from: d  reason: collision with root package name */
    public d f39087d;

    @Override // com.microsoft.graph.models.WindowsUpdateInstallScheduleType, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
