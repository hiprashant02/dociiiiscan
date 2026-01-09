package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsAppHealthDeviceModelPerformance extends Entity {
    @a
    @c(alternate = {"ActiveDeviceCount"}, value = "activeDeviceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38201d;
    @a
    @c(alternate = {"DeviceManufacturer"}, value = "deviceManufacturer")

    /* renamed from: e  reason: collision with root package name */
    public String f38202e;
    @a
    @c(alternate = {"DeviceModel"}, value = b9.i.f23682l)

    /* renamed from: f  reason: collision with root package name */
    public String f38203f;
    @a
    @c(alternate = {"HealthStatus"}, value = "healthStatus")

    /* renamed from: g  reason: collision with root package name */
    public UserExperienceAnalyticsHealthState f38204g;
    @a
    @c(alternate = {"MeanTimeToFailureInMinutes"}, value = "meanTimeToFailureInMinutes")

    /* renamed from: h  reason: collision with root package name */
    public Integer f38205h;
    @a
    @c(alternate = {"ModelAppHealthScore"}, value = "modelAppHealthScore")

    /* renamed from: i  reason: collision with root package name */
    public Double f38206i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
