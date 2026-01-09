package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsAutopilotDevicesSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38230a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38231b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DevicesNotAutopilotRegistered"}, value = "devicesNotAutopilotRegistered")

    /* renamed from: c  reason: collision with root package name */
    public Integer f38232c;
    @a
    @c(alternate = {"DevicesWithoutAutopilotProfileAssigned"}, value = "devicesWithoutAutopilotProfileAssigned")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38233d;
    @a
    @c(alternate = {"TotalWindows10DevicesWithoutTenantAttached"}, value = "totalWindows10DevicesWithoutTenantAttached")

    /* renamed from: e  reason: collision with root package name */
    public Integer f38234e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38231b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
