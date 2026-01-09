package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsAppHealthOSVersionPerformance extends Entity {
    @a
    @c(alternate = {"ActiveDeviceCount"}, value = "activeDeviceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38225d;
    @a
    @c(alternate = {"MeanTimeToFailureInMinutes"}, value = "meanTimeToFailureInMinutes")

    /* renamed from: e  reason: collision with root package name */
    public Integer f38226e;
    @a
    @c(alternate = {"OsBuildNumber"}, value = "osBuildNumber")

    /* renamed from: f  reason: collision with root package name */
    public String f38227f;
    @a
    @c(alternate = {"OsVersion"}, value = "osVersion")

    /* renamed from: g  reason: collision with root package name */
    public String f38228g;
    @a
    @c(alternate = {"OsVersionAppHealthScore"}, value = "osVersionAppHealthScore")

    /* renamed from: h  reason: collision with root package name */
    public Double f38229h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
