package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsDeviceScores extends Entity {
    @a
    @c(alternate = {"AppReliabilityScore"}, value = "appReliabilityScore")

    /* renamed from: d  reason: collision with root package name */
    public Double f38275d;
    @a
    @c(alternate = {"BatteryHealthScore"}, value = "batteryHealthScore")

    /* renamed from: e  reason: collision with root package name */
    public Double f38276e;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: f  reason: collision with root package name */
    public String f38277f;
    @a
    @c(alternate = {"EndpointAnalyticsScore"}, value = "endpointAnalyticsScore")

    /* renamed from: g  reason: collision with root package name */
    public Double f38278g;
    @a
    @c(alternate = {"HealthStatus"}, value = "healthStatus")

    /* renamed from: h  reason: collision with root package name */
    public UserExperienceAnalyticsHealthState f38279h;
    @a
    @c(alternate = {"Manufacturer"}, value = "manufacturer")

    /* renamed from: i  reason: collision with root package name */
    public String f38280i;
    @a
    @c(alternate = {"Model"}, value = ge.B)

    /* renamed from: j  reason: collision with root package name */
    public String f38281j;
    @a
    @c(alternate = {"StartupPerformanceScore"}, value = "startupPerformanceScore")

    /* renamed from: k  reason: collision with root package name */
    public Double f38282k;
    @a
    @c(alternate = {"WorkFromAnywhereScore"}, value = "workFromAnywhereScore")

    /* renamed from: l  reason: collision with root package name */
    public Double f38283l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
