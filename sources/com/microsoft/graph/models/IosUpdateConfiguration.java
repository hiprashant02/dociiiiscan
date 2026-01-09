package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosUpdateConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"ActiveHoursEnd"}, value = "activeHoursEnd")

    /* renamed from: o  reason: collision with root package name */
    public d f34285o;
    @a
    @c(alternate = {"ActiveHoursStart"}, value = "activeHoursStart")

    /* renamed from: p  reason: collision with root package name */
    public d f34286p;
    @a
    @c(alternate = {"ScheduledInstallDays"}, value = "scheduledInstallDays")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<DayOfWeek> f34287q;
    @a
    @c(alternate = {"UtcTimeOffsetInMinutes"}, value = "utcTimeOffsetInMinutes")

    /* renamed from: r  reason: collision with root package name */
    public Integer f34288r;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
