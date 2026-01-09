package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDeviceId extends Entity {
    @a
    @c(alternate = {"AppCrashCount"}, value = "appCrashCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38175d;
    @a
    @c(alternate = {"AppDisplayName"}, value = "appDisplayName")

    /* renamed from: e  reason: collision with root package name */
    public String f38176e;
    @a
    @c(alternate = {"AppName"}, value = "appName")

    /* renamed from: f  reason: collision with root package name */
    public String f38177f;
    @a
    @c(alternate = {"AppPublisher"}, value = "appPublisher")

    /* renamed from: g  reason: collision with root package name */
    public String f38178g;
    @a
    @c(alternate = {"AppVersion"}, value = b9.i.W)

    /* renamed from: h  reason: collision with root package name */
    public String f38179h;
    @a
    @c(alternate = {"DeviceDisplayName"}, value = "deviceDisplayName")

    /* renamed from: i  reason: collision with root package name */
    public String f38180i;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: j  reason: collision with root package name */
    public String f38181j;
    @a
    @c(alternate = {"ProcessedDateTime"}, value = "processedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f38182k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
