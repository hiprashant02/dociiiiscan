package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsModelScores extends Entity {
    @a
    @c(alternate = {"AppReliabilityScore"}, value = "appReliabilityScore")

    /* renamed from: d  reason: collision with root package name */
    public Double f38324d;
    @a
    @c(alternate = {"BatteryHealthScore"}, value = "batteryHealthScore")

    /* renamed from: e  reason: collision with root package name */
    public Double f38325e;
    @a
    @c(alternate = {"EndpointAnalyticsScore"}, value = "endpointAnalyticsScore")

    /* renamed from: f  reason: collision with root package name */
    public Double f38326f;
    @a
    @c(alternate = {"HealthStatus"}, value = "healthStatus")

    /* renamed from: g  reason: collision with root package name */
    public UserExperienceAnalyticsHealthState f38327g;
    @a
    @c(alternate = {"Manufacturer"}, value = "manufacturer")

    /* renamed from: h  reason: collision with root package name */
    public String f38328h;
    @a
    @c(alternate = {"Model"}, value = ge.B)

    /* renamed from: i  reason: collision with root package name */
    public String f38329i;
    @a
    @c(alternate = {"ModelDeviceCount"}, value = "modelDeviceCount")

    /* renamed from: j  reason: collision with root package name */
    public Long f38330j;
    @a
    @c(alternate = {"StartupPerformanceScore"}, value = "startupPerformanceScore")

    /* renamed from: k  reason: collision with root package name */
    public Double f38331k;
    @a
    @c(alternate = {"WorkFromAnywhereScore"}, value = "workFromAnywhereScore")

    /* renamed from: l  reason: collision with root package name */
    public Double f38332l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
