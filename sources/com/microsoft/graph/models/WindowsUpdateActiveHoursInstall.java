package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsUpdateActiveHoursInstall extends WindowsUpdateInstallScheduleType {
    @a
    @c(alternate = {"ActiveHoursEnd"}, value = "activeHoursEnd")

    /* renamed from: c  reason: collision with root package name */
    public d f39070c;
    @a
    @c(alternate = {"ActiveHoursStart"}, value = "activeHoursStart")

    /* renamed from: d  reason: collision with root package name */
    public d f39071d;

    @Override // com.microsoft.graph.models.WindowsUpdateInstallScheduleType, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
