package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsAppHealthDevicePerformanceDetails extends Entity {
    @a
    @c(alternate = {"AppDisplayName"}, value = "appDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f38218d;
    @a
    @c(alternate = {"AppPublisher"}, value = "appPublisher")

    /* renamed from: e  reason: collision with root package name */
    public String f38219e;
    @a
    @c(alternate = {"AppVersion"}, value = b9.i.W)

    /* renamed from: f  reason: collision with root package name */
    public String f38220f;
    @a
    @c(alternate = {"DeviceDisplayName"}, value = "deviceDisplayName")

    /* renamed from: g  reason: collision with root package name */
    public String f38221g;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: h  reason: collision with root package name */
    public String f38222h;
    @a
    @c(alternate = {"EventDateTime"}, value = "eventDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f38223i;
    @a
    @c(alternate = {"EventType"}, value = "eventType")

    /* renamed from: j  reason: collision with root package name */
    public String f38224j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
