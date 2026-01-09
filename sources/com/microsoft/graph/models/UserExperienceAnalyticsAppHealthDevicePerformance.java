package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsAppHealthDevicePerformance extends Entity {
    @a
    @c(alternate = {"AppCrashCount"}, value = "appCrashCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38207d;
    @a
    @c(alternate = {"AppHangCount"}, value = "appHangCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f38208e;
    @a
    @c(alternate = {"CrashedAppCount"}, value = "crashedAppCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f38209f;
    @a
    @c(alternate = {"DeviceAppHealthScore"}, value = "deviceAppHealthScore")

    /* renamed from: g  reason: collision with root package name */
    public Double f38210g;
    @a
    @c(alternate = {"DeviceDisplayName"}, value = "deviceDisplayName")

    /* renamed from: h  reason: collision with root package name */
    public String f38211h;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: i  reason: collision with root package name */
    public String f38212i;
    @a
    @c(alternate = {"DeviceManufacturer"}, value = "deviceManufacturer")

    /* renamed from: j  reason: collision with root package name */
    public String f38213j;
    @a
    @c(alternate = {"DeviceModel"}, value = b9.i.f23682l)

    /* renamed from: k  reason: collision with root package name */
    public String f38214k;
    @a
    @c(alternate = {"HealthStatus"}, value = "healthStatus")

    /* renamed from: l  reason: collision with root package name */
    public UserExperienceAnalyticsHealthState f38215l;
    @a
    @c(alternate = {"MeanTimeToFailureInMinutes"}, value = "meanTimeToFailureInMinutes")

    /* renamed from: m  reason: collision with root package name */
    public Integer f38216m;
    @a
    @c(alternate = {"ProcessedDateTime"}, value = "processedDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f38217n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
